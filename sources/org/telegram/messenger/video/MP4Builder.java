package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class MP4Builder {
    private boolean splitMdat;
    private boolean wasFirstVideoFrame;
    private InterleaveChunkMdat mdat = null;
    private Mp4Movie currentMp4Movie = null;
    private FileOutputStream fos = null;
    private FileChannel fc = null;
    private long dataOffset = 0;
    private long wroteSinceLastMdat = 0;
    private boolean writeNewMdat = true;
    private HashMap<Track, long[]> track2SampleSizes = new HashMap<>();
    private ByteBuffer sizeBuffer = null;
    private boolean allowSyncFiles = true;

    private void flushCurrentMdat() {
        long position = this.fc.position();
        this.fc.position(this.mdat.getOffset());
        this.mdat.getBox(this.fc);
        this.fc.position(position);
        this.mdat.setDataOffset(0L);
        this.mdat.setContentSize(0L);
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, w9a w9aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        vv2 vv2Var = null;
        for (int i : sampleCompositions) {
            if (vv2Var == null || vv2Var.b != i) {
                vv2Var = new vv2(1, i);
                arrayList.add(vv2Var);
            } else {
                vv2Var.a++;
            }
        }
        wv2 wv2Var = new wv2("ctts");
        wv2Var.e = Collections.EMPTY_LIST;
        wr1.q(bg4.c(wv2.f, wv2Var, wv2Var, arrayList));
        wv2Var.e = arrayList;
        w9aVar.a(wv2Var);
    }

    public ul4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        ul4 ul4Var = new ul4("ftyp");
        List list = Collections.EMPTY_LIST;
        ul4Var.a = "isom";
        ul4Var.b = 512L;
        ul4Var.c = linkedList;
        return ul4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        ul4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public pu7 createMovieBox(Mp4Movie mp4Movie) {
        pu7 pu7Var = new pu7("moov");
        qu7 qu7Var = new qu7("mvhd");
        qu7Var.r = 1.0d;
        qu7Var.s = 1.0f;
        sy6 sy6Var = sy6.j;
        qu7Var.w = sy6Var;
        Date date = new Date();
        wr1.q(bg4.c(qu7.U, qu7Var, qu7Var, date));
        qu7Var.e = date;
        long j = 4294967296L;
        if (eog.a(date) >= 4294967296L) {
            qu7Var.h();
        }
        Date date2 = new Date();
        wr1.q(bg4.c(qu7.V, qu7Var, qu7Var, date2));
        qu7Var.f = date2;
        if (eog.a(date2) >= 4294967296L) {
            qu7Var.h();
        }
        wr1.q(bg4.c(qu7.Y, qu7Var, qu7Var, sy6Var));
        qu7Var.w = sy6Var;
        long timescale = getTimescale(mp4Movie);
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Track track = tracks.get(i2);
            i2++;
            Track track2 = track;
            track2.prepare();
            long j3 = j;
            long duration = (track2.getDuration() * timescale) / track2.getTimeScale();
            if (duration > j2) {
                j2 = duration;
            }
            j = j3;
        }
        long j4 = j;
        wr1.q(bg4.c(qu7.X, qu7Var, qu7Var, new Long(j2)));
        qu7Var.n = j2;
        if (j2 >= j4) {
            qu7Var.h();
        }
        wr1.q(bg4.c(qu7.W, qu7Var, qu7Var, new Long(timescale)));
        qu7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        wr1.q(bg4.c(qu7.Z, qu7Var, qu7Var, new Long(size2)));
        qu7Var.x = size2;
        pu7Var.a(qu7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            pu7Var.a(createTrackBox(track3, mp4Movie));
        }
        return pu7Var;
    }

    public h11 createStbl(Track track) {
        w9a w9aVar = new w9a("stbl");
        createStsd(track, w9aVar);
        createStts(track, w9aVar);
        createCtts(track, w9aVar);
        createStss(track, w9aVar);
        createStsc(track, w9aVar);
        createStsz(track, w9aVar);
        createStco(track, w9aVar);
        return w9aVar;
    }

    public void createStco(Track track, w9a w9aVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Sample> samples = track.getSamples();
        int size = samples.size();
        long j = -1;
        int i = 0;
        while (i < size) {
            Sample sample = samples.get(i);
            i++;
            Sample sample2 = sample;
            long offset = sample2.getOffset();
            if (j != -1 && j != offset) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(offset));
            }
            j = sample2.getSize() + offset;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        xib xibVar = new xib("stco");
        xibVar.f = new long[0];
        wr1.q(bg4.c(xib.n, xibVar, xibVar, jArr));
        xibVar.f = jArr;
        w9aVar.a(xibVar);
    }

    public void createStsc(Track track, w9a w9aVar) {
        y9a y9aVar = new y9a("stsc");
        y9aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        wr1.q(bg4.c(y9a.h, y9aVar, y9aVar, linkedList));
        y9aVar.e = linkedList;
        int size = track.getSamples().size();
        int i = -1;
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Sample sample = track.getSamples().get(i4);
            long size2 = sample.getSize() + sample.getOffset();
            i3++;
            if (i4 == size - 1 || size2 != track.getSamples().get(i4 + 1).getOffset()) {
                if (i != i3) {
                    wr1.q(bg4.b(y9a.f, y9aVar, y9aVar));
                    y9aVar.e.add(new x9a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        w9aVar.a(y9aVar);
    }

    public void createStsd(Track track, w9a w9aVar) {
        w9aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, w9a w9aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        lzb lzbVar = new lzb("stss");
        wr1.q(bg4.c(lzb.h, lzbVar, lzbVar, syncSamples));
        lzbVar.e = syncSamples;
        w9aVar.a(lzbVar);
    }

    public void createStsz(Track track, w9a w9aVar) {
        u9a u9aVar = new u9a("stsz");
        u9aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        wr1.q(bg4.c(u9a.s, u9aVar, u9aVar, jArr));
        u9aVar.f = jArr;
        w9aVar.a(u9aVar);
    }

    public void createStts(Track track, w9a w9aVar) {
        ArrayList arrayList = new ArrayList();
        fud fudVar = null;
        for (long j : track.getSampleDurations()) {
            if (fudVar == null || fudVar.b != j) {
                fudVar = new fud(1L, j);
                arrayList.add(fudVar);
            } else {
                fudVar.a++;
            }
        }
        gud gudVar = new gud("stts");
        gudVar.e = Collections.EMPTY_LIST;
        wr1.q(bg4.c(gud.f, gudVar, gudVar, arrayList));
        gudVar.e = arrayList;
        w9aVar.a(gudVar);
    }

    public f4e createTrackBox(Track track, Mp4Movie mp4Movie) {
        f4e f4eVar = new f4e("trak");
        k4e k4eVar = new k4e("tkhd");
        sy6 sy6Var = sy6.j;
        k4eVar.x = sy6Var;
        e4f c = bg4.c(k4e.d0, k4eVar, k4eVar, new Boolean(true));
        ms9.a().getClass();
        ms9.b(c);
        k4eVar.g(k4eVar.d() | 1);
        e4f c2 = bg4.c(k4e.e0, k4eVar, k4eVar, new Boolean(true));
        ms9.a().getClass();
        ms9.b(c2);
        k4eVar.g(k4eVar.d() | 2);
        e4f c3 = bg4.c(k4e.f0, k4eVar, k4eVar, new Boolean(true));
        ms9.a().getClass();
        ms9.b(c3);
        k4eVar.g(k4eVar.d() | 4);
        if (track.isAudio()) {
            wr1.q(bg4.c(k4e.a0, k4eVar, k4eVar, sy6Var));
            k4eVar.x = sy6Var;
        } else {
            sy6 matrix = mp4Movie.getMatrix();
            wr1.q(bg4.c(k4e.a0, k4eVar, k4eVar, matrix));
            k4eVar.x = matrix;
        }
        wr1.q(bg4.c(k4e.Y, k4eVar, k4eVar, new Integer(0)));
        k4eVar.s = 0;
        Date creationTime = track.getCreationTime();
        wr1.q(bg4.c(k4e.T, k4eVar, k4eVar, creationTime));
        k4eVar.e = creationTime;
        if (eog.a(creationTime) >= 4294967296L) {
            k4eVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        wr1.q(bg4.c(k4e.W, k4eVar, k4eVar, new Long(timescale)));
        k4eVar.n = timescale;
        if (timescale >= 4294967296L) {
            k4eVar.g(1);
        }
        double height = track.getHeight();
        wr1.q(bg4.c(k4e.c0, k4eVar, k4eVar, new Double(height)));
        k4eVar.H = height;
        double width = track.getWidth();
        wr1.q(bg4.c(k4e.b0, k4eVar, k4eVar, new Double(width)));
        k4eVar.y = width;
        wr1.q(bg4.c(k4e.X, k4eVar, k4eVar, new Integer(0)));
        k4eVar.r = 0;
        Date date = new Date();
        wr1.q(bg4.c(k4e.U, k4eVar, k4eVar, date));
        k4eVar.f = date;
        if (eog.a(date) >= 4294967296L) {
            k4eVar.h();
        }
        long trackId = track.getTrackId() + 1;
        wr1.q(bg4.c(k4e.V, k4eVar, k4eVar, new Long(trackId)));
        k4eVar.h = trackId;
        float volume = track.getVolume();
        wr1.q(bg4.c(k4e.Z, k4eVar, k4eVar, new Float(volume)));
        k4eVar.w = volume;
        f4eVar.a(k4eVar);
        rb3 rb3Var = new rb3("mdia", (byte) 2);
        f4eVar.a(rb3Var);
        i57 i57Var = new i57("mdhd");
        i57Var.e = new Date();
        i57Var.f = new Date();
        i57Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        wr1.q(bg4.c(i57.I, i57Var, i57Var, creationTime2));
        i57Var.e = creationTime2;
        long duration = track.getDuration();
        wr1.q(bg4.c(i57.K, i57Var, i57Var, new Long(duration)));
        i57Var.n = duration;
        long timeScale = track.getTimeScale();
        wr1.q(bg4.c(i57.J, i57Var, i57Var, new Long(timeScale)));
        i57Var.h = timeScale;
        wr1.q(bg4.c(i57.L, i57Var, i57Var, "eng"));
        i57Var.r = "eng";
        rb3Var.a(i57Var);
        jq5 jq5Var = new jq5("hdlr");
        jq5Var.f = null;
        jq5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        wr1.q(bg4.c(jq5.y, jq5Var, jq5Var, str));
        jq5Var.f = str;
        String handler = track.getHandler();
        wr1.q(bg4.c(jq5.H, jq5Var, jq5Var, handler));
        jq5Var.e = handler;
        rb3Var.a(jq5Var);
        rb3 rb3Var2 = new rb3("minf", (byte) 3);
        rb3Var2.a(track.getMediaHeaderBox());
        rb3 rb3Var3 = new rb3("dinf", (byte) 0);
        rb3 rb3Var4 = new rb3("dref", (byte) 1);
        rb3Var3.a(rb3Var4);
        qb3 qb3Var = new qb3("url ");
        qb3Var.g(1);
        rb3Var4.a(qb3Var);
        rb3Var2.a(rb3Var3);
        rb3Var2.a(createStbl(track));
        rb3Var.a(rb3Var2);
        return f4eVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        an.E(this.currentMp4Movie.getCacheFile(), file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                channel.position(position);
                if (this.mdat.getContentSize() != 0) {
                    channel.position(this.mdat.getOffset());
                    this.mdat.getBox(channel);
                    channel.position(position);
                }
                this.track2SampleSizes.clear();
                ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
                int size = tracks.size();
                int i = 0;
                while (i < size) {
                    Track track = tracks.get(i);
                    i++;
                    Track track2 = track;
                    ArrayList<Sample> samples = track2.getSamples();
                    int size2 = samples.size();
                    long[] jArr = new long[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        jArr[i2] = samples.get(i2).getSize();
                    }
                    this.track2SampleSizes.put(track2, jArr);
                }
                createMovieBox(this.currentMp4Movie).getBox(channel);
                channel.close();
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public long getLastFrameTimestamp(int i) {
        return this.currentMp4Movie.getLastFrameTimestamp(i);
    }

    public long getTimescale(Mp4Movie mp4Movie) {
        long timeScale = !mp4Movie.getTracks().isEmpty() ? mp4Movie.getTracks().iterator().next().getTimeScale() : 0L;
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            timeScale = gcd(track.getTimeScale(), timeScale);
        }
        return timeScale;
    }

    public void setAllowSyncFiles(boolean z) {
        this.allowSyncFiles = z;
    }

    public long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
        boolean z2;
        if (this.writeNewMdat) {
            this.mdat.setContentSize(0L);
            this.mdat.getBox(this.fc);
            this.mdat.setDataOffset(this.dataOffset);
            this.dataOffset += 16;
            this.wroteSinceLastMdat += 16;
            this.writeNewMdat = false;
        }
        InterleaveChunkMdat interleaveChunkMdat = this.mdat;
        interleaveChunkMdat.setContentSize(interleaveChunkMdat.getContentSize() + bufferInfo.size);
        long j = this.wroteSinceLastMdat + bufferInfo.size;
        this.wroteSinceLastMdat = j;
        if (j >= 32768) {
            z2 = true;
            if (this.splitMdat) {
                flushCurrentMdat();
                this.writeNewMdat = true;
            }
            this.wroteSinceLastMdat = 0L;
        } else {
            z2 = false;
        }
        this.currentMp4Movie.addSample(i, this.dataOffset, bufferInfo);
        if (z) {
            this.sizeBuffer.position(0);
            this.sizeBuffer.putInt(bufferInfo.size - 4);
            this.sizeBuffer.position(0);
            this.fc.write(this.sizeBuffer);
            byteBuffer.position(bufferInfo.offset + 4);
        } else {
            byteBuffer.position(bufferInfo.offset);
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.fc.write(byteBuffer);
        this.dataOffset += bufferInfo.size;
        if (z2) {
            return this.fc.position();
        }
        return 0L;
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    private static class InterleaveChunkMdat implements h11 {
        private long contentSize;
        private long dataOffset;
        private f03 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // h11
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(f66.e("mdat"));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                allocate.putLong(size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }

        public long getContentSize() {
            return this.contentSize;
        }

        public long getOffset() {
            return this.dataOffset;
        }

        @Override // h11
        public f03 getParent() {
            return this.parent;
        }

        @Override // h11
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // h11
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // h11
        public void setParent(f03 f03Var) {
            this.parent = f03Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(cc3 cc3Var, ByteBuffer byteBuffer, long j, p11 p11Var) {
        }
    }

    public void createSidx(Track track, w9a w9aVar) {
    }

    public void finishMovie() {
        if (this.mdat.getContentSize() != 0) {
            flushCurrentMdat();
        }
        ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            Track track2 = track;
            ArrayList<Sample> samples = track2.getSamples();
            int size2 = samples.size();
            long[] jArr = new long[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                jArr[i2] = samples.get(i2).getSize();
            }
            this.track2SampleSizes.put(track2, jArr);
        }
        createMovieBox(this.currentMp4Movie).getBox(this.fc);
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}

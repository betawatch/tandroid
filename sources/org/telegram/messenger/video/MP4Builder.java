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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, y0a y0aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        kt2 kt2Var = null;
        for (int i : sampleCompositions) {
            if (kt2Var == null || kt2Var.b != i) {
                kt2Var = new kt2(1, i);
                arrayList.add(kt2Var);
            } else {
                kt2Var.a++;
            }
        }
        lt2 lt2Var = new lt2("ctts");
        lt2Var.e = Collections.EMPTY_LIST;
        nq1.s(cb4.c(lt2.f, lt2Var, lt2Var, arrayList));
        lt2Var.e = arrayList;
        y0aVar.a(lt2Var);
    }

    public tg4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        tg4 tg4Var = new tg4("ftyp");
        List list = Collections.EMPTY_LIST;
        tg4Var.a = "isom";
        tg4Var.b = 512L;
        tg4Var.c = linkedList;
        return tg4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        tg4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public on7 createMovieBox(Mp4Movie mp4Movie) {
        on7 on7Var = new on7("moov");
        pn7 pn7Var = new pn7("mvhd");
        pn7Var.r = 1.0d;
        pn7Var.s = 1.0f;
        lr6 lr6Var = lr6.j;
        pn7Var.w = lr6Var;
        Date date = new Date();
        nq1.s(cb4.c(pn7.R, pn7Var, pn7Var, date));
        pn7Var.e = date;
        long j = 4294967296L;
        if (dre.a(date) >= 4294967296L) {
            pn7Var.h();
        }
        Date date2 = new Date();
        nq1.s(cb4.c(pn7.S, pn7Var, pn7Var, date2));
        pn7Var.f = date2;
        if (dre.a(date2) >= 4294967296L) {
            pn7Var.h();
        }
        nq1.s(cb4.c(pn7.V, pn7Var, pn7Var, lr6Var));
        pn7Var.w = lr6Var;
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
        nq1.s(cb4.c(pn7.U, pn7Var, pn7Var, new Long(j2)));
        pn7Var.n = j2;
        if (j2 >= j4) {
            pn7Var.h();
        }
        nq1.s(cb4.c(pn7.T, pn7Var, pn7Var, new Long(timescale)));
        pn7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        nq1.s(cb4.c(pn7.W, pn7Var, pn7Var, new Long(size2)));
        pn7Var.x = size2;
        on7Var.a(pn7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            on7Var.a(createTrackBox(track3, mp4Movie));
        }
        return on7Var;
    }

    public zz0 createStbl(Track track) {
        y0a y0aVar = new y0a("stbl");
        createStsd(track, y0aVar);
        createStts(track, y0aVar);
        createCtts(track, y0aVar);
        createStss(track, y0aVar);
        createStsc(track, y0aVar);
        createStsz(track, y0aVar);
        createStco(track, y0aVar);
        return y0aVar;
    }

    public void createStco(Track track, y0a y0aVar) {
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
        y8b y8bVar = new y8b("stco");
        y8bVar.f = new long[0];
        nq1.s(cb4.c(y8b.n, y8bVar, y8bVar, jArr));
        y8bVar.f = jArr;
        y0aVar.a(y8bVar);
    }

    public void createStsc(Track track, y0a y0aVar) {
        a1a a1aVar = new a1a("stsc");
        a1aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        nq1.s(cb4.c(a1a.h, a1aVar, a1aVar, linkedList));
        a1aVar.e = linkedList;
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
                    nq1.s(cb4.b(a1a.f, a1aVar, a1aVar));
                    a1aVar.e.add(new z0a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        y0aVar.a(a1aVar);
    }

    public void createStsd(Track track, y0a y0aVar) {
        y0aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, y0a y0aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        cpb cpbVar = new cpb("stss");
        nq1.s(cb4.c(cpb.h, cpbVar, cpbVar, syncSamples));
        cpbVar.e = syncSamples;
        y0aVar.a(cpbVar);
    }

    public void createStsz(Track track, y0a y0aVar) {
        w0a w0aVar = new w0a("stsz");
        w0aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        nq1.s(cb4.c(w0a.s, w0aVar, w0aVar, jArr));
        w0aVar.f = jArr;
        y0aVar.a(w0aVar);
    }

    public void createStts(Track track, y0a y0aVar) {
        ArrayList arrayList = new ArrayList();
        h0c h0cVar = null;
        for (long j : track.getSampleDurations()) {
            if (h0cVar == null || h0cVar.b != j) {
                h0cVar = new h0c(1L, j);
                arrayList.add(h0cVar);
            } else {
                h0cVar.a++;
            }
        }
        i0c i0cVar = new i0c("stts");
        i0cVar.e = Collections.EMPTY_LIST;
        nq1.s(cb4.c(i0c.f, i0cVar, i0cVar, arrayList));
        i0cVar.e = arrayList;
        y0aVar.a(i0cVar);
    }

    public cac createTrackBox(Track track, Mp4Movie mp4Movie) {
        cac cacVar = new cac("trak");
        hac hacVar = new hac("tkhd");
        lr6 lr6Var = lr6.j;
        hacVar.x = lr6Var;
        uga c = cb4.c(hac.a0, hacVar, hacVar, new Boolean(true));
        gk9.a().getClass();
        gk9.b(c);
        hacVar.g(hacVar.d() | 1);
        uga c2 = cb4.c(hac.b0, hacVar, hacVar, new Boolean(true));
        gk9.a().getClass();
        gk9.b(c2);
        hacVar.g(hacVar.d() | 2);
        uga c3 = cb4.c(hac.c0, hacVar, hacVar, new Boolean(true));
        gk9.a().getClass();
        gk9.b(c3);
        hacVar.g(hacVar.d() | 4);
        if (track.isAudio()) {
            nq1.s(cb4.c(hac.X, hacVar, hacVar, lr6Var));
            hacVar.x = lr6Var;
        } else {
            lr6 matrix = mp4Movie.getMatrix();
            nq1.s(cb4.c(hac.X, hacVar, hacVar, matrix));
            hacVar.x = matrix;
        }
        nq1.s(cb4.c(hac.V, hacVar, hacVar, new Integer(0)));
        hacVar.s = 0;
        Date creationTime = track.getCreationTime();
        nq1.s(cb4.c(hac.Q, hacVar, hacVar, creationTime));
        hacVar.e = creationTime;
        if (dre.a(creationTime) >= 4294967296L) {
            hacVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        nq1.s(cb4.c(hac.T, hacVar, hacVar, new Long(timescale)));
        hacVar.n = timescale;
        if (timescale >= 4294967296L) {
            hacVar.g(1);
        }
        double height = track.getHeight();
        nq1.s(cb4.c(hac.Z, hacVar, hacVar, new Double(height)));
        hacVar.E = height;
        double width = track.getWidth();
        nq1.s(cb4.c(hac.Y, hacVar, hacVar, new Double(width)));
        hacVar.y = width;
        nq1.s(cb4.c(hac.U, hacVar, hacVar, new Integer(0)));
        hacVar.r = 0;
        Date date = new Date();
        nq1.s(cb4.c(hac.R, hacVar, hacVar, date));
        hacVar.f = date;
        if (dre.a(date) >= 4294967296L) {
            hacVar.h();
        }
        long trackId = track.getTrackId() + 1;
        nq1.s(cb4.c(hac.S, hacVar, hacVar, new Long(trackId)));
        hacVar.h = trackId;
        float volume = track.getVolume();
        nq1.s(cb4.c(hac.W, hacVar, hacVar, new Float(volume)));
        hacVar.w = volume;
        cacVar.a(hacVar);
        e93 e93Var = new e93("mdia", (byte) 2);
        cacVar.a(e93Var);
        jy6 jy6Var = new jy6("mdhd");
        jy6Var.e = new Date();
        jy6Var.f = new Date();
        jy6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        nq1.s(cb4.c(jy6.F, jy6Var, jy6Var, creationTime2));
        jy6Var.e = creationTime2;
        long duration = track.getDuration();
        nq1.s(cb4.c(jy6.H, jy6Var, jy6Var, new Long(duration)));
        jy6Var.n = duration;
        long timeScale = track.getTimeScale();
        nq1.s(cb4.c(jy6.G, jy6Var, jy6Var, new Long(timeScale)));
        jy6Var.h = timeScale;
        nq1.s(cb4.c(jy6.I, jy6Var, jy6Var, "eng"));
        jy6Var.r = "eng";
        e93Var.a(jy6Var);
        wj5 wj5Var = new wj5("hdlr");
        wj5Var.f = null;
        wj5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        nq1.s(cb4.c(wj5.y, wj5Var, wj5Var, str));
        wj5Var.f = str;
        String handler = track.getHandler();
        nq1.s(cb4.c(wj5.E, wj5Var, wj5Var, handler));
        wj5Var.e = handler;
        e93Var.a(wj5Var);
        e93 e93Var2 = new e93("minf", (byte) 3);
        e93Var2.a(track.getMediaHeaderBox());
        e93 e93Var3 = new e93("dinf", (byte) 0);
        e93 e93Var4 = new e93("dref", (byte) 1);
        e93Var3.a(e93Var4);
        d93 d93Var = new d93("url ");
        d93Var.g(1);
        e93Var4.a(d93Var);
        e93Var2.a(e93Var3);
        e93Var2.a(createStbl(track));
        e93Var.a(e93Var2);
        return cacVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        this.fos.flush();
        long position = this.fc.position();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        bm.E(this.currentMp4Movie.getCacheFile(), file);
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
        if (!z2) {
            return 0L;
        }
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        return this.fc.position();
    }

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    private static class InterleaveChunkMdat implements zz0 {
        private long contentSize;
        private long dataOffset;
        private xx2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // zz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(fz5.d("mdat"));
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

        @Override // zz0
        public xx2 getParent() {
            return this.parent;
        }

        @Override // zz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // zz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // zz0
        public void setParent(xx2 xx2Var) {
            this.parent = xx2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(p93 p93Var, ByteBuffer byteBuffer, long j, h01 h01Var) {
        }
    }

    public void createSidx(Track track, y0a y0aVar) {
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
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}

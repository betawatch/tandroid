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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

    public void createCtts(Track track, sz9 sz9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        bt2 bt2Var = null;
        for (int i : sampleCompositions) {
            if (bt2Var == null || bt2Var.b != i) {
                bt2Var = new bt2(1, i);
                arrayList.add(bt2Var);
            } else {
                bt2Var.a++;
            }
        }
        ct2 ct2Var = new ct2("ctts");
        ct2Var.e = Collections.EMPTY_LIST;
        cq1.s(ua4.c(ct2.f, ct2Var, ct2Var, arrayList));
        ct2Var.e = arrayList;
        sz9Var.a(ct2Var);
    }

    public lg4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        lg4 lg4Var = new lg4("ftyp");
        List list = Collections.EMPTY_LIST;
        lg4Var.a = "isom";
        lg4Var.b = 512L;
        lg4Var.c = linkedList;
        return lg4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        lg4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public cm7 createMovieBox(Mp4Movie mp4Movie) {
        cm7 cm7Var = new cm7("moov");
        dm7 dm7Var = new dm7("mvhd");
        dm7Var.r = 1.0d;
        dm7Var.s = 1.0f;
        yp6 yp6Var = yp6.j;
        dm7Var.w = yp6Var;
        Date date = new Date();
        cq1.s(ua4.c(dm7.R, dm7Var, dm7Var, date));
        dm7Var.e = date;
        long j = 4294967296L;
        if (fqe.a(date) >= 4294967296L) {
            dm7Var.h();
        }
        Date date2 = new Date();
        cq1.s(ua4.c(dm7.S, dm7Var, dm7Var, date2));
        dm7Var.f = date2;
        if (fqe.a(date2) >= 4294967296L) {
            dm7Var.h();
        }
        cq1.s(ua4.c(dm7.V, dm7Var, dm7Var, yp6Var));
        dm7Var.w = yp6Var;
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
        cq1.s(ua4.c(dm7.U, dm7Var, dm7Var, new Long(j2)));
        dm7Var.n = j2;
        if (j2 >= j4) {
            dm7Var.h();
        }
        cq1.s(ua4.c(dm7.T, dm7Var, dm7Var, new Long(timescale)));
        dm7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        cq1.s(ua4.c(dm7.W, dm7Var, dm7Var, new Long(size2)));
        dm7Var.x = size2;
        cm7Var.a(dm7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            cm7Var.a(createTrackBox(track3, mp4Movie));
        }
        return cm7Var;
    }

    public pz0 createStbl(Track track) {
        sz9 sz9Var = new sz9("stbl");
        createStsd(track, sz9Var);
        createStts(track, sz9Var);
        createCtts(track, sz9Var);
        createStss(track, sz9Var);
        createStsc(track, sz9Var);
        createStsz(track, sz9Var);
        createStco(track, sz9Var);
        return sz9Var;
    }

    public void createStco(Track track, sz9 sz9Var) {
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
        t7b t7bVar = new t7b("stco");
        t7bVar.f = new long[0];
        cq1.s(ua4.c(t7b.n, t7bVar, t7bVar, jArr));
        t7bVar.f = jArr;
        sz9Var.a(t7bVar);
    }

    public void createStsc(Track track, sz9 sz9Var) {
        uz9 uz9Var = new uz9("stsc");
        uz9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        cq1.s(ua4.c(uz9.h, uz9Var, uz9Var, linkedList));
        uz9Var.e = linkedList;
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
                    cq1.s(ua4.b(uz9.f, uz9Var, uz9Var));
                    uz9Var.e.add(new tz9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        sz9Var.a(uz9Var);
    }

    public void createStsd(Track track, sz9 sz9Var) {
        sz9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, sz9 sz9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        ynb ynbVar = new ynb("stss");
        cq1.s(ua4.c(ynb.h, ynbVar, ynbVar, syncSamples));
        ynbVar.e = syncSamples;
        sz9Var.a(ynbVar);
    }

    public void createStsz(Track track, sz9 sz9Var) {
        qz9 qz9Var = new qz9("stsz");
        qz9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        cq1.s(ua4.c(qz9.s, qz9Var, qz9Var, jArr));
        qz9Var.f = jArr;
        sz9Var.a(qz9Var);
    }

    public void createStts(Track track, sz9 sz9Var) {
        ArrayList arrayList = new ArrayList();
        gzb gzbVar = null;
        for (long j : track.getSampleDurations()) {
            if (gzbVar == null || gzbVar.b != j) {
                gzbVar = new gzb(1L, j);
                arrayList.add(gzbVar);
            } else {
                gzbVar.a++;
            }
        }
        hzb hzbVar = new hzb("stts");
        hzbVar.e = Collections.EMPTY_LIST;
        cq1.s(ua4.c(hzb.f, hzbVar, hzbVar, arrayList));
        hzbVar.e = arrayList;
        sz9Var.a(hzbVar);
    }

    public c9c createTrackBox(Track track, Mp4Movie mp4Movie) {
        c9c c9cVar = new c9c("trak");
        h9c h9cVar = new h9c("tkhd");
        yp6 yp6Var = yp6.j;
        h9cVar.x = yp6Var;
        s6d c = ua4.c(h9c.a0, h9cVar, h9cVar, new Boolean(true));
        qi9.a().getClass();
        qi9.b(c);
        h9cVar.g(h9cVar.d() | 1);
        s6d c2 = ua4.c(h9c.b0, h9cVar, h9cVar, new Boolean(true));
        qi9.a().getClass();
        qi9.b(c2);
        h9cVar.g(h9cVar.d() | 2);
        s6d c3 = ua4.c(h9c.c0, h9cVar, h9cVar, new Boolean(true));
        qi9.a().getClass();
        qi9.b(c3);
        h9cVar.g(h9cVar.d() | 4);
        if (track.isAudio()) {
            cq1.s(ua4.c(h9c.X, h9cVar, h9cVar, yp6Var));
            h9cVar.x = yp6Var;
        } else {
            yp6 matrix = mp4Movie.getMatrix();
            cq1.s(ua4.c(h9c.X, h9cVar, h9cVar, matrix));
            h9cVar.x = matrix;
        }
        cq1.s(ua4.c(h9c.V, h9cVar, h9cVar, new Integer(0)));
        h9cVar.s = 0;
        Date creationTime = track.getCreationTime();
        cq1.s(ua4.c(h9c.Q, h9cVar, h9cVar, creationTime));
        h9cVar.e = creationTime;
        if (fqe.a(creationTime) >= 4294967296L) {
            h9cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        cq1.s(ua4.c(h9c.T, h9cVar, h9cVar, new Long(timescale)));
        h9cVar.n = timescale;
        if (timescale >= 4294967296L) {
            h9cVar.g(1);
        }
        double height = track.getHeight();
        cq1.s(ua4.c(h9c.Z, h9cVar, h9cVar, new Double(height)));
        h9cVar.E = height;
        double width = track.getWidth();
        cq1.s(ua4.c(h9c.Y, h9cVar, h9cVar, new Double(width)));
        h9cVar.y = width;
        cq1.s(ua4.c(h9c.U, h9cVar, h9cVar, new Integer(0)));
        h9cVar.r = 0;
        Date date = new Date();
        cq1.s(ua4.c(h9c.R, h9cVar, h9cVar, date));
        h9cVar.f = date;
        if (fqe.a(date) >= 4294967296L) {
            h9cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        cq1.s(ua4.c(h9c.S, h9cVar, h9cVar, new Long(trackId)));
        h9cVar.h = trackId;
        float volume = track.getVolume();
        cq1.s(ua4.c(h9c.W, h9cVar, h9cVar, new Float(volume)));
        h9cVar.w = volume;
        c9cVar.a(h9cVar);
        u83 u83Var = new u83("mdia", (byte) 2);
        c9cVar.a(u83Var);
        yw6 yw6Var = new yw6("mdhd");
        yw6Var.e = new Date();
        yw6Var.f = new Date();
        yw6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        cq1.s(ua4.c(yw6.F, yw6Var, yw6Var, creationTime2));
        yw6Var.e = creationTime2;
        long duration = track.getDuration();
        cq1.s(ua4.c(yw6.H, yw6Var, yw6Var, new Long(duration)));
        yw6Var.n = duration;
        long timeScale = track.getTimeScale();
        cq1.s(ua4.c(yw6.G, yw6Var, yw6Var, new Long(timeScale)));
        yw6Var.h = timeScale;
        cq1.s(ua4.c(yw6.I, yw6Var, yw6Var, "eng"));
        yw6Var.r = "eng";
        u83Var.a(yw6Var);
        mi5 mi5Var = new mi5("hdlr");
        mi5Var.f = null;
        mi5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        cq1.s(ua4.c(mi5.y, mi5Var, mi5Var, str));
        mi5Var.f = str;
        String handler = track.getHandler();
        cq1.s(ua4.c(mi5.E, mi5Var, mi5Var, handler));
        mi5Var.e = handler;
        u83Var.a(mi5Var);
        u83 u83Var2 = new u83("minf", (byte) 3);
        u83Var2.a(track.getMediaHeaderBox());
        u83 u83Var3 = new u83("dinf", (byte) 0);
        u83 u83Var4 = new u83("dref", (byte) 1);
        u83Var3.a(u83Var4);
        t83 t83Var = new t83("url ");
        t83Var.g(1);
        u83Var4.a(t83Var);
        u83Var2.a(u83Var3);
        u83Var2.a(createStbl(track));
        u83Var.a(u83Var2);
        return c9cVar;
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
        pl.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
    private static class InterleaveChunkMdat implements pz0 {
        private long contentSize;
        private long dataOffset;
        private nx2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // pz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(vx5.d("mdat"));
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

        @Override // pz0
        public nx2 getParent() {
            return this.parent;
        }

        @Override // pz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // pz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // pz0
        public void setParent(nx2 nx2Var) {
            this.parent = nx2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(f93 f93Var, ByteBuffer byteBuffer, long j, xz0 xz0Var) {
        }
    }

    public void createSidx(Track track, sz9 sz9Var) {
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

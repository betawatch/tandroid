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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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

    public void createCtts(Track track, sw9 sw9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        pr2 pr2Var = null;
        for (int i : sampleCompositions) {
            if (pr2Var == null || pr2Var.b != i) {
                pr2Var = new pr2(1, i);
                arrayList.add(pr2Var);
            } else {
                pr2Var.a++;
            }
        }
        qr2 qr2Var = new qr2("ctts");
        qr2Var.e = Collections.EMPTY_LIST;
        dp1.r(f94.c(qr2.f, qr2Var, qr2Var, arrayList));
        qr2Var.e = arrayList;
        sw9Var.a(qr2Var);
    }

    public ke4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        ke4 ke4Var = new ke4("ftyp");
        List list = Collections.EMPTY_LIST;
        ke4Var.a = "isom";
        ke4Var.b = 512L;
        ke4Var.c = linkedList;
        return ke4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        ke4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public ak7 createMovieBox(Mp4Movie mp4Movie) {
        ak7 ak7Var = new ak7("moov");
        bk7 bk7Var = new bk7("mvhd");
        bk7Var.r = 1.0d;
        bk7Var.s = 1.0f;
        wn6 wn6Var = wn6.j;
        bk7Var.w = wn6Var;
        Date date = new Date();
        dp1.r(f94.c(bk7.R, bk7Var, bk7Var, date));
        bk7Var.e = date;
        long j = 4294967296L;
        if (gme.a(date) >= 4294967296L) {
            bk7Var.h();
        }
        Date date2 = new Date();
        dp1.r(f94.c(bk7.S, bk7Var, bk7Var, date2));
        bk7Var.f = date2;
        if (gme.a(date2) >= 4294967296L) {
            bk7Var.h();
        }
        dp1.r(f94.c(bk7.V, bk7Var, bk7Var, wn6Var));
        bk7Var.w = wn6Var;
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
        dp1.r(f94.c(bk7.U, bk7Var, bk7Var, new Long(j2)));
        bk7Var.n = j2;
        if (j2 >= j4) {
            bk7Var.h();
        }
        dp1.r(f94.c(bk7.T, bk7Var, bk7Var, new Long(timescale)));
        bk7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        dp1.r(f94.c(bk7.W, bk7Var, bk7Var, new Long(size2)));
        bk7Var.x = size2;
        ak7Var.a(bk7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            ak7Var.a(createTrackBox(track3, mp4Movie));
        }
        return ak7Var;
    }

    public ry0 createStbl(Track track) {
        sw9 sw9Var = new sw9("stbl");
        createStsd(track, sw9Var);
        createStts(track, sw9Var);
        createCtts(track, sw9Var);
        createStss(track, sw9Var);
        createStsc(track, sw9Var);
        createStsz(track, sw9Var);
        createStco(track, sw9Var);
        return sw9Var;
    }

    public void createStco(Track track, sw9 sw9Var) {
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
        h4b h4bVar = new h4b("stco");
        h4bVar.f = new long[0];
        dp1.r(f94.c(h4b.n, h4bVar, h4bVar, jArr));
        h4bVar.f = jArr;
        sw9Var.a(h4bVar);
    }

    public void createStsc(Track track, sw9 sw9Var) {
        uw9 uw9Var = new uw9("stsc");
        uw9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        dp1.r(f94.c(uw9.h, uw9Var, uw9Var, linkedList));
        uw9Var.e = linkedList;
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
                    dp1.r(f94.b(uw9.f, uw9Var, uw9Var));
                    uw9Var.e.add(new tw9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        sw9Var.a(uw9Var);
    }

    public void createStsd(Track track, sw9 sw9Var) {
        sw9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, sw9 sw9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        mkb mkbVar = new mkb("stss");
        dp1.r(f94.c(mkb.h, mkbVar, mkbVar, syncSamples));
        mkbVar.e = syncSamples;
        sw9Var.a(mkbVar);
    }

    public void createStsz(Track track, sw9 sw9Var) {
        qw9 qw9Var = new qw9("stsz");
        qw9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        dp1.r(f94.c(qw9.s, qw9Var, qw9Var, jArr));
        qw9Var.f = jArr;
        sw9Var.a(qw9Var);
    }

    public void createStts(Track track, sw9 sw9Var) {
        ArrayList arrayList = new ArrayList();
        qvb qvbVar = null;
        for (long j : track.getSampleDurations()) {
            if (qvbVar == null || qvbVar.b != j) {
                qvbVar = new qvb(1L, j);
                arrayList.add(qvbVar);
            } else {
                qvbVar.a++;
            }
        }
        rvb rvbVar = new rvb("stts");
        rvbVar.e = Collections.EMPTY_LIST;
        dp1.r(f94.c(rvb.f, rvbVar, rvbVar, arrayList));
        rvbVar.e = arrayList;
        sw9Var.a(rvbVar);
    }

    public o5c createTrackBox(Track track, Mp4Movie mp4Movie) {
        o5c o5cVar = new o5c("trak");
        t5c t5cVar = new t5c("tkhd");
        wn6 wn6Var = wn6.j;
        t5cVar.x = wn6Var;
        a3d c = f94.c(t5c.a0, t5cVar, t5cVar, new Boolean(true));
        qf9.a().getClass();
        qf9.b(c);
        t5cVar.g(t5cVar.d() | 1);
        a3d c2 = f94.c(t5c.b0, t5cVar, t5cVar, new Boolean(true));
        qf9.a().getClass();
        qf9.b(c2);
        t5cVar.g(t5cVar.d() | 2);
        a3d c3 = f94.c(t5c.c0, t5cVar, t5cVar, new Boolean(true));
        qf9.a().getClass();
        qf9.b(c3);
        t5cVar.g(t5cVar.d() | 4);
        if (track.isAudio()) {
            dp1.r(f94.c(t5c.X, t5cVar, t5cVar, wn6Var));
            t5cVar.x = wn6Var;
        } else {
            wn6 matrix = mp4Movie.getMatrix();
            dp1.r(f94.c(t5c.X, t5cVar, t5cVar, matrix));
            t5cVar.x = matrix;
        }
        dp1.r(f94.c(t5c.V, t5cVar, t5cVar, new Integer(0)));
        t5cVar.s = 0;
        Date creationTime = track.getCreationTime();
        dp1.r(f94.c(t5c.Q, t5cVar, t5cVar, creationTime));
        t5cVar.e = creationTime;
        if (gme.a(creationTime) >= 4294967296L) {
            t5cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        dp1.r(f94.c(t5c.T, t5cVar, t5cVar, new Long(timescale)));
        t5cVar.n = timescale;
        if (timescale >= 4294967296L) {
            t5cVar.g(1);
        }
        double height = track.getHeight();
        dp1.r(f94.c(t5c.Z, t5cVar, t5cVar, new Double(height)));
        t5cVar.E = height;
        double width = track.getWidth();
        dp1.r(f94.c(t5c.Y, t5cVar, t5cVar, new Double(width)));
        t5cVar.y = width;
        dp1.r(f94.c(t5c.U, t5cVar, t5cVar, new Integer(0)));
        t5cVar.r = 0;
        Date date = new Date();
        dp1.r(f94.c(t5c.R, t5cVar, t5cVar, date));
        t5cVar.f = date;
        if (gme.a(date) >= 4294967296L) {
            t5cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        dp1.r(f94.c(t5c.S, t5cVar, t5cVar, new Long(trackId)));
        t5cVar.h = trackId;
        float volume = track.getVolume();
        dp1.r(f94.c(t5c.W, t5cVar, t5cVar, new Float(volume)));
        t5cVar.w = volume;
        o5cVar.a(t5cVar);
        h73 h73Var = new h73("mdia", (byte) 2);
        o5cVar.a(h73Var);
        wu6 wu6Var = new wu6("mdhd");
        wu6Var.e = new Date();
        wu6Var.f = new Date();
        wu6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        dp1.r(f94.c(wu6.F, wu6Var, wu6Var, creationTime2));
        wu6Var.e = creationTime2;
        long duration = track.getDuration();
        dp1.r(f94.c(wu6.H, wu6Var, wu6Var, new Long(duration)));
        wu6Var.n = duration;
        long timeScale = track.getTimeScale();
        dp1.r(f94.c(wu6.G, wu6Var, wu6Var, new Long(timeScale)));
        wu6Var.h = timeScale;
        dp1.r(f94.c(wu6.I, wu6Var, wu6Var, "eng"));
        wu6Var.r = "eng";
        h73Var.a(wu6Var);
        lg5 lg5Var = new lg5("hdlr");
        lg5Var.f = null;
        lg5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        dp1.r(f94.c(lg5.y, lg5Var, lg5Var, str));
        lg5Var.f = str;
        String handler = track.getHandler();
        dp1.r(f94.c(lg5.E, lg5Var, lg5Var, handler));
        lg5Var.e = handler;
        h73Var.a(lg5Var);
        h73 h73Var2 = new h73("minf", (byte) 3);
        h73Var2.a(track.getMediaHeaderBox());
        h73 h73Var3 = new h73("dinf", (byte) 0);
        h73 h73Var4 = new h73("dref", (byte) 1);
        h73Var3.a(h73Var4);
        g73 g73Var = new g73("url ");
        g73Var.g(1);
        h73Var4.a(g73Var);
        h73Var2.a(h73Var3);
        h73Var2.a(createStbl(track));
        h73Var.a(h73Var2);
        return o5cVar;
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
        hl.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    private static class InterleaveChunkMdat implements ry0 {
        private long contentSize;
        private long dataOffset;
        private bw2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // ry0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(tv5.d("mdat"));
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

        @Override // ry0
        public bw2 getParent() {
            return this.parent;
        }

        @Override // ry0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // ry0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // ry0
        public void setParent(bw2 bw2Var) {
            this.parent = bw2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(s73 s73Var, ByteBuffer byteBuffer, long j, zy0 zy0Var) {
        }
    }

    public void createSidx(Track track, sw9 sw9Var) {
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

// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.video.MP4Builder;
import org.telegram.messenger.video.Mp4Movie;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class nt9 {
    public final File a;
    public final short b;
    public final boolean c;
    public final boolean d;
    public final et9 e;
    public final md8 f;
    public MP4Builder j;
    public MediaFormat k;
    public MediaFormat l;
    public long o;
    public long p;
    public long q;
    public long s;
    public int t;
    public ByteBuffer u;
    public boolean w;
    public boolean x;
    public boolean y;
    public final ArrayList g = new ArrayList();
    public final mt9 h = new mt9(33333);
    public final mt9 i = new mt9(21333);
    public int m = -1;
    public int n = -1;
    public long r = Long.MIN_VALUE;
    public final MediaCodec.BufferInfo v = new MediaCodec.BufferInfo();

    /* JADX WARN: Multi-variable type inference failed */
    public nt9(File file, int i, boolean z, boolean z2, et9 et9Var, md8 md8Var) {
        this.a = file;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = et9Var;
        this.f = md8Var;
    }

    public static int a(ByteBuffer byteBuffer) {
        if (byteBuffer.limit() >= 4 && byteBuffer.get(0) == 0 && byteBuffer.get(1) == 0 && byteBuffer.get(2) == 0 && byteBuffer.get(3) == 1) {
            return 4;
        }
        return (byteBuffer.limit() >= 3 && byteBuffer.get(0) == 0 && byteBuffer.get(1) == 0 && byteBuffer.get(2) == 1) ? 3 : 0;
    }

    public static String d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        return "offset=" + bufferInfo.offset + ", size=" + bufferInfo.size + ", ptsUs=" + bufferInfo.presentationTimeUs + ", flags=" + bufferInfo.flags + ", position=" + byteBuffer.position() + ", limit=" + byteBuffer.limit() + ", capacity=" + byteBuffer.capacity();
    }

    public static String e(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i;
        int i2;
        p(byteBuffer, bufferInfo);
        int i3 = bufferInfo.offset;
        int i4 = bufferInfo.size + i3;
        int f = f(byteBuffer, i3, i4);
        if (f == bufferInfo.offset) {
            i = o(byteBuffer, f, i4);
            i2 = 0;
            while (f >= 0) {
                i2++;
                f = f(byteBuffer, o(byteBuffer, f, i4) + f, i4);
            }
        } else {
            i = 0;
            i2 = 0;
        }
        StringBuilder sb = new StringBuilder(d(byteBuffer, bufferInfo));
        sb.append(", format=");
        sb.append(i2 > 0 ? "annex-b" : "avcc");
        sb.append(", nalCount=");
        sb.append(i2);
        sb.append(", firstPrefix=");
        sb.append(i);
        sb.append(", head=");
        int i5 = bufferInfo.offset;
        StringBuilder sb2 = new StringBuilder();
        int min = Math.min(16, i4 - i5);
        for (int i6 = 0; i6 < min; i6++) {
            if (i6 > 0) {
                sb2.append(' ');
            }
            int i7 = byteBuffer.get(i5 + i6) & 255;
            if (i7 < 16) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(i7));
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public static int f(ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        while (true) {
            int i4 = i + 2;
            if (i4 >= i2) {
                return -1;
            }
            if (byteBuffer.get(i) != 0 || byteBuffer.get(i + 1) != 0 || (byteBuffer.get(i4) != 1 && ((i3 = i + 3) >= i2 || byteBuffer.get(i4) != 0 || byteBuffer.get(i3) != 1))) {
                i++;
            }
        }
        return i;
    }

    public static boolean m(MediaFormat mediaFormat, MediaFormat mediaFormat2, String... strArr) {
        if (mediaFormat != null) {
            for (String str : strArr) {
                ByteBuffer byteBuffer = mediaFormat.getByteBuffer(str);
                ByteBuffer byteBuffer2 = mediaFormat2.getByteBuffer(str);
                if (byteBuffer != null && byteBuffer2 != null) {
                    int a = a(byteBuffer);
                    int a2 = a(byteBuffer2);
                    int limit = byteBuffer.limit() - a;
                    if (limit == byteBuffer2.limit() - a2) {
                        for (int i = 0; i < limit; i++) {
                            if (byteBuffer.get(a + i) == byteBuffer2.get(a2 + i)) {
                            }
                        }
                    }
                } else if (byteBuffer == byteBuffer2) {
                }
            }
            return true;
        }
        return false;
    }

    public static int o(ByteBuffer byteBuffer, int i, int i2) {
        return (i + 3 >= i2 || byteBuffer.get(i + 2) != 0) ? 3 : 4;
    }

    public static void p(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i = bufferInfo.offset;
        int i2 = bufferInfo.size;
        long j = i + i2;
        if (i < 0 || i2 < 0 || j > byteBuffer.limit()) {
            throw new IOException("Invalid codec buffer range: offset=" + bufferInfo.offset + ", size=" + bufferInfo.size + ", position=" + byteBuffer.position() + ", limit=" + byteBuffer.limit() + ", capacity=" + byteBuffer.capacity());
        }
    }

    public final MediaCodec.BufferInfo b(boolean z, MediaCodec.BufferInfo bufferInfo, long j) {
        long max;
        mt9 mt9Var = this.i;
        mt9 mt9Var2 = this.h;
        mt9 mt9Var3 = z ? mt9Var2 : mt9Var;
        if (j < 0) {
            max = Math.max(0L, j + bufferInfo.presentationTimeUs);
        } else {
            if (this.r != j) {
                this.r = j;
                this.s = Math.max(j, Math.max(mt9Var2.a(), mt9Var.a()));
                mt9Var2.a = Long.MIN_VALUE;
                mt9Var2.b = Long.MIN_VALUE;
                mt9Var.a = Long.MIN_VALUE;
                mt9Var.b = Long.MIN_VALUE;
            }
            long j2 = mt9Var3.a;
            if (j2 == Long.MIN_VALUE) {
                j2 = bufferInfo.presentationTimeUs;
                mt9Var3.a = j2;
            }
            max = Math.max(0L, bufferInfo.presentationTimeUs - j2) + this.s;
        }
        long j3 = bufferInfo.presentationTimeUs;
        long j4 = mt9Var3.b;
        if (j4 != Long.MIN_VALUE) {
            long j5 = j3 - j4;
            if (j5 > 0 && j5 < 1000000) {
                mt9Var3.d = j5;
            }
        }
        mt9Var3.b = j3;
        mt9Var3.c = Math.max(mt9Var3.c, max);
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(bufferInfo.offset, bufferInfo.size, max, bufferInfo.flags);
        return bufferInfo2;
    }

    public final synchronized void c(File file) {
        if (this.j == null) {
            throw new IOException("MP4 tracks are not initialized");
        }
        long nanoTime = System.nanoTime();
        try {
            this.j.finishMovie(file);
            this.e.b("MP4 preview written: file=" + file.getName() + ", size=" + file.length() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
        } catch (Exception e) {
            throw new IOException("Unable to create preview MP4", e);
        }
    }

    public final synchronized void g() {
        if (this.y) {
            return;
        }
        if (this.j == null) {
            throw new IOException("MP4 tracks are not initialized");
        }
        long nanoTime = System.nanoTime();
        try {
            this.j.finishMovie();
            this.y = true;
            l(this.a.length());
            this.e.b("MP4 finalized: file=" + this.a.getName() + ", size=" + this.a.length() + ", videoSamples=" + this.p + ", audioSamples=" + this.q + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
        } catch (Exception e) {
            throw new IOException("Unable to finish MP4", e);
        }
    }

    public final synchronized long h() {
        long a;
        a = this.h.a();
        if (this.c) {
            a = Math.max(a, this.i.a());
        }
        return a / 1000;
    }

    public final synchronized int i() {
        return this.t;
    }

    public final void j() {
        boolean z = this.d;
        ArrayList arrayList = this.g;
        if (this.k != null) {
            boolean z2 = this.c;
            if (z2 && this.l == null) {
                return;
            }
            Mp4Movie mp4Movie = new Mp4Movie();
            File file = this.a;
            mp4Movie.setCacheFile(file);
            short s = this.b;
            mp4Movie.setSize(s, s);
            try {
                MP4Builder createMovie = new MP4Builder().createMovie(mp4Movie, z, false);
                this.j = createMovie;
                this.m = createMovie.addTrack(this.k, false);
                if (z2) {
                    this.n = this.j.addTrack(this.l, true);
                }
                this.e.b("MP4 initialized: file=" + file.getName() + ", output=" + ((int) s) + "x" + ((int) s) + ", includeAudio=" + z2 + ", splitMdat=" + z + ", pendingSamples=" + arrayList.size());
                for (int i = 0; i < arrayList.size(); i++) {
                    lt9 lt9Var = (lt9) arrayList.get(i);
                    r(lt9Var.a, lt9Var.b, lt9Var.c);
                }
                arrayList.clear();
            } catch (Exception e) {
                throw new IOException("Unable to initialize MP4", e);
            }
        }
    }

    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int position;
        int limit;
        p(byteBuffer, bufferInfo);
        int i = bufferInfo.offset;
        int i2 = bufferInfo.size + i;
        int f = f(byteBuffer, i, i2);
        int i3 = bufferInfo.offset;
        MediaCodec.BufferInfo bufferInfo2 = this.v;
        if (f != i3) {
            int i4 = bufferInfo.size;
            ByteBuffer byteBuffer2 = this.u;
            if (byteBuffer2 == null || byteBuffer2.capacity() < i4) {
                this.u = ByteBuffer.allocateDirect(i4);
            }
            this.u.clear();
            position = byteBuffer.position();
            limit = byteBuffer.limit();
            try {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                this.u.put(byteBuffer);
                byteBuffer.limit(limit);
                byteBuffer.position(position);
                this.u.flip();
                bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                return;
            } finally {
            }
        }
        int i5 = 0;
        int i6 = f;
        int i7 = 0;
        while (i6 >= 0) {
            int o = o(byteBuffer, i6, i2) + i6;
            i6 = f(byteBuffer, o, i2);
            int i8 = i6 < 0 ? i2 : i6;
            if (i8 > o) {
                i5++;
                i7 = ((i8 + 4) - o) + i7;
            }
        }
        if (i5 == 0) {
            xt3.e("Annex-B video sample contains no NAL units");
            return;
        }
        ByteBuffer byteBuffer3 = this.u;
        if (byteBuffer3 == null || byteBuffer3.capacity() < i7) {
            this.u = ByteBuffer.allocateDirect(i7);
        }
        this.u.clear();
        position = byteBuffer.position();
        limit = byteBuffer.limit();
        while (f >= 0) {
            try {
                int o2 = f + o(byteBuffer, f, i2);
                int f2 = f(byteBuffer, o2, i2);
                int i9 = f2 < 0 ? i2 : f2;
                if (i9 > o2) {
                    this.u.putInt(i9 - o2);
                    byteBuffer.position(o2);
                    byteBuffer.limit(i9);
                    this.u.put(byteBuffer);
                    byteBuffer.limit(limit);
                }
                f = f2;
            } finally {
            }
        }
        byteBuffer.limit(limit);
        byteBuffer.position(position);
        this.u.flip();
        bufferInfo2.set(0, this.u.remaining(), bufferInfo.presentationTimeUs, bufferInfo.flags);
    }

    public final void l(long j) {
        if (j > this.o) {
            this.o = j;
            if (this.x) {
                return;
            }
            md8 md8Var = this.f;
            tu9 tu9Var = (tu9) md8Var.b;
            pu9 pu9Var = (pu9) md8Var.c;
            synchronized (tu9Var.g) {
                long j2 = pu9Var.c;
                long j3 = j - j2;
                if (j3 <= 0 || pu9Var.d) {
                    return;
                }
                pu9Var.c = j;
                tu9Var.k.execute(new k40((Object) tu9Var, (Object) pu9Var, j2, j3, (byte) 13));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0033, code lost:
    
        if (m(r1, r5, "csd-0") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void n(MediaFormat mediaFormat, boolean z) {
        if (this.y) {
            return;
        }
        if (this.j == null) {
            if (z) {
                this.k = mediaFormat;
            } else if (this.c) {
                this.l = mediaFormat;
            }
            j();
            return;
        }
        MediaFormat mediaFormat2 = z ? this.k : this.l;
        if (!z) {
            if (this.c) {
            }
        } else {
            if (m(mediaFormat2, mediaFormat, "csd-0", "csd-1")) {
            }
            throw new kt9((z ? "Video" : "Audio").concat(" codec configuration changed between segments"));
        }
    }

    public final synchronized void q(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j) {
        if (this.y || (!(z || this.c) || bufferInfo.size <= 0)) {
            return;
        }
        MediaCodec.BufferInfo b = b(z, bufferInfo, j);
        if (this.j != null) {
            r(z, byteBuffer, b);
            return;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        b.offset = 0;
        this.g.add(new lt9(z, allocateDirect, b));
    }

    public final void r(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer byteBuffer2;
        MediaCodec.BufferInfo bufferInfo2;
        String d;
        et9 et9Var = this.e;
        if (z) {
            try {
                r2 = this.w ? null : e(byteBuffer, bufferInfo);
                k(byteBuffer, bufferInfo);
                byteBuffer2 = this.u;
                bufferInfo2 = this.v;
                if (!this.w) {
                    this.w = true;
                    et9Var.b("first video sample prepared: " + r2 + ", outputSize=" + bufferInfo2.size);
                }
            } catch (Exception e) {
                if (!z) {
                    r2 = d(byteBuffer, bufferInfo);
                } else if (r2 == null) {
                    try {
                        d = e(byteBuffer, bufferInfo);
                    } catch (Exception unused) {
                        d = d(byteBuffer, bufferInfo);
                    }
                    r2 = d;
                }
                StringBuilder sb = new StringBuilder("MP4 sample write failed: track=");
                String str = MediaStreamTrack.AUDIO_TRACK_KIND;
                et9Var.a(ny6.o(z ? MediaStreamTrack.VIDEO_TRACK_KIND : MediaStreamTrack.AUDIO_TRACK_KIND, ", ", r2, sb), e);
                StringBuilder sb2 = new StringBuilder("Unable to write ");
                if (z) {
                    str = MediaStreamTrack.VIDEO_TRACK_KIND;
                }
                throw new IOException(ny6.o(str, " MP4 sample: ", r2, sb2), e);
            }
        } else {
            byteBuffer2 = byteBuffer;
            bufferInfo2 = bufferInfo;
        }
        long writeSampleData = this.j.writeSampleData(z ? this.m : this.n, byteBuffer2, bufferInfo2, false);
        if (z) {
            this.p++;
        } else {
            this.q++;
        }
        if (writeSampleData > 0) {
            l(writeSampleData);
        }
    }
}

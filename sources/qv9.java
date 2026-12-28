// default package

import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.SystemClock;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qv9 implements dw9 {
    public static long f0 = -1;
    public static boolean g0;
    public int A;
    public boolean B;
    public volatile long D;
    public boolean E;
    public boolean F;
    public long G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int L;
    public long M;
    public long N;
    public int O;
    public volatile long P;
    public long Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final iw9 a;
    public int a0;
    public final long b;
    public int b0;
    public final short c;
    public int c0;
    public final int d;
    public boolean d0;
    public final int e;
    public long e0;
    public final byte f;
    public final rv9 g;
    public final fv9 h;
    public final fv9 i;
    public volatile MediaCodec o;
    public MediaCodec p;
    public AudioRecord q;
    public Surface r;
    public Thread s;
    public Thread t;
    public hv9 u;
    public hv9 v;
    public volatile boolean w;
    public volatile boolean x;
    public volatile boolean y;
    public boolean z;
    public final AtomicBoolean j = new AtomicBoolean();
    public final ArrayList k = new ArrayList();
    public final AudioTimestamp l = new AudioTimestamp();
    public final long[] m = new long[256];
    public final long[] n = new long[256];
    public volatile long C = Long.MAX_VALUE;

    /* JADX WARN: Multi-variable type inference failed */
    public qv9(iw9 iw9Var, long j, int i, int i2, int i3, int i4, rv9 rv9Var, fv9 fv9Var, fv9 fv9Var2) {
        this.a = iw9Var;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = rv9Var;
        this.h = fv9Var;
        this.i = fv9Var2;
    }

    public static MediaFormat c(int i, int i2, int i3, int i4) {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", i3);
        createVideoFormat.setInteger("frame-rate", i4);
        createVideoFormat.setInteger("i-frame-interval", 1);
        return createVideoFormat;
    }

    public static int f(MediaFormat mediaFormat) {
        if (!mediaFormat.containsKey("prepend-sps-pps-to-idr-frames") || mediaFormat.getInteger("prepend-sps-pps-to-idr-frames") != 1) {
            return 0;
        }
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
        ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-1");
        return (byteBuffer == null ? 0 : byteBuffer.remaining()) + (byteBuffer2 != null ? byteBuffer2.remaining() : 0);
    }

    public static String m(long j, long j2) {
        if (j == Long.MIN_VALUE) {
            return "n/a";
        }
        return j + ".." + j2;
    }

    public final void a() {
        int minBufferSize = AudioRecord.getMinBufferSize(48000, 16, 2);
        if (minBufferSize <= 0) {
            vce.b("Unsupported audio recording configuration");
            return;
        }
        int max = Math.max(minBufferSize << 2, TLObject.FLAG_14);
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", 48000, 1);
        createAudioFormat.setInteger("aac-profile", 2);
        createAudioFormat.setInteger("bitrate", 64000);
        createAudioFormat.setInteger("max-input-size", max);
        this.p = MediaCodec.createEncoderByType("audio/mp4a-latm");
        this.g.b("audio encoder configure: codec=" + this.p.getName() + ", format=" + createAudioFormat + ", minBufferSize=" + minBufferSize + ", audioBufferSize=" + max);
        this.p.configure(createAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        AudioRecord audioRecord = new AudioRecord(5, 48000, 16, 2, max);
        this.q = audioRecord;
        if (audioRecord.getState() == 1) {
            return;
        }
        vce.b("Unable to initialize AudioRecord");
    }

    public final void b() {
        MediaFormat c = c(this.c, this.d, this.e, this.f);
        this.o = MediaCodec.createEncoderByType("video/avc");
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.o.getCodecInfo().getCapabilitiesForType("video/avc").getVideoCapabilities();
        if (!videoCapabilities.isSizeSupported(this.c, this.d) || !videoCapabilities.areSizeAndRateSupported(this.c, this.d, this.f)) {
            StringBuilder sb = new StringBuilder("Video encoder does not support ");
            sb.append((int) this.c);
            sb.append("x");
            sb.append(this.d);
            sb.append(" at ");
            as3.d(emb.k(sb, this.f, " fps"));
            return;
        }
        this.g.b("video encoder configure: codec=" + this.o.getName() + ", format=" + c);
        this.o.configure(c, (Surface) null, (MediaCrypto) null, 1);
        this.r = this.o.createInputSurface();
    }

    public final boolean d(MediaCodec.BufferInfo bufferInfo, long j) {
        ByteBuffer outputBuffer;
        int dequeueOutputBuffer = this.p.dequeueOutputBuffer(bufferInfo, j);
        boolean z = false;
        while (true) {
            boolean z2 = true;
            if (dequeueOutputBuffer < 0) {
                break;
            }
            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0 && (outputBuffer = this.p.getOutputBuffer(dequeueOutputBuffer)) != null && !this.y) {
                if (bufferInfo.presentationTimeUs >= this.C) {
                    this.a0++;
                    this.b0++;
                } else if (this.d0) {
                    this.K++;
                    this.I += bufferInfo.size;
                    o(false, bufferInfo);
                    x(false, outputBuffer, bufferInfo);
                } else {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                    int position = outputBuffer.position();
                    int limit = outputBuffer.limit();
                    try {
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        allocateDirect.put(outputBuffer).flip();
                        outputBuffer.limit(limit);
                        outputBuffer.position(position);
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                        this.k.add(new pv9(allocateDirect, bufferInfo2));
                        long j2 = this.P;
                        if (j2 != Long.MIN_VALUE && bufferInfo.presentationTimeUs >= j2) {
                            e(j2, false);
                        }
                    } catch (Throwable th) {
                        outputBuffer.limit(limit);
                        outputBuffer.position(position);
                        throw th;
                    }
                }
            }
            if ((bufferInfo.flags & 4) == 0) {
                z2 = false;
            }
            z |= z2;
            this.p.releaseOutputBuffer(dequeueOutputBuffer, false);
            dequeueOutputBuffer = this.p.dequeueOutputBuffer(bufferInfo, 0L);
        }
        if (dequeueOutputBuffer == -2) {
            u(this.p.getOutputFormat(), false);
        }
        if (z && !this.d0 && this.P != Long.MIN_VALUE) {
            e(this.P, true);
        }
        return z;
    }

    public final void e(long j, boolean z) {
        ArrayList arrayList = this.k;
        if (arrayList.isEmpty()) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (((pv9) arrayList.get(i)).b.presentationTimeUs >= j) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            if (!z) {
                return;
            } else {
                i = arrayList.size() - 1;
            }
        } else if (i > 0 && j - ((pv9) arrayList.get(i - 1)).b.presentationTimeUs <= ((pv9) arrayList.get(i)).b.presentationTimeUs - j) {
            i--;
        }
        for (int i2 = 0; i2 < i; i2++) {
            this.a0++;
        }
        pv9 pv9Var = (pv9) arrayList.get(i);
        this.e0 = pv9Var.b.presentationTimeUs - j;
        while (i < arrayList.size()) {
            pv9 pv9Var2 = (pv9) arrayList.get(i);
            ByteBuffer byteBuffer = pv9Var2.a;
            MediaCodec.BufferInfo bufferInfo = pv9Var2.b;
            this.K++;
            this.I += bufferInfo.size;
            o(false, bufferInfo);
            x(false, byteBuffer, bufferInfo);
            i++;
        }
        arrayList.clear();
        this.d0 = true;
        StringBuilder o = vs8.o(j, "A/V start aligned: videoPtsUs=", ", audioPtsUs=");
        o.append(pv9Var.b.presentationTimeUs);
        o.append(", deltaUs=");
        o.append(this.e0);
        this.g.b(o.toString());
    }

    public final boolean g() {
        return (this.P == Long.MIN_VALUE || this.Q == Long.MIN_VALUE || this.R == Long.MIN_VALUE || this.S == Long.MIN_VALUE) ? false : true;
    }

    public final void h(Thread thread, long j) {
        if (thread != null) {
            try {
                thread.join(j);
                if (thread.isAlive()) {
                    this.g.b("encoder thread did not stop: " + thread.getName());
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void i() {
        synchronized (this) {
            if (this.u == null || this.w) {
                return;
            }
            hv9 hv9Var = this.u;
            this.u = null;
            this.g.b("audio capture ready; waiting for common A/V start frame");
            hv9Var.run();
        }
    }

    public final void j(long j, long j2) {
        long j3 = this.D;
        int i = (int) (j3 % 256);
        this.m[i] = j;
        this.n[i] = j2;
        this.D = j3 + 1;
        synchronized (this) {
            if (this.v == null || this.w) {
                return;
            }
            hv9 hv9Var = this.v;
            this.v = null;
            this.g.b("first synchronized video frame submitted");
            hv9Var.run();
        }
    }

    public final void k() {
        boolean z;
        synchronized (this) {
            int i = this.A - 1;
            this.A = i;
            z = this.B && i == 0;
            if (z) {
                this.B = false;
            }
        }
        if (z) {
            this.g.b("deferred codec release: encoder threads exited");
            p();
        }
    }

    public final synchronized Surface l() {
        if (this.E) {
            return this.r;
        }
        s();
        long nanoTime = System.nanoTime();
        try {
            b();
            a();
            this.o.start();
            this.E = true;
            this.g.b("codecs prepared: video=" + this.o.getName() + ", audio=" + this.p.getName() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
            return this.r;
        } catch (IOException | RuntimeException e) {
            p();
            throw e;
        }
    }

    public final void n(long j) {
        int i;
        long j2 = this.D;
        long max = Math.max(0L, j2 - 256);
        do {
            j2--;
            if (j2 < max) {
                return;
            } else {
                i = (int) (j2 % 256);
            }
        } while (this.m[i] != j);
        long nanoTime = System.nanoTime() - this.n[i];
        this.L++;
        this.M += nanoTime;
        this.N = Math.max(this.N, nanoTime);
        if (this.L % 30 == 0) {
            this.g.b("codec latency: average=" + ((this.M / this.L) / 1000000.0f) + " ms, max=" + (this.N / 1000000.0f) + " ms");
        }
    }

    public final void o(boolean z, MediaCodec.BufferInfo bufferInfo) {
        long j = bufferInfo.presentationTimeUs;
        if (!z) {
            if (this.R == Long.MIN_VALUE) {
                this.R = j;
            }
            long j2 = this.S;
            if (j2 != Long.MIN_VALUE && j < j2) {
                this.X++;
            }
            this.S = Math.max(j2, j);
            return;
        }
        if (this.P == Long.MIN_VALUE) {
            this.P = j;
        }
        long j3 = this.Q;
        if (j3 != Long.MIN_VALUE && j < j3) {
            this.W++;
        }
        this.Q = Math.max(j3, j);
        if ((bufferInfo.flags & 1) != 0) {
            this.V++;
            long j4 = this.T;
            if (j4 != Long.MIN_VALUE) {
                this.U = Math.max(this.U, j - j4);
            }
            this.T = j;
        }
    }

    public final void p() {
        this.E = false;
        this.F = false;
        this.u = null;
        this.v = null;
        AudioRecord audioRecord = this.q;
        if (audioRecord != null) {
            audioRecord.release();
            this.q = null;
        }
        Surface surface = this.r;
        if (surface != null) {
            surface.release();
            this.r = null;
        }
        MediaCodec mediaCodec = this.o;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (IllegalStateException unused) {
            }
            mediaCodec.release();
        }
        MediaCodec mediaCodec2 = this.p;
        if (mediaCodec2 != null) {
            try {
                mediaCodec2.stop();
            } catch (IllegalStateException unused2) {
            }
            mediaCodec2.release();
        }
        this.p = null;
        this.o = null;
        this.t = null;
        this.s = null;
    }

    public final void q(RuntimeException runtimeException) {
        String str;
        if (runtimeException instanceof MediaCodec.CodecException) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) runtimeException;
            str = ": diagnostic=" + codecException.getDiagnosticInfo() + ", recoverable=" + codecException.isRecoverable() + ", transient=" + codecException.isTransient();
        } else {
            str = "";
        }
        this.g.a("codec error".concat(str), runtimeException);
        if (this.j.compareAndSet(false, true)) {
            this.h.a(runtimeException);
        }
    }

    public final long r() {
        synchronized (this) {
            if (!this.E || !this.F) {
                return Long.MAX_VALUE;
            }
            if (this.w) {
                return this.C;
            }
            this.w = true;
            long max = Math.max(0L, (SystemClock.elapsedRealtimeNanos() - this.G) / 1000);
            this.C = max;
            AudioRecord audioRecord = this.q;
            if (audioRecord != null) {
                try {
                    if (audioRecord.getRecordingState() == 3) {
                        audioRecord.stop();
                    }
                } catch (IllegalStateException e) {
                    this.g.a("AudioRecord stop failed", e);
                }
            }
            this.g.b("recording stop boundary: presentationTimeUs=" + max);
            return max;
        }
    }

    public final void s() {
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = 0;
        this.B = false;
        this.C = Long.MAX_VALUE;
        this.G = 0L;
        this.I = 0L;
        this.H = 0L;
        this.K = 0;
        this.J = 0;
        this.D = 0L;
        this.L = 0;
        this.N = 0L;
        this.M = 0L;
        this.Q = Long.MIN_VALUE;
        this.P = Long.MIN_VALUE;
        this.S = Long.MIN_VALUE;
        this.R = Long.MIN_VALUE;
        this.T = Long.MIN_VALUE;
        this.U = 0L;
        this.V = 0;
        this.X = 0;
        this.W = 0;
        this.Z = 0;
        this.Y = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = false;
        this.e0 = Long.MIN_VALUE;
        this.u = null;
        this.v = null;
        this.k.clear();
    }

    public final long t(int i) {
        long max = Math.max(0L, ((SystemClock.elapsedRealtimeNanos() - this.G) / 1000) - ((i * 1000000) / 48000));
        int i2 = Build.VERSION.SDK_INT;
        rv9 rv9Var = this.g;
        if (i2 >= 24) {
            AudioRecord audioRecord = this.q;
            AudioTimestamp audioTimestamp = this.l;
            if (audioRecord.getTimestamp(audioTimestamp, 1) == 0) {
                long max2 = Math.max(0L, ((audioTimestamp.nanoTime - this.G) / 1000) - ((audioTimestamp.framePosition * 1000000) / 48000));
                rv9Var.b("audio timestamp alignment: framePosition=" + audioTimestamp.framePosition + ", timestampDeltaUs=" + ((audioTimestamp.nanoTime - this.G) / 1000) + ", timestampBaseUs=" + max2 + ", readCompletionBaseUs=" + max);
                return max2;
            }
        }
        rv9Var.b("audio timestamp unavailable: readCompletionBaseUs=" + max);
        return max;
    }

    public final void u(MediaFormat mediaFormat, boolean z) {
        if (z) {
            try {
                this.O = f(mediaFormat);
                iw9 iw9Var = this.a;
                byte b = this.f;
                synchronized (iw9Var) {
                    try {
                        iw9Var.u = b;
                    } finally {
                    }
                }
            } catch (fw9 e) {
                if (this.y) {
                    return;
                }
                this.y = true;
                this.g.a("recording segment rejected; earlier segments are kept", e);
                this.i.a(e);
                return;
            } catch (IOException e2) {
                t6a.q(e2);
                return;
            }
        }
        rv9 rv9Var = this.g;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? MediaStreamTrack.VIDEO_TRACK_KIND : MediaStreamTrack.AUDIO_TRACK_KIND);
        sb.append(" output format: ");
        sb.append(mediaFormat);
        rv9Var.b(sb.toString());
        this.a.o(mediaFormat, z);
    }

    public final synchronized void v(hv9 hv9Var, hv9 hv9Var2) {
        if (this.F) {
            return;
        }
        if (!this.E) {
            throw new IllegalStateException("Recorder is not prepared");
        }
        try {
            this.p.start();
            this.q.startRecording();
            if (this.q.getRecordingState() != 3) {
                throw new IllegalStateException("Unable to start AudioRecord");
            }
            this.G = SystemClock.elapsedRealtimeNanos();
            this.u = hv9Var;
            this.v = hv9Var2;
            this.F = true;
            this.g.b("audio and video recording started: timeOriginNs=" + this.G + ", timelineOffsetUs=" + this.b + ", audioSessionId=" + this.q.getAudioSessionId());
            this.s = new Thread(new gv9(this, (byte) 1), "RoundVideoVideoEncoder");
            this.t = new Thread(new gv9(this, (byte) 2), "RoundVideoAudioEncoder");
            this.A = 2;
            this.s.start();
            this.t.start();
        } catch (RuntimeException e) {
            p();
            throw e;
        }
    }

    public final void w() {
        r();
        synchronized (this) {
            if (!this.E || this.z) {
                return;
            }
            if (!this.F) {
                p();
                return;
            }
            this.z = true;
            try {
                this.o.signalEndOfInputStream();
            } catch (IllegalStateException e) {
                this.g.a("video encoder EOS failed", e);
            }
            h(this.s, 5000L);
            h(this.t, 5000L);
            long j = g() ? this.R - this.P : Long.MIN_VALUE;
            long j2 = g() ? this.S - this.Q : Long.MIN_VALUE;
            long j3 = this.P;
            long j4 = this.Q;
            long j5 = (j3 == Long.MIN_VALUE || j4 <= j3) ? 0L : j4 - j3;
            long j6 = this.R;
            long j7 = this.S;
            long j8 = (j6 == Long.MIN_VALUE || j7 <= j6) ? 0L : j7 - j6;
            rv9 rv9Var = this.g;
            StringBuilder sb = new StringBuilder("codec summary: videoBuffers=");
            sb.append(this.J);
            sb.append(", videoBytes=");
            sb.append(this.H);
            sb.append(", videoPts=");
            long j9 = j5;
            sb.append(m(this.P, this.Q));
            sb.append(", actualVideoBitrate=");
            sb.append(j9 <= 0 ? "n/a" : String.valueOf((this.H * 8000000) / j9));
            sb.append(", keyframes=");
            sb.append(this.V);
            sb.append(", maxKeyframeIntervalUs=");
            sb.append(this.U);
            sb.append(", nonMonotonicVideoPts=");
            sb.append(this.W);
            sb.append(", audioBuffers=");
            sb.append(this.K);
            sb.append(", audioBytes=");
            sb.append(this.I);
            sb.append(", audioPts=");
            sb.append(m(this.R, this.S));
            sb.append(", actualAudioBitrate=");
            sb.append(j8 <= 0 ? "n/a" : String.valueOf((this.I * 8000000) / j8));
            sb.append(", nonMonotonicAudioPts=");
            sb.append(this.X);
            sb.append(", avStartDeltaUs=");
            sb.append(j == Long.MIN_VALUE ? "n/a" : String.valueOf(j));
            sb.append(", avEndDeltaUs=");
            sb.append(j2 == Long.MIN_VALUE ? "n/a" : String.valueOf(j2));
            sb.append(", audioReadErrors=");
            sb.append(this.Y);
            sb.append(", emptyAudioReads=");
            sb.append(this.Z);
            sb.append(", droppedAudioBuffers=");
            sb.append(this.a0);
            sb.append(", droppedAudioAfterStop=");
            sb.append(this.b0);
            sb.append(", droppedVideoAfterStop=");
            sb.append(this.c0);
            sb.append(", stopPresentationTimeUs=");
            sb.append(this.C == Long.MAX_VALUE ? "n/a" : Long.valueOf(this.C));
            sb.append(", alignedAudioStartDeltaUs=");
            long j10 = this.e0;
            sb.append(j10 == Long.MIN_VALUE ? "n/a" : String.valueOf(j10));
            sb.append(", codecLatencyAvgMs=");
            int i = this.L;
            sb.append(i != 0 ? Float.valueOf((this.M / i) / 1000000.0f) : "n/a");
            sb.append(", codecLatencyMaxMs=");
            sb.append(this.N / 1000000.0f);
            rv9Var.b(sb.toString());
            synchronized (this) {
                if (this.A > 0) {
                    this.x = true;
                }
            }
            if (this.x) {
                h(this.s, 1000L);
                h(this.t, 1000L);
            }
            synchronized (this) {
                if (this.A <= 0) {
                    p();
                    return;
                }
                this.B = true;
                this.g.b("codec release deferred until encoder threads exit: running=" + this.A);
            }
        }
    }

    public final void x(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i;
        if (byteBuffer == null || this.y) {
            return;
        }
        if (z) {
            try {
                int i2 = this.O;
                if (i2 > 0 && (bufferInfo.flags & 1) != 0 && (i = bufferInfo.size) > i2) {
                    bufferInfo.offset += i2;
                    bufferInfo.size = i - i2;
                }
            } catch (IOException e) {
                t6a.q(e);
                return;
            }
        }
        this.a.r(z, byteBuffer, bufferInfo, this.b);
    }
}

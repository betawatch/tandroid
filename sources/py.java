// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class py implements bt6 {
    public final MediaCodec a;
    public final sy b;
    public final dt6 c;
    public final zo6 d;
    public boolean e;
    public byte f = 0;

    public py(MediaCodec mediaCodec, HandlerThread handlerThread, dt6 dt6Var, zo6 zo6Var) {
        this.a = mediaCodec;
        this.b = new sy(handlerThread);
        this.c = dt6Var;
        this.d = zo6Var;
    }

    public static String a(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    public final void b(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        zo6 zo6Var;
        sy syVar = this.b;
        HandlerThread handlerThread = syVar.b;
        k7f.p(syVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(syVar, handler);
        syVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (zo6Var = this.d) != null) {
            zo6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override // bt6
    public final void e(int i, b73 b73Var, long j, int i2) {
        this.c.e(i, b73Var, j, i2);
    }

    @Override // bt6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.l++;
            Handler handler = syVar.c;
            String str = nmc.a;
            handler.post(new c1(syVar, (byte) 27));
        }
        this.a.start();
    }

    @Override // bt6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // bt6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // bt6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        sy syVar = this.b;
        synchronized (syVar.a) {
            mediaFormat = syVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // bt6
    public final void j(int i, int i2, int i3, long j) {
        this.c.j(i, i2, i3, j);
    }

    @Override // bt6
    public final void k(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // bt6
    public final void l() {
        this.a.detachOutputSurface();
    }

    @Override // bt6
    public final void m(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // bt6
    public final int n() {
        this.c.W0();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            int i = -1;
            if (syVar.l > 0 || syVar.m) {
                return -1;
            }
            qo qoVar = syVar.d;
            int i2 = qoVar.c;
            int i3 = qoVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = qoVar.b[i2];
                qoVar.c = (i2 + 1) & qoVar.e;
            }
            return i;
        }
    }

    @Override // bt6
    public final int o(MediaCodec.BufferInfo bufferInfo) {
        this.c.W0();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            if (syVar.l > 0 || syVar.m) {
                return -1;
            }
            qo qoVar = syVar.e;
            int i = qoVar.c;
            int i2 = qoVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = qoVar.b[i];
            qoVar.c = (i + 1) & qoVar.e;
            if (i3 >= 0) {
                syVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) syVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                syVar.h = (MediaFormat) syVar.g.remove();
            }
            return i3;
        }
    }

    @Override // bt6
    public final boolean p(v64 v64Var) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.o = v64Var;
        }
        return true;
    }

    @Override // bt6
    public final void q(q1c q1cVar) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            this.c.W0();
            q1cVar.run();
        }
    }

    @Override // bt6
    public final void r(int i) {
        this.a.setVideoScalingMode(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0051, code lost:
    
        if (r1 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
    
        r1.c(r7.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x007f, code lost:
    
        if (r1 != null) goto L51;
     */
    @Override // bt6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        zo6 zo6Var;
        zo6 zo6Var2;
        zo6 zo6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                sy syVar = this.b;
                synchronized (syVar.a) {
                    try {
                        syVar.m = true;
                        syVar.b.quit();
                        syVar.a();
                    } finally {
                    }
                }
            }
            this.f = (byte) 2;
            if (this.e) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.a.stop();
                }
                if (i >= 35 && (zo6Var3 = this.d) != null) {
                    zo6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    zo6Var = this.d;
                }
                this.a.release();
                this.e = true;
                throw th;
            }
        } catch (Throwable th2) {
            if (!this.e) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.a.stop();
                    }
                    if (i2 >= 35 && (zo6Var2 = this.d) != null) {
                        zo6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        zo6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // bt6
    public final void s(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // bt6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }

    @Override // bt6
    public final void t(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // bt6
    public final void u(st6 st6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, st6Var, (byte) 0), handler);
    }

    @Override // bt6
    public final void v(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}

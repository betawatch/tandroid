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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qx implements pp6 {
    public final MediaCodec a;
    public final tx b;
    public final rp6 c;
    public final ml6 d;
    public boolean e;
    public byte f = 0;

    public qx(MediaCodec mediaCodec, HandlerThread handlerThread, rp6 rp6Var, ml6 ml6Var) {
        this.a = mediaCodec;
        this.b = new tx(handlerThread);
        this.c = rp6Var;
        this.d = ml6Var;
    }

    public static String o(int i, String str) {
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

    @Override // pp6
    public final void a(int i, m53 m53Var, long j, int i2) {
        this.c.a(i, m53Var, j, i2);
    }

    @Override // pp6
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override // pp6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // pp6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // pp6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // pp6
    public final int f() {
        this.c.e();
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.b();
            int i = -1;
            if (txVar.l > 0 || txVar.m) {
                return -1;
            }
            on onVar = txVar.d;
            int i2 = onVar.c;
            int i3 = onVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = onVar.b[i2];
                onVar.c = (i2 + 1) & onVar.e;
            }
            return i;
        }
    }

    @Override // pp6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.l++;
            Handler handler = txVar.c;
            String str = jhc.a;
            handler.post(new c1(txVar, (byte) 26));
        }
        this.a.start();
    }

    @Override // pp6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        this.c.e();
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.b();
            if (txVar.l > 0 || txVar.m) {
                return -1;
            }
            on onVar = txVar.e;
            int i = onVar.c;
            int i2 = onVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = onVar.b[i];
            onVar.c = (i + 1) & onVar.e;
            if (i3 >= 0) {
                txVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) txVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                txVar.h = (MediaFormat) txVar.g.remove();
            }
            return i3;
        }
    }

    @Override // pp6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // pp6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // pp6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        tx txVar = this.b;
        synchronized (txVar.a) {
            mediaFormat = txVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // pp6
    public final void h(lwb lwbVar) {
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.b();
            this.c.e();
            lwbVar.run();
        }
    }

    @Override // pp6
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // pp6
    public final boolean j(fo3 fo3Var) {
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.o = fo3Var;
        }
        return true;
    }

    @Override // pp6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // pp6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // pp6
    public final void m(gq6 gq6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new nx(this, gq6Var, (byte) 0), handler);
    }

    @Override // pp6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        ml6 ml6Var;
        tx txVar = this.b;
        HandlerThread handlerThread = txVar.b;
        x1f.p(txVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(txVar, handler);
        txVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (ml6Var = this.d) != null) {
            ml6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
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
    @Override // pp6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        ml6 ml6Var;
        ml6 ml6Var2;
        ml6 ml6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                tx txVar = this.b;
                synchronized (txVar.a) {
                    try {
                        txVar.m = true;
                        txVar.b.quit();
                        txVar.a();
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
                if (i >= 35 && (ml6Var3 = this.d) != null) {
                    ml6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    ml6Var = this.d;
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
                    if (i2 >= 35 && (ml6Var2 = this.d) != null) {
                        ml6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        ml6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // pp6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}

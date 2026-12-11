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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oy implements es6 {
    public final MediaCodec a;
    public final ry b;
    public final gs6 c;
    public final bo6 d;
    public boolean e;
    public byte f = 0;

    public oy(MediaCodec mediaCodec, HandlerThread handlerThread, gs6 gs6Var, bo6 bo6Var) {
        this.a = mediaCodec;
        this.b = new ry(handlerThread);
        this.c = gs6Var;
        this.d = bo6Var;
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

    @Override // es6
    public final void a(int i, n63 n63Var, long j, int i2) {
        this.c.a(i, n63Var, j, i2);
    }

    @Override // es6
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override // es6
    public final boolean c(av4 av4Var) {
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.o = av4Var;
        }
        return true;
    }

    @Override // es6
    public final void d(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // es6
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override // es6
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // es6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.l++;
            Handler handler = ryVar.c;
            String str = nkc.a;
            handler.post(new c1(ryVar, (byte) 27));
        }
        this.a.start();
    }

    @Override // es6
    public final int g() {
        this.c.d();
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.b();
            int i = -1;
            if (ryVar.l > 0 || ryVar.m) {
                return -1;
            }
            po poVar = ryVar.d;
            int i2 = poVar.c;
            int i3 = poVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = poVar.b[i2];
                poVar.c = (i2 + 1) & poVar.e;
            }
            return i;
        }
    }

    @Override // es6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // es6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // es6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            mediaFormat = ryVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // es6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        this.c.d();
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.b();
            if (ryVar.l > 0 || ryVar.m) {
                return -1;
            }
            po poVar = ryVar.e;
            int i = poVar.c;
            int i2 = poVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = poVar.b[i];
            poVar.c = (i + 1) & poVar.e;
            if (i3 >= 0) {
                ryVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) ryVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                ryVar.h = (MediaFormat) ryVar.g.remove();
            }
            return i3;
        }
    }

    @Override // es6
    public final void i(szb szbVar) {
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.b();
            this.c.d();
            szbVar.run();
        }
    }

    @Override // es6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // es6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // es6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // es6
    public final void m(vs6 vs6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ly(this, vs6Var, (byte) 0), handler);
    }

    @Override // es6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        bo6 bo6Var;
        ry ryVar = this.b;
        HandlerThread handlerThread = ryVar.b;
        g5f.p(ryVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(ryVar, handler);
        ryVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (bo6Var = this.d) != null) {
            bo6Var.a(mediaCodec);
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
    @Override // es6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        bo6 bo6Var;
        bo6 bo6Var2;
        bo6 bo6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                ry ryVar = this.b;
                synchronized (ryVar.a) {
                    try {
                        ryVar.m = true;
                        ryVar.b.quit();
                        ryVar.a();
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
                if (i >= 35 && (bo6Var3 = this.d) != null) {
                    bo6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    bo6Var = this.d;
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
                    if (i2 >= 35 && (bo6Var2 = this.d) != null) {
                        bo6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        bo6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // es6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}

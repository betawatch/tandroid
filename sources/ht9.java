// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ht9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt9 b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ ht9(jt9 jt9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = jt9Var;
        this.c = size;
        this.d = i;
        this.e = z;
        this.f = runtimeExceptionArr;
        this.h = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CountDownLatch countDownLatch = this.h;
        RuntimeException[] runtimeExceptionArr = this.f;
        boolean z = this.e;
        int i = this.d;
        Size size = this.c;
        jt9 jt9Var = this.b;
        switch (b) {
            case 0:
                jt9Var.getClass();
                try {
                    try {
                        jt9Var.c = size;
                        jt9Var.l = i;
                        jt9Var.o = z;
                        SurfaceTexture surfaceTexture = jt9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = jt9Var.E;
                        if (i2 != 0) {
                            jt9Var.k(i2, i);
                        }
                        et9 et9Var = jt9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == jt9Var.g ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        et9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        jt9Var.a = size;
                        jt9Var.b = size;
                        jt9Var.c = size;
                        jt9Var.j = i;
                        jt9Var.k = i;
                        jt9Var.l = i;
                        jt9Var.m = z;
                        jt9Var.n = z;
                        jt9Var.o = z;
                        SurfaceTexture surfaceTexture2 = jt9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = jt9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        jt9Var.k(jt9Var.D, jt9Var.k);
                        int i3 = jt9Var.E;
                        if (i3 != 0) {
                            jt9Var.k(i3, jt9Var.l);
                        }
                        tt9 tt9Var = jt9Var.N;
                        if (tt9Var != null) {
                            tt9Var.c = size;
                            tt9Var.d = i;
                            tt9Var.v();
                            tt9Var.B = false;
                            tt9Var.A = 0L;
                        }
                        et9 et9Var2 = jt9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(jt9Var.j == jt9Var.g ? "NEAREST" : "LINEAR");
                        et9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

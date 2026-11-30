// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq9 b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ fq9(hq9 hq9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = hq9Var;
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
        hq9 hq9Var = this.b;
        switch (b) {
            case 0:
                hq9Var.getClass();
                try {
                    try {
                        hq9Var.c = size;
                        hq9Var.l = i;
                        hq9Var.o = z;
                        SurfaceTexture surfaceTexture = hq9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = hq9Var.E;
                        if (i2 != 0) {
                            hq9Var.k(i2, i);
                        }
                        cq9 cq9Var = hq9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == hq9Var.g ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        cq9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        hq9Var.a = size;
                        hq9Var.b = size;
                        hq9Var.c = size;
                        hq9Var.j = i;
                        hq9Var.k = i;
                        hq9Var.l = i;
                        hq9Var.m = z;
                        hq9Var.n = z;
                        hq9Var.o = z;
                        SurfaceTexture surfaceTexture2 = hq9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = hq9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        hq9Var.k(hq9Var.D, hq9Var.k);
                        int i3 = hq9Var.E;
                        if (i3 != 0) {
                            hq9Var.k(i3, hq9Var.l);
                        }
                        rq9 rq9Var = hq9Var.N;
                        if (rq9Var != null) {
                            rq9Var.c = size;
                            rq9Var.d = i;
                            rq9Var.v();
                            rq9Var.B = false;
                            rq9Var.A = 0L;
                        }
                        cq9 cq9Var2 = hq9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(hq9Var.j == hq9Var.g ? "NEAREST" : "LINEAR");
                        cq9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

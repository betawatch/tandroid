// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pr9 b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ nr9(pr9 pr9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = pr9Var;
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
        pr9 pr9Var = this.b;
        switch (b) {
            case 0:
                pr9Var.getClass();
                try {
                    try {
                        pr9Var.c = size;
                        pr9Var.l = i;
                        pr9Var.o = z;
                        SurfaceTexture surfaceTexture = pr9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = pr9Var.E;
                        if (i2 != 0) {
                            pr9Var.k(i2, i);
                        }
                        kr9 kr9Var = pr9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == pr9Var.g ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        kr9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        pr9Var.a = size;
                        pr9Var.b = size;
                        pr9Var.c = size;
                        pr9Var.j = i;
                        pr9Var.k = i;
                        pr9Var.l = i;
                        pr9Var.m = z;
                        pr9Var.n = z;
                        pr9Var.o = z;
                        SurfaceTexture surfaceTexture2 = pr9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = pr9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        pr9Var.k(pr9Var.D, pr9Var.k);
                        int i3 = pr9Var.E;
                        if (i3 != 0) {
                            pr9Var.k(i3, pr9Var.l);
                        }
                        zr9 zr9Var = pr9Var.N;
                        if (zr9Var != null) {
                            zr9Var.c = size;
                            zr9Var.d = i;
                            zr9Var.v();
                            zr9Var.B = false;
                            zr9Var.A = 0L;
                        }
                        kr9 kr9Var2 = pr9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(pr9Var.j == pr9Var.g ? "NEAREST" : "LINEAR");
                        kr9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

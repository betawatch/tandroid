// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw9 b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ tw9(vw9 vw9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = vw9Var;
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
        vw9 vw9Var = this.b;
        switch (b) {
            case 0:
                vw9Var.getClass();
                try {
                    try {
                        vw9Var.c = size;
                        vw9Var.l = i;
                        vw9Var.o = z;
                        SurfaceTexture surfaceTexture = vw9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = vw9Var.E;
                        if (i2 != 0) {
                            vw9Var.k(i2, i);
                        }
                        qw9 qw9Var = vw9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == vw9Var.g ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        qw9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        vw9Var.a = size;
                        vw9Var.b = size;
                        vw9Var.c = size;
                        vw9Var.j = i;
                        vw9Var.k = i;
                        vw9Var.l = i;
                        vw9Var.m = z;
                        vw9Var.n = z;
                        vw9Var.o = z;
                        SurfaceTexture surfaceTexture2 = vw9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = vw9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        vw9Var.k(vw9Var.D, vw9Var.k);
                        int i3 = vw9Var.E;
                        if (i3 != 0) {
                            vw9Var.k(i3, vw9Var.l);
                        }
                        fx9 fx9Var = vw9Var.N;
                        if (fx9Var != null) {
                            fx9Var.c = size;
                            fx9Var.d = i;
                            fx9Var.v();
                            fx9Var.B = false;
                            fx9Var.A = 0L;
                        }
                        qw9 qw9Var2 = vw9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(vw9Var.j == vw9Var.g ? "NEAREST" : "LINEAR");
                        qw9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

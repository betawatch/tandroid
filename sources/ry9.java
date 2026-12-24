// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ry9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty9 b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ ry9(ty9 ty9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = ty9Var;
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
        ty9 ty9Var = this.b;
        switch (b) {
            case 0:
                ty9Var.getClass();
                try {
                    try {
                        ty9Var.c = size;
                        ty9Var.l = i;
                        ty9Var.o = z;
                        SurfaceTexture surfaceTexture = ty9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = ty9Var.E;
                        if (i2 != 0) {
                            ty9Var.k(i2, i);
                        }
                        oy9 oy9Var = ty9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == ty9Var.g ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        oy9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        ty9Var.a = size;
                        ty9Var.b = size;
                        ty9Var.c = size;
                        ty9Var.j = i;
                        ty9Var.k = i;
                        ty9Var.l = i;
                        ty9Var.m = z;
                        ty9Var.n = z;
                        ty9Var.o = z;
                        SurfaceTexture surfaceTexture2 = ty9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = ty9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        ty9Var.k(ty9Var.D, ty9Var.k);
                        int i3 = ty9Var.E;
                        if (i3 != 0) {
                            ty9Var.k(i3, ty9Var.l);
                        }
                        dz9 dz9Var = ty9Var.N;
                        if (dz9Var != null) {
                            dz9Var.c = size;
                            dz9Var.d = i;
                            dz9Var.v();
                            dz9Var.B = false;
                            dz9Var.A = 0L;
                        }
                        oy9 oy9Var2 = ty9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(ty9Var.j == ty9Var.g ? "NEAREST" : "LINEAR");
                        oy9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

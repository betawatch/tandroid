// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class pn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn9 b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ pn9(rn9 rn9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = rn9Var;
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
        rn9 rn9Var = this.b;
        switch (b) {
            case 0:
                rn9Var.getClass();
                try {
                    try {
                        rn9Var.m = size;
                        rn9Var.v = i;
                        rn9Var.y = z;
                        SurfaceTexture surfaceTexture = rn9Var.H;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = rn9Var.O;
                        if (i2 != 0) {
                            rn9Var.B(i2, i);
                        }
                        fn9 fn9Var = rn9Var.s;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == rn9Var.q ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        fn9Var.b(sb.toString());
                    } catch (RuntimeException e) {
                        runtimeExceptionArr[0] = e;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        rn9Var.k = size;
                        rn9Var.l = size;
                        rn9Var.m = size;
                        rn9Var.t = i;
                        rn9Var.u = i;
                        rn9Var.v = i;
                        rn9Var.w = z;
                        rn9Var.x = z;
                        rn9Var.y = z;
                        SurfaceTexture surfaceTexture2 = rn9Var.F;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = rn9Var.H;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        rn9Var.B(rn9Var.N, rn9Var.u);
                        int i3 = rn9Var.O;
                        if (i3 != 0) {
                            rn9Var.B(i3, rn9Var.v);
                        }
                        ao9 ao9Var = rn9Var.X;
                        if (ao9Var != null) {
                            ao9Var.D(size, i);
                        }
                        fn9 fn9Var2 = rn9Var.s;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(rn9Var.t == rn9Var.q ? "NEAREST" : "LINEAR");
                        fn9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

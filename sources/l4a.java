// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4a b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ l4a(n4a n4aVar, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = n4aVar;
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
        n4a n4aVar = this.b;
        switch (b) {
            case 0:
                n4aVar.getClass();
                try {
                    try {
                        n4aVar.m = size;
                        n4aVar.v = i;
                        n4aVar.y = z;
                        SurfaceTexture surfaceTexture = n4aVar.H;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = n4aVar.O;
                        if (i2 != 0) {
                            n4aVar.B(i2, i);
                        }
                        a4a a4aVar = n4aVar.s;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == n4aVar.q ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        a4aVar.b(sb.toString());
                    } catch (RuntimeException e) {
                        runtimeExceptionArr[0] = e;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        n4aVar.k = size;
                        n4aVar.l = size;
                        n4aVar.m = size;
                        n4aVar.t = i;
                        n4aVar.u = i;
                        n4aVar.v = i;
                        n4aVar.w = z;
                        n4aVar.x = z;
                        n4aVar.y = z;
                        SurfaceTexture surfaceTexture2 = n4aVar.F;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = n4aVar.H;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        n4aVar.B(n4aVar.N, n4aVar.u);
                        int i3 = n4aVar.O;
                        if (i3 != 0) {
                            n4aVar.B(i3, n4aVar.v);
                        }
                        w4a w4aVar = n4aVar.X;
                        if (w4aVar != null) {
                            w4aVar.D(size, i);
                        }
                        a4a a4aVar2 = n4aVar.s;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(n4aVar.t == n4aVar.q ? "NEAREST" : "LINEAR");
                        a4aVar2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

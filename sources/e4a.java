// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g4a b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ e4a(g4a g4aVar, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = g4aVar;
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
        g4a g4aVar = this.b;
        switch (b) {
            case 0:
                g4aVar.getClass();
                try {
                    try {
                        g4aVar.m = size;
                        g4aVar.v = i;
                        g4aVar.y = z;
                        SurfaceTexture surfaceTexture = g4aVar.H;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = g4aVar.O;
                        if (i2 != 0) {
                            g4aVar.y(i2, i);
                        }
                        r3a r3aVar = g4aVar.s;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == g4aVar.q ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        r3aVar.b(sb.toString());
                    } catch (RuntimeException e) {
                        runtimeExceptionArr[0] = e;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        g4aVar.k = size;
                        g4aVar.l = size;
                        g4aVar.m = size;
                        g4aVar.t = i;
                        g4aVar.u = i;
                        g4aVar.v = i;
                        g4aVar.w = z;
                        g4aVar.x = z;
                        g4aVar.y = z;
                        SurfaceTexture surfaceTexture2 = g4aVar.F;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = g4aVar.H;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        g4aVar.y(g4aVar.N, g4aVar.u);
                        int i3 = g4aVar.O;
                        if (i3 != 0) {
                            g4aVar.y(i3, g4aVar.v);
                        }
                        p4a p4aVar = g4aVar.X;
                        if (p4aVar != null) {
                            p4aVar.D(size, i);
                        }
                        r3a r3aVar2 = g4aVar.s;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(g4aVar.t == g4aVar.q ? "NEAREST" : "LINEAR");
                        r3aVar2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

// default package

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m5a b;
    public final /* synthetic */ Size c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ RuntimeException[] f;
    public final /* synthetic */ CountDownLatch h;

    public /* synthetic */ k5a(m5a m5aVar, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = m5aVar;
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
        m5a m5aVar = this.b;
        switch (b) {
            case 0:
                m5aVar.getClass();
                try {
                    try {
                        m5aVar.m = size;
                        m5aVar.v = i;
                        m5aVar.y = z;
                        SurfaceTexture surfaceTexture = m5aVar.H;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = m5aVar.O;
                        if (i2 != 0) {
                            m5aVar.B(i2, i);
                        }
                        z4a z4aVar = m5aVar.s;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        sb.append(i == m5aVar.q ? "NEAREST" : "LINEAR");
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        z4aVar.b(sb.toString());
                    } catch (RuntimeException e) {
                        runtimeExceptionArr[0] = e;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        m5aVar.k = size;
                        m5aVar.l = size;
                        m5aVar.m = size;
                        m5aVar.t = i;
                        m5aVar.u = i;
                        m5aVar.v = i;
                        m5aVar.w = z;
                        m5aVar.x = z;
                        m5aVar.y = z;
                        SurfaceTexture surfaceTexture2 = m5aVar.F;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = m5aVar.H;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        m5aVar.B(m5aVar.N, m5aVar.u);
                        int i3 = m5aVar.O;
                        if (i3 != 0) {
                            m5aVar.B(i3, m5aVar.v);
                        }
                        v5a v5aVar = m5aVar.X;
                        if (v5aVar != null) {
                            v5aVar.D(size, i);
                        }
                        z4a z4aVar2 = m5aVar.s;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        sb2.append(m5aVar.t == m5aVar.q ? "NEAREST" : "LINEAR");
                        z4aVar2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}

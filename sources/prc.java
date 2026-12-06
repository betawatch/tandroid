// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class prc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ qrc c;

    public prc(qrc qrcVar, boolean z) {
        this.c = qrcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0023, code lost:
    
        if (r1.hasSurface() == false) goto L18;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void run() {
        lrc lrcVar;
        if (this.a != null && (lrcVar = this.c.r) != null) {
            if (this.b) {
                if (!(lrcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!er8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    lrc lrcVar2 = this.c.r;
                    if (z) {
                        lrcVar2.b(surfaceTexture, true);
                    } else {
                        lrcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    lrc lrcVar3 = this.c.r;
                    if (z2) {
                        lrcVar3.c(lrcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        lrcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

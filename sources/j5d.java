// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j5d implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ k5d c;

    public j5d(k5d k5dVar, boolean z) {
        this.c = k5dVar;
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
        g5d g5dVar;
        if (this.a != null && (g5dVar = this.c.r) != null) {
            if (this.b) {
                if (!(g5dVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!k09.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    g5d g5dVar2 = this.c.r;
                    if (z) {
                        g5dVar2.b(surfaceTexture, true);
                    } else {
                        g5dVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    g5d g5dVar3 = this.c.r;
                    if (z2) {
                        g5dVar3.c(g5dVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        g5dVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

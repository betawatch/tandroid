// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class aqe implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ bqe c;

    public aqe(bqe bqeVar, boolean z) {
        this.c = bqeVar;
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
        xpe xpeVar;
        if (this.a != null && (xpeVar = this.c.r) != null) {
            if (this.b) {
                if (!(xpeVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!g19.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    xpe xpeVar2 = this.c.r;
                    if (z) {
                        xpeVar2.b(surfaceTexture, true);
                    } else {
                        xpeVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    xpe xpeVar3 = this.c.r;
                    if (z2) {
                        xpeVar3.c(xpeVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        xpeVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

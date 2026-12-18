// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l4d implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ m4d c;

    public l4d(m4d m4dVar, boolean z) {
        this.c = m4dVar;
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
        h4d h4dVar;
        if (this.a != null && (h4dVar = this.c.r) != null) {
            if (this.b) {
                if (!(h4dVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!wz8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    h4d h4dVar2 = this.c.r;
                    if (z) {
                        h4dVar2.b(surfaceTexture, true);
                    } else {
                        h4dVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    h4d h4dVar3 = this.c.r;
                    if (z2) {
                        h4dVar3.c(h4dVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        h4dVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

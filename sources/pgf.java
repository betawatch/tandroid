// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pgf implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ qgf c;

    public pgf(qgf qgfVar, boolean z) {
        this.c = qgfVar;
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
        mgf mgfVar;
        if (this.a != null && (mgfVar = this.c.r) != null) {
            if (this.b) {
                if (!(mgfVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!vs8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    mgf mgfVar2 = this.c.r;
                    if (z) {
                        mgfVar2.b(surfaceTexture, true);
                    } else {
                        mgfVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    mgf mgfVar3 = this.c.r;
                    if (z2) {
                        mgfVar3.c(mgfVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        mgfVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

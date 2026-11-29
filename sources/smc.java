// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class smc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ tmc c;

    public smc(tmc tmcVar, boolean z) {
        this.c = tmcVar;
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
        pmc pmcVar;
        if (this.a != null && (pmcVar = this.c.r) != null) {
            if (this.b) {
                if (!(pmcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!um8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    pmc pmcVar2 = this.c.r;
                    if (z) {
                        pmcVar2.b(surfaceTexture, true);
                    } else {
                        pmcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    pmc pmcVar3 = this.c.r;
                    if (z2) {
                        pmcVar3.c(pmcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        pmcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

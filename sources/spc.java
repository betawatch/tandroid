// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class spc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ tpc c;

    public spc(tpc tpcVar, boolean z) {
        this.c = tpcVar;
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
        ppc ppcVar;
        if (this.a != null && (ppcVar = this.c.r) != null) {
            if (this.b) {
                if (!(ppcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!op8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    ppc ppcVar2 = this.c.r;
                    if (z) {
                        ppcVar2.b(surfaceTexture, true);
                    } else {
                        ppcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    ppc ppcVar3 = this.c.r;
                    if (z2) {
                        ppcVar3.c(ppcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        ppcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class imc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ jmc c;

    public imc(jmc jmcVar, boolean z) {
        this.c = jmcVar;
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
        emc emcVar;
        if (this.a != null && (emcVar = this.c.r) != null) {
            if (this.b) {
                if (!(emcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!km8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    emc emcVar2 = this.c.r;
                    if (z) {
                        emcVar2.b(surfaceTexture, true);
                    } else {
                        emcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    emc emcVar3 = this.c.r;
                    if (z2) {
                        emcVar3.c(emcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        emcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

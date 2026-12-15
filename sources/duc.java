// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class duc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ euc c;

    public duc(euc eucVar, boolean z) {
        this.c = eucVar;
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
        ztc ztcVar;
        if (this.a != null && (ztcVar = this.c.r) != null) {
            if (this.b) {
                if (!(ztcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!ft8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    ztc ztcVar2 = this.c.r;
                    if (z) {
                        ztcVar2.b(surfaceTexture, true);
                    } else {
                        ztcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    ztc ztcVar3 = this.c.r;
                    if (z2) {
                        ztcVar3.c(ztcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        ztcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

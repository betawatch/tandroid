// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class buc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ cuc c;

    public buc(cuc cucVar, boolean z) {
        this.c = cucVar;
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
        xtc xtcVar;
        if (this.a != null && (xtcVar = this.c.r) != null) {
            if (this.b) {
                if (!(xtcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!dt8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    xtc xtcVar2 = this.c.r;
                    if (z) {
                        xtcVar2.b(surfaceTexture, true);
                    } else {
                        xtcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    xtc xtcVar3 = this.c.r;
                    if (z2) {
                        xtcVar3.c(xtcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        xtcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

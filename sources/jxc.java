// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jxc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ kxc c;

    public jxc(kxc kxcVar, boolean z) {
        this.c = kxcVar;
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
        gxc gxcVar;
        if (this.a != null && (gxcVar = this.c.r) != null) {
            if (this.b) {
                if (!(gxcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!vu8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    gxc gxcVar2 = this.c.r;
                    if (z) {
                        gxcVar2.b(surfaceTexture, true);
                    } else {
                        gxcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    gxc gxcVar3 = this.c.r;
                    if (z2) {
                        gxcVar3.c(gxcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        gxcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

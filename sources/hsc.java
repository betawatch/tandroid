// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hsc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ isc c;

    public hsc(isc iscVar, boolean z) {
        this.c = iscVar;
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
        esc escVar;
        if (this.a != null && (escVar = this.c.r) != null) {
            if (this.b) {
                if (!(escVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!js8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    esc escVar2 = this.c.r;
                    if (z) {
                        escVar2.b(surfaceTexture, true);
                    } else {
                        escVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    esc escVar3 = this.c.r;
                    if (z2) {
                        escVar3.c(escVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        escVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

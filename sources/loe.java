// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class loe implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ moe c;

    public loe(moe moeVar, boolean z) {
        this.c = moeVar;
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
        ioe ioeVar;
        if (this.a != null && (ioeVar = this.c.r) != null) {
            if (this.b) {
                if (!(ioeVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!g09.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    ioe ioeVar2 = this.c.r;
                    if (z) {
                        ioeVar2.b(surfaceTexture, true);
                    } else {
                        ioeVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    ioe ioeVar3 = this.c.r;
                    if (z2) {
                        ioeVar3.c(ioeVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        ioeVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

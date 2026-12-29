// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nkf implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ okf c;

    public nkf(okf okfVar, boolean z) {
        this.c = okfVar;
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
        jkf jkfVar;
        if (this.a != null && (jkfVar = this.c.r) != null) {
            if (this.b) {
                if (!(jkfVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!nu8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    jkf jkfVar2 = this.c.r;
                    if (z) {
                        jkfVar2.b(surfaceTexture, true);
                    } else {
                        jkfVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    jkf jkfVar3 = this.c.r;
                    if (z2) {
                        jkfVar3.c(jkfVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        jkfVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

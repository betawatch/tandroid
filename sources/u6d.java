// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u6d implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ v6d c;

    public u6d(v6d v6dVar, boolean z) {
        this.c = v6dVar;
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
        r6d r6dVar;
        if (this.a != null && (r6dVar = this.c.r) != null) {
            if (this.b) {
                if (!(r6dVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!j19.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    r6d r6dVar2 = this.c.r;
                    if (z) {
                        r6dVar2.b(surfaceTexture, true);
                    } else {
                        r6dVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    r6d r6dVar3 = this.c.r;
                    if (z2) {
                        r6dVar3.c(r6dVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        r6dVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

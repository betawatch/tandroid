// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rpc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ spc c;

    public rpc(spc spcVar, boolean z) {
        this.c = spcVar;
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
        opc opcVar;
        if (this.a != null && (opcVar = this.c.r) != null) {
            if (this.b) {
                if (!(opcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!np8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    opc opcVar2 = this.c.r;
                    if (z) {
                        opcVar2.b(surfaceTexture, true);
                    } else {
                        opcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    opc opcVar3 = this.c.r;
                    if (z2) {
                        opcVar3.c(opcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        opcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

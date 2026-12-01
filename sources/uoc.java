// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class uoc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ voc c;

    public uoc(voc vocVar, boolean z) {
        this.c = vocVar;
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
        qoc qocVar;
        if (this.a != null && (qocVar = this.c.r) != null) {
            if (this.b) {
                if (!(qocVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!yo8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    qoc qocVar2 = this.c.r;
                    if (z) {
                        qocVar2.b(surfaceTexture, true);
                    } else {
                        qocVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    qoc qocVar3 = this.c.r;
                    if (z2) {
                        qocVar3.c(qocVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        qocVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

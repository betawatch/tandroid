// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rtc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ stc c;

    public rtc(stc stcVar, boolean z) {
        this.c = stcVar;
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
        ntc ntcVar;
        if (this.a != null && (ntcVar = this.c.r) != null) {
            if (this.b) {
                if (!(ntcVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!zs8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    ntc ntcVar2 = this.c.r;
                    if (z) {
                        ntcVar2.b(surfaceTexture, true);
                    } else {
                        ntcVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    ntc ntcVar3 = this.c.r;
                    if (z2) {
                        ntcVar3.c(ntcVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        ntcVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

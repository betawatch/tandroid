// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qnc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ rnc c;

    public qnc(rnc rncVar, boolean z) {
        this.c = rncVar;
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
        mnc mncVar;
        if (this.a != null && (mncVar = this.c.r) != null) {
            if (this.b) {
                if (!(mncVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!tn8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    mnc mncVar2 = this.c.r;
                    if (z) {
                        mncVar2.b(surfaceTexture, true);
                    } else {
                        mncVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    mnc mncVar3 = this.c.r;
                    if (z2) {
                        mncVar3.c(mncVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        mncVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

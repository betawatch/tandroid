// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class psf implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ qsf c;

    public psf(qsf qsfVar, boolean z) {
        this.c = qsfVar;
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
        lsf lsfVar;
        if (this.a != null && (lsfVar = this.c.r) != null) {
            if (this.b) {
                if (!(lsfVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!qm8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    lsf lsfVar2 = this.c.r;
                    if (z) {
                        lsfVar2.b(surfaceTexture, true);
                    } else {
                        lsfVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    lsf lsfVar3 = this.c.r;
                    if (z2) {
                        lsfVar3.c(lsfVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        lsfVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

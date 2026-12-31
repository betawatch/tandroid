// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rsf implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ ssf c;

    public rsf(ssf ssfVar, boolean z) {
        this.c = ssfVar;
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
        nsf nsfVar;
        if (this.a != null && (nsfVar = this.c.r) != null) {
            if (this.b) {
                if (!(nsfVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!qp8.B(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    nsf nsfVar2 = this.c.r;
                    if (z) {
                        nsfVar2.b(surfaceTexture, true);
                    } else {
                        nsfVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    nsf nsfVar3 = this.c.r;
                    if (z2) {
                        nsfVar3.c(nsfVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        nsfVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

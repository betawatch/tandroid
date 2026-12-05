// default package

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hrc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final /* synthetic */ irc c;

    public hrc(irc ircVar, boolean z) {
        this.c = ircVar;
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
        erc ercVar;
        if (this.a != null && (ercVar = this.c.r) != null) {
            if (this.b) {
                if (!(ercVar.e != EGL14.EGL_NO_SURFACE)) {
                    SurfaceTexture surfaceTexture = this.a;
                    if (!xq8.A(surfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    boolean z = this.b;
                    erc ercVar2 = this.c.r;
                    if (z) {
                        ercVar2.b(surfaceTexture, true);
                    } else {
                        ercVar2.b(surfaceTexture, false);
                    }
                    boolean z2 = this.b;
                    erc ercVar3 = this.c.r;
                    if (z2) {
                        ercVar3.c(ercVar3.e);
                        GLES20.glPixelStorei(3317, 1);
                        if (this.c.r.hasSurface()) {
                            this.c.r.makeCurrent();
                        }
                    } else {
                        ercVar3.makeCurrent();
                        GLES20.glPixelStorei(3317, 1);
                    }
                }
            }
        }
    }
}

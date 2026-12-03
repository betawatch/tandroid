// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bs6 implements klc {
    public final /* synthetic */ int a;
    public final /* synthetic */ u87 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public bs6(MediaController mediaController, int i, u87 u87Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = u87Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // klc
    public final void onError(mlc mlcVar, Exception exc) {
        ve4.g(exc, true);
    }

    @Override // klc
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        MediaController mediaController = this.e;
        mediaController.E();
        vx vxVar = mediaController.M0;
        if (vxVar != null && !vxVar.d) {
            mediaController.N0 = true;
            vxVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !to.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // klc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.L0(this.b, this.c, this.d, z, i);
    }

    @Override // klc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // klc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        vx vxVar = mediaController.M0;
        if (vxVar != null) {
            vxVar.a(f2, 0);
        }
    }

    @Override // klc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // klc
    public final void onSeekStarted(ck ckVar) {
    }

    @Override // klc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // klc
    public final void onRenderedFirstFrame(ck ckVar) {
    }
}

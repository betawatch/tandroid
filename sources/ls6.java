// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ls6 implements zmc {
    public final /* synthetic */ int a;
    public final /* synthetic */ e97 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public ls6(MediaController mediaController, int i, e97 e97Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = e97Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // zmc
    public final void onError(bnc bncVar, Exception exc) {
        ef4.g(exc, true);
    }

    @Override // zmc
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

    @Override // zmc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.L0(this.b, this.c, this.d, z, i);
    }

    @Override // zmc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // zmc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        vx vxVar = mediaController.M0;
        if (vxVar != null) {
            vxVar.a(f2, 0);
        }
    }

    @Override // zmc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekStarted(ck ckVar) {
    }

    @Override // zmc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // zmc
    public final void onRenderedFirstFrame(ck ckVar) {
    }
}

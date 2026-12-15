// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class iu6 implements tpc {
    public final /* synthetic */ int a;
    public final /* synthetic */ bb7 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public iu6(MediaController mediaController, int i, bb7 bb7Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = bb7Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // tpc
    public final void onError(vpc vpcVar, Exception exc) {
        cg4.g(exc, true);
    }

    @Override // tpc
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.K1;
        MediaController mediaController = this.e;
        mediaController.E();
        gy gyVar = mediaController.M0;
        if (gyVar != null && !gyVar.d) {
            mediaController.N0 = true;
            gyVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !gp.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // tpc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.F0(this.b, this.c, this.d, z, i);
    }

    @Override // tpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // tpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        gy gyVar = mediaController.M0;
        if (gyVar != null) {
            gyVar.a(f2, 0);
        }
    }

    @Override // tpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // tpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // tpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // tpc
    public final void onRenderedFirstFrame(ok okVar) {
    }
}

// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hu6 implements rpc {
    public final /* synthetic */ int a;
    public final /* synthetic */ ab7 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public hu6(MediaController mediaController, int i, ab7 ab7Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = ab7Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // rpc
    public final void onError(tpc tpcVar, Exception exc) {
        bg4.g(exc, true);
    }

    @Override // rpc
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

    @Override // rpc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.F0(this.b, this.c, this.d, z, i);
    }

    @Override // rpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // rpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        gy gyVar = mediaController.M0;
        if (gyVar != null) {
            gyVar.a(f2, 0);
        }
    }

    @Override // rpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // rpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // rpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // rpc
    public final void onRenderedFirstFrame(ok okVar) {
    }
}

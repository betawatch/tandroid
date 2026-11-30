// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jq6 implements hjc {
    public final /* synthetic */ int a;
    public final /* synthetic */ a77 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public jq6(MediaController mediaController, int i, a77 a77Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = a77Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // hjc
    public final void onError(jjc jjcVar, Exception exc) {
        ed4.g(exc, true);
    }

    @Override // hjc
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        MediaController mediaController = this.e;
        mediaController.E();
        ix ixVar = mediaController.M0;
        if (ixVar != null && !ixVar.d) {
            mediaController.N0 = true;
            ixVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !go.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // hjc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.L0(this.b, this.c, this.d, z, i);
    }

    @Override // hjc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // hjc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        ix ixVar = mediaController.M0;
        if (ixVar != null) {
            ixVar.a(f2, 0);
        }
    }

    @Override // hjc
    public final void onSeekFinished(uj ujVar) {
    }

    @Override // hjc
    public final void onSeekStarted(uj ujVar) {
    }

    @Override // hjc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // hjc
    public final void onRenderedFirstFrame(uj ujVar) {
    }
}

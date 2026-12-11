// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kt6 implements rnc {
    public final /* synthetic */ int a;
    public final /* synthetic */ ca7 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public kt6(MediaController mediaController, int i, ca7 ca7Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = ca7Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // rnc
    public final void onError(tnc tncVar, Exception exc) {
        lf4.g(exc, true);
    }

    @Override // rnc
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.J1;
        MediaController mediaController = this.e;
        mediaController.E();
        fy fyVar = mediaController.M0;
        if (fyVar != null && !fyVar.d) {
            mediaController.N0 = true;
            fyVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !fp.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // rnc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.G0(this.b, this.c, this.d, z, i);
    }

    @Override // rnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // rnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        fy fyVar = mediaController.M0;
        if (fyVar != null) {
            fyVar.a(f2, 0);
        }
    }

    @Override // rnc
    public final void onSeekFinished(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekStarted(nk nkVar) {
    }

    @Override // rnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // rnc
    public final void onRenderedFirstFrame(nk nkVar) {
    }
}

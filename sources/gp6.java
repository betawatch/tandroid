// default package

import android.graphics.SurfaceTexture;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gp6 implements zhc {
    public final /* synthetic */ int a;
    public final /* synthetic */ y57 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public gp6(MediaController mediaController, int i, y57 y57Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = y57Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // zhc
    public final void onError(bic bicVar, Exception exc) {
        yc4.g(exc, true);
    }

    @Override // zhc
    public final void onRenderedFirstFrame() {
        String[] strArr = MediaController.W1;
        MediaController mediaController = this.e;
        mediaController.E();
        ix ixVar = mediaController.M0;
        if (ixVar != null && !ixVar.d) {
            mediaController.N0 = true;
            ixVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !fo.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // zhc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.M0(this.b, this.c, this.d, z, i);
    }

    @Override // zhc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.q0().S2 == null) {
            return false;
        }
        PhotoViewer.q0().T2 = surfaceTexture;
        return true;
    }

    @Override // zhc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        ix ixVar = mediaController.M0;
        if (ixVar != null) {
            ixVar.a(f2, 0);
        }
    }

    @Override // zhc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // zhc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // zhc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // zhc
    public final void onRenderedFirstFrame(tj tjVar) {
    }
}

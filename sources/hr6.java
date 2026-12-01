// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hr6 implements mkc {
    public final /* synthetic */ int a;
    public final /* synthetic */ a87 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public hr6(MediaController mediaController, int i, a87 a87Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = a87Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // mkc
    public final void onError(okc okcVar, Exception exc) {
        ae4.g(exc, true);
    }

    @Override // mkc
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        MediaController mediaController = this.e;
        mediaController.E();
        hx hxVar = mediaController.M0;
        if (hxVar != null && !hxVar.d) {
            mediaController.N0 = true;
            hxVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !fo.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // mkc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.L0(this.b, this.c, this.d, z, i);
    }

    @Override // mkc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // mkc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        hx hxVar = mediaController.M0;
        if (hxVar != null) {
            hxVar.a(f2, 0);
        }
    }

    @Override // mkc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // mkc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // mkc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // mkc
    public final void onRenderedFirstFrame(tj tjVar) {
    }
}

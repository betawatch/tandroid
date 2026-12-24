// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lv6 implements atc {
    public final /* synthetic */ int a;
    public final /* synthetic */ fc7 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public lv6(MediaController mediaController, int i, fc7 fc7Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = fc7Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // atc
    public final void onError(ctc ctcVar, Exception exc) {
        zf4.g(exc, true);
    }

    @Override // atc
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

    @Override // atc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.F0(this.b, this.c, this.d, z, i);
    }

    @Override // atc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.D0() || PhotoViewer.s0().S2 == null) {
            return false;
        }
        PhotoViewer.s0().T2 = surfaceTexture;
        return true;
    }

    @Override // atc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        gy gyVar = mediaController.M0;
        if (gyVar != null) {
            gyVar.a(f2, 0);
        }
    }

    @Override // atc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // atc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // atc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // atc
    public final void onRenderedFirstFrame(ok okVar) {
    }
}

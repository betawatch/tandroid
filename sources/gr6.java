// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gr6 implements pkc {
    public final /* synthetic */ int a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public gr6(MediaController mediaController, int i, z77 z77Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = z77Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // pkc
    public final void onError(rkc rkcVar, Exception exc) {
        zd4.g(exc, true);
    }

    @Override // pkc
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

    @Override // pkc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.L0(this.b, this.c, this.d, z, i);
    }

    @Override // pkc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // pkc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        hx hxVar = mediaController.M0;
        if (hxVar != null) {
            hxVar.a(f2, 0);
        }
    }

    @Override // pkc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // pkc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // pkc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // pkc
    public final void onRenderedFirstFrame(tj tjVar) {
    }
}

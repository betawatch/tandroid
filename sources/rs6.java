// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rs6 implements gnc {
    public final /* synthetic */ int a;
    public final /* synthetic */ k97 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public rs6(MediaController mediaController, int i, k97 k97Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = k97Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // gnc
    public final void onError(inc incVar, Exception exc) {
        if4.g(exc, true);
    }

    @Override // gnc
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        MediaController mediaController = this.e;
        mediaController.E();
        ay ayVar = mediaController.M0;
        if (ayVar != null && !ayVar.d) {
            mediaController.N0 = true;
            ayVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !yo.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // gnc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.L0(this.b, this.c, this.d, z, i);
    }

    @Override // gnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // gnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        ay ayVar = mediaController.M0;
        if (ayVar != null) {
            ayVar.a(f2, 0);
        }
    }

    @Override // gnc
    public final void onSeekFinished(ik ikVar) {
    }

    @Override // gnc
    public final void onSeekStarted(ik ikVar) {
    }

    @Override // gnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // gnc
    public final void onRenderedFirstFrame(ik ikVar) {
    }
}

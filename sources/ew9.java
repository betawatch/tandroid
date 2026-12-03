// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ew9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ nw9 a;

    public ew9(nw9 nw9Var) {
        this.a = nw9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        nw9 nw9Var = this.a;
        nw9Var.r0 = surface;
        nw9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        nw9 nw9Var = this.a;
        Surface surface = nw9Var.r0;
        nw9Var.r0 = null;
        be6 be6Var = new be6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!nw9Var.s0 || sharedInstance == null) {
            nw9Var.s0 = false;
            be6Var.run();
        } else {
            nw9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, be6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        nw9 nw9Var = this.a;
        if (nw9Var.u0) {
            return;
        }
        nw9Var.u0 = true;
        ol.r(nw9Var.M0);
        nw9Var.w.setVisibility(8);
        nw9Var.x.setVisibility(8);
        nw9Var.p();
        nw9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

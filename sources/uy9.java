// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uy9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ dz9 a;

    public uy9(dz9 dz9Var) {
        this.a = dz9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        dz9 dz9Var = this.a;
        dz9Var.r0 = surface;
        dz9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        dz9 dz9Var = this.a;
        Surface surface = dz9Var.r0;
        dz9Var.r0 = null;
        xf6 xf6Var = new xf6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!dz9Var.s0 || sharedInstance == null) {
            dz9Var.s0 = false;
            xf6Var.run();
        } else {
            dz9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, xf6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        dz9 dz9Var = this.a;
        if (dz9Var.u0) {
            return;
        }
        dz9Var.u0 = true;
        bm.r(dz9Var.M0);
        dz9Var.w.setVisibility(8);
        dz9Var.x.setVisibility(8);
        dz9Var.p();
        dz9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

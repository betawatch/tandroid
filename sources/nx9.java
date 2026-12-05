// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nx9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ wx9 a;

    public nx9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        wx9 wx9Var = this.a;
        wx9Var.r0 = surface;
        wx9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        wx9 wx9Var = this.a;
        Surface surface = wx9Var.r0;
        wx9Var.r0 = null;
        ne6 ne6Var = new ne6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!wx9Var.s0 || sharedInstance == null) {
            wx9Var.s0 = false;
            ne6Var.run();
        } else {
            wx9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, ne6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        wx9 wx9Var = this.a;
        if (wx9Var.u0) {
            return;
        }
        wx9Var.u0 = true;
        pl.r(wx9Var.M0);
        wx9Var.w.setVisibility(8);
        wx9Var.x.setVisibility(8);
        wx9Var.p();
        wx9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

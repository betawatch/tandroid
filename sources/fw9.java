// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fw9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ ow9 a;

    public fw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        ow9 ow9Var = this.a;
        ow9Var.r0 = surface;
        ow9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ow9 ow9Var = this.a;
        Surface surface = ow9Var.r0;
        ow9Var.r0 = null;
        ce6 ce6Var = new ce6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!ow9Var.s0 || sharedInstance == null) {
            ow9Var.s0 = false;
            ce6Var.run();
        } else {
            ow9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, ce6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ow9 ow9Var = this.a;
        if (ow9Var.u0) {
            return;
        }
        ow9Var.u0 = true;
        ol.r(ow9Var.M0);
        ow9Var.w.setVisibility(8);
        ow9Var.x.setVisibility(8);
        ow9Var.p();
        ow9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

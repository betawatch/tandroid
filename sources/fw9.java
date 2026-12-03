// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        de6 de6Var = new de6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!ow9Var.s0 || sharedInstance == null) {
            ow9Var.s0 = false;
            de6Var.run();
        } else {
            ow9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, de6Var);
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
        pl.r(ow9Var.M0);
        ow9Var.w.setVisibility(8);
        ow9Var.x.setVisibility(8);
        ow9Var.p();
        ow9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

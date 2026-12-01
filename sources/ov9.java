// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ov9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ xv9 a;

    public ov9(xv9 xv9Var) {
        this.a = xv9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        xv9 xv9Var = this.a;
        xv9Var.r0 = surface;
        xv9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        xv9 xv9Var = this.a;
        Surface surface = xv9Var.r0;
        xv9Var.r0 = null;
        id6 id6Var = new id6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!xv9Var.s0 || sharedInstance == null) {
            xv9Var.s0 = false;
            id6Var.run();
        } else {
            xv9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, id6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        xv9 xv9Var = this.a;
        if (xv9Var.u0) {
            return;
        }
        xv9Var.u0 = true;
        gl.r(xv9Var.M0);
        xv9Var.w.setVisibility(8);
        xv9Var.x.setVisibility(8);
        xv9Var.p();
        xv9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

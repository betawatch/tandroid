// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pv9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ yv9 a;

    public pv9(yv9 yv9Var) {
        this.a = yv9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        yv9 yv9Var = this.a;
        yv9Var.r0 = surface;
        yv9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        yv9 yv9Var = this.a;
        Surface surface = yv9Var.r0;
        yv9Var.r0 = null;
        hd6 hd6Var = new hd6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!yv9Var.s0 || sharedInstance == null) {
            yv9Var.s0 = false;
            hd6Var.run();
        } else {
            yv9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, hd6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        yv9 yv9Var = this.a;
        if (yv9Var.u0) {
            return;
        }
        yv9Var.u0 = true;
        gl.r(yv9Var.M0);
        yv9Var.w.setVisibility(8);
        yv9Var.x.setVisibility(8);
        yv9Var.p();
        yv9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mu9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ vu9 a;

    public mu9(vu9 vu9Var) {
        this.a = vu9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        vu9 vu9Var = this.a;
        vu9Var.r0 = surface;
        vu9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        vu9 vu9Var = this.a;
        Surface surface = vu9Var.r0;
        vu9Var.r0 = null;
        kc6 kc6Var = new kc6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!vu9Var.s0 || sharedInstance == null) {
            vu9Var.s0 = false;
            kc6Var.run();
        } else {
            vu9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, kc6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        vu9 vu9Var = this.a;
        if (vu9Var.u0) {
            return;
        }
        vu9Var.u0 = true;
        hl.r(vu9Var.M0);
        vu9Var.w.setVisibility(8);
        vu9Var.x.setVisibility(8);
        vu9Var.p();
        vu9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

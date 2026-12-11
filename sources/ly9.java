// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ly9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ uy9 a;

    public ly9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        uy9 uy9Var = this.a;
        uy9Var.r0 = surface;
        uy9Var.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        uy9 uy9Var = this.a;
        Surface surface = uy9Var.r0;
        uy9Var.r0 = null;
        wf6 wf6Var = new wf6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!uy9Var.s0 || sharedInstance == null) {
            uy9Var.s0 = false;
            wf6Var.run();
        } else {
            uy9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, wf6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        uy9 uy9Var = this.a;
        if (uy9Var.u0) {
            return;
        }
        uy9Var.u0 = true;
        am.r(uy9Var.M0);
        uy9Var.w.setVisibility(8);
        uy9Var.x.setVisibility(8);
        uy9Var.p();
        uy9Var.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

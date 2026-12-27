// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q7a implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ z7a a;

    public q7a(z7a z7aVar) {
        this.a = z7aVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        z7a z7aVar = this.a;
        z7aVar.u0 = surface;
        z7aVar.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        z7a z7aVar = this.a;
        Surface surface = z7aVar.u0;
        z7aVar.u0 = null;
        bn6 bn6Var = new bn6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!z7aVar.v0 || sharedInstance == null) {
            z7aVar.v0 = false;
            bn6Var.run();
        } else {
            z7aVar.v0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, bn6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        z7a z7aVar = this.a;
        if (z7aVar.x0) {
            return;
        }
        z7aVar.x0 = true;
        an.r(z7aVar.P0);
        z7aVar.w.setVisibility(8);
        z7aVar.x.setVisibility(8);
        z7aVar.p();
        z7aVar.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

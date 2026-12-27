// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p8a implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ y8a a;

    public p8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        y8a y8aVar = this.a;
        y8aVar.u0 = surface;
        y8aVar.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        y8a y8aVar = this.a;
        Surface surface = y8aVar.u0;
        y8aVar.u0 = null;
        dn6 dn6Var = new dn6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!y8aVar.v0 || sharedInstance == null) {
            y8aVar.v0 = false;
            dn6Var.run();
        } else {
            y8aVar.v0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, dn6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        y8a y8aVar = this.a;
        if (y8aVar.x0) {
            return;
        }
        y8aVar.x0 = true;
        an.r(y8aVar.P0);
        y8aVar.w.setVisibility(8);
        y8aVar.x.setVisibility(8);
        y8aVar.p();
        y8aVar.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

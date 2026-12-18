// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i7a implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ r7a a;

    public i7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        r7a r7aVar = this.a;
        r7aVar.u0 = surface;
        r7aVar.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        r7a r7aVar = this.a;
        Surface surface = r7aVar.u0;
        r7aVar.u0 = null;
        bm6 bm6Var = new bm6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!r7aVar.v0 || sharedInstance == null) {
            r7aVar.v0 = false;
            bm6Var.run();
        } else {
            r7aVar.v0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, bm6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        r7a r7aVar = this.a;
        if (r7aVar.x0) {
            return;
        }
        r7aVar.x0 = true;
        cm.r(r7aVar.P0);
        r7aVar.w.setVisibility(8);
        r7aVar.x.setVisibility(8);
        r7aVar.p();
        r7aVar.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

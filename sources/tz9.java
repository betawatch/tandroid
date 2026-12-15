// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tz9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ c0a a;

    public tz9(c0a c0aVar) {
        this.a = c0aVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        c0a c0aVar = this.a;
        c0aVar.r0 = surface;
        c0aVar.v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        c0a c0aVar = this.a;
        Surface surface = c0aVar.r0;
        c0aVar.r0 = null;
        ug6 ug6Var = new ug6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!c0aVar.s0 || sharedInstance == null) {
            c0aVar.s0 = false;
            ug6Var.run();
        } else {
            c0aVar.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, ug6Var);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        c0a c0aVar = this.a;
        if (c0aVar.u0) {
            return;
        }
        c0aVar.u0 = true;
        bm.r(c0aVar.M0);
        c0aVar.w.setVisibility(8);
        c0aVar.x.setVisibility(8);
        c0aVar.p();
        c0aVar.j();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

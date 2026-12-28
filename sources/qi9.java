// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qi9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ tn0 a;
    public final /* synthetic */ ui9 b;

    public qi9(ui9 ui9Var, tn0 tn0Var) {
        this.b = ui9Var;
        this.a = tn0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            ui9 ui9Var = this.b;
            if (ui9Var.d == null) {
                si9 si9Var = new si9(ui9Var, surfaceTexture, this.a);
                ui9Var.d = si9Var;
                si9Var.n = i;
                si9Var.r = i2;
                ui9Var.i();
                ui9Var.post(new pi9(this, (byte) 1));
                i68 i68Var = ui9Var.c;
                if (i68Var.v) {
                    i68Var.f.f(new g68(i68Var, i68Var.w, (byte) 0));
                    i68Var.w = null;
                    i68Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ui9 ui9Var = this.b;
        if (ui9Var.d != null && !ui9Var.H) {
            i68 i68Var = ui9Var.c;
            i68Var.f.f(new wu7(i68Var, new pi9(this, (byte) 2), (byte) 15));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ui9 ui9Var = this.b;
        si9 si9Var = ui9Var.d;
        if (si9Var == null) {
            return;
        }
        si9Var.n = i;
        si9Var.r = i2;
        ui9Var.i();
        si9 si9Var2 = ui9Var.d;
        si9Var2.postRunnable(si9Var2.x);
        ui9Var.d.postRunnable(new pi9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

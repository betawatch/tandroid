// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ae9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ tl0 a;
    public final /* synthetic */ ee9 b;

    public ae9(ee9 ee9Var, tl0 tl0Var) {
        this.b = ee9Var;
        this.a = tl0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            ee9 ee9Var = this.b;
            if (ee9Var.d == null) {
                ce9 ce9Var = new ce9(ee9Var, surfaceTexture, this.a);
                ee9Var.d = ce9Var;
                ce9Var.n = i;
                ce9Var.r = i2;
                ee9Var.i();
                ee9Var.post(new zd9(this, (byte) 1));
                r08 r08Var = ee9Var.c;
                if (r08Var.v) {
                    r08Var.f.f(new p08(r08Var, r08Var.w, (byte) 0));
                    r08Var.w = null;
                    r08Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ee9 ee9Var = this.b;
        if (ee9Var.d != null && !ee9Var.E) {
            r08 r08Var = ee9Var.c;
            r08Var.f.f(new co7(r08Var, new zd9(this, (byte) 2), (byte) 20));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ee9 ee9Var = this.b;
        ce9 ce9Var = ee9Var.d;
        if (ce9Var == null) {
            return;
        }
        ce9Var.n = i;
        ce9Var.r = i2;
        ee9Var.i();
        ce9 ce9Var2 = ee9Var.d;
        ce9Var2.postRunnable(ce9Var2.x);
        ee9Var.d.postRunnable(new zd9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

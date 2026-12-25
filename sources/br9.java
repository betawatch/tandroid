// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class br9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ so0 a;
    public final /* synthetic */ fr9 b;

    public br9(fr9 fr9Var, so0 so0Var) {
        this.b = fr9Var;
        this.a = so0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            fr9 fr9Var = this.b;
            if (fr9Var.d == null) {
                dr9 dr9Var = new dr9(fr9Var, surfaceTexture, this.a);
                fr9Var.d = dr9Var;
                dr9Var.n = i;
                dr9Var.r = i2;
                fr9Var.i();
                fr9Var.post(new ar9(this, (byte) 1));
                hd8 hd8Var = fr9Var.c;
                if (hd8Var.v) {
                    hd8Var.f.f(new fd8(hd8Var, hd8Var.w, (byte) 0));
                    hd8Var.w = null;
                    hd8Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        fr9 fr9Var = this.b;
        if (fr9Var.d != null && !fr9Var.H) {
            hd8 hd8Var = fr9Var.c;
            hd8Var.f.f(new t18(hd8Var, new ar9(this, (byte) 2), (byte) 15));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        fr9 fr9Var = this.b;
        dr9 dr9Var = fr9Var.d;
        if (dr9Var == null) {
            return;
        }
        dr9Var.n = i;
        dr9Var.r = i2;
        fr9Var.i();
        dr9 dr9Var2 = fr9Var.d;
        dr9Var2.postRunnable(dr9Var2.x);
        fr9Var.d.postRunnable(new ar9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

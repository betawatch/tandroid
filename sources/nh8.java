// default package

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nh8 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ cn0 b;
    public final /* synthetic */ rh8 c;

    public nh8(rh8 rh8Var, boolean z, cn0 cn0Var) {
        this.c = rh8Var;
        this.a = z;
        this.b = cn0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        rh8 rh8Var = this.c;
        TextureView textureView = rh8Var.j0;
        if (rh8Var.m0 != null || surfaceTexture == null) {
            return;
        }
        rj4 rj4Var = new rj4(surfaceTexture, rh8Var.D0, rh8Var.I0, rh8Var.x0, this.a, this.b, i, i2);
        rh8Var.m0 = rj4Var;
        if (!this.a) {
            rj4Var.f(rh8Var.K0, rh8Var.L0);
            rj4 rj4Var2 = rh8Var.m0;
            Matrix transform = textureView.getTransform(null);
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            hn0 hn0Var = rj4Var2.J;
            if (hn0Var != null) {
                Matrix matrix = hn0Var.v;
                transform.invert(matrix);
                float f = width;
                float f2 = height;
                matrix.preScale(f, f2);
                matrix.postScale(1.0f / f, 1.0f / f2);
                hn0Var.c(matrix);
                rj4Var2.b(false, false, false);
            }
        }
        rh8Var.m0.c(rh8Var);
        rj4 rj4Var3 = rh8Var.m0;
        rj4Var3.getClass();
        rj4Var3.postRunnable(new nj4(rj4Var3, i, i2, (byte) 1));
        rh8Var.m0.b(true, true, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        rh8 rh8Var = this.c;
        rj4 rj4Var = rh8Var.m0;
        if (rj4Var == null) {
            return true;
        }
        rj4Var.postRunnable(new pj4(rj4Var, (byte) 0));
        rh8Var.m0 = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        rh8 rh8Var = this.c;
        rj4 rj4Var = rh8Var.m0;
        if (rj4Var != null) {
            rj4Var.postRunnable(new nj4(rj4Var, i, i2, (byte) 1));
            rh8Var.m0.b(false, true, false);
            rh8Var.m0.postRunnable(new i38(this, (byte) 19));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

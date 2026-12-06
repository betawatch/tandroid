// default package

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nf8 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ wm0 b;
    public final /* synthetic */ rf8 c;

    public nf8(rf8 rf8Var, boolean z, wm0 wm0Var) {
        this.c = rf8Var;
        this.a = z;
        this.b = wm0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        rf8 rf8Var = this.c;
        TextureView textureView = rf8Var.j0;
        if (rf8Var.m0 != null || surfaceTexture == null) {
            return;
        }
        zi4 zi4Var = new zi4(surfaceTexture, rf8Var.D0, rf8Var.I0, rf8Var.x0, this.a, this.b, i, i2);
        rf8Var.m0 = zi4Var;
        if (!this.a) {
            zi4Var.f(rf8Var.K0, rf8Var.L0);
            zi4 zi4Var2 = rf8Var.m0;
            Matrix transform = textureView.getTransform(null);
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            bn0 bn0Var = zi4Var2.J;
            if (bn0Var != null) {
                Matrix matrix = bn0Var.v;
                transform.invert(matrix);
                float f = width;
                float f2 = height;
                matrix.preScale(f, f2);
                matrix.postScale(1.0f / f, 1.0f / f2);
                bn0Var.c(matrix);
                zi4Var2.b(false, false, false);
            }
        }
        rf8Var.m0.c(rf8Var);
        zi4 zi4Var3 = rf8Var.m0;
        zi4Var3.getClass();
        zi4Var3.postRunnable(new wi4(zi4Var3, i, i2, (byte) 1));
        rf8Var.m0.b(true, true, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        rf8 rf8Var = this.c;
        zi4 zi4Var = rf8Var.m0;
        if (zi4Var == null) {
            return true;
        }
        zi4Var.postRunnable(new xi4(zi4Var, (byte) 0));
        rf8Var.m0 = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        rf8 rf8Var = this.c;
        zi4 zi4Var = rf8Var.m0;
        if (zi4Var != null) {
            zi4Var.postRunnable(new wi4(zi4Var, i, i2, (byte) 1));
            rf8Var.m0.b(false, true, false);
            rf8Var.m0.postRunnable(new k58(this, (byte) 15));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

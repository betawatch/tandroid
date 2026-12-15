// default package

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kh8 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ cn0 b;
    public final /* synthetic */ oh8 c;

    public kh8(oh8 oh8Var, boolean z, cn0 cn0Var) {
        this.c = oh8Var;
        this.a = z;
        this.b = cn0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        oh8 oh8Var = this.c;
        TextureView textureView = oh8Var.j0;
        if (oh8Var.m0 != null || surfaceTexture == null) {
            return;
        }
        pj4 pj4Var = new pj4(surfaceTexture, oh8Var.D0, oh8Var.I0, oh8Var.x0, this.a, this.b, i, i2);
        oh8Var.m0 = pj4Var;
        if (!this.a) {
            pj4Var.f(oh8Var.K0, oh8Var.L0);
            pj4 pj4Var2 = oh8Var.m0;
            Matrix transform = textureView.getTransform(null);
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            hn0 hn0Var = pj4Var2.J;
            if (hn0Var != null) {
                Matrix matrix = hn0Var.v;
                transform.invert(matrix);
                float f = width;
                float f2 = height;
                matrix.preScale(f, f2);
                matrix.postScale(1.0f / f, 1.0f / f2);
                hn0Var.c(matrix);
                pj4Var2.b(false, false, false);
            }
        }
        oh8Var.m0.c(oh8Var);
        pj4 pj4Var3 = oh8Var.m0;
        pj4Var3.getClass();
        pj4Var3.postRunnable(new lj4(pj4Var3, i, i2, (byte) 1));
        oh8Var.m0.b(true, true, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        oh8 oh8Var = this.c;
        pj4 pj4Var = oh8Var.m0;
        if (pj4Var == null) {
            return true;
        }
        pj4Var.postRunnable(new nj4(pj4Var, (byte) 0));
        oh8Var.m0 = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        oh8 oh8Var = this.c;
        pj4 pj4Var = oh8Var.m0;
        if (pj4Var != null) {
            pj4Var.postRunnable(new lj4(pj4Var, i, i2, (byte) 1));
            oh8Var.m0.b(false, true, false);
            oh8Var.m0.postRunnable(new e38(this, (byte) 19));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

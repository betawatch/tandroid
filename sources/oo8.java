// default package

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oo8 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ po0 b;
    public final /* synthetic */ so8 c;

    public oo8(so8 so8Var, boolean z, po0 po0Var) {
        this.c = so8Var;
        this.a = z;
        this.b = po0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        so8 so8Var = this.c;
        TextureView textureView = so8Var.m0;
        if (so8Var.p0 != null || surfaceTexture == null) {
            return;
        }
        co4 co4Var = new co4(surfaceTexture, so8Var.G0, so8Var.L0, so8Var.A0, this.a, this.b, i, i2);
        so8Var.p0 = co4Var;
        if (!this.a) {
            co4Var.f(so8Var.N0, so8Var.O0);
            co4 co4Var2 = so8Var.p0;
            Matrix transform = textureView.getTransform(null);
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            uo0 uo0Var = co4Var2.M;
            if (uo0Var != null) {
                Matrix matrix = uo0Var.v;
                transform.invert(matrix);
                float f = width;
                float f2 = height;
                matrix.preScale(f, f2);
                matrix.postScale(1.0f / f, 1.0f / f2);
                uo0Var.c(matrix);
                co4Var2.b(false, false, false);
            }
        }
        so8Var.p0.c(so8Var);
        co4 co4Var3 = so8Var.p0;
        co4Var3.getClass();
        co4Var3.postRunnable(new zn4(co4Var3, i, i2, (byte) 1));
        so8Var.p0.b(true, true, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        so8 so8Var = this.c;
        co4 co4Var = so8Var.p0;
        if (co4Var == null) {
            return true;
        }
        co4Var.postRunnable(new ao4(co4Var, (byte) 0));
        so8Var.p0 = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        so8 so8Var = this.c;
        co4 co4Var = so8Var.p0;
        if (co4Var != null) {
            co4Var.postRunnable(new zn4(co4Var, i, i2, (byte) 1));
            so8Var.p0.b(false, true, false);
            so8Var.p0.postRunnable(new e28(this, (byte) 27));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

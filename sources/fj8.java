// default package

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fj8 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ an0 b;
    public final /* synthetic */ jj8 c;

    public fj8(jj8 jj8Var, boolean z, an0 an0Var) {
        this.c = jj8Var;
        this.a = z;
        this.b = an0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        jj8 jj8Var = this.c;
        TextureView textureView = jj8Var.j0;
        if (jj8Var.m0 != null || surfaceTexture == null) {
            return;
        }
        oj4 oj4Var = new oj4(surfaceTexture, jj8Var.D0, jj8Var.I0, jj8Var.x0, this.a, this.b, i, i2);
        jj8Var.m0 = oj4Var;
        if (!this.a) {
            oj4Var.f(jj8Var.K0, jj8Var.L0);
            oj4 oj4Var2 = jj8Var.m0;
            Matrix transform = textureView.getTransform(null);
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            fn0 fn0Var = oj4Var2.J;
            if (fn0Var != null) {
                Matrix matrix = fn0Var.v;
                transform.invert(matrix);
                float f = width;
                float f2 = height;
                matrix.preScale(f, f2);
                matrix.postScale(1.0f / f, 1.0f / f2);
                fn0Var.c(matrix);
                oj4Var2.b(false, false, false);
            }
        }
        jj8Var.m0.c(jj8Var);
        oj4 oj4Var3 = jj8Var.m0;
        oj4Var3.getClass();
        oj4Var3.postRunnable(new lj4(oj4Var3, i, i2, (byte) 1));
        jj8Var.m0.b(true, true, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        jj8 jj8Var = this.c;
        oj4 oj4Var = jj8Var.m0;
        if (oj4Var == null) {
            return true;
        }
        oj4Var.postRunnable(new mj4(oj4Var, (byte) 0));
        jj8Var.m0 = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        jj8 jj8Var = this.c;
        oj4 oj4Var = jj8Var.m0;
        if (oj4Var != null) {
            oj4Var.postRunnable(new lj4(oj4Var, i, i2, (byte) 1));
            jj8Var.m0.b(false, true, false);
            jj8Var.m0.postRunnable(new a58(this, (byte) 19));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

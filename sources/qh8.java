// default package

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qh8 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ cn0 b;
    public final /* synthetic */ uh8 c;

    public qh8(uh8 uh8Var, boolean z, cn0 cn0Var) {
        this.c = uh8Var;
        this.a = z;
        this.b = cn0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        uh8 uh8Var = this.c;
        TextureView textureView = uh8Var.j0;
        if (uh8Var.m0 != null || surfaceTexture == null) {
            return;
        }
        sj4 sj4Var = new sj4(surfaceTexture, uh8Var.D0, uh8Var.I0, uh8Var.x0, this.a, this.b, i, i2);
        uh8Var.m0 = sj4Var;
        if (!this.a) {
            sj4Var.f(uh8Var.K0, uh8Var.L0);
            sj4 sj4Var2 = uh8Var.m0;
            Matrix transform = textureView.getTransform(null);
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            hn0 hn0Var = sj4Var2.J;
            if (hn0Var != null) {
                Matrix matrix = hn0Var.v;
                transform.invert(matrix);
                float f = width;
                float f2 = height;
                matrix.preScale(f, f2);
                matrix.postScale(1.0f / f, 1.0f / f2);
                hn0Var.c(matrix);
                sj4Var2.b(false, false, false);
            }
        }
        uh8Var.m0.c(uh8Var);
        sj4 sj4Var3 = uh8Var.m0;
        sj4Var3.getClass();
        sj4Var3.postRunnable(new oj4(sj4Var3, i, i2, (byte) 1));
        uh8Var.m0.b(true, true, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        uh8 uh8Var = this.c;
        sj4 sj4Var = uh8Var.m0;
        if (sj4Var == null) {
            return true;
        }
        sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
        uh8Var.m0 = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        uh8 uh8Var = this.c;
        sj4 sj4Var = uh8Var.m0;
        if (sj4Var != null) {
            sj4Var.postRunnable(new oj4(sj4Var, i, i2, (byte) 1));
            uh8Var.m0.b(false, true, false);
            uh8Var.m0.postRunnable(new j28(this, (byte) 20));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

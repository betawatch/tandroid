// default package

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kb8 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ kn0 b;
    public final /* synthetic */ ob8 c;

    public kb8(ob8 ob8Var, boolean z, kn0 kn0Var) {
        this.c = ob8Var;
        this.a = z;
        this.b = kn0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ob8 ob8Var = this.c;
        TextureView textureView = ob8Var.m0;
        if (ob8Var.p0 != null || surfaceTexture == null) {
            return;
        }
        jg4 jg4Var = new jg4(surfaceTexture, ob8Var.G0, ob8Var.L0, ob8Var.A0, this.a, this.b, i, i2);
        ob8Var.p0 = jg4Var;
        if (!this.a) {
            jg4Var.f(ob8Var.N0, ob8Var.O0);
            jg4 jg4Var2 = ob8Var.p0;
            Matrix transform = textureView.getTransform(null);
            int width = textureView.getWidth();
            int height = textureView.getHeight();
            pn0 pn0Var = jg4Var2.M;
            if (pn0Var != null) {
                Matrix matrix = pn0Var.v;
                transform.invert(matrix);
                float f = width;
                float f2 = height;
                matrix.preScale(f, f2);
                matrix.postScale(1.0f / f, 1.0f / f2);
                pn0Var.c(matrix);
                jg4Var2.b(false, false, false);
            }
        }
        ob8Var.p0.c(ob8Var);
        jg4 jg4Var3 = ob8Var.p0;
        jg4Var3.getClass();
        jg4Var3.postRunnable(new gg4(jg4Var3, i, i2, (byte) 1));
        ob8Var.p0.b(true, true, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ob8 ob8Var = this.c;
        jg4 jg4Var = ob8Var.p0;
        if (jg4Var == null) {
            return true;
        }
        jg4Var.postRunnable(new hg4(jg4Var, (byte) 0));
        ob8Var.p0 = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ob8 ob8Var = this.c;
        jg4 jg4Var = ob8Var.p0;
        if (jg4Var != null) {
            jg4Var.postRunnable(new gg4(jg4Var, i, i2, (byte) 1));
            ob8Var.p0.b(false, true, false);
            ob8Var.p0.postRunnable(new xp7(this, (byte) 27));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

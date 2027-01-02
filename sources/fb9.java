// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fb9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ kn0 a;
    public final /* synthetic */ jb9 b;

    public fb9(jb9 jb9Var, kn0 kn0Var) {
        this.b = jb9Var;
        this.a = kn0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            jb9 jb9Var = this.b;
            if (jb9Var.d == null) {
                hb9 hb9Var = new hb9(jb9Var, surfaceTexture, this.a);
                jb9Var.d = hb9Var;
                hb9Var.n = i;
                hb9Var.r = i2;
                jb9Var.i();
                jb9Var.post(new eb9(this, (byte) 1));
                a18 a18Var = jb9Var.c;
                if (a18Var.v) {
                    a18Var.f.f(new y08(a18Var, a18Var.w, (byte) 0));
                    a18Var.w = null;
                    a18Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        jb9 jb9Var = this.b;
        if (jb9Var.d != null && !jb9Var.H) {
            a18 a18Var = jb9Var.c;
            a18Var.f.f(new qo7(a18Var, new eb9(this, (byte) 2), (byte) 20));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        jb9 jb9Var = this.b;
        hb9 hb9Var = jb9Var.d;
        if (hb9Var == null) {
            return;
        }
        hb9Var.n = i;
        hb9Var.r = i2;
        jb9Var.i();
        hb9 hb9Var2 = jb9Var.d;
        hb9Var2.postRunnable(hb9Var2.x);
        jb9Var.d.postRunnable(new eb9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

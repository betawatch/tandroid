// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lh9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ wm0 a;
    public final /* synthetic */ ph9 b;

    public lh9(ph9 ph9Var, wm0 wm0Var) {
        this.b = ph9Var;
        this.a = wm0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            ph9 ph9Var = this.b;
            if (ph9Var.d == null) {
                nh9 nh9Var = new nh9(ph9Var, surfaceTexture, this.a);
                ph9Var.d = nh9Var;
                nh9Var.n = i;
                nh9Var.r = i2;
                ph9Var.i();
                ph9Var.post(new kh9(this, (byte) 1));
                a48 a48Var = ph9Var.c;
                if (a48Var.v) {
                    a48Var.f.f(new y38(a48Var, a48Var.w, (byte) 0));
                    a48Var.w = null;
                    a48Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ph9 ph9Var = this.b;
        if (ph9Var.d != null && !ph9Var.E) {
            a48 a48Var = ph9Var.c;
            a48Var.f.f(new sj7(a48Var, new kh9(this, (byte) 2), (byte) 29));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ph9 ph9Var = this.b;
        nh9 nh9Var = ph9Var.d;
        if (nh9Var == null) {
            return;
        }
        nh9Var.n = i;
        nh9Var.r = i2;
        ph9Var.i();
        nh9 nh9Var2 = ph9Var.d;
        nh9Var2.postRunnable(nh9Var2.x);
        ph9Var.d.postRunnable(new kh9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

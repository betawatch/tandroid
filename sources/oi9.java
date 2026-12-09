// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oi9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ bn0 a;
    public final /* synthetic */ si9 b;

    public oi9(si9 si9Var, bn0 bn0Var) {
        this.b = si9Var;
        this.a = bn0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            si9 si9Var = this.b;
            if (si9Var.d == null) {
                qi9 qi9Var = new qi9(si9Var, surfaceTexture, this.a);
                si9Var.d = qi9Var;
                qi9Var.n = i;
                qi9Var.r = i2;
                si9Var.i();
                si9Var.post(new ni9(this, (byte) 1));
                i58 i58Var = si9Var.c;
                if (i58Var.v) {
                    i58Var.f.f(new g58(i58Var, i58Var.w, (byte) 0));
                    i58Var.w = null;
                    i58Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        si9 si9Var = this.b;
        if (si9Var.d != null && !si9Var.E) {
            i58 i58Var = si9Var.c;
            byte b = 2;
            i58Var.f.f(new y38(i58Var, new ni9(this, b), b));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        si9 si9Var = this.b;
        qi9 qi9Var = si9Var.d;
        if (qi9Var == null) {
            return;
        }
        qi9Var.n = i;
        qi9Var.r = i2;
        si9Var.i();
        qi9 qi9Var2 = si9Var.d;
        qi9Var2.postRunnable(qi9Var2.x);
        si9Var.d.postRunnable(new ni9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

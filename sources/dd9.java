// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dd9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ tm0 a;
    public final /* synthetic */ hd9 b;

    public dd9(hd9 hd9Var, tm0 tm0Var) {
        this.b = hd9Var;
        this.a = tm0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            hd9 hd9Var = this.b;
            if (hd9Var.d == null) {
                fd9 fd9Var = new fd9(hd9Var, surfaceTexture, this.a);
                hd9Var.d = fd9Var;
                fd9Var.n = i;
                fd9Var.r = i2;
                hd9Var.i();
                hd9Var.post(new cd9(this, (byte) 1));
                wz7 wz7Var = hd9Var.c;
                if (wz7Var.v) {
                    wz7Var.f.f(new uz7(wz7Var, wz7Var.w, (byte) 0));
                    wz7Var.w = null;
                    wz7Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        hd9 hd9Var = this.b;
        if (hd9Var.d != null && !hd9Var.E) {
            wz7 wz7Var = hd9Var.c;
            wz7Var.f.f(new vn7(wz7Var, new cd9(this, (byte) 2), (byte) 16));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        hd9 hd9Var = this.b;
        fd9 fd9Var = hd9Var.d;
        if (fd9Var == null) {
            return;
        }
        fd9Var.n = i;
        fd9Var.r = i2;
        hd9Var.i();
        fd9 fd9Var2 = hd9Var.d;
        fd9Var2.postRunnable(fd9Var2.x);
        hd9Var.d.postRunnable(new cd9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

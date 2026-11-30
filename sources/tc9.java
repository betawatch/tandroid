// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tc9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ tl0 a;
    public final /* synthetic */ xc9 b;

    public tc9(xc9 xc9Var, tl0 tl0Var) {
        this.b = xc9Var;
        this.a = tl0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            xc9 xc9Var = this.b;
            if (xc9Var.d == null) {
                vc9 vc9Var = new vc9(xc9Var, surfaceTexture, this.a);
                xc9Var.d = vc9Var;
                vc9Var.n = i;
                vc9Var.r = i2;
                xc9Var.i();
                xc9Var.post(new sc9(this, (byte) 1));
                kz7 kz7Var = xc9Var.c;
                if (kz7Var.v) {
                    kz7Var.f.f(new iz7(kz7Var, kz7Var.w, (byte) 0));
                    kz7Var.w = null;
                    kz7Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        xc9 xc9Var = this.b;
        if (xc9Var.d != null && !xc9Var.E) {
            kz7 kz7Var = xc9Var.c;
            kz7Var.f.f(new an7(kz7Var, new sc9(this, (byte) 2), (byte) 19));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        xc9 xc9Var = this.b;
        vc9 vc9Var = xc9Var.d;
        if (vc9Var == null) {
            return;
        }
        vc9Var.n = i;
        vc9Var.r = i2;
        xc9Var.i();
        vc9 vc9Var2 = xc9Var.d;
        vc9Var2.postRunnable(vc9Var2.x);
        xc9Var.d.postRunnable(new sc9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

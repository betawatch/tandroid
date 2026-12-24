// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bs9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ to0 a;
    public final /* synthetic */ fs9 b;

    public bs9(fs9 fs9Var, to0 to0Var) {
        this.b = fs9Var;
        this.a = to0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            fs9 fs9Var = this.b;
            if (fs9Var.d == null) {
                ds9 ds9Var = new ds9(fs9Var, surfaceTexture, this.a);
                fs9Var.d = ds9Var;
                ds9Var.n = i;
                ds9Var.r = i2;
                fs9Var.i();
                fs9Var.post(new as9(this, (byte) 1));
                he8 he8Var = fs9Var.c;
                if (he8Var.v) {
                    he8Var.f.f(new fe8(he8Var, he8Var.w, (byte) 0));
                    he8Var.w = null;
                    he8Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        fs9 fs9Var = this.b;
        if (fs9Var.d != null && !fs9Var.H) {
            he8 he8Var = fs9Var.c;
            he8Var.f.f(new d28(he8Var, new as9(this, (byte) 2), (byte) 18));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        fs9 fs9Var = this.b;
        ds9 ds9Var = fs9Var.d;
        if (ds9Var == null) {
            return;
        }
        ds9Var.n = i;
        ds9Var.r = i2;
        fs9Var.i();
        ds9 ds9Var2 = fs9Var.d;
        ds9Var2.postRunnable(ds9Var2.x);
        fs9Var.d.postRunnable(new as9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

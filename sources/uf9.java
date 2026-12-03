// default package

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uf9 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ qm0 a;
    public final /* synthetic */ yf9 b;

    public uf9(yf9 yf9Var, qm0 qm0Var) {
        this.b = yf9Var;
        this.a = qm0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            yf9 yf9Var = this.b;
            if (yf9Var.d == null) {
                wf9 wf9Var = new wf9(yf9Var, surfaceTexture, this.a);
                yf9Var.d = wf9Var;
                wf9Var.n = i;
                wf9Var.r = i2;
                yf9Var.i();
                yf9Var.post(new tf9(this, (byte) 1));
                l28 l28Var = yf9Var.c;
                if (l28Var.v) {
                    l28Var.f.f(new j28(l28Var, l28Var.w, (byte) 0));
                    l28Var.w = null;
                    l28Var.v = false;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        yf9 yf9Var = this.b;
        if (yf9Var.d != null && !yf9Var.E) {
            l28 l28Var = yf9Var.c;
            l28Var.f.f(new rp7(l28Var, new tf9(this, (byte) 2), (byte) 20));
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        yf9 yf9Var = this.b;
        wf9 wf9Var = yf9Var.d;
        if (wf9Var == null) {
            return;
        }
        wf9Var.n = i;
        wf9Var.r = i2;
        yf9Var.i();
        wf9 wf9Var2 = yf9Var.d;
        wf9Var2.postRunnable(wf9Var2.x);
        yf9Var.d.postRunnable(new tf9(this, (byte) 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

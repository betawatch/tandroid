// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class id6 implements lw9, TextureView.SurfaceTextureListener {
    public final dj8 a;
    public volatile Surface b;
    public boolean c;

    public id6(dj8 dj8Var) {
        this.a = dj8Var;
        dj8Var.setSurfaceTextureListener(this);
        SurfaceTexture surfaceTexture = dj8Var.getSurfaceTexture();
        if (surfaceTexture != null) {
            this.b = new Surface(surfaceTexture);
        }
    }

    @Override // lw9
    public final boolean b() {
        return true;
    }

    public final void c(SurfaceTexture surfaceTexture) {
        if (this.c) {
            if (surfaceTexture != null) {
                ev9.I(this, new f96(surfaceTexture, (byte) 5));
            }
        } else {
            this.c = true;
            Surface surface = this.b;
            this.b = null;
            ev9.I(this, new hd6(surface, surfaceTexture, (byte) 1));
        }
    }

    @Override // lw9
    public final Surface getSurface() {
        return this.b;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.c) {
            return;
        }
        this.b = new Surface(surfaceTexture);
        ev9.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if (this.c) {
            return false;
        }
        Surface surface = this.b;
        this.b = null;
        ev9.I(this, new hd6(surface, surfaceTexture, (byte) 0));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // lw9
    public final void a(int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}

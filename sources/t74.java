// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class t74 implements clc, y30, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ y74 a;

    public t74(y74 y74Var) {
        this.a = y74Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        y74 y74Var = this.a;
        sf2 sf2Var = y74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new oq1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        y74Var.q1(surface);
        y74Var.U = surface;
        y74Var.f1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        y74 y74Var = this.a;
        ArrayList arrayList = y74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((rkc) ((jkc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        sf2 sf2Var = y74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new zw3(this, surfaceTexture));
            return true;
        }
        y74Var.q1(null);
        y74Var.f1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        y74 y74Var = this.a;
        sf2 sf2Var = y74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new zs(this, surfaceTexture, i, i2));
        } else {
            y74Var.f1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        y74 y74Var = this.a;
        sf2 sf2Var = y74Var.s0;
        if (sf2Var != null) {
            sf2Var.execute(new h14(this, surfaceTexture, (byte) 9));
            return;
        }
        ArrayList arrayList = y74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rkc) ((jkc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        y74 y74Var = this.a;
        if (y74Var.W) {
            y74Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        y74 y74Var = this.a;
        if (y74Var.W) {
            y74Var.q1(null);
        }
        y74Var.f1(0, 0);
    }
}

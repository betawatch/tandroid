// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class md4 implements oke, f60, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ sd4 a;

    public md4(sd4 sd4Var) {
        this.a = sd4Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        sd4 sd4Var = this.a;
        ti2 ti2Var = sd4Var.s0;
        if (ti2Var != null) {
            ti2Var.execute(new ts1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        sd4Var.t1(surface);
        sd4Var.U = surface;
        sd4Var.g1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        sd4 sd4Var = this.a;
        ArrayList arrayList = sd4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((cke) ((gje) obj)).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        ti2 ti2Var = sd4Var.s0;
        if (ti2Var != null) {
            ti2Var.execute(new f24(this, surfaceTexture));
            return true;
        }
        sd4Var.t1(null);
        sd4Var.g1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        sd4 sd4Var = this.a;
        ti2 ti2Var = sd4Var.s0;
        if (ti2Var != null) {
            ti2Var.execute(new av(this, surfaceTexture, i, i2));
        } else {
            sd4Var.g1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        sd4 sd4Var = this.a;
        ti2 ti2Var = sd4Var.s0;
        if (ti2Var != null) {
            ti2Var.execute(new d34(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = sd4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cke) ((gje) obj)).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        sd4 sd4Var = this.a;
        if (sd4Var.W) {
            sd4Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        sd4 sd4Var = this.a;
        if (sd4Var.W) {
            sd4Var.t1(null);
        }
        sd4Var.g1(0, 0);
    }
}

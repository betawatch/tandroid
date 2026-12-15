// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m94 implements jqc, x40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ r94 a;

    public m94(r94 r94Var) {
        this.a = r94Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        r94 r94Var = this.a;
        wg2 wg2Var = r94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new ir1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        r94Var.q1(surface);
        r94Var.U = surface;
        r94Var.f1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        r94 r94Var = this.a;
        ArrayList arrayList = r94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((xpc) ((ppc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        wg2 wg2Var = r94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new wy3(this, surfaceTexture));
            return true;
        }
        r94Var.q1(null);
        r94Var.f1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        r94 r94Var = this.a;
        wg2 wg2Var = r94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au(this, surfaceTexture, i, i2));
        } else {
            r94Var.f1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        r94 r94Var = this.a;
        wg2 wg2Var = r94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new a34(this, surfaceTexture, (byte) 8));
            return;
        }
        ArrayList arrayList = r94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xpc) ((ppc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        r94 r94Var = this.a;
        if (r94Var.W) {
            r94Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        r94 r94Var = this.a;
        if (r94Var.W) {
            r94Var.q1(null);
        }
        r94Var.f1(0, 0);
    }
}

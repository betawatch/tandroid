// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j94 implements xpc, x40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ o94 a;

    public j94(o94 o94Var) {
        this.a = o94Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        o94 o94Var = this.a;
        wg2 wg2Var = o94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new ir1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        o94Var.q1(surface);
        o94Var.U = surface;
        o94Var.f1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        o94 o94Var = this.a;
        ArrayList arrayList = o94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((mpc) ((epc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        wg2 wg2Var = o94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new ty3(this, surfaceTexture));
            return true;
        }
        o94Var.q1(null);
        o94Var.f1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        o94 o94Var = this.a;
        wg2 wg2Var = o94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au(this, surfaceTexture, i, i2));
        } else {
            o94Var.f1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        o94 o94Var = this.a;
        wg2 wg2Var = o94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new x24(this, surfaceTexture, (byte) 8));
            return;
        }
        ArrayList arrayList = o94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mpc) ((epc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        o94 o94Var = this.a;
        if (o94Var.W) {
            o94Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        o94 o94Var = this.a;
        if (o94Var.W) {
            o94Var.q1(null);
        }
        o94Var.f1(0, 0);
    }
}

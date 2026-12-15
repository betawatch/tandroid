// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class l94 implements fqc, x40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ q94 a;

    public l94(q94 q94Var) {
        this.a = q94Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        q94 q94Var = this.a;
        wg2 wg2Var = q94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new ir1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        q94Var.q1(surface);
        q94Var.U = surface;
        q94Var.f1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        q94 q94Var = this.a;
        ArrayList arrayList = q94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((tpc) ((lpc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        wg2 wg2Var = q94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new vy3(this, surfaceTexture));
            return true;
        }
        q94Var.q1(null);
        q94Var.f1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        q94 q94Var = this.a;
        wg2 wg2Var = q94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au(this, surfaceTexture, i, i2));
        } else {
            q94Var.f1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        q94 q94Var = this.a;
        wg2 wg2Var = q94Var.s0;
        if (wg2Var != null) {
            wg2Var.execute(new z24(this, surfaceTexture, (byte) 8));
            return;
        }
        ArrayList arrayList = q94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tpc) ((lpc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        q94 q94Var = this.a;
        if (q94Var.W) {
            q94Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        q94 q94Var = this.a;
        if (q94Var.W) {
            q94Var.q1(null);
        }
        q94Var.f1(0, 0);
    }
}

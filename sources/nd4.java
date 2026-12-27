// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nd4 implements dme, f60, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ td4 a;

    public nd4(td4 td4Var) {
        this.a = td4Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        td4 td4Var = this.a;
        ui2 ui2Var = td4Var.s0;
        if (ui2Var != null) {
            ui2Var.execute(new us1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        td4Var.t1(surface);
        td4Var.U = surface;
        td4Var.g1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        td4 td4Var = this.a;
        ArrayList arrayList = td4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((rle) ((vke) obj)).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        ui2 ui2Var = td4Var.s0;
        if (ui2Var != null) {
            ui2Var.execute(new g24(this, surfaceTexture));
            return true;
        }
        td4Var.t1(null);
        td4Var.g1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        td4 td4Var = this.a;
        ui2 ui2Var = td4Var.s0;
        if (ui2Var != null) {
            ui2Var.execute(new av(this, surfaceTexture, i, i2));
        } else {
            td4Var.g1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        td4 td4Var = this.a;
        ui2 ui2Var = td4Var.s0;
        if (ui2Var != null) {
            ui2Var.execute(new e34(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = td4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rle) ((vke) obj)).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        td4 td4Var = this.a;
        if (td4Var.W) {
            td4Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        td4 td4Var = this.a;
        if (td4Var.W) {
            td4Var.t1(null);
        }
        td4Var.g1(0, 0);
    }
}

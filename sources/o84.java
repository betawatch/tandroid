// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class o84 implements xlc, l40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ t84 a;

    public o84(t84 t84Var) {
        this.a = t84Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        t84 t84Var = this.a;
        fg2 fg2Var = t84Var.s0;
        if (fg2Var != null) {
            fg2Var.execute(new br1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        t84Var.q1(surface);
        t84Var.U = surface;
        t84Var.f1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        t84 t84Var = this.a;
        ArrayList arrayList = t84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((mlc) ((elc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        fg2 fg2Var = t84Var.s0;
        if (fg2Var != null) {
            fg2Var.execute(new xx3(this, surfaceTexture));
            return true;
        }
        t84Var.q1(null);
        t84Var.f1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        t84 t84Var = this.a;
        fg2 fg2Var = t84Var.s0;
        if (fg2Var != null) {
            fg2Var.execute(new nt(this, surfaceTexture, i, i2));
        } else {
            t84Var.f1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        t84 t84Var = this.a;
        fg2 fg2Var = t84Var.s0;
        if (fg2Var != null) {
            fg2Var.execute(new c24(this, surfaceTexture, (byte) 9));
            return;
        }
        ArrayList arrayList = t84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mlc) ((elc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        t84 t84Var = this.a;
        if (t84Var.W) {
            t84Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        t84 t84Var = this.a;
        if (t84Var.W) {
            t84Var.q1(null);
        }
        t84Var.f1(0, 0);
    }
}

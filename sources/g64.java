// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g64 implements mof, k50, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ m64 a;

    public g64(m64 m64Var) {
        this.a = m64Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        m64 m64Var = this.a;
        ce2 ce2Var = m64Var.s0;
        if (ce2Var != null) {
            ce2Var.execute(new kq1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        m64Var.t1(surface);
        m64Var.U = surface;
        m64Var.g1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m64 m64Var = this.a;
        ArrayList arrayList = m64Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((aof) obj).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        ce2 ce2Var = m64Var.s0;
        if (ce2Var != null) {
            ce2Var.execute(new mw3(this, surfaceTexture));
            return true;
        }
        m64Var.t1(null);
        m64Var.g1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        m64 m64Var = this.a;
        ce2 ce2Var = m64Var.s0;
        if (ce2Var != null) {
            ce2Var.execute(new nu(this, surfaceTexture, i, i2));
        } else {
            m64Var.g1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        m64 m64Var = this.a;
        ce2 ce2Var = m64Var.s0;
        if (ce2Var != null) {
            ce2Var.execute(new yw3(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = m64Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((aof) obj).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        m64 m64Var = this.a;
        if (m64Var.W) {
            m64Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        m64 m64Var = this.a;
        if (m64Var.W) {
            m64Var.t1(null);
        }
        m64Var.g1(0, 0);
    }
}

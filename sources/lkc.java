// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lkc extends TextureView implements TextureView.SurfaceTextureListener {
    public mlc a;
    public mi4 b;
    public final jb9 c;
    public int d;
    public int e;
    public vdb f;
    public kkc h;
    public int n;
    public int r;
    public qm0 s;

    public lkc(mlc mlcVar, Context context) {
        super(context);
        this.c = new jb9();
        this.a = mlcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        jb9 jb9Var = this.c;
        jb9Var.a = f;
        jb9Var.b = f2;
        jb9Var.c = f3;
        jb9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        vm0 vm0Var;
        mi4 mi4Var = this.b;
        if (mi4Var == null || (vm0Var = mi4Var.J) == null) {
            return null;
        }
        synchronized (vm0Var.n) {
            if (vm0Var.q) {
                return vm0Var.p;
            }
            return null;
        }
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        if (this.b != null || surfaceTexture == null || this.a == null) {
            return;
        }
        mi4 mi4Var = new mi4(surfaceTexture, new ezb(this, (byte) 9), this.f, this.s, i, i2);
        this.b = mi4Var;
        mi4Var.f(this.n, this.r);
        mi4 mi4Var2 = this.b;
        qm0 qm0Var = this.s;
        vm0 vm0Var = mi4Var2.J;
        if (vm0Var != null) {
            qm0 qm0Var2 = vm0Var.t;
            if (qm0Var2 != null && qm0Var2.m != null) {
                qm0Var2.m = null;
            }
            vm0Var.t = qm0Var;
            if (qm0Var != null && qm0Var.m != vm0Var) {
                qm0Var.m = vm0Var;
                qm0Var.d();
            }
        }
        int i4 = this.d;
        byte b = 0;
        if (i4 != 0 && (i3 = this.e) != 0) {
            mi4 mi4Var3 = this.b;
            mi4Var3.getClass();
            mi4Var3.postRunnable(new ii4(mi4Var3, i4, i3, b));
        }
        this.b.b(true, true, false);
        kkc kkcVar = this.h;
        if (kkcVar != null) {
            kkcVar.a(this.b);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        mi4 mi4Var = this.b;
        if (mi4Var == null) {
            return true;
        }
        mi4Var.postRunnable(new ki4(mi4Var, (byte) 0));
        this.b = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        mi4 mi4Var = this.b;
        if (mi4Var != null) {
            mi4Var.postRunnable(new ii4(mi4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new dyb(this, (byte) 17));
        }
    }

    public void setDelegate(kkc kkcVar) {
        this.h = kkcVar;
        mi4 mi4Var = this.b;
        if (mi4Var != null) {
            if (kkcVar == null) {
                mi4Var.c(null);
            } else {
                kkcVar.a(mi4Var);
            }
        }
    }

    public void setHDRInfo(vdb vdbVar) {
        this.f = vdbVar;
        mi4 mi4Var = this.b;
        if (mi4Var != null) {
            mi4Var.postRunnable(new ji4(mi4Var, vdbVar, (byte) 0));
        }
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        mi4 mi4Var = this.b;
        if (mi4Var != null) {
            int width = getWidth();
            int height = getHeight();
            vm0 vm0Var = mi4Var.J;
            if (vm0Var != null) {
                Matrix matrix2 = vm0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                vm0Var.c(matrix2);
                mi4Var.b(false, false, false);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}

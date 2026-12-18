// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qq8 implements q7, wt8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ qq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // wt8
    public final boolean A() {
        return this.a.f4.rewinding;
    }

    @Override // wt8
    public final void C(Rect rect) {
        ls8 ls8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.d9;
        if (!photoViewer.e9 || (ls8Var = photoViewer.i0) == null || !ls8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.i0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // wt8
    public final View E(LaunchActivity launchActivity) {
        return null;
    }

    @Override // wt8
    public final boolean I() {
        return false;
    }

    @Override // wt8
    public final View L() {
        if (b()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override // wt8
    public final boolean M() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.o9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.M3 || photoViewer2.b9 || (zVar = photoViewer2.k0) == null || zVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.E3 && photoViewer3.p4 == 0;
    }

    @Override // wt8
    public final void P(au8 au8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = true;
        if (photoViewer.H2) {
            b0d b0dVar = photoViewer.J2;
            if (b0dVar != null) {
                b0dVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(au8Var);
            }
        } else if (photoViewer.F2 != null) {
            b0d b0dVar2 = photoViewer.J2;
            if (b0dVar2 != null) {
                b0dVar2.z0(null);
            }
            cm.E2(photoViewer.F2);
            b0d b0dVar3 = photoViewer.J2;
            if (b0dVar3 != null) {
                b0dVar3.z0(au8Var);
            }
        }
        try {
            z zVar = photoViewer.k0;
            if (zVar == null || zVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // wt8
    public final int Q() {
        return 0;
    }

    @Override // wt8
    public final void T() {
        this.a.f4.cancelRewind();
    }

    @Override // q7
    public final void U() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            cm.r(photoViewer.B2);
        }
    }

    @Override // wt8
    public final int V() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getEmbedWidth();
        }
        nr8 nr8Var = photoViewer.C2;
        return (nr8Var == null || nr8Var.getAspectRatio() <= 0.0f) ? photoViewer.Y : Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
    }

    @Override // wt8
    public final void W(float f) {
        this.a.f4.setX(f);
    }

    @Override // wt8
    public final boolean X() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v2 && g() && !photoViewer.v4;
    }

    @Override // wt8
    public final boolean Y() {
        return false;
    }

    @Override // wt8
    public final rv8 Z() {
        b0d b0dVar;
        if (b() || (b0dVar = this.a.J2) == null) {
            return null;
        }
        return b0dVar.d;
    }

    @Override // wt8
    public final void a() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.e();
            return;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            b0dVar.f0();
        }
    }

    @Override // wt8
    public final boolean a0() {
        return false;
    }

    public final boolean b() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v4 && photoViewer.j0 != null;
    }

    @Override // wt8
    public final void c(long j) {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.i(j);
            return;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            b0dVar.o0(j);
        }
    }

    @Override // wt8
    public final void e0() {
        this.a.Z8 = null;
        PhotoViewer photoViewer = PhotoViewer.p9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.K();
            MediaController.x().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.o9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.b9) {
                photoViewer4.b9 = false;
                try {
                    z zVar = photoViewer4.k0;
                    if (zVar != null && zVar.getParent() == null) {
                        WindowManager windowManager = (WindowManager) this.a.H.getSystemService("window");
                        PhotoViewer photoViewer5 = this.a;
                        windowManager.addView(photoViewer5.k0, photoViewer5.h0);
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override // wt8
    public final boolean g() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.K;
        }
        b0d b0dVar = photoViewer.J2;
        return b0dVar != null && b0dVar.c0();
    }

    @Override // wt8
    public final long getDuration() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getVideoDuration();
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            return b0dVar.U();
        }
        return 0L;
    }

    @Override // wt8
    public final void h0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.M3) {
            if (PhotoViewer.o9 != null) {
                PhotoViewer.o9.A(false, true);
            }
            yr8 yr8Var = photoViewer.j0;
            if (yr8Var != null && yr8Var.f != null) {
                if (a.x) {
                    try {
                        yr8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        pj4.g(th, true);
                    }
                }
                yr8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) yr8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(yr8Var.f);
                }
                yr8Var.addView(yr8Var.f, 0, zdf.e(-1, -1, 51));
                zt8 zt8Var = yr8Var.b.Z8;
                if (zt8Var != null) {
                    zt8Var.a(new ao0((byte) 19));
                }
            }
            PhotoViewer.o9 = PhotoViewer.p9;
            PhotoViewer.p9 = null;
            if (photoViewer.j0 == null) {
                photoViewer.O3 = true;
                Bitmap bitmap = photoViewer.F3;
                if (bitmap != null) {
                    bitmap.recycle();
                    photoViewer.F3 = null;
                }
                photoViewer.I3 = true;
            }
            photoViewer.M3 = false;
            View view = photoViewer.H2 ? photoViewer.G2 : photoViewer.F2;
            if (photoViewer.j0 == null && view != null) {
                cm.E2(view);
                view.setVisibility(4);
                photoViewer.C2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.H.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    pj4.g(th2, true);
                }
            }
            if (photoViewer.j0 != null) {
                photoViewer.o6 = 0.0f;
            } else if (view != null) {
                photoViewer.E3 = true;
                yl9 t0 = photoViewer.t0(false);
                float f = t0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(t0.a);
                photoViewer.A3.setTranslationY(t0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(t0.a - photoViewer.C2.getX());
                view.setTranslationY(t0.b - photoViewer.C2.getY());
                ks8 ks8Var = photoViewer.I2;
                if (ks8Var != null) {
                    ks8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                er8 er8Var = new er8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(er8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(er8Var);
                photoViewer.A3.setClipToOutline(true);
                ks8 ks8Var2 = photoViewer.I2;
                if (ks8Var2 != null) {
                    ks8Var2.setOutlineProvider(er8Var);
                    photoViewer.I2.setClipToOutline(true);
                }
            }
            try {
                photoViewer.e = true;
                photoViewer.f = true;
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
                Activity activity = photoViewer.H;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).d1.add(photoViewer.w1);
                }
                qs8 qs8Var = photoViewer.f5;
                if (qs8Var != null && !qs8Var.s) {
                    qs8Var.a.u0(false, false);
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            if (photoViewer.H2) {
                vc4 vc4Var = photoViewer.J2.d;
                if (vc4Var != null) {
                    vc4Var.v1(null);
                }
                photoViewer.J2.y0(photoViewer.G2);
                photoViewer.G2.setVisibility(4);
                photoViewer.J3 = (byte) 2;
                photoViewer.I3 = false;
                photoViewer.i0.invalidate();
            }
            photoViewer.y3 = 4;
        }
    }

    @Override // wt8
    public final void i() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.f();
            return;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            b0dVar.g0();
        }
    }

    @Override // wt8
    public final int i0() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getEmbedHeight();
        }
        nr8 nr8Var = photoViewer.C2;
        if (nr8Var == null || nr8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.Z;
        }
        return 1000;
    }

    @Override // wt8
    public final long k() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getCurrentPosition();
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            return b0dVar.S();
        }
        return 0L;
    }

    @Override // wt8
    public final a5a o0() {
        return null;
    }

    @Override // wt8
    public final int p() {
        return 0;
    }

    @Override // wt8
    public final float p0() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getBufferedPosition();
        }
        b0d b0dVar = photoViewer.J2;
        return (b0dVar == null || b0dVar.U() <= 0) ? photoViewer.a9 : Math.max(photoViewer.a9, photoViewer.J2.J() / photoViewer.J2.U());
    }

    @Override // wt8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = false;
        try {
            z zVar = photoViewer.k0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        boolean z = photoViewer.H2;
        b0d b0dVar = photoViewer.J2;
        if (z) {
            if (b0dVar != null) {
                b0dVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (b0dVar != null) {
            b0dVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView == null || photoViewer.C2 == null) {
            return;
        }
        cm.E2(textureView);
        photoViewer.C2.addView(photoViewer.F2, 0, zdf.e(-1, -1, 17));
        b0d b0dVar2 = photoViewer.J2;
        if (b0dVar2 != null) {
            b0dVar2.z0(photoViewer.F2);
            if (bitmap == null || photoViewer.J2.c0() || photoViewer.A3 == null || photoViewer.C2 == null) {
                return;
            }
            Bitmap bitmap2 = photoViewer.F3;
            if (bitmap2 != null && bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            photoViewer.F3 = bitmap;
            photoViewer.c9 = true;
            photoViewer.A3.setScaleX(1.0f);
            photoViewer.A3.setScaleY(1.0f);
            photoViewer.A3.setTranslationX(photoViewer.C2.getX());
            photoViewer.A3.setTranslationY(photoViewer.C2.getY());
            photoViewer.A3.setImageBitmap(bitmap);
            photoViewer.A3.setVisibility(0);
        }
    }

    @Override // wt8
    public final boolean s() {
        return false;
    }

    @Override // wt8
    public final boolean t() {
        return (b() && this.a.j0.c()) ? false : true;
    }

    @Override // wt8
    public final void t0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override // wt8
    public final boolean u0() {
        return false;
    }

    @Override // q7
    public final void w() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.A1();
        }
    }

    @Override // wt8
    public final boolean x0() {
        return true;
    }

    @Override // wt8
    public final boolean y(boolean z, float f, vfa vfaVar) {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, vfaVar);
            return true;
        }
        b0d b0dVar = photoViewer.J2;
        if (b0dVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(b0dVar, z, f, photoViewer.x1, vfaVar);
        return true;
    }

    @Override // wt8
    public final boolean y0() {
        return !b() || this.a.j0.y;
    }

    @Override // wt8
    public final void G(View view) {
    }

    @Override // wt8
    public final void J(View view) {
    }

    @Override // wt8
    public final void f0(View view) {
    }

    @Override // wt8
    public final void l(View view) {
    }

    @Override // wt8
    public final void z0(int i) {
    }

    @Override // wt8
    public final void q0(int i, ArrayList arrayList) {
    }
}

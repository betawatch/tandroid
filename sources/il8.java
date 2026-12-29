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
import org.telegram.ui.w;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class il8 implements o7, mo8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ il8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // mo8
    public final void B(Rect rect) {
        bn8 bn8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.h9;
        if (!photoViewer.i9 || (bn8Var = photoViewer.i0) == null || !bn8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.i0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // mo8
    public final View C(LaunchActivity launchActivity) {
        return null;
    }

    @Override // mo8
    public final boolean E() {
        return false;
    }

    @Override // mo8
    public final View G() {
        if (a()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override // mo8
    public final boolean H() {
        w wVar;
        PhotoViewer photoViewer = PhotoViewer.s9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.M3 || photoViewer2.f9 || (wVar = photoViewer2.k0) == null || wVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.E3 && photoViewer3.p4 == 0;
    }

    @Override // mo8
    public final void I(qo8 qo8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.f9 = true;
        if (photoViewer.H2) {
            yff yffVar = photoViewer.J2;
            if (yffVar != null) {
                yffVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(qo8Var);
            }
        } else if (photoViewer.F2 != null) {
            yff yffVar2 = photoViewer.J2;
            if (yffVar2 != null) {
                yffVar2.z0(null);
            }
            nm.F2(photoViewer.F2);
            yff yffVar3 = photoViewer.J2;
            if (yffVar3 != null) {
                yffVar3.z0(qo8Var);
            }
        }
        try {
            w wVar = photoViewer.k0;
            if (wVar == null || wVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // mo8
    public final int J() {
        return 0;
    }

    @Override // mo8
    public final void K() {
        this.a.f4.cancelRewind();
    }

    @Override // mo8
    public final int L() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedWidth();
        }
        fm8 fm8Var = photoViewer.C2;
        return (fm8Var == null || fm8Var.getAspectRatio() <= 0.0f) ? photoViewer.Y : Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
    }

    @Override // mo8
    public final void N(float f) {
        this.a.f4.setX(f);
    }

    @Override // o7
    public final void O() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            nm.r(photoViewer.B2);
        }
    }

    @Override // mo8
    public final boolean P() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v2 && g() && !photoViewer.v4;
    }

    @Override // mo8
    public final boolean Q() {
        return false;
    }

    @Override // mo8
    public final hq8 S() {
        yff yffVar;
        if (a() || (yffVar = this.a.J2) == null) {
            return null;
        }
        return yffVar.d;
    }

    @Override // mo8
    public final boolean T() {
        return false;
    }

    @Override // mo8
    public final void U() {
        this.a.d9 = null;
        PhotoViewer photoViewer = PhotoViewer.t9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.L();
            MediaController.x().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.s9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.f9) {
                photoViewer4.f9 = false;
                try {
                    w wVar = photoViewer4.k0;
                    if (wVar != null && wVar.getParent() == null) {
                        WindowManager windowManager = (WindowManager) this.a.H.getSystemService("window");
                        PhotoViewer photoViewer5 = this.a;
                        windowManager.addView(photoViewer5.k0, photoViewer5.h0);
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override // mo8
    public final void Y() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.M3) {
            if (PhotoViewer.s9 != null) {
                PhotoViewer.s9.A(false, true);
            }
            pm8 pm8Var = photoViewer.j0;
            if (pm8Var != null && pm8Var.f != null) {
                if (a.x) {
                    try {
                        pm8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                }
                pm8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) pm8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(pm8Var.f);
                }
                pm8Var.addView(pm8Var.f, 0, euh.e(-1, -1, 51));
                po8 po8Var = pm8Var.b.d9;
                if (po8Var != null) {
                    po8Var.a(new ao0((byte) 20));
                }
            }
            PhotoViewer.s9 = PhotoViewer.t9;
            PhotoViewer.t9 = null;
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
                nm.F2(view);
                view.setVisibility(4);
                photoViewer.C2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.H.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    ug4.g(th2, true);
                }
            }
            if (photoViewer.j0 != null) {
                photoViewer.o6 = 0.0f;
            } else if (view != null) {
                photoViewer.E3 = true;
                ag9 v0 = photoViewer.v0(false);
                float f = v0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(v0.a);
                photoViewer.A3.setTranslationY(v0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(v0.a - photoViewer.C2.getX());
                view.setTranslationY(v0.b - photoViewer.C2.getY());
                an8 an8Var = photoViewer.I2;
                if (an8Var != null) {
                    an8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                wl8 wl8Var = new wl8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(wl8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(wl8Var);
                photoViewer.A3.setClipToOutline(true);
                an8 an8Var2 = photoViewer.I2;
                if (an8Var2 != null) {
                    an8Var2.setOutlineProvider(wl8Var);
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
                gn8 gn8Var = photoViewer.f5;
                if (gn8Var != null && !gn8Var.s) {
                    gn8Var.a.t0(false, false);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            if (photoViewer.H2) {
                fa4 fa4Var = photoViewer.J2.d;
                if (fa4Var != null) {
                    fa4Var.v1(null);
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

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v4 && photoViewer.j0 != null;
    }

    @Override // mo8
    public final int a0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedHeight();
        }
        fm8 fm8Var = photoViewer.C2;
        if (fm8Var == null || fm8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.Z;
        }
        return 1000;
    }

    @Override // mo8
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.d();
            return;
        }
        yff yffVar = photoViewer.J2;
        if (yffVar != null) {
            yffVar.f0();
        }
    }

    @Override // mo8
    public final sy9 b0() {
        return null;
    }

    @Override // mo8
    public final void d(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.h(j);
            return;
        }
        yff yffVar = photoViewer.J2;
        if (yffVar != null) {
            yffVar.o0(j);
        }
    }

    @Override // mo8
    public final float d0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getBufferedPosition();
        }
        yff yffVar = photoViewer.J2;
        return (yffVar == null || yffVar.U() <= 0) ? photoViewer.e9 : Math.max(photoViewer.e9, photoViewer.J2.J() / photoViewer.J2.U());
    }

    @Override // mo8
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.K;
        }
        yff yffVar = photoViewer.J2;
        return yffVar != null && yffVar.c0();
    }

    @Override // mo8
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getVideoDuration();
        }
        yff yffVar = photoViewer.J2;
        if (yffVar != null) {
            return yffVar.U();
        }
        return 0L;
    }

    @Override // mo8
    public final void i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.e();
            return;
        }
        yff yffVar = photoViewer.J2;
        if (yffVar != null) {
            yffVar.g0();
        }
    }

    @Override // mo8
    public final void i0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override // mo8
    public final boolean j0() {
        return false;
    }

    @Override // mo8
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getCurrentPosition();
        }
        yff yffVar = photoViewer.J2;
        if (yffVar != null) {
            return yffVar.S();
        }
        return 0L;
    }

    @Override // mo8
    public final boolean k0() {
        return true;
    }

    @Override // mo8
    public final boolean l0() {
        return !a() || this.a.j0.y;
    }

    @Override // o7
    public final void m() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }

    @Override // mo8
    public final int q() {
        return 0;
    }

    @Override // mo8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.f9 = false;
        try {
            w wVar = photoViewer.k0;
            if (wVar != null && wVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        boolean z = photoViewer.H2;
        yff yffVar = photoViewer.J2;
        if (z) {
            if (yffVar != null) {
                yffVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (yffVar != null) {
            yffVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView == null || photoViewer.C2 == null) {
            return;
        }
        nm.F2(textureView);
        photoViewer.C2.addView(photoViewer.F2, 0, euh.e(-1, -1, 17));
        yff yffVar2 = photoViewer.J2;
        if (yffVar2 != null) {
            yffVar2.z0(photoViewer.F2);
            if (bitmap == null || photoViewer.J2.c0() || photoViewer.A3 == null || photoViewer.C2 == null) {
                return;
            }
            Bitmap bitmap2 = photoViewer.F3;
            if (bitmap2 != null && bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            photoViewer.F3 = bitmap;
            photoViewer.g9 = true;
            photoViewer.A3.setScaleX(1.0f);
            photoViewer.A3.setScaleY(1.0f);
            photoViewer.A3.setTranslationX(photoViewer.C2.getX());
            photoViewer.A3.setTranslationY(photoViewer.C2.getY());
            photoViewer.A3.setImageBitmap(bitmap);
            photoViewer.A3.setVisibility(0);
        }
    }

    @Override // mo8
    public final boolean s() {
        return false;
    }

    @Override // mo8
    public final boolean u() {
        if (!a()) {
            return true;
        }
        pm8 pm8Var = this.a.j0;
        return (pm8Var.y && "inapp".equals((String) mk7.w1(pm8Var.a).r4.a1.g)) ? false : true;
    }

    @Override // mo8
    public final boolean x(boolean z, float f, e9a e9aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, e9aVar);
            return true;
        }
        yff yffVar = photoViewer.J2;
        if (yffVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(yffVar, z, f, photoViewer.x1, e9aVar);
        return true;
    }

    @Override // mo8
    public final boolean z() {
        return this.a.f4.rewinding;
    }

    @Override // mo8
    public final void D(View view) {
    }

    @Override // mo8
    public final void F(View view) {
    }

    @Override // mo8
    public final void X(View view) {
    }

    @Override // mo8
    public final void l(View view) {
    }

    @Override // mo8
    public final void m0(int i) {
    }

    @Override // mo8
    public final void g0(int i, ArrayList arrayList) {
    }
}

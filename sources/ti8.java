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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ti8 implements q7, am8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ ti8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // am8
    public final void E0(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override // am8
    public final boolean G() {
        return (a() && this.a.g0.c()) ? false : true;
    }

    @Override // am8
    public final boolean H(boolean z, float f, t6a t6aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, t6aVar);
            return true;
        }
        tnc tncVar = photoViewer.G2;
        if (tncVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(tncVar, z, f, photoViewer.u1, t6aVar);
        return true;
    }

    @Override // am8
    public final boolean H0() {
        return true;
    }

    @Override // am8
    public final boolean I() {
        return this.a.c4.rewinding;
    }

    @Override // am8
    public final boolean K0() {
        return !a() || this.a.g0.y;
    }

    @Override // am8
    public final void L(Rect rect) {
        qk8 qk8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.a9;
        if (!photoViewer.b9 || (qk8Var = photoViewer.f0) == null || !qk8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.f0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // am8
    public final View M(LaunchActivity launchActivity) {
        return null;
    }

    @Override // am8
    public final View R() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override // am8
    public final boolean S() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.J3 || photoViewer2.Y8 || (zVar = photoViewer2.h0) == null || zVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.B3 && photoViewer3.m4 == 0;
    }

    @Override // am8
    public final void T(em8 em8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = true;
        if (photoViewer.E2) {
            tnc tncVar = photoViewer.G2;
            if (tncVar != null) {
                tncVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(em8Var);
            }
        } else if (photoViewer.C2 != null) {
            tnc tncVar2 = photoViewer.G2;
            if (tncVar2 != null) {
                tncVar2.z0(null);
            }
            am.E2(photoViewer.C2);
            tnc tncVar3 = photoViewer.G2;
            if (tncVar3 != null) {
                tncVar3.z0(em8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar == null || zVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // am8
    public final int U() {
        return 0;
    }

    @Override // q7
    public final void V() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            am.r(photoViewer.y2);
        }
    }

    @Override // am8
    public final void W() {
        this.a.c4.cancelRewind();
    }

    @Override // am8
    public final int X() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        rj8 rj8Var = photoViewer.z2;
        return (rj8Var == null || rj8Var.getAspectRatio() <= 0.0f) ? photoViewer.V : Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
    }

    @Override // am8
    public final void Y(float f) {
        this.a.c4.setX(f);
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.s4 && photoViewer.g0 != null;
    }

    @Override // am8
    public final boolean a0() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.s2 && f() && !photoViewer.s4;
    }

    @Override // am8
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        tnc tncVar = photoViewer.G2;
        if (tncVar != null) {
            tncVar.f0();
        }
    }

    @Override // am8
    public final boolean b0() {
        return false;
    }

    @Override // am8
    public final void e(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        tnc tncVar = photoViewer.G2;
        if (tncVar != null) {
            tncVar.o0(j);
        }
    }

    @Override // am8
    public final un8 e0() {
        tnc tncVar;
        if (a() || (tncVar = this.a.G2) == null) {
            return null;
        }
        return tncVar.d;
    }

    @Override // am8
    public final boolean f() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        tnc tncVar = photoViewer.G2;
        return tncVar != null && tncVar.c0();
    }

    @Override // am8
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        tnc tncVar = photoViewer.G2;
        if (tncVar != null) {
            return tncVar.U();
        }
        return 0L;
    }

    @Override // am8
    public final void i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        tnc tncVar = photoViewer.G2;
        if (tncVar != null) {
            tncVar.g0();
        }
    }

    @Override // am8
    public final boolean j0() {
        return false;
    }

    @Override // am8
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        tnc tncVar = photoViewer.G2;
        if (tncVar != null) {
            return tncVar.S();
        }
        return 0L;
    }

    @Override // am8
    public final void l0() {
        this.a.W8 = null;
        PhotoViewer photoViewer = PhotoViewer.m9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
            MediaController.y().E0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.l9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.Y8) {
                photoViewer4.Y8 = false;
                try {
                    z zVar = photoViewer4.h0;
                    if (zVar != null && zVar.getParent() == null) {
                        WindowManager windowManager = (WindowManager) this.a.E.getSystemService("window");
                        PhotoViewer photoViewer5 = this.a;
                        windowManager.addView(photoViewer5.h0, photoViewer5.e0);
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override // am8
    public final int p() {
        return 0;
    }

    @Override // am8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        boolean z = photoViewer.E2;
        tnc tncVar = photoViewer.G2;
        if (z) {
            if (tncVar != null) {
                tncVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (tncVar != null) {
            tncVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView == null || photoViewer.z2 == null) {
            return;
        }
        am.E2(textureView);
        photoViewer.z2.addView(photoViewer.C2, 0, b1f.e(-1, -1, 17));
        tnc tncVar2 = photoViewer.G2;
        if (tncVar2 != null) {
            tncVar2.z0(photoViewer.C2);
            if (bitmap == null || photoViewer.G2.c0() || photoViewer.x3 == null || photoViewer.z2 == null) {
                return;
            }
            Bitmap bitmap2 = photoViewer.C3;
            if (bitmap2 != null && bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            photoViewer.C3 = bitmap;
            photoViewer.Z8 = true;
            photoViewer.x3.setScaleX(1.0f);
            photoViewer.x3.setScaleY(1.0f);
            photoViewer.x3.setTranslationX(photoViewer.z2.getX());
            photoViewer.x3.setTranslationY(photoViewer.z2.getY());
            photoViewer.x3.setImageBitmap(bitmap);
            photoViewer.x3.setVisibility(0);
        }
    }

    @Override // am8
    public final void t0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.J3) {
            if (PhotoViewer.l9 != null) {
                PhotoViewer.l9.A(false, true);
            }
            ck8 ck8Var = photoViewer.g0;
            if (ck8Var != null && ck8Var.f != null) {
                if (a.x) {
                    try {
                        ck8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        lf4.g(th, true);
                    }
                }
                ck8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) ck8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(ck8Var.f);
                }
                ck8Var.addView(ck8Var.f, 0, b1f.e(-1, -1, 51));
                dm8 dm8Var = ck8Var.b.W8;
                if (dm8Var != null) {
                    dm8Var.a(new jn0((byte) 19));
                }
            }
            PhotoViewer.l9 = PhotoViewer.m9;
            PhotoViewer.m9 = null;
            if (photoViewer.g0 == null) {
                photoViewer.L3 = true;
                Bitmap bitmap = photoViewer.C3;
                if (bitmap != null) {
                    bitmap.recycle();
                    photoViewer.C3 = null;
                }
                photoViewer.F3 = true;
            }
            photoViewer.J3 = false;
            View view = photoViewer.E2 ? photoViewer.D2 : photoViewer.C2;
            if (photoViewer.g0 == null && view != null) {
                am.E2(view);
                view.setVisibility(4);
                photoViewer.z2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.E.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    lf4.g(th2, true);
                }
            }
            if (photoViewer.g0 != null) {
                photoViewer.l6 = 0.0f;
            } else if (view != null) {
                photoViewer.B3 = true;
                vd9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                pk8 pk8Var = photoViewer.F2;
                if (pk8Var != null) {
                    pk8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                ij8 ij8Var = new ij8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ij8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(ij8Var);
                photoViewer.x3.setClipToOutline(true);
                pk8 pk8Var2 = photoViewer.F2;
                if (pk8Var2 != null) {
                    pk8Var2.setOutlineProvider(ij8Var);
                    photoViewer.F2.setClipToOutline(true);
                }
            }
            try {
                photoViewer.e = true;
                photoViewer.f = true;
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
                Activity activity = photoViewer.E;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).a1.add(photoViewer.t1);
                }
                vk8 vk8Var = photoViewer.c5;
                if (vk8Var != null && !vk8Var.s) {
                    vk8Var.a.v0(false, false);
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            if (photoViewer.E2) {
                a94 a94Var = photoViewer.G2.d;
                if (a94Var != null) {
                    a94Var.s1(null);
                }
                photoViewer.G2.y0(photoViewer.D2);
                photoViewer.D2.setVisibility(4);
                photoViewer.G3 = (byte) 2;
                photoViewer.F3 = false;
                photoViewer.f0.invalidate();
            }
            photoViewer.v3 = 4;
        }
    }

    @Override // q7
    public final void u() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override // am8
    public final int v0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        rj8 rj8Var = photoViewer.z2;
        if (rj8Var == null || rj8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.W;
        }
        return 1000;
    }

    @Override // am8
    public final float x0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        tnc tncVar = photoViewer.G2;
        return (tncVar == null || tncVar.U() <= 0) ? photoViewer.X8 : Math.max(photoViewer.X8, photoViewer.G2.N() / photoViewer.G2.U());
    }

    @Override // am8
    public final boolean z() {
        return false;
    }

    @Override // am8
    public final void L0(int i) {
    }

    @Override // am8
    public final void N(View view) {
    }

    @Override // am8
    public final void Q(View view) {
    }

    @Override // am8
    public final void l(View view) {
    }

    @Override // am8
    public final void s0(View view) {
    }

    @Override // am8
    public final void B0(int i, ArrayList arrayList) {
    }
}

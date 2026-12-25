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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class er8 implements q7, iu8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ er8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // iu8
    public final boolean A0() {
        return false;
    }

    @Override // iu8
    public final boolean B() {
        return this.a.f4.rewinding;
    }

    @Override // iu8
    public final boolean D0() {
        return true;
    }

    @Override // iu8
    public final void E(Rect rect) {
        ys8 ys8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.d9;
        if (!photoViewer.e9 || (ys8Var = photoViewer.i0) == null || !ys8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.i0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // iu8
    public final boolean E0() {
        return !b() || this.a.j0.y;
    }

    @Override // iu8
    public final View H(LaunchActivity launchActivity) {
        return null;
    }

    @Override // iu8
    public final boolean N() {
        return false;
    }

    @Override // iu8
    public final View Q() {
        if (b()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override // iu8
    public final boolean R() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.o9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.M3 || photoViewer2.b9 || (zVar = photoViewer2.k0) == null || zVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.E3 && photoViewer3.p4 == 0;
    }

    @Override // iu8
    public final void S(mu8 mu8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = true;
        if (photoViewer.H2) {
            a1d a1dVar = photoViewer.J2;
            if (a1dVar != null) {
                a1dVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(mu8Var);
            }
        } else if (photoViewer.F2 != null) {
            a1d a1dVar2 = photoViewer.J2;
            if (a1dVar2 != null) {
                a1dVar2.z0(null);
            }
            cn.F2(photoViewer.F2);
            a1d a1dVar3 = photoViewer.J2;
            if (a1dVar3 != null) {
                a1dVar3.z0(mu8Var);
            }
        }
        try {
            z zVar = photoViewer.k0;
            if (zVar == null || zVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // iu8
    public final int T() {
        return 0;
    }

    @Override // iu8
    public final void W() {
        this.a.f4.cancelRewind();
    }

    @Override // iu8
    public final int Y() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getEmbedWidth();
        }
        bs8 bs8Var = photoViewer.C2;
        return (bs8Var == null || bs8Var.getAspectRatio() <= 0.0f) ? photoViewer.Y : Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
    }

    @Override // iu8
    public final void Z(float f) {
        this.a.f4.setX(f);
    }

    @Override // iu8
    public final void a() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.e();
            return;
        }
        a1d a1dVar = photoViewer.J2;
        if (a1dVar != null) {
            a1dVar.f0();
        }
    }

    @Override // iu8
    public final boolean a0() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v2 && g() && !photoViewer.v4;
    }

    public final boolean b() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v4 && photoViewer.j0 != null;
    }

    @Override // iu8
    public final boolean b0() {
        return false;
    }

    @Override // iu8
    public final void c(long j) {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.i(j);
            return;
        }
        a1d a1dVar = photoViewer.J2;
        if (a1dVar != null) {
            a1dVar.o0(j);
        }
    }

    @Override // iu8
    public final ew8 c0() {
        a1d a1dVar;
        if (b() || (a1dVar = this.a.J2) == null) {
            return null;
        }
        return a1dVar.d;
    }

    @Override // iu8
    public final boolean d0() {
        return false;
    }

    @Override // iu8
    public final boolean g() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.K;
        }
        a1d a1dVar = photoViewer.J2;
        return a1dVar != null && a1dVar.c0();
    }

    @Override // iu8
    public final void g0() {
        this.a.Z8 = null;
        PhotoViewer photoViewer = PhotoViewer.p9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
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
                    rk4.g(e, true);
                }
            }
            this.a.C(false, false);
        }
    }

    @Override // iu8
    public final long getDuration() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getVideoDuration();
        }
        a1d a1dVar = photoViewer.J2;
        if (a1dVar != null) {
            return a1dVar.U();
        }
        return 0L;
    }

    @Override // iu8
    public final void i() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.f();
            return;
        }
        a1d a1dVar = photoViewer.J2;
        if (a1dVar != null) {
            a1dVar.g0();
        }
    }

    @Override // iu8
    public final long k() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getCurrentPosition();
        }
        a1d a1dVar = photoViewer.J2;
        if (a1dVar != null) {
            return a1dVar.S();
        }
        return 0L;
    }

    @Override // iu8
    public final void n0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.M3) {
            if (PhotoViewer.o9 != null) {
                PhotoViewer.o9.C(false, true);
            }
            ls8 ls8Var = photoViewer.j0;
            if (ls8Var != null && ls8Var.f != null) {
                if (a.x) {
                    try {
                        ls8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        rk4.g(th, true);
                    }
                }
                ls8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) ls8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(ls8Var.f);
                }
                ls8Var.addView(ls8Var.f, 0, eff.e(-1, -1, 51));
                lu8 lu8Var = ls8Var.b.Z8;
                if (lu8Var != null) {
                    lu8Var.a(new zo0((byte) 19));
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
                cn.F2(view);
                view.setVisibility(4);
                photoViewer.C2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.H.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    rk4.g(th2, true);
                }
            }
            if (photoViewer.j0 != null) {
                photoViewer.o6 = 0.0f;
            } else if (view != null) {
                photoViewer.E3 = true;
                sm9 v0 = photoViewer.v0(false);
                float f = v0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(v0.a);
                photoViewer.A3.setTranslationY(v0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(v0.a - photoViewer.C2.getX());
                view.setTranslationY(v0.b - photoViewer.C2.getY());
                xs8 xs8Var = photoViewer.I2;
                if (xs8Var != null) {
                    xs8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                sr8 sr8Var = new sr8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(sr8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(sr8Var);
                photoViewer.A3.setClipToOutline(true);
                xs8 xs8Var2 = photoViewer.I2;
                if (xs8Var2 != null) {
                    xs8Var2.setOutlineProvider(sr8Var);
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
                dt8 dt8Var = photoViewer.f5;
                if (dt8Var != null && !dt8Var.s) {
                    dt8Var.a.u0(false, false);
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            if (photoViewer.H2) {
                yd4 yd4Var = photoViewer.J2.d;
                if (yd4Var != null) {
                    yd4Var.v1(null);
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

    @Override // iu8
    public final int p() {
        return 0;
    }

    @Override // q7
    public final void q() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }

    @Override // iu8
    public final int q0() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getEmbedHeight();
        }
        bs8 bs8Var = photoViewer.C2;
        if (bs8Var == null || bs8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.Z;
        }
        return 1000;
    }

    @Override // iu8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = false;
        try {
            z zVar = photoViewer.k0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        boolean z = photoViewer.H2;
        a1d a1dVar = photoViewer.J2;
        if (z) {
            if (a1dVar != null) {
                a1dVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (a1dVar != null) {
            a1dVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView == null || photoViewer.C2 == null) {
            return;
        }
        cn.F2(textureView);
        photoViewer.C2.addView(photoViewer.F2, 0, eff.e(-1, -1, 17));
        a1d a1dVar2 = photoViewer.J2;
        if (a1dVar2 != null) {
            a1dVar2.z0(photoViewer.F2);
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

    @Override // iu8
    public final boolean s() {
        return false;
    }

    @Override // iu8
    public final o5a s0() {
        return null;
    }

    @Override // q7
    public final void t() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            cn.r(photoViewer.B2);
        }
    }

    @Override // iu8
    public final float t0() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getBufferedPosition();
        }
        a1d a1dVar = photoViewer.J2;
        return (a1dVar == null || a1dVar.U() <= 0) ? photoViewer.a9 : Math.max(photoViewer.a9, photoViewer.J2.J() / photoViewer.J2.U());
    }

    @Override // iu8
    public final boolean y() {
        return (b() && this.a.j0.c()) ? false : true;
    }

    @Override // iu8
    public final boolean z(boolean z, float f, lga lgaVar) {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, lgaVar);
            return true;
        }
        a1d a1dVar = photoViewer.J2;
        if (a1dVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(a1dVar, z, f, photoViewer.x1, lgaVar);
        return true;
    }

    @Override // iu8
    public final void z0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override // iu8
    public final void F0(int i) {
    }

    @Override // iu8
    public final void I(View view) {
    }

    @Override // iu8
    public final void O(View view) {
    }

    @Override // iu8
    public final void j0(View view) {
    }

    @Override // iu8
    public final void l(View view) {
    }

    @Override // iu8
    public final void u0(int i, ArrayList arrayList) {
    }
}

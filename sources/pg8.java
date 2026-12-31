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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pg8 implements jh5, sj8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ pg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // sj8
    public final boolean B(boolean z, float f, d3a d3aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, d3aVar);
            return true;
        }
        bof bofVar = photoViewer.J2;
        if (bofVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(bofVar, z, f, photoViewer.x1, d3aVar);
        return true;
    }

    @Override // sj8
    public final boolean D() {
        return this.a.f4.rewinding;
    }

    @Override // sj8
    public final void H(Rect rect) {
        gi8 gi8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.h9;
        if (!photoViewer.i9 || (gi8Var = photoViewer.i0) == null || !gi8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.i0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // sj8
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override // sj8
    public final boolean M() {
        return false;
    }

    @Override // sj8
    public final View O() {
        if (a()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override // sj8
    public final boolean P() {
        w wVar;
        PhotoViewer photoViewer = PhotoViewer.s9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.M3 || photoViewer2.f9 || (wVar = photoViewer2.k0) == null || wVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.E3 && photoViewer3.p4 == 0;
    }

    @Override // sj8
    public final void R(wj8 wj8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.f9 = true;
        if (photoViewer.H2) {
            bof bofVar = photoViewer.J2;
            if (bofVar != null) {
                bofVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(wj8Var);
            }
        } else if (photoViewer.F2 != null) {
            bof bofVar2 = photoViewer.J2;
            if (bofVar2 != null) {
                bofVar2.z0(null);
            }
            pm.F2(photoViewer.F2);
            bof bofVar3 = photoViewer.J2;
            if (bofVar3 != null) {
                bofVar3.z0(wj8Var);
            }
        }
        try {
            w wVar = photoViewer.k0;
            if (wVar == null || wVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sj8
    public final int S() {
        return 0;
    }

    @Override // sj8
    public final void U() {
        this.a.f4.cancelRewind();
    }

    @Override // sj8
    public final int X() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedWidth();
        }
        kh8 kh8Var = photoViewer.C2;
        return (kh8Var == null || kh8Var.getAspectRatio() <= 0.0f) ? photoViewer.Y : Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
    }

    @Override // sj8
    public final void Y(float f) {
        this.a.f4.setX(f);
    }

    @Override // sj8
    public final boolean Z() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v2 && g() && !photoViewer.v4;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v4 && photoViewer.j0 != null;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = this.a;
        photoViewer.R4 = -1;
        vq5 vq5Var = photoViewer.l5;
        if (vq5Var != null) {
            vq5Var.a();
            photoViewer.l5 = null;
        }
        photoViewer.n5 = true;
        photoViewer.L1(i);
        photoViewer.n5 = false;
    }

    @Override // sj8
    public final boolean c0() {
        return false;
    }

    @Override // sj8
    public final nl8 d0() {
        bof bofVar;
        if (a() || (bofVar = this.a.J2) == null) {
            return null;
        }
        return bofVar.d;
    }

    @Override // sj8
    public final void e() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.d();
            return;
        }
        bof bofVar = photoViewer.J2;
        if (bofVar != null) {
            bofVar.f0();
        }
    }

    @Override // sj8
    public final boolean e0() {
        return false;
    }

    @Override // sj8
    public final void f(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.h(j);
            return;
        }
        bof bofVar = photoViewer.J2;
        if (bofVar != null) {
            bofVar.o0(j);
        }
    }

    @Override // sj8
    public final void f0() {
        this.a.d9 = null;
        PhotoViewer photoViewer = PhotoViewer.t9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.K();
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
                    qe4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override // sj8
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.K;
        }
        bof bofVar = photoViewer.J2;
        return bofVar != null && bofVar.c0();
    }

    @Override // sj8
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getVideoDuration();
        }
        bof bofVar = photoViewer.J2;
        if (bofVar != null) {
            return bofVar.U();
        }
        return 0L;
    }

    @Override // sj8
    public final void i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.e();
            return;
        }
        bof bofVar = photoViewer.J2;
        if (bofVar != null) {
            bofVar.g0();
        }
    }

    @Override // sj8
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getCurrentPosition();
        }
        bof bofVar = photoViewer.J2;
        if (bofVar != null) {
            return bofVar.S();
        }
        return 0L;
    }

    @Override // sj8
    public final void k0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.M3) {
            if (PhotoViewer.s9 != null) {
                PhotoViewer.s9.A(false, true);
            }
            uh8 uh8Var = photoViewer.j0;
            if (uh8Var != null && uh8Var.f != null) {
                if (a.x) {
                    try {
                        uh8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        qe4.g(th, true);
                    }
                }
                uh8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) uh8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(uh8Var.f);
                }
                uh8Var.addView(uh8Var.f, 0, g2i.e(-1, -1, 51));
                vj8 vj8Var = uh8Var.b.d9;
                if (vj8Var != null) {
                    vj8Var.a(new un0((byte) 20));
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
                pm.F2(view);
                view.setVisibility(4);
                photoViewer.C2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.H.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    qe4.g(th2, true);
                }
            }
            if (photoViewer.j0 != null) {
                photoViewer.o6 = 0.0f;
            } else if (view != null) {
                photoViewer.E3 = true;
                pa9 t0 = photoViewer.t0(false);
                float f = t0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(t0.a);
                photoViewer.A3.setTranslationY(t0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(t0.a - photoViewer.C2.getX());
                view.setTranslationY(t0.b - photoViewer.C2.getY());
                fi8 fi8Var = photoViewer.I2;
                if (fi8Var != null) {
                    fi8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                bh8 bh8Var = new bh8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(bh8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(bh8Var);
                photoViewer.A3.setClipToOutline(true);
                fi8 fi8Var2 = photoViewer.I2;
                if (fi8Var2 != null) {
                    fi8Var2.setOutlineProvider(bh8Var);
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
                li8 li8Var = photoViewer.f5;
                if (li8Var != null && !li8Var.s) {
                    li8Var.a.t0(false, false);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (photoViewer.H2) {
                e84 e84Var = photoViewer.J2.d;
                if (e84Var != null) {
                    e84Var.v1(null);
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

    @Override // sj8
    public final int m() {
        return 0;
    }

    @Override // sj8
    public final int m0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedHeight();
        }
        kh8 kh8Var = photoViewer.C2;
        if (kh8Var == null || kh8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.Z;
        }
        return 1000;
    }

    @Override // sj8
    public final ts9 p0() {
        return null;
    }

    @Override // sj8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.f9 = false;
        try {
            w wVar = photoViewer.k0;
            if (wVar != null && wVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        boolean z = photoViewer.H2;
        bof bofVar = photoViewer.J2;
        if (z) {
            if (bofVar != null) {
                bofVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (bofVar != null) {
            bofVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView == null || photoViewer.C2 == null) {
            return;
        }
        pm.F2(textureView);
        photoViewer.C2.addView(photoViewer.F2, 0, g2i.e(-1, -1, 17));
        bof bofVar2 = photoViewer.J2;
        if (bofVar2 != null) {
            bofVar2.z0(photoViewer.F2);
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

    @Override // sj8
    public final float q0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getBufferedPosition();
        }
        bof bofVar = photoViewer.J2;
        return (bofVar == null || bofVar.U() <= 0) ? photoViewer.e9 : Math.max(photoViewer.e9, photoViewer.J2.J() / photoViewer.J2.U());
    }

    @Override // sj8
    public final boolean t() {
        return false;
    }

    @Override // sj8
    public final void t0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override // sj8
    public final boolean u0() {
        return false;
    }

    @Override // sj8
    public final boolean w0() {
        return true;
    }

    @Override // sj8
    public final boolean x() {
        if (!a()) {
            return true;
        }
        uh8 uh8Var = this.a.j0;
        return (uh8Var.y && "inapp".equals((String) gg7.w1(uh8Var.a).r4.a1.g)) ? false : true;
    }

    @Override // sj8
    public final boolean y0() {
        return !a() || this.a.j0.y;
    }

    @Override // sj8
    public final void K(View view) {
    }

    @Override // sj8
    public final void N(View view) {
    }

    @Override // sj8
    public final void i0(View view) {
    }

    @Override // sj8
    public final void l(View view) {
    }

    @Override // sj8
    public final void z0(int i) {
    }

    @Override // sj8
    public final void r0(int i, ArrayList arrayList) {
    }
}

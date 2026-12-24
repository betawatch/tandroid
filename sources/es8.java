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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class es8 implements q7, iv8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ es8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // iv8
    public final boolean A0() {
        return false;
    }

    @Override // iv8
    public final boolean B() {
        return this.a.f4.rewinding;
    }

    @Override // iv8
    public final boolean C0() {
        return true;
    }

    @Override // iv8
    public final void E(Rect rect) {
        yt8 yt8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.d9;
        if (!photoViewer.e9 || (yt8Var = photoViewer.i0) == null || !yt8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.i0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // iv8
    public final boolean E0() {
        return !b() || this.a.j0.y;
    }

    @Override // iv8
    public final View H(LaunchActivity launchActivity) {
        return null;
    }

    @Override // iv8
    public final boolean N() {
        return false;
    }

    @Override // iv8
    public final View Q() {
        if (b()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override // iv8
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

    @Override // iv8
    public final void S(mv8 mv8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = true;
        if (photoViewer.H2) {
            m2d m2dVar = photoViewer.J2;
            if (m2dVar != null) {
                m2dVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(mv8Var);
            }
        } else if (photoViewer.F2 != null) {
            m2d m2dVar2 = photoViewer.J2;
            if (m2dVar2 != null) {
                m2dVar2.z0(null);
            }
            cn.F2(photoViewer.F2);
            m2d m2dVar3 = photoViewer.J2;
            if (m2dVar3 != null) {
                m2dVar3.z0(mv8Var);
            }
        }
        try {
            z zVar = photoViewer.k0;
            if (zVar == null || zVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // iv8
    public final int T() {
        return 0;
    }

    @Override // iv8
    public final void W() {
        this.a.f4.cancelRewind();
    }

    @Override // iv8
    public final int Y() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getEmbedWidth();
        }
        bt8 bt8Var = photoViewer.C2;
        return (bt8Var == null || bt8Var.getAspectRatio() <= 0.0f) ? photoViewer.Y : Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
    }

    @Override // iv8
    public final void Z(float f) {
        this.a.f4.setX(f);
    }

    @Override // iv8
    public final void a() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.e();
            return;
        }
        m2d m2dVar = photoViewer.J2;
        if (m2dVar != null) {
            m2dVar.f0();
        }
    }

    @Override // iv8
    public final boolean a0() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v2 && g() && !photoViewer.v4;
    }

    public final boolean b() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.v4 && photoViewer.j0 != null;
    }

    @Override // iv8
    public final boolean b0() {
        return false;
    }

    @Override // iv8
    public final void c(long j) {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.i(j);
            return;
        }
        m2d m2dVar = photoViewer.J2;
        if (m2dVar != null) {
            m2dVar.o0(j);
        }
    }

    @Override // iv8
    public final ex8 c0() {
        m2d m2dVar;
        if (b() || (m2dVar = this.a.J2) == null) {
            return null;
        }
        return m2dVar.d;
    }

    @Override // iv8
    public final boolean d0() {
        return false;
    }

    @Override // iv8
    public final boolean g() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.K;
        }
        m2d m2dVar = photoViewer.J2;
        return m2dVar != null && m2dVar.c0();
    }

    @Override // iv8
    public final long getDuration() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getVideoDuration();
        }
        m2d m2dVar = photoViewer.J2;
        if (m2dVar != null) {
            return m2dVar.U();
        }
        return 0L;
    }

    @Override // iv8
    public final void h0() {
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
                    tk4.g(e, true);
                }
            }
            this.a.C(false, false);
        }
    }

    @Override // iv8
    public final void i() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.j0.f();
            return;
        }
        m2d m2dVar = photoViewer.J2;
        if (m2dVar != null) {
            m2dVar.g0();
        }
    }

    @Override // iv8
    public final long k() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getCurrentPosition();
        }
        m2d m2dVar = photoViewer.J2;
        if (m2dVar != null) {
            return m2dVar.S();
        }
        return 0L;
    }

    @Override // iv8
    public final void n0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.M3) {
            if (PhotoViewer.o9 != null) {
                PhotoViewer.o9.C(false, true);
            }
            lt8 lt8Var = photoViewer.j0;
            if (lt8Var != null && lt8Var.f != null) {
                if (a.x) {
                    try {
                        lt8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        tk4.g(th, true);
                    }
                }
                lt8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) lt8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(lt8Var.f);
                }
                lt8Var.addView(lt8Var.f, 0, mgf.e(-1, -1, 51));
                lv8 lv8Var = lt8Var.b.Z8;
                if (lv8Var != null) {
                    lv8Var.a(new ap0((byte) 19));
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
                    tk4.g(th2, true);
                }
            }
            if (photoViewer.j0 != null) {
                photoViewer.o6 = 0.0f;
            } else if (view != null) {
                photoViewer.E3 = true;
                sn9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(u0.a);
                photoViewer.A3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.C2.getX());
                view.setTranslationY(u0.b - photoViewer.C2.getY());
                xt8 xt8Var = photoViewer.I2;
                if (xt8Var != null) {
                    xt8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                ss8 ss8Var = new ss8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ss8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(ss8Var);
                photoViewer.A3.setClipToOutline(true);
                xt8 xt8Var2 = photoViewer.I2;
                if (xt8Var2 != null) {
                    xt8Var2.setOutlineProvider(ss8Var);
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
                du8 du8Var = photoViewer.f5;
                if (du8Var != null && !du8Var.s) {
                    du8Var.a.u0(false, false);
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            if (photoViewer.H2) {
                ae4 ae4Var = photoViewer.J2.d;
                if (ae4Var != null) {
                    ae4Var.v1(null);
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

    @Override // iv8
    public final int p() {
        return 0;
    }

    @Override // iv8
    public final int p0() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getEmbedHeight();
        }
        bt8 bt8Var = photoViewer.C2;
        if (bt8Var == null || bt8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.Z;
        }
        return 1000;
    }

    @Override // q7
    public final void q() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }

    @Override // iv8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = false;
        try {
            z zVar = photoViewer.k0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        boolean z = photoViewer.H2;
        m2d m2dVar = photoViewer.J2;
        if (z) {
            if (m2dVar != null) {
                m2dVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (m2dVar != null) {
            m2dVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView == null || photoViewer.C2 == null) {
            return;
        }
        cn.F2(textureView);
        photoViewer.C2.addView(photoViewer.F2, 0, mgf.e(-1, -1, 17));
        m2d m2dVar2 = photoViewer.J2;
        if (m2dVar2 != null) {
            m2dVar2.z0(photoViewer.F2);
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

    @Override // iv8
    public final boolean s() {
        return false;
    }

    @Override // iv8
    public final p6a s0() {
        return null;
    }

    @Override // q7
    public final void t() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            cn.r(photoViewer.B2);
        }
    }

    @Override // iv8
    public final float t0() {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            return photoViewer.j0.getBufferedPosition();
        }
        m2d m2dVar = photoViewer.J2;
        return (m2dVar == null || m2dVar.U() <= 0) ? photoViewer.a9 : Math.max(photoViewer.a9, photoViewer.J2.J() / photoViewer.J2.U());
    }

    @Override // iv8
    public final boolean y() {
        return (b() && this.a.j0.c()) ? false : true;
    }

    @Override // iv8
    public final boolean z(boolean z, float f, lha lhaVar) {
        boolean b = b();
        PhotoViewer photoViewer = this.a;
        if (b) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, lhaVar);
            return true;
        }
        m2d m2dVar = photoViewer.J2;
        if (m2dVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(m2dVar, z, f, photoViewer.x1, lhaVar);
        return true;
    }

    @Override // iv8
    public final void z0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override // iv8
    public final void F0(int i) {
    }

    @Override // iv8
    public final void I(View view) {
    }

    @Override // iv8
    public final void O(View view) {
    }

    @Override // iv8
    public final void j0(View view) {
    }

    @Override // iv8
    public final void l(View view) {
    }

    @Override // iv8
    public final void u0(int i, ArrayList arrayList) {
    }
}

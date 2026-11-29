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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qd8 implements o7, ug8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ qd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // ug8
    public final boolean D() {
        return (a() && this.a.g0.c()) ? false : true;
    }

    @Override // ug8
    public final boolean F(boolean z, float f, v1a v1aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, v1aVar);
            return true;
        }
        mic micVar = photoViewer.G2;
        if (micVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(micVar, z, f, photoViewer.u1, v1aVar);
        return true;
    }

    @Override // ug8
    public final boolean G() {
        return this.a.c4.rewinding;
    }

    @Override // ug8
    public final void I(Rect rect) {
        kf8 kf8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.Z8;
        if (!photoViewer.a9 || (kf8Var = photoViewer.f0) == null || !kf8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.f0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // ug8
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override // o7
    public final void L() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            hm.r(photoViewer.y2);
        }
    }

    @Override // ug8
    public final View O() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override // ug8
    public final boolean P() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.k9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.J3 || photoViewer2.X8 || (zVar = photoViewer2.h0) == null || zVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.B3 && photoViewer3.m4 == 0;
    }

    @Override // ug8
    public final void Q(yg8 yg8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = true;
        if (photoViewer.E2) {
            mic micVar = photoViewer.G2;
            if (micVar != null) {
                micVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(yg8Var);
            }
        } else if (photoViewer.C2 != null) {
            mic micVar2 = photoViewer.G2;
            if (micVar2 != null) {
                micVar2.z0(null);
            }
            hm.B2(photoViewer.C2);
            mic micVar3 = photoViewer.G2;
            if (micVar3 != null) {
                micVar3.z0(yg8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar == null || zVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // ug8
    public final int R() {
        return 0;
    }

    @Override // ug8
    public final void S() {
        this.a.c4.cancelRewind();
    }

    @Override // ug8
    public final int T() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        ne8 ne8Var = photoViewer.z2;
        return (ne8Var == null || ne8Var.getAspectRatio() <= 0.0f) ? photoViewer.V : Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
    }

    @Override // ug8
    public final void U(float f) {
        this.a.c4.setX(f);
    }

    @Override // ug8
    public final boolean W() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.s2 && i() && !photoViewer.s4;
    }

    @Override // ug8
    public final boolean X() {
        return false;
    }

    @Override // ug8
    public final oi8 Z() {
        mic micVar;
        if (a() || (micVar = this.a.G2) == null) {
            return null;
        }
        return micVar.d;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.s4 && photoViewer.g0 != null;
    }

    @Override // ug8
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            micVar.f0();
        }
    }

    @Override // ug8
    public final boolean b0() {
        return false;
    }

    @Override // ug8
    public final void e0() {
        this.a.V8 = null;
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.L();
            MediaController.z().J0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.k9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.X8) {
                photoViewer4.X8 = false;
                try {
                    z zVar = photoViewer4.h0;
                    if (zVar != null && zVar.getParent() == null) {
                        WindowManager windowManager = (WindowManager) this.a.E.getSystemService("window");
                        PhotoViewer photoViewer5 = this.a;
                        windowManager.addView(photoViewer5.h0, photoViewer5.e0);
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
            this.a.z(false, false);
        }
    }

    @Override // ug8
    public final void g(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            micVar.o0(j);
        }
    }

    @Override // ug8
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            return micVar.U();
        }
        return 0L;
    }

    @Override // ug8
    public final boolean i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        mic micVar = photoViewer.G2;
        return micVar != null && micVar.c0();
    }

    @Override // ug8
    public final void j() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            micVar.g0();
        }
    }

    @Override // ug8
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            return micVar.S();
        }
        return 0L;
    }

    @Override // ug8
    public final void n0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.J3) {
            if (PhotoViewer.k9 != null) {
                PhotoViewer.k9.z(false, true);
            }
            xe8 xe8Var = photoViewer.g0;
            if (xe8Var != null && xe8Var.f != null) {
                if (a.x) {
                    try {
                        xe8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        fd4.g(th, true);
                    }
                }
                xe8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) xe8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(xe8Var.f);
                }
                xe8Var.addView(xe8Var.f, 0, dve.e(-1, -1, 51));
                xg8 xg8Var = xe8Var.b.V8;
                if (xg8Var != null) {
                    xg8Var.a(new bn0((byte) 20));
                }
            }
            PhotoViewer.k9 = PhotoViewer.l9;
            PhotoViewer.l9 = null;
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
                hm.B2(view);
                view.setVisibility(4);
                photoViewer.z2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.E.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    fd4.g(th2, true);
                }
            }
            if (photoViewer.g0 != null) {
                photoViewer.l6 = 0.0f;
            } else if (view != null) {
                photoViewer.B3 = true;
                p89 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                jf8 jf8Var = photoViewer.F2;
                if (jf8Var != null) {
                    jf8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                ee8 ee8Var = new ee8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ee8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(ee8Var);
                photoViewer.x3.setClipToOutline(true);
                jf8 jf8Var2 = photoViewer.F2;
                if (jf8Var2 != null) {
                    jf8Var2.setOutlineProvider(ee8Var);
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
                pf8 pf8Var = photoViewer.c5;
                if (pf8Var != null && !pf8Var.s) {
                    pf8Var.a.v0(false, false);
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (photoViewer.E2) {
                v74 v74Var = photoViewer.G2.d;
                if (v74Var != null) {
                    v74Var.s1(null);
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

    @Override // ug8
    public final int o0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        ne8 ne8Var = photoViewer.z2;
        if (ne8Var == null || ne8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.W;
        }
        return 1000;
    }

    @Override // ug8
    public final float p0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        mic micVar = photoViewer.G2;
        return (micVar == null || micVar.U() <= 0) ? photoViewer.W8 : Math.max(photoViewer.W8, photoViewer.G2.N() / photoViewer.G2.U());
    }

    @Override // ug8
    public final int q() {
        return 0;
    }

    @Override // ug8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        boolean z = photoViewer.E2;
        mic micVar = photoViewer.G2;
        if (z) {
            if (micVar != null) {
                micVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (micVar != null) {
            micVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView == null || photoViewer.z2 == null) {
            return;
        }
        hm.B2(textureView);
        photoViewer.z2.addView(photoViewer.C2, 0, dve.e(-1, -1, 17));
        mic micVar2 = photoViewer.G2;
        if (micVar2 != null) {
            micVar2.z0(photoViewer.C2);
            if (bitmap == null || photoViewer.G2.c0() || photoViewer.x3 == null || photoViewer.z2 == null) {
                return;
            }
            Bitmap bitmap2 = photoViewer.C3;
            if (bitmap2 != null && bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            photoViewer.C3 = bitmap;
            photoViewer.Y8 = true;
            photoViewer.x3.setScaleX(1.0f);
            photoViewer.x3.setScaleY(1.0f);
            photoViewer.x3.setTranslationX(photoViewer.z2.getX());
            photoViewer.x3.setTranslationY(photoViewer.z2.getY());
            photoViewer.x3.setImageBitmap(bitmap);
            photoViewer.x3.setVisibility(0);
        }
    }

    @Override // ug8
    public final boolean v() {
        return false;
    }

    @Override // ug8
    public final void v0(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override // ug8
    public final boolean y0() {
        return true;
    }

    @Override // o7
    public final void z() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override // ug8
    public final boolean z0() {
        return !a() || this.a.g0.y;
    }

    @Override // ug8
    public final void B0(int i) {
    }

    @Override // ug8
    public final void K(View view) {
    }

    @Override // ug8
    public final void M(View view) {
    }

    @Override // ug8
    public final void l(View view) {
    }

    @Override // ug8
    public final void m0(View view) {
    }

    @Override // ug8
    public final void r0(int i, ArrayList arrayList) {
    }
}

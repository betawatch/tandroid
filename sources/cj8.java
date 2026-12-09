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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cj8 implements q7, km8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ cj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // km8
    public final boolean B() {
        return false;
    }

    @Override // km8
    public final void D0(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override // km8
    public final boolean H0() {
        return true;
    }

    @Override // km8
    public final boolean I() {
        return (a() && this.a.g0.c()) ? false : true;
    }

    @Override // km8
    public final boolean J(boolean z, float f, z6a z6aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, z6aVar);
            return true;
        }
        doc docVar = photoViewer.G2;
        if (docVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(docVar, z, f, photoViewer.u1, z6aVar);
        return true;
    }

    @Override // km8
    public final boolean K() {
        return this.a.c4.rewinding;
    }

    @Override // km8
    public final boolean K0() {
        return !a() || this.a.g0.y;
    }

    @Override // km8
    public final void N(Rect rect) {
        zk8 zk8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.a9;
        if (!photoViewer.b9 || (zk8Var = photoViewer.f0) == null || !zk8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.f0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // km8
    public final View O(LaunchActivity launchActivity) {
        return null;
    }

    @Override // km8
    public final View T() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override // km8
    public final boolean U() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.J3 || photoViewer2.Y8 || (zVar = photoViewer2.h0) == null || zVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.B3 && photoViewer3.m4 == 0;
    }

    @Override // km8
    public final void V(om8 om8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = true;
        if (photoViewer.E2) {
            doc docVar = photoViewer.G2;
            if (docVar != null) {
                docVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(om8Var);
            }
        } else if (photoViewer.C2 != null) {
            doc docVar2 = photoViewer.G2;
            if (docVar2 != null) {
                docVar2.z0(null);
            }
            bm.E2(photoViewer.C2);
            doc docVar3 = photoViewer.G2;
            if (docVar3 != null) {
                docVar3.z0(om8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar == null || zVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // km8
    public final int W() {
        return 0;
    }

    @Override // q7
    public final void X() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            bm.r(photoViewer.y2);
        }
    }

    @Override // km8
    public final void Y() {
        this.a.c4.cancelRewind();
    }

    @Override // km8
    public final int Z() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        ak8 ak8Var = photoViewer.z2;
        return (ak8Var == null || ak8Var.getAspectRatio() <= 0.0f) ? photoViewer.V : Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.s4 && photoViewer.g0 != null;
    }

    @Override // km8
    public final void a0(float f) {
        this.a.c4.setX(f);
    }

    @Override // km8
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        doc docVar = photoViewer.G2;
        if (docVar != null) {
            docVar.f0();
        }
    }

    @Override // km8
    public final boolean d0() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.s2 && g() && !photoViewer.s4;
    }

    @Override // km8
    public final boolean e0() {
        return false;
    }

    @Override // km8
    public final void f(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        doc docVar = photoViewer.G2;
        if (docVar != null) {
            docVar.o0(j);
        }
    }

    @Override // km8
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        doc docVar = photoViewer.G2;
        return docVar != null && docVar.c0();
    }

    @Override // km8
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        doc docVar = photoViewer.G2;
        if (docVar != null) {
            return docVar.U();
        }
        return 0L;
    }

    @Override // km8
    public final eo8 h0() {
        doc docVar;
        if (a() || (docVar = this.a.G2) == null) {
            return null;
        }
        return docVar.d;
    }

    @Override // km8
    public final void i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        doc docVar = photoViewer.G2;
        if (docVar != null) {
            docVar.g0();
        }
    }

    @Override // km8
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        doc docVar = photoViewer.G2;
        if (docVar != null) {
            return docVar.S();
        }
        return 0L;
    }

    @Override // km8
    public final boolean k0() {
        return false;
    }

    @Override // km8
    public final void m0() {
        this.a.W8 = null;
        PhotoViewer photoViewer = PhotoViewer.m9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
            MediaController.z().J0();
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
                    mf4.g(e, true);
                }
            }
            this.a.B(false, false);
        }
    }

    @Override // km8
    public final int q() {
        return 0;
    }

    @Override // q7
    public final void r() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override // km8
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        boolean z = photoViewer.E2;
        doc docVar = photoViewer.G2;
        if (z) {
            if (docVar != null) {
                docVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (docVar != null) {
            docVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView == null || photoViewer.z2 == null) {
            return;
        }
        bm.E2(textureView);
        photoViewer.z2.addView(photoViewer.C2, 0, k1f.e(-1, -1, 17));
        doc docVar2 = photoViewer.G2;
        if (docVar2 != null) {
            docVar2.z0(photoViewer.C2);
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

    @Override // km8
    public final void v0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.J3) {
            if (PhotoViewer.l9 != null) {
                PhotoViewer.l9.B(false, true);
            }
            lk8 lk8Var = photoViewer.g0;
            if (lk8Var != null && lk8Var.f != null) {
                if (a.x) {
                    try {
                        lk8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        mf4.g(th, true);
                    }
                }
                lk8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) lk8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(lk8Var.f);
                }
                lk8Var.addView(lk8Var.f, 0, k1f.e(-1, -1, 51));
                nm8 nm8Var = lk8Var.b.W8;
                if (nm8Var != null) {
                    nm8Var.a(new jn0((byte) 20));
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
                bm.E2(view);
                view.setVisibility(4);
                photoViewer.z2.addView(view);
            }
            if (a.x) {
                try {
                    photoViewer.E.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th2) {
                    mf4.g(th2, true);
                }
            }
            if (photoViewer.g0 != null) {
                photoViewer.l6 = 0.0f;
            } else if (view != null) {
                photoViewer.B3 = true;
                ee9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                yk8 yk8Var = photoViewer.F2;
                if (yk8Var != null) {
                    yk8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                rj8 rj8Var = new rj8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(rj8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(rj8Var);
                photoViewer.x3.setClipToOutline(true);
                yk8 yk8Var2 = photoViewer.F2;
                if (yk8Var2 != null) {
                    yk8Var2.setOutlineProvider(rj8Var);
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
                el8 el8Var = photoViewer.c5;
                if (el8Var != null && !el8Var.s) {
                    el8Var.a.v0(false, false);
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
            if (photoViewer.E2) {
                b94 b94Var = photoViewer.G2.d;
                if (b94Var != null) {
                    b94Var.s1(null);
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

    @Override // km8
    public final int x0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        ak8 ak8Var = photoViewer.z2;
        if (ak8Var == null || ak8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.W;
        }
        return 1000;
    }

    @Override // km8
    public final float y0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        doc docVar = photoViewer.G2;
        return (docVar == null || docVar.U() <= 0) ? photoViewer.X8 : Math.max(photoViewer.X8, photoViewer.G2.N() / photoViewer.G2.U());
    }

    @Override // km8
    public final void L0(int i) {
    }

    @Override // km8
    public final void P(View view) {
    }

    @Override // km8
    public final void S(View view) {
    }

    @Override // km8
    public final void l(View view) {
    }

    @Override // km8
    public final void t0(View view) {
    }

    @Override // km8
    public final void B0(int i, ArrayList arrayList) {
    }
}

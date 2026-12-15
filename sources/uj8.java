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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uj8 implements q7, an8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ uj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // q7
    public final void B() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            bm.r(photoViewer.y2);
        }
    }

    @Override // an8
    public final boolean C2() {
        return !a() || this.a.g0.y;
    }

    @Override // an8
    public final View E0() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override // an8
    public final boolean F() {
        return false;
    }

    @Override // an8
    public final boolean J0() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer != photoViewer2 || !photoViewer2.e || photoViewer2.J3 || photoViewer2.Y8 || (zVar = photoViewer2.h0) == null || zVar.getParent() == null) {
            return false;
        }
        PhotoViewer photoViewer3 = this.a;
        return !photoViewer3.B3 && photoViewer3.m4 == 0;
    }

    @Override // an8
    public final void K0(en8 en8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = true;
        if (photoViewer.E2) {
            mpc mpcVar = photoViewer.G2;
            if (mpcVar != null) {
                mpcVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(en8Var);
            }
        } else if (photoViewer.C2 != null) {
            mpc mpcVar2 = photoViewer.G2;
            if (mpcVar2 != null) {
                mpcVar2.z0(null);
            }
            bm.E2(photoViewer.C2);
            mpc mpcVar3 = photoViewer.G2;
            if (mpcVar3 != null) {
                mpcVar3.z0(en8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar == null || zVar.getParent() == null) {
                return;
            }
            ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // an8
    public final int L0() {
        return 0;
    }

    @Override // an8
    public final void O1() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.J3) {
            if (PhotoViewer.l9 != null) {
                PhotoViewer.l9.A(false, true);
            }
            cl8 cl8Var = photoViewer.g0;
            if (cl8Var != null && cl8Var.f != null) {
                if (a.x) {
                    try {
                        cl8Var.getContext().startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                    } catch (Throwable th) {
                        zf4.g(th, true);
                    }
                }
                cl8Var.h.setVisibility(0);
                ViewGroup viewGroup = (ViewGroup) cl8Var.f.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(cl8Var.f);
                }
                cl8Var.addView(cl8Var.f, 0, x2f.e(-1, -1, 51));
                dn8 dn8Var = cl8Var.b.W8;
                if (dn8Var != null) {
                    dn8Var.a(new jn0((byte) 19));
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
                    zf4.g(th2, true);
                }
            }
            if (photoViewer.g0 != null) {
                photoViewer.l6 = 0.0f;
            } else if (view != null) {
                photoViewer.B3 = true;
                xe9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                pl8 pl8Var = photoViewer.F2;
                if (pl8Var != null) {
                    pl8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                ik8 ik8Var = new ik8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ik8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(ik8Var);
                photoViewer.x3.setClipToOutline(true);
                pl8 pl8Var2 = photoViewer.F2;
                if (pl8Var2 != null) {
                    pl8Var2.setOutlineProvider(ik8Var);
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
                vl8 vl8Var = photoViewer.c5;
                if (vl8Var != null && !vl8Var.s) {
                    vl8Var.a.v0(false, false);
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (photoViewer.E2) {
                o94 o94Var = photoViewer.G2.d;
                if (o94Var != null) {
                    o94Var.s1(null);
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

    @Override // an8
    public final void P0() {
        this.a.c4.cancelRewind();
    }

    @Override // an8
    public final int R1() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        rk8 rk8Var = photoViewer.z2;
        if (rk8Var == null || rk8Var.getAspectRatio() <= 0.0f) {
            return photoViewer.W;
        }
        return 1000;
    }

    @Override // an8
    public final boolean S() {
        return (a() && this.a.g0.c()) ? false : true;
    }

    @Override // an8
    public final boolean T(boolean z, float f, x7a x7aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, x7aVar);
            return true;
        }
        mpc mpcVar = photoViewer.G2;
        if (mpcVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(mpcVar, z, f, photoViewer.u1, x7aVar);
        return true;
    }

    @Override // an8
    public final boolean U() {
        return this.a.c4.rewinding;
    }

    @Override // an8
    public final int U0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        rk8 rk8Var = photoViewer.z2;
        return (rk8Var == null || rk8Var.getAspectRatio() <= 0.0f) ? photoViewer.V : Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
    }

    @Override // an8
    public final void W0(float f) {
        this.a.c4.setX(f);
    }

    @Override // an8
    public final float Z1() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        mpc mpcVar = photoViewer.G2;
        return (mpcVar == null || mpcVar.U() <= 0) ? photoViewer.X8 : Math.max(photoViewer.X8, photoViewer.G2.N() / photoViewer.G2.U());
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.s4 && photoViewer.g0 != null;
    }

    @Override // an8
    public final boolean d1() {
        PhotoViewer photoViewer = this.a;
        return photoViewer.s2 && k() && !photoViewer.s4;
    }

    @Override // an8
    public final void f() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        mpc mpcVar = photoViewer.G2;
        if (mpcVar != null) {
            mpcVar.f0();
        }
    }

    @Override // an8
    public final void g(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        mpc mpcVar = photoViewer.G2;
        if (mpcVar != null) {
            mpcVar.o0(j);
        }
    }

    @Override // an8
    public final boolean g1() {
        return false;
    }

    @Override // an8
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        mpc mpcVar = photoViewer.G2;
        if (mpcVar != null) {
            return mpcVar.U();
        }
        return 0L;
    }

    @Override // an8
    public final boolean k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        mpc mpcVar = photoViewer.G2;
        return mpcVar != null && mpcVar.c0();
    }

    @Override // an8
    public final void l() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        mpc mpcVar = photoViewer.G2;
        if (mpcVar != null) {
            mpcVar.g0();
        }
    }

    @Override // q7
    public final void m() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override // an8
    public final uo8 m1() {
        mpc mpcVar;
        if (a() || (mpcVar = this.a.G2) == null) {
            return null;
        }
        return mpcVar.d;
    }

    @Override // an8
    public final long n() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        mpc mpcVar = photoViewer.G2;
        if (mpcVar != null) {
            return mpcVar.S();
        }
        return 0L;
    }

    @Override // an8
    public final void p0(Rect rect) {
        ql8 ql8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.a9;
        if (!photoViewer.b9 || (ql8Var = photoViewer.f0) == null || !ql8Var.isAttachedToWindow()) {
            rect.setEmpty();
            return;
        }
        photoViewer.f0.getLocationOnScreen(new int[2]);
        rect.set(Math.round(rectF.left + r1[0]), Math.round(rectF.top + r1[1]), Math.round(rectF.right + r1[0]), Math.round(rectF.bottom + r1[1]));
    }

    @Override // an8
    public final void p2(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override // an8
    public final View r0(LaunchActivity launchActivity) {
        return null;
    }

    @Override // an8
    public final boolean r1() {
        return false;
    }

    @Override // an8
    public final int v() {
        return 0;
    }

    @Override // an8
    public final void v1() {
        this.a.W8 = null;
        PhotoViewer photoViewer = PhotoViewer.m9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
            MediaController.y().D0();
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
                    zf4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override // an8
    public final boolean v2() {
        return true;
    }

    @Override // an8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        boolean z = photoViewer.E2;
        mpc mpcVar = photoViewer.G2;
        if (z) {
            if (mpcVar != null) {
                mpcVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (mpcVar != null) {
            mpcVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView == null || photoViewer.z2 == null) {
            return;
        }
        bm.E2(textureView);
        photoViewer.z2.addView(photoViewer.C2, 0, x2f.e(-1, -1, 17));
        mpc mpcVar2 = photoViewer.G2;
        if (mpcVar2 != null) {
            mpcVar2.z0(photoViewer.C2);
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

    @Override // an8
    public final void A0(View view) {
    }

    @Override // an8
    public final void D2(int i) {
    }

    @Override // an8
    public final void K1(View view) {
    }

    @Override // an8
    public final void o(View view) {
    }

    @Override // an8
    public final void s0(View view) {
    }

    @Override // an8
    public final void m2(int i, ArrayList arrayList) {
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gk8 extends hd1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk8(PhotoViewer photoViewer, Context context, z zVar, nwa nwaVar, FrameLayout frameLayout, ayb aybVar, cn0 cn0Var, pi8 pi8Var) {
        super(context, zVar, nwaVar, frameLayout, aybVar, cn0Var, pi8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // hd1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.u1.v2();
    }

    @Override // hd1
    public final void B() {
        z();
        hk8 hk8Var = this.u1.W1;
        if (hk8Var != null) {
            hk8Var.z();
        }
    }

    @Override // hd1
    public final boolean G() {
        yl8 yl8Var = this.u1.d;
        return yl8Var != null && yl8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.u1;
        yl8 yl8Var = photoViewer.d;
        D(yl8Var != null && yl8Var.l() && (photoViewer.V1.M.c() || !(photoViewer.s1 || TextUtils.isEmpty(photoViewer.d0().getText()))), true);
    }

    @Override // dd1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        e41 e41Var = photoViewer.t7;
        if (e41Var == null || e41.x != e41Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // dd1
    public final void h(gn0 gn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Y1.getX()) + f2, ((-getY()) - photoViewer.Y1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int p1 = eyb.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = eyb.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, gn0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (hoa.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // dd1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // hd1, dd1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // hd1, dd1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.u1;
        e7 e7Var = photoViewer.f1;
        float f2 = 1.0f - f;
        e7Var.setAlpha((e7Var.getTag() != null ? 1 : 0) * f2);
        mg6 mg6Var = photoViewer.g1;
        mg6Var.setAlpha((mg6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.Y7;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // dd1
    public final void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        gw1 gw1Var = photoViewer.k4;
        zc1 zc1Var = this.N;
        if (gw1Var != null) {
            zc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            zc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // hd1, dd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.u1;
        super.x(i - photoViewer.t2.bottom);
        e41 e41Var = e41.x;
        if (e41Var != null) {
            e41Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.S0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.Q0.getHeight())).setDuration(250L).setInterpolator(kb.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.G.animate();
        if (photoViewer.K) {
            hd1 d0 = photoViewer.d0();
            hk8 hk8Var = photoViewer.W1;
            if (d0 != hk8Var || !hk8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        hd1 d02 = photoViewer.d0();
                        hk8 hk8Var2 = photoViewer.W1;
                        if (d02 != hk8Var2 || !hk8Var2.M.c()) {
                            z = true;
                        }
                    }
                    photoViewer.z2(z);
                    return;
                }
                return;
            }
        }
        f = 0.0f;
        animate.alpha(f).start();
        if (photoViewer.Q0.getVisibility() != 0) {
        }
    }

    @Override // dd1
    public final void y() {
        zc1 zc1Var = this.N;
        if (zc1Var != null) {
            zc1Var.setTranslationY(((-getEditTextHeight()) - bm.M(14.0f)) - this.M.l);
        }
    }
}

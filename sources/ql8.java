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
import org.telegram.ui.w;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ql8 extends jd1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql8(PhotoViewer photoViewer, Context context, w wVar, uwa uwaVar, FrameLayout frameLayout, ule uleVar, tn0 tn0Var, zj8 zj8Var) {
        super(context, wVar, uwaVar, frameLayout, uleVar, tn0Var, zj8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // jd1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.x1.w2();
    }

    @Override // jd1
    public final void B() {
        z();
        rl8 rl8Var = this.x1.Z1;
        if (rl8Var != null) {
            rl8Var.z();
        }
    }

    @Override // jd1
    public final boolean G() {
        fn8 fn8Var = this.x1.d;
        return fn8Var != null && fn8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.x1;
        fn8 fn8Var = photoViewer.d;
        D(fn8Var != null && fn8Var.l() && (photoViewer.Y1.P.c() || !(photoViewer.v1 || TextUtils.isEmpty(photoViewer.d0().getText()))), true);
    }

    @Override // fd1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        o41 o41Var = photoViewer.A7;
        if (o41Var == null || o41.x != o41Var) {
            return photoViewer.d2(photoViewer.i0);
        }
        return false;
    }

    @Override // fd1
    public final void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.w1.rewind();
        this.w1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.w1);
        PhotoViewer photoViewer = this.x1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.b2.getX()) + f2, ((-getY()) - photoViewer.b2.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int q1 = yle.q1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int q12 = yle.q1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.P(canvas, xn0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (apa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // fd1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // jd1, fd1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // jd1, fd1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.x1;
        c7 c7Var = photoViewer.i1;
        float f2 = 1.0f - f;
        c7Var.setAlpha((c7Var.getTag() != null ? 1 : 0) * f2);
        sg6 sg6Var = photoViewer.j1;
        sg6Var.setAlpha((sg6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.f8;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // fd1
    public final void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        yv1 yv1Var = photoViewer.n4;
        bd1 bd1Var = this.Q;
        if (yv1Var != null) {
            bd1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            bd1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // jd1, fd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.x1;
        super.x(i - photoViewer.w2.bottom);
        o41 o41Var = o41.x;
        if (o41Var != null) {
            o41Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.V0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.T0.getHeight())).setDuration(250L).setInterpolator(ib.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.J.animate();
        if (photoViewer.N) {
            jd1 d0 = photoViewer.d0();
            rl8 rl8Var = photoViewer.Z1;
            if (d0 != rl8Var || !rl8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        jd1 d02 = photoViewer.d0();
                        rl8 rl8Var2 = photoViewer.Z1;
                        if (d02 != rl8Var2 || !rl8Var2.P.c()) {
                            z = true;
                        }
                    }
                    photoViewer.A2(z);
                    return;
                }
                return;
            }
        }
        f = 0.0f;
        animate.alpha(f).start();
        if (photoViewer.T0.getVisibility() != 0) {
        }
    }

    @Override // fd1
    public final void y() {
        bd1 bd1Var = this.Q;
        if (bd1Var != null) {
            bd1Var.setTranslationY(((-getEditTextHeight()) - nm.M(14.0f)) - this.P.l);
        }
    }
}

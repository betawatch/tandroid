// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.w;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rl8 extends jd1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, w wVar, uwa uwaVar, FrameLayout frameLayout, ule uleVar, tn0 tn0Var, zj8 zj8Var) {
        super(contextThemeWrapper, wVar, uwaVar, frameLayout, uleVar, tn0Var, zj8Var);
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
        ql8 ql8Var = this.x1.Y1;
        if (ql8Var != null) {
            ql8Var.z();
        }
    }

    @Override // jd1
    public final boolean G() {
        fn8 fn8Var = this.x1.d;
        return fn8Var != null && fn8Var.l();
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
    public final boolean g() {
        return true;
    }

    @Override // fd1
    public final void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.w1.rewind();
        this.w1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.w1);
        PhotoViewer photoViewer = this.x1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.c2.getX()) + f2, ((-getY()) - photoViewer.c2.getY()) + f3);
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

    @Override // fd1
    public final void w() {
        this.Q.setReversed(true);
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
        this.Q.setLayoutParams(euh.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // jd1, fd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        boolean z;
        PhotoViewer photoViewer = this.x1;
        super.x(i - photoViewer.w2.bottom);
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
                            photoViewer.A2(z);
                            return;
                        }
                    }
                    z = false;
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
            bd1Var.setTranslationY(getEditTextHeight());
        }
    }
}

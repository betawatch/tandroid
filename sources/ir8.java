// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ir8 extends qe1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, c5b c5bVar, FrameLayout frameLayout, bqd bqdVar, po0 po0Var, qp8 qp8Var) {
        super(contextThemeWrapper, zVar, c5bVar, frameLayout, bqdVar, po0Var, qp8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // qe1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.x1.w2();
    }

    @Override // qe1
    public final void B() {
        z();
        hr8 hr8Var = this.x1.Y1;
        if (hr8Var != null) {
            hr8Var.z();
        }
    }

    @Override // qe1
    public final boolean G() {
        ys8 ys8Var = this.x1.d;
        return ys8Var != null && ys8Var.l();
    }

    @Override // me1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        p51 p51Var = photoViewer.w7;
        if (p51Var == null || p51.x != p51Var) {
            return photoViewer.d2(photoViewer.i0);
        }
        return false;
    }

    @Override // me1
    public final boolean g() {
        return true;
    }

    @Override // me1
    public final void h(to0 to0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int q1 = fqd.q1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int q12 = fqd.q1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, to0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (pwa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // me1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // me1
    public final void w() {
        this.Q.setReversed(true);
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        qx1 qx1Var = photoViewer.n4;
        ie1 ie1Var = this.Q;
        if (qx1Var != null) {
            ie1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            ie1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(hyg.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // qe1, me1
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
            qe1 d0 = photoViewer.d0();
            ir8 ir8Var = photoViewer.Z1;
            if (d0 != ir8Var || !ir8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        qe1 d02 = photoViewer.d0();
                        ir8 ir8Var2 = photoViewer.Z1;
                        if (d02 != ir8Var2 || !ir8Var2.P.c()) {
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

    @Override // me1
    public final void y() {
        ie1 ie1Var = this.Q;
        if (ie1Var != null) {
            ie1Var.setTranslationY(getEditTextHeight());
        }
    }
}

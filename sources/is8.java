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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class is8 extends re1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, b6b b6bVar, FrameLayout frameLayout, krd krdVar, po0 po0Var, qq8 qq8Var) {
        super(contextThemeWrapper, zVar, b6bVar, frameLayout, krdVar, po0Var, qq8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // re1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.x1.w2();
    }

    @Override // re1
    public final void B() {
        z();
        hs8 hs8Var = this.x1.Y1;
        if (hs8Var != null) {
            hs8Var.z();
        }
    }

    @Override // re1
    public final boolean G() {
        yt8 yt8Var = this.x1.d;
        return yt8Var != null && yt8Var.l();
    }

    @Override // ne1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        q51 q51Var = photoViewer.w7;
        if (q51Var == null || q51.x != q51Var) {
            return photoViewer.d2(photoViewer.i0);
        }
        return false;
    }

    @Override // ne1
    public final boolean g() {
        return true;
    }

    @Override // ne1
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
        int q1 = ord.q1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int q12 = ord.q1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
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
        if (pxa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // ne1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // ne1
    public final void w() {
        this.Q.setReversed(true);
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        rx1 rx1Var = photoViewer.n4;
        je1 je1Var = this.Q;
        if (rx1Var != null) {
            je1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            je1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(tzg.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // re1, ne1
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
            re1 d0 = photoViewer.d0();
            is8 is8Var = photoViewer.Z1;
            if (d0 != is8Var || !is8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        re1 d02 = photoViewer.d0();
                        is8 is8Var2 = photoViewer.Z1;
                        if (d02 != is8Var2 || !is8Var2.P.c()) {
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

    @Override // ne1
    public final void y() {
        je1 je1Var = this.Q;
        if (je1Var != null) {
            je1Var.setTranslationY(getEditTextHeight());
        }
    }
}

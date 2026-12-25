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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nr8 extends ve1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, j5b j5bVar, FrameLayout frameLayout, z6c z6cVar, so0 so0Var, vp8 vp8Var) {
        super(contextThemeWrapper, zVar, j5bVar, frameLayout, z6cVar, so0Var, vp8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // ve1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.x1.w2();
    }

    @Override // ve1
    public final void B() {
        z();
        mr8 mr8Var = this.x1.Y1;
        if (mr8Var != null) {
            mr8Var.z();
        }
    }

    @Override // ve1
    public final boolean G() {
        ct8 ct8Var = this.x1.d;
        return ct8Var != null && ct8Var.l();
    }

    @Override // re1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        u51 u51Var = photoViewer.w7;
        if (u51Var == null || u51.x != u51Var) {
            return photoViewer.d2(photoViewer.i0);
        }
        return false;
    }

    @Override // re1
    public final boolean g() {
        return true;
    }

    @Override // re1
    public final void h(wo0 wo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int q1 = d7c.q1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int q12 = d7c.q1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, wo0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (xwa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // re1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // re1
    public final void w() {
        this.Q.setReversed(true);
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        wx1 wx1Var = photoViewer.n4;
        ne1 ne1Var = this.Q;
        if (wx1Var != null) {
            ne1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.x8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            ne1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(eff.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // ve1, re1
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
            ve1 d0 = photoViewer.d0();
            nr8 nr8Var = photoViewer.Z1;
            if (d0 != nr8Var || !nr8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        ve1 d02 = photoViewer.d0();
                        nr8 nr8Var2 = photoViewer.Z1;
                        if (d02 != nr8Var2 || !nr8Var2.P.c()) {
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

    @Override // re1
    public final void y() {
        ne1 ne1Var = this.Q;
        if (ne1Var != null) {
            ne1Var.setTranslationY(getEditTextHeight());
        }
    }
}

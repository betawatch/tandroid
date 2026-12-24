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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ns8 extends xe1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, i6b i6bVar, FrameLayout frameLayout, h8c h8cVar, to0 to0Var, vq8 vq8Var) {
        super(contextThemeWrapper, zVar, i6bVar, frameLayout, h8cVar, to0Var, vq8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // xe1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.x1.w2();
    }

    @Override // xe1
    public final void B() {
        z();
        ms8 ms8Var = this.x1.Y1;
        if (ms8Var != null) {
            ms8Var.z();
        }
    }

    @Override // xe1
    public final boolean G() {
        cu8 cu8Var = this.x1.d;
        return cu8Var != null && cu8Var.l();
    }

    @Override // te1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        w51 w51Var = photoViewer.w7;
        if (w51Var == null || w51.x != w51Var) {
            return photoViewer.d2(photoViewer.i0);
        }
        return false;
    }

    @Override // te1
    public final boolean g() {
        return true;
    }

    @Override // te1
    public final void h(xo0 xo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int q1 = l8c.q1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int q12 = l8c.q1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, xo0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (yxa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // te1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // te1
    public final void w() {
        this.Q.setReversed(true);
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        yx1 yx1Var = photoViewer.n4;
        pe1 pe1Var = this.Q;
        if (yx1Var != null) {
            pe1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.x8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            pe1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(mgf.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // xe1, te1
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
            xe1 d0 = photoViewer.d0();
            ns8 ns8Var = photoViewer.Z1;
            if (d0 != ns8Var || !ns8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        xe1 d02 = photoViewer.d0();
                        ns8 ns8Var2 = photoViewer.Z1;
                        if (d02 != ns8Var2 || !ns8Var2.P.c()) {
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

    @Override // te1
    public final void y() {
        pe1 pe1Var = this.Q;
        if (pe1Var != null) {
            pe1Var.setTranslationY(getEditTextHeight());
        }
    }
}

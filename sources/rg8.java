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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rg8 extends tc1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, osa osaVar, FrameLayout frameLayout, rtb rtbVar, qm0 qm0Var, ye8 ye8Var) {
        super(contextThemeWrapper, zVar, osaVar, frameLayout, rtbVar, qm0Var, ye8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // tc1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.u1.v2();
    }

    @Override // tc1
    public final void B() {
        z();
        qg8 qg8Var = this.u1.V1;
        if (qg8Var != null) {
            qg8Var.z();
        }
    }

    @Override // tc1
    public final boolean G() {
        gi8 gi8Var = this.u1.d;
        return gi8Var != null && gi8Var.l();
    }

    @Override // pc1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        t31 t31Var = photoViewer.t7;
        if (t31Var == null || t31.x != t31Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // pc1
    public final boolean g() {
        return true;
    }

    @Override // pc1
    public final void h(um0 um0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Z1.getX()) + f2, ((-getY()) - photoViewer.Z1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int p1 = wtb.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = wtb.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, um0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (lka.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // pc1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // pc1
    public final void w() {
        this.N.setReversed(true);
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        bw1 bw1Var = photoViewer.k4;
        lc1 lc1Var = this.N;
        if (bw1Var != null) {
            lc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            lc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
        this.N.setLayoutParams(sye.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // tc1, pc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        boolean z;
        PhotoViewer photoViewer = this.u1;
        super.x(i - photoViewer.t2.bottom);
        ViewPropertyAnimator animate = photoViewer.G.animate();
        if (photoViewer.K) {
            tc1 d0 = photoViewer.d0();
            rg8 rg8Var = photoViewer.W1;
            if (d0 != rg8Var || !rg8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        tc1 d02 = photoViewer.d0();
                        rg8 rg8Var2 = photoViewer.W1;
                        if (d02 != rg8Var2 || !rg8Var2.M.c()) {
                            z = true;
                            photoViewer.z2(z);
                            return;
                        }
                    }
                    z = false;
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

    @Override // pc1
    public final void y() {
        lc1 lc1Var = this.N;
        if (lc1Var != null) {
            lc1Var.setTranslationY(getEditTextHeight());
        }
    }
}

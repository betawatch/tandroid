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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gk8 extends hd1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, mwa mwaVar, FrameLayout frameLayout, yxb yxbVar, cn0 cn0Var, oi8 oi8Var) {
        super(contextThemeWrapper, zVar, mwaVar, frameLayout, yxbVar, cn0Var, oi8Var);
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
        fk8 fk8Var = this.u1.V1;
        if (fk8Var != null) {
            fk8Var.z();
        }
    }

    @Override // hd1
    public final boolean G() {
        xl8 xl8Var = this.u1.d;
        return xl8Var != null && xl8Var.l();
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
    public final boolean g() {
        return true;
    }

    @Override // dd1
    public final void h(gn0 gn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int p1 = cyb.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = cyb.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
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
        if (goa.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // dd1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // dd1
    public final void w() {
        this.N.setReversed(true);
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
        this.N.setLayoutParams(h3f.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // hd1, dd1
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
            hd1 d0 = photoViewer.d0();
            gk8 gk8Var = photoViewer.W1;
            if (d0 != gk8Var || !gk8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        hd1 d02 = photoViewer.d0();
                        gk8 gk8Var2 = photoViewer.W1;
                        if (d02 != gk8Var2 || !gk8Var2.M.c()) {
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

    @Override // dd1
    public final void y() {
        zc1 zc1Var = this.N;
        if (zc1Var != null) {
            zc1Var.setTranslationY(getEditTextHeight());
        }
    }
}

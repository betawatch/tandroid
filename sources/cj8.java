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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cj8 extends ed1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, bva bvaVar, FrameLayout frameLayout, ewb ewbVar, cn0 cn0Var, kh8 kh8Var) {
        super(contextThemeWrapper, zVar, bvaVar, frameLayout, ewbVar, cn0Var, kh8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // ed1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.u1.v2();
    }

    @Override // ed1
    public final void B() {
        z();
        bj8 bj8Var = this.u1.V1;
        if (bj8Var != null) {
            bj8Var.z();
        }
    }

    @Override // ed1
    public final boolean G() {
        uk8 uk8Var = this.u1.d;
        return uk8Var != null && uk8Var.l();
    }

    @Override // ad1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        e41 e41Var = photoViewer.t7;
        if (e41Var == null || e41.x != e41Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // ad1
    public final boolean g() {
        return true;
    }

    @Override // ad1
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
        int r1 = jwb.r1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int r12 = jwb.r1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, gn0Var, r1, r12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (uma.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // ad1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // ad1
    public final void w() {
        this.N.setReversed(true);
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        hw1 hw1Var = photoViewer.k4;
        wc1 wc1Var = this.N;
        if (hw1Var != null) {
            wc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            wc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
        this.N.setLayoutParams(b1f.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // ed1, ad1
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
            ed1 d0 = photoViewer.d0();
            cj8 cj8Var = photoViewer.W1;
            if (d0 != cj8Var || !cj8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        ed1 d02 = photoViewer.d0();
                        cj8 cj8Var2 = photoViewer.W1;
                        if (d02 != cj8Var2 || !cj8Var2.M.c()) {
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

    @Override // ad1
    public final void y() {
        wc1 wc1Var = this.N;
        if (wc1Var != null) {
            wc1Var.setTranslationY(getEditTextHeight());
        }
    }
}

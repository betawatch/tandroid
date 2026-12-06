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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gi8 extends zc1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, kua kuaVar, FrameLayout frameLayout, nvb nvbVar, wm0 wm0Var, og8 og8Var) {
        super(contextThemeWrapper, zVar, kuaVar, frameLayout, nvbVar, wm0Var, og8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // zc1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.u1.v2();
    }

    @Override // zc1
    public final void B() {
        z();
        fi8 fi8Var = this.u1.V1;
        if (fi8Var != null) {
            fi8Var.z();
        }
    }

    @Override // zc1
    public final boolean G() {
        wj8 wj8Var = this.u1.d;
        return wj8Var != null && wj8Var.l();
    }

    @Override // vc1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        z31 z31Var = photoViewer.t7;
        if (z31Var == null || z31.x != z31Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // vc1
    public final boolean g() {
        return true;
    }

    @Override // vc1
    public final void h(an0 an0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int r1 = svb.r1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int r12 = svb.r1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, an0Var, r1, r12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (fma.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // vc1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // vc1
    public final void w() {
        this.N.setReversed(true);
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        gw1 gw1Var = photoViewer.k4;
        rc1 rc1Var = this.N;
        if (gw1Var != null) {
            rc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            rc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
        this.N.setLayoutParams(n0f.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // zc1, vc1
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
            zc1 d0 = photoViewer.d0();
            gi8 gi8Var = photoViewer.W1;
            if (d0 != gi8Var || !gi8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        zc1 d02 = photoViewer.d0();
                        gi8 gi8Var2 = photoViewer.W1;
                        if (d02 != gi8Var2 || !gi8Var2.M.c()) {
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

    @Override // vc1
    public final void y() {
        rc1 rc1Var = this.N;
        if (rc1Var != null) {
            rc1Var.setTranslationY(getEditTextHeight());
        }
    }
}

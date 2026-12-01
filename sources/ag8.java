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
import org.telegram.ui.z;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ag8 extends hc1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag8(PhotoViewer photoViewer, Context context, z zVar, vra vraVar, FrameLayout frameLayout, ysb ysbVar, em0 em0Var, ie8 ie8Var) {
        super(context, zVar, vraVar, frameLayout, ysbVar, em0Var, ie8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // hc1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.u1.v2();
    }

    @Override // hc1
    public final void B() {
        z();
        bg8 bg8Var = this.u1.W1;
        if (bg8Var != null) {
            bg8Var.z();
        }
    }

    @Override // hc1
    public final boolean G() {
        qh8 qh8Var = this.u1.d;
        return qh8Var != null && qh8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.u1;
        qh8 qh8Var = photoViewer.d;
        D(qh8Var != null && qh8Var.l() && (photoViewer.V1.M.c() || !(photoViewer.s1 || TextUtils.isEmpty(photoViewer.d0().getText()))), true);
    }

    @Override // dc1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        h31 h31Var = photoViewer.t7;
        if (h31Var == null || h31.x != h31Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // dc1
    public final void h(im0 im0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Y1.getX()) + f2, ((-getY()) - photoViewer.Y1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int p1 = ctb.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = ctb.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, im0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (vja.Z && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // dc1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // hc1, dc1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // hc1, dc1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.u1;
        c7 c7Var = photoViewer.f1;
        float f2 = 1.0f - f;
        c7Var.setAlpha((c7Var.getTag() != null ? 1 : 0) * f2);
        zc6 zc6Var = photoViewer.g1;
        zc6Var.setAlpha((zc6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.X7;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // dc1
    public final void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        ov1 ov1Var = photoViewer.k4;
        zb1 zb1Var = this.N;
        if (ov1Var != null) {
            zb1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            zb1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // hc1, dc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.u1;
        super.x(i - photoViewer.t2.bottom);
        h31 h31Var = h31.x;
        if (h31Var != null) {
            h31Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.S0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.Q0.getHeight())).setDuration(250L).setInterpolator(gb.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.G.animate();
        if (photoViewer.K) {
            hc1 d0 = photoViewer.d0();
            bg8 bg8Var = photoViewer.W1;
            if (d0 != bg8Var || !bg8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        hc1 d02 = photoViewer.d0();
                        bg8 bg8Var2 = photoViewer.W1;
                        if (d02 != bg8Var2 || !bg8Var2.M.c()) {
                            z = true;
                        }
                    }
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

    @Override // dc1
    public final void y() {
        zb1 zb1Var = this.N;
        if (zb1Var != null) {
            zb1Var.setTranslationY(((-getEditTextHeight()) - gl.M(14.0f)) - this.M.l);
        }
    }
}

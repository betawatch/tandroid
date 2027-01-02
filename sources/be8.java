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
import org.telegram.ui.w;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class be8 extends oc1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be8(PhotoViewer photoViewer, Context context, w wVar, gla glaVar, FrameLayout frameLayout, ave aveVar, kn0 kn0Var, lc8 lc8Var) {
        super(context, wVar, glaVar, frameLayout, aveVar, kn0Var, lc8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // oc1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.x1.w2();
    }

    @Override // oc1
    public final void B() {
        z();
        ce8 ce8Var = this.x1.Z1;
        if (ce8Var != null) {
            ce8Var.z();
        }
    }

    @Override // oc1
    public final boolean G() {
        qf8 qf8Var = this.x1.d;
        return qf8Var != null && qf8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.x1;
        qf8 qf8Var = photoViewer.d;
        D(qf8Var != null && qf8Var.l() && (photoViewer.Y1.P.c() || !(photoViewer.v1 || TextUtils.isEmpty(photoViewer.d0().getText()))), true);
    }

    @Override // kc1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        w31 w31Var = photoViewer.A7;
        if (w31Var == null || w31.x != w31Var) {
            return photoViewer.d2(photoViewer.i0);
        }
        return false;
    }

    @Override // kc1
    public final void h(on0 on0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.w1.rewind();
        this.w1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.w1);
        PhotoViewer photoViewer = this.x1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.b2.getX()) + f2, ((-getY()) - photoViewer.b2.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int q1 = eve.q1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int q12 = eve.q1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, on0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (yda.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // kc1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // oc1, kc1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // oc1, kc1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.x1;
        e7 e7Var = photoViewer.i1;
        float f2 = 1.0f - f;
        e7Var.setAlpha((e7Var.getTag() != null ? 1 : 0) * f2);
        cb6 cb6Var = photoViewer.j1;
        cb6Var.setAlpha((cb6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.f8;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // kc1
    public final void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        ku1 ku1Var = photoViewer.n4;
        gc1 gc1Var = this.Q;
        if (ku1Var != null) {
            gc1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            gc1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // oc1, kc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.x1;
        super.x(i - photoViewer.w2.bottom);
        w31 w31Var = w31.x;
        if (w31Var != null) {
            w31Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.V0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.T0.getHeight())).setDuration(250L).setInterpolator(kb.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.J.animate();
        if (photoViewer.N) {
            oc1 d0 = photoViewer.d0();
            ce8 ce8Var = photoViewer.Z1;
            if (d0 != ce8Var || !ce8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        oc1 d02 = photoViewer.d0();
                        ce8 ce8Var2 = photoViewer.Z1;
                        if (d02 != ce8Var2 || !ce8Var2.P.c()) {
                            z = true;
                        }
                    }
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

    @Override // kc1
    public final void y() {
        gc1 gc1Var = this.Q;
        if (gc1Var != null) {
            gc1Var.setTranslationY(((-getEditTextHeight()) - pm.M(14.0f)) - this.P.l);
        }
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class et9 extends ys9 {
    public final TL_iv.pageBlockDetails Z;
    public final bu9 a0;
    public final bu9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public e61 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public et9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(cu9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        bu9 bu9Var = new bu9(cu9Var, spannableStringBuilder, o40.d(16.0f, this.c - bm.M(53.0f), 0));
        this.a0 = bu9Var;
        this.b0 = new bu9[]{bu9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(cyb.u0(cu9Var.D() ? cyb.nl : cyb.ml, cu9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // ys9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        cu9 cu9Var = this.a;
        rect.set(i4 - cu9Var.S, i3, (cu9Var.C + cu9Var.T) - rect2.right, j0() + i3);
    }

    @Override // ys9
    public final int D() {
        return 1;
    }

    @Override // ys9
    public final CharSequence E() {
        return hi6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // ys9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? ys9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(hi6.M0(2131753972, null), ", ", hi6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // ys9
    public final int K() {
        return L();
    }

    @Override // ys9
    public final int L() {
        Rect rect = this.b;
        return bm.M(16.0f) + this.a0.r() + bm.M(53.0f) + rect.left + rect.right;
    }

    @Override // ys9
    public final pwb[] M() {
        return this.b0;
    }

    @Override // ys9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // ys9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // ys9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // ys9
    public final void X(Canvas canvas) {
        e61 e61Var = this.e0;
        float a = e61Var != null ? e61Var.a(0.02f) : 1.0f;
        cu9 cu9Var = this.a;
        float f = -cu9Var.S;
        int i = cu9Var.C + cu9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = cyb.u0(cu9Var.D() ? cyb.nl : cyb.ml, cu9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(bm.O(22.6f) + f, bm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(bm.M(53.0f) + f, bm.M(14.0f));
        bu9 bu9Var = this.a0;
        bu9Var.d(canvas, bu9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || cu9Var.s) {
            return;
        }
        int u02 = cyb.u0(cu9Var.D() ? cyb.pl : cyb.ol, cu9Var.D);
        Paint paint = this.d0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // ys9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        cu9 cu9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            e61 e61Var = this.e0;
            if (e61Var == null && (view = cu9Var.Q) != null) {
                e61Var = new e61(view);
                this.e0 = e61Var;
            }
            if (e61Var != null) {
                e61Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                e61 e61Var2 = this.e0;
                if (e61Var2 != null) {
                    e61Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        e61 e61Var3 = this.e0;
        if (e61Var3 != null) {
            e61Var3.c(false);
        }
        View view2 = cu9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // ys9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = bm.M(53.0f) + (i - this.a.S);
        bu9 bu9Var = this.a0;
        bu9Var.c = M - bu9Var.f;
        bu9Var.d = bm.M(14.0f) + i2;
        bu9Var.e = i3;
    }

    public final int j0() {
        return d37.e(12.66f, this.a0.b.getHeight() + bm.M(14.0f), bm.M(27.82f));
    }

    public final void k0() {
        cu9 cu9Var = this.a;
        cu9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        cu9Var.s = true;
        cu9Var.P();
        View view = cu9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yd2 yd2Var = cu9Var.E;
        sd2 sd2Var = cu9Var.F;
        if (yd2Var == null || sd2Var == null) {
            return;
        }
        sd2Var.H1(yd2Var, true, true);
    }

    @Override // ys9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        ys9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // ys9
    public final boolean v(CharacterStyle characterStyle, int i, qs9 qs9Var) {
        if (!this.a0.o(characterStyle, qs9Var)) {
            return false;
        }
        Rect rect = this.b;
        qs9Var.e = (bm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        qs9Var.f = bm.M(14.0f) + i + rect.top;
        return true;
    }
}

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rm9 extends lm9 {
    public final TL_iv.pageBlockDetails X;
    public final on9 Y;
    public final on9[] Z;
    public final AnimatedArrowDrawable a0;
    public final Paint b0;
    public w41 c0;
    public boolean d0;
    public float e0;
    public float f0;

    public rm9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(pn9Var, rect, i);
        this.b0 = new Paint(1);
        this.X = pageblockdetails;
        on9 on9Var = new on9(pn9Var, spannableStringBuilder, b00.d(16.0f, this.c - gl.M(53.0f), 0));
        this.Y = on9Var;
        this.Z = new on9[]{on9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(pqb.v0(pn9Var.D() ? pqb.vl : pqb.ul, pn9Var.D));
        this.a0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // lm9
    public final int A() {
        return 1;
    }

    @Override // lm9
    public final CharSequence C() {
        return sc6.M0(this.X.open ? 2131754878 : 2131754888, null);
    }

    @Override // lm9
    public final CharSequence D(int i) {
        StaticLayout staticLayout = this.Y.b;
        CharSequence g0 = staticLayout != null ? lm9.g0(staticLayout.getText()) : null;
        return TextUtils.concat(sc6.M0(2131753972, null), ", ", sc6.M0(this.X.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(g0) ? "" : TextUtils.concat(", ", g0));
    }

    @Override // lm9
    public final int H() {
        Rect rect = this.b;
        return h0() + rect.top + rect.bottom;
    }

    @Override // lm9
    public final int I() {
        return J();
    }

    @Override // lm9
    public final int J() {
        Rect rect = this.b;
        return gl.M(16.0f) + this.Y.r() + gl.M(53.0f) + rect.left + rect.right;
    }

    @Override // lm9
    public final apb[] K() {
        return this.Z;
    }

    @Override // lm9
    public final void S() {
        this.Y.i(this.W);
    }

    @Override // lm9
    public final boolean T(int i, View view) {
        i0();
        return true;
    }

    @Override // lm9
    public final void U() {
        this.Y.f(this.W);
    }

    @Override // lm9
    public final void V(Canvas canvas) {
        w41 w41Var = this.c0;
        float a = w41Var != null ? w41Var.a(0.02f) : 1.0f;
        pn9 pn9Var = this.a;
        float f = -pn9Var.S;
        int i = pn9Var.C + pn9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, h0() / 2.0f);
        }
        int v0 = pqb.v0(pn9Var.D() ? pqb.vl : pqb.ul, pn9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.a0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(gl.O(22.6f) + f, gl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(gl.M(53.0f) + f, gl.M(14.0f));
        on9 on9Var = this.Y;
        on9Var.d(canvas, on9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.X.open || pn9Var.s) {
            return;
        }
        int v02 = pqb.v0(pn9Var.D() ? pqb.xl : pqb.wl, pn9Var.D);
        Paint paint = this.b0;
        paint.setColor(v02);
        canvas.drawRect(f, h0() - 1.0f, f2, h0(), paint);
    }

    @Override // lm9
    public final boolean X(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        pn9 pn9Var = this.a;
        if (actionMasked == 0) {
            this.d0 = true;
            w41 w41Var = this.c0;
            if (w41Var == null && (view = pn9Var.Q) != null) {
                w41Var = new w41(view);
                this.c0 = w41Var;
            }
            if (w41Var != null) {
                w41Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.d0 = false;
                w41 w41Var2 = this.c0;
                if (w41Var2 != null) {
                    w41Var2.c(false);
                }
            }
            return this.d0;
        }
        if (!this.d0) {
            return false;
        }
        this.d0 = false;
        w41 w41Var3 = this.c0;
        if (w41Var3 != null) {
            w41Var3.c(false);
        }
        View view2 = pn9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        i0();
        return true;
    }

    @Override // lm9
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        int M = gl.M(53.0f) + (i - this.a.S);
        on9 on9Var = this.Y;
        on9Var.c = M - on9Var.f;
        on9Var.d = gl.M(14.0f) + i2;
        on9Var.e = i3;
    }

    public final int h0() {
        return uv6.e(12.66f, this.Y.b.getHeight() + gl.M(14.0f), gl.M(27.82f));
    }

    public final void i0() {
        pn9 pn9Var = this.a;
        pn9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.X;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.a0.a(!z ? 0.0f : 1.0f);
        pn9Var.s = true;
        pn9Var.P();
        View view = pn9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        ec2 ec2Var = pn9Var.E;
        yb2 yb2Var = pn9Var.F;
        if (ec2Var == null || yb2Var == null) {
            return;
        }
        yb2Var.r1(ec2Var, true, true);
    }

    @Override // lm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        lm9.k(spannableStringBuilder, this.Y, this.Z);
    }

    @Override // lm9
    public final boolean t(CharacterStyle characterStyle, int i, dm9 dm9Var) {
        if (!this.Y.o(characterStyle, dm9Var)) {
            return false;
        }
        Rect rect = this.b;
        dm9Var.e = (gl.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        dm9Var.f = gl.M(14.0f) + i + rect.top;
        return true;
    }

    @Override // lm9
    public final void z(int i, Rect rect) {
        int i2 = (int) this.N;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        pn9 pn9Var = this.a;
        rect.set(i4 - pn9Var.S, i3, (pn9Var.C + pn9Var.T) - rect2.right, h0() + i3);
    }
}

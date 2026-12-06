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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ir9 extends cr9 {
    public final TL_iv.pageBlockDetails Z;
    public final fs9 a0;
    public final fs9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public z51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public ir9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(gs9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        fs9 fs9Var = new fs9(gs9Var, spannableStringBuilder, f10.d(16.0f, this.c - ul.M(53.0f), 0));
        this.a0 = fs9Var;
        this.b0 = new fs9[]{fs9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(svb.w0(gs9Var.D() ? svb.tl : svb.sl, gs9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // cr9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        gs9 gs9Var = this.a;
        rect.set(i4 - gs9Var.S, i3, (gs9Var.C + gs9Var.T) - rect2.right, j0() + i3);
    }

    @Override // cr9
    public final int D() {
        return 1;
    }

    @Override // cr9
    public final CharSequence E() {
        return fg6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // cr9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? cr9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(fg6.M0(2131753972, null), ", ", fg6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // cr9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // cr9
    public final int K() {
        return L();
    }

    @Override // cr9
    public final int L() {
        Rect rect = this.b;
        return ul.M(16.0f) + this.a0.r() + ul.M(53.0f) + rect.left + rect.right;
    }

    @Override // cr9
    public final dub[] M() {
        return this.b0;
    }

    @Override // cr9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // cr9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // cr9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // cr9
    public final void X(Canvas canvas) {
        z51 z51Var = this.e0;
        float a = z51Var != null ? z51Var.a(0.02f) : 1.0f;
        gs9 gs9Var = this.a;
        float f = -gs9Var.S;
        int i = gs9Var.C + gs9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int w0 = svb.w0(gs9Var.D() ? svb.tl : svb.sl, gs9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(w0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(ul.O(22.6f) + f, ul.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(ul.M(53.0f) + f, ul.M(14.0f));
        fs9 fs9Var = this.a0;
        fs9Var.d(canvas, fs9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || gs9Var.s) {
            return;
        }
        int w02 = svb.w0(gs9Var.D() ? svb.vl : svb.ul, gs9Var.D);
        Paint paint = this.d0;
        paint.setColor(w02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // cr9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        gs9 gs9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            z51 z51Var = this.e0;
            if (z51Var == null && (view = gs9Var.Q) != null) {
                z51Var = new z51(view);
                this.e0 = z51Var;
            }
            if (z51Var != null) {
                z51Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                z51 z51Var2 = this.e0;
                if (z51Var2 != null) {
                    z51Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        z51 z51Var3 = this.e0;
        if (z51Var3 != null) {
            z51Var3.c(false);
        }
        View view2 = gs9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // cr9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = ul.M(53.0f) + (i - this.a.S);
        fs9 fs9Var = this.a0;
        fs9Var.c = M - fs9Var.f;
        fs9Var.d = ul.M(14.0f) + i2;
        fs9Var.e = i3;
    }

    public final int j0() {
        return ez6.e(12.66f, this.a0.b.getHeight() + ul.M(14.0f), ul.M(27.82f));
    }

    public final void k0() {
        gs9 gs9Var = this.a;
        gs9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        gs9Var.s = true;
        gs9Var.P();
        View view = gs9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        qd2 qd2Var = gs9Var.E;
        kd2 kd2Var = gs9Var.F;
        if (qd2Var == null || kd2Var == null) {
            return;
        }
        kd2Var.u1(qd2Var, true, true);
    }

    @Override // cr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        cr9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // cr9
    public final boolean v(CharacterStyle characterStyle, int i, uq9 uq9Var) {
        if (!this.a0.o(characterStyle, uq9Var)) {
            return false;
        }
        Rect rect = this.b;
        uq9Var.e = (ul.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        uq9Var.f = ul.M(14.0f) + i + rect.top;
        return true;
    }
}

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
import org.telegram.ui.Components.AnimatedArrowDrawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ho9 extends bo9 {
    public final mkc c0;
    public final ep9 d0;
    public final ep9[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public a61 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public ho9(fp9 fp9Var, Rect rect, int i, mkc mkcVar, SpannableStringBuilder spannableStringBuilder) {
        super(fp9Var, rect, i);
        this.g0 = new Paint(1);
        this.c0 = mkcVar;
        ep9 ep9Var = new ep9(fp9Var, spannableStringBuilder, c50.d(16.0f, this.c - pm.M(53.0f), 0));
        this.d0 = ep9Var;
        this.e0 = new ep9[]{ep9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(ave.u0(fp9Var.D() ? ave.nl : ave.ml, fp9Var.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(mkcVar.open ? 0.0f : 1.0f);
    }

    @Override // bo9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        fp9 fp9Var = this.a;
        rect.set(i4 - fp9Var.S, i3, (fp9Var.C + fp9Var.T) - rect2.right, j0() + i3);
    }

    @Override // bo9
    public final int C() {
        return 1;
    }

    @Override // bo9
    public final CharSequence D() {
        return rf6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // bo9
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? bo9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(rf6.M0(2131753940, null), ", ", rf6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // bo9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // bo9
    public final int K() {
        return L();
    }

    @Override // bo9
    public final int L() {
        Rect rect = this.b;
        return pm.M(16.0f) + this.d0.r() + pm.M(53.0f) + rect.left + rect.right;
    }

    @Override // bo9
    public final kte[] M() {
        return this.e0;
    }

    @Override // bo9
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // bo9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // bo9
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override // bo9
    public final void X(Canvas canvas) {
        a61 a61Var = this.h0;
        float a = a61Var != null ? a61Var.a(0.02f) : 1.0f;
        fp9 fp9Var = this.a;
        float f = -fp9Var.S;
        int i = fp9Var.C + fp9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = ave.u0(fp9Var.D() ? ave.nl : ave.ml, fp9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(pm.O(22.6f) + f, pm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(pm.M(53.0f) + f, pm.M(14.0f));
        ep9 ep9Var = this.d0;
        ep9Var.d(canvas, ep9Var.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || fp9Var.s) {
            return;
        }
        int u02 = ave.u0(fp9Var.D() ? ave.pl : ave.ol, fp9Var.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // bo9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        fp9 fp9Var = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            a61 a61Var = this.h0;
            if (a61Var == null && (view = fp9Var.Q) != null) {
                a61Var = new a61(view);
                this.h0 = a61Var;
            }
            if (a61Var != null) {
                a61Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                a61 a61Var2 = this.h0;
                if (a61Var2 != null) {
                    a61Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        a61 a61Var3 = this.h0;
        if (a61Var3 != null) {
            a61Var3.c(false);
        }
        View view2 = fp9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // bo9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = pm.M(53.0f) + (i - this.a.S);
        ep9 ep9Var = this.d0;
        ep9Var.c = M - ep9Var.f;
        ep9Var.d = pm.M(14.0f) + i2;
        ep9Var.e = i3;
    }

    public final int j0() {
        return zo6.f(12.66f, this.d0.b.getHeight() + pm.M(14.0f), pm.M(27.82f));
    }

    public final void k0() {
        fp9 fp9Var = this.a;
        fp9Var.W();
        mkc mkcVar = this.c0;
        boolean z = mkcVar.open;
        mkcVar.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        fp9Var.s = true;
        fp9Var.P();
        View view = fp9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        hc2 hc2Var = fp9Var.E;
        ac2 ac2Var = fp9Var.F;
        if (hc2Var == null || ac2Var == null) {
            return;
        }
        ac2Var.r1(hc2Var, true, true);
    }

    @Override // bo9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bo9.n(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // bo9
    public final boolean v(CharacterStyle characterStyle, int i, un9 un9Var) {
        if (!this.d0.o(characterStyle, un9Var)) {
            return false;
        }
        Rect rect = this.b;
        un9Var.e = (pm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        un9Var.f = pm.M(14.0f) + i + rect.top;
        return true;
    }
}

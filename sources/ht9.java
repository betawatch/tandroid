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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ht9 extends bt9 {
    public final TL_iv.pageBlockDetails Z;
    public final fu9 a0;
    public final fu9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public e61 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public ht9(gu9 gu9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(gu9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        fu9 fu9Var = new fu9(gu9Var, spannableStringBuilder, o40.d(16.0f, this.c - bm.M(53.0f), 0));
        this.a0 = fu9Var;
        this.b0 = new fu9[]{fu9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(gyb.u0(gu9Var.D() ? gyb.nl : gyb.ml, gu9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // bt9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        gu9 gu9Var = this.a;
        rect.set(i4 - gu9Var.S, i3, (gu9Var.C + gu9Var.T) - rect2.right, j0() + i3);
    }

    @Override // bt9
    public final int D() {
        return 1;
    }

    @Override // bt9
    public final CharSequence E() {
        return ki6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // bt9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? bt9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(ki6.M0(2131753972, null), ", ", ki6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // bt9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // bt9
    public final int K() {
        return L();
    }

    @Override // bt9
    public final int L() {
        Rect rect = this.b;
        return bm.M(16.0f) + this.a0.r() + bm.M(53.0f) + rect.left + rect.right;
    }

    @Override // bt9
    public final twb[] M() {
        return this.b0;
    }

    @Override // bt9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // bt9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // bt9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // bt9
    public final void X(Canvas canvas) {
        e61 e61Var = this.e0;
        float a = e61Var != null ? e61Var.a(0.02f) : 1.0f;
        gu9 gu9Var = this.a;
        float f = -gu9Var.S;
        int i = gu9Var.C + gu9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = gyb.u0(gu9Var.D() ? gyb.nl : gyb.ml, gu9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(bm.O(22.6f) + f, bm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(bm.M(53.0f) + f, bm.M(14.0f));
        fu9 fu9Var = this.a0;
        fu9Var.d(canvas, fu9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || gu9Var.s) {
            return;
        }
        int u02 = gyb.u0(gu9Var.D() ? gyb.pl : gyb.ol, gu9Var.D);
        Paint paint = this.d0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // bt9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        gu9 gu9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            e61 e61Var = this.e0;
            if (e61Var == null && (view = gu9Var.Q) != null) {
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
        View view2 = gu9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // bt9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = bm.M(53.0f) + (i - this.a.S);
        fu9 fu9Var = this.a0;
        fu9Var.c = M - fu9Var.f;
        fu9Var.d = bm.M(14.0f) + i2;
        fu9Var.e = i3;
    }

    public final int j0() {
        return g37.e(12.66f, this.a0.b.getHeight() + bm.M(14.0f), bm.M(27.82f));
    }

    public final void k0() {
        gu9 gu9Var = this.a;
        gu9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        gu9Var.s = true;
        gu9Var.P();
        View view = gu9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yd2 yd2Var = gu9Var.E;
        sd2 sd2Var = gu9Var.F;
        if (yd2Var == null || sd2Var == null) {
            return;
        }
        sd2Var.H1(yd2Var, true, true);
    }

    @Override // bt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bt9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // bt9
    public final boolean v(CharacterStyle characterStyle, int i, ts9 ts9Var) {
        if (!this.a0.o(characterStyle, ts9Var)) {
            return false;
        }
        Rect rect = this.b;
        ts9Var.e = (bm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        ts9Var.f = bm.M(14.0f) + i + rect.top;
        return true;
    }
}

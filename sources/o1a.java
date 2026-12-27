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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o1a extends i1a {
    public final TL_iv.pageBlockDetails c0;
    public final l2a d0;
    public final l2a[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public p71 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public o1a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(m2aVar, rect, i);
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        l2a l2aVar = new l2a(m2aVar, spannableStringBuilder, w50.d(16.0f, this.c - an.M(53.0f), 0));
        this.d0 = l2aVar;
        this.e0 = new l2a[]{l2aVar};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(ord.u0(m2aVar.D() ? ord.nl : ord.ml, m2aVar.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // i1a
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        m2a m2aVar = this.a;
        rect.set(i4 - m2aVar.S, i3, (m2aVar.C + m2aVar.T) - rect2.right, j0() + i3);
    }

    @Override // i1a
    public final int C() {
        return 1;
    }

    @Override // i1a
    public final CharSequence D() {
        return qo6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // i1a
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? i1a.i0(staticLayout.getText()) : null;
        return TextUtils.concat(qo6.M0(2131753940, null), ", ", qo6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // i1a
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // i1a
    public final int K() {
        return L();
    }

    @Override // i1a
    public final int L() {
        Rect rect = this.b;
        return an.M(16.0f) + this.d0.r() + an.M(53.0f) + rect.left + rect.right;
    }

    @Override // i1a
    public final aqd[] M() {
        return this.e0;
    }

    @Override // i1a
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // i1a
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // i1a
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override // i1a
    public final void X(Canvas canvas) {
        p71 p71Var = this.h0;
        float a = p71Var != null ? p71Var.a(0.02f) : 1.0f;
        m2a m2aVar = this.a;
        float f = -m2aVar.S;
        int i = m2aVar.C + m2aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = ord.u0(m2aVar.D() ? ord.nl : ord.ml, m2aVar.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(an.O(22.6f) + f, an.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(an.M(53.0f) + f, an.M(14.0f));
        l2a l2aVar = this.d0;
        l2aVar.d(canvas, l2aVar.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || m2aVar.s) {
            return;
        }
        int u02 = ord.u0(m2aVar.D() ? ord.pl : ord.ol, m2aVar.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // i1a
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        m2a m2aVar = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            p71 p71Var = this.h0;
            if (p71Var == null && (view = m2aVar.Q) != null) {
                p71Var = new p71(view);
                this.h0 = p71Var;
            }
            if (p71Var != null) {
                p71Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                p71 p71Var2 = this.h0;
                if (p71Var2 != null) {
                    p71Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        p71 p71Var3 = this.h0;
        if (p71Var3 != null) {
            p71Var3.c(false);
        }
        View view2 = m2aVar.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // i1a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = an.M(53.0f) + (i - this.a.S);
        l2a l2aVar = this.d0;
        l2aVar.c = M - l2aVar.f;
        l2aVar.d = an.M(14.0f) + i2;
        l2aVar.e = i3;
    }

    public final int j0() {
        return qz6.d(12.66f, this.d0.b.getHeight() + an.M(14.0f), an.M(27.82f));
    }

    public final void k0() {
        m2a m2aVar = this.a;
        m2aVar.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        m2aVar.s = true;
        m2aVar.P();
        View view = m2aVar.Q;
        if (view != null) {
            view.invalidate();
        }
        wf2 wf2Var = m2aVar.E;
        pf2 pf2Var = m2aVar.F;
        if (wf2Var == null || pf2Var == null) {
            return;
        }
        pf2Var.s1(wf2Var, true, true);
    }

    @Override // i1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        i1a.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // i1a
    public final boolean v(CharacterStyle characterStyle, int i, a1a a1aVar) {
        if (!this.d0.o(characterStyle, a1aVar)) {
            return false;
        }
        Rect rect = this.b;
        a1aVar.e = (an.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        a1aVar.f = an.M(14.0f) + i + rect.top;
        return true;
    }
}

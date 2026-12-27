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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p0a extends j0a {
    public final TL_iv.pageBlockDetails c0;
    public final m1a d0;
    public final m1a[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public o71 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public p0a(n1a n1aVar, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(n1aVar, rect, i);
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        m1a m1aVar = new m1a(n1aVar, spannableStringBuilder, w50.d(16.0f, this.c - an.M(53.0f), 0));
        this.d0 = m1aVar;
        this.e0 = new m1a[]{m1aVar};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(fqd.u0(n1aVar.D() ? fqd.nl : fqd.ml, n1aVar.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // j0a
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        n1a n1aVar = this.a;
        rect.set(i4 - n1aVar.S, i3, (n1aVar.C + n1aVar.T) - rect2.right, j0() + i3);
    }

    @Override // j0a
    public final int C() {
        return 1;
    }

    @Override // j0a
    public final CharSequence D() {
        return oo6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // j0a
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? j0a.i0(staticLayout.getText()) : null;
        return TextUtils.concat(oo6.M0(2131753940, null), ", ", oo6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // j0a
    public final int K() {
        return L();
    }

    @Override // j0a
    public final int L() {
        Rect rect = this.b;
        return an.M(16.0f) + this.d0.r() + an.M(53.0f) + rect.left + rect.right;
    }

    @Override // j0a
    public final rod[] M() {
        return this.e0;
    }

    @Override // j0a
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // j0a
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // j0a
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override // j0a
    public final void X(Canvas canvas) {
        o71 o71Var = this.h0;
        float a = o71Var != null ? o71Var.a(0.02f) : 1.0f;
        n1a n1aVar = this.a;
        float f = -n1aVar.S;
        int i = n1aVar.C + n1aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = fqd.u0(n1aVar.D() ? fqd.nl : fqd.ml, n1aVar.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(an.O(22.6f) + f, an.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(an.M(53.0f) + f, an.M(14.0f));
        m1a m1aVar = this.d0;
        m1aVar.d(canvas, m1aVar.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || n1aVar.s) {
            return;
        }
        int u02 = fqd.u0(n1aVar.D() ? fqd.pl : fqd.ol, n1aVar.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // j0a
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        n1a n1aVar = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            o71 o71Var = this.h0;
            if (o71Var == null && (view = n1aVar.Q) != null) {
                o71Var = new o71(view);
                this.h0 = o71Var;
            }
            if (o71Var != null) {
                o71Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                o71 o71Var2 = this.h0;
                if (o71Var2 != null) {
                    o71Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        o71 o71Var3 = this.h0;
        if (o71Var3 != null) {
            o71Var3.c(false);
        }
        View view2 = n1aVar.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // j0a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = an.M(53.0f) + (i - this.a.S);
        m1a m1aVar = this.d0;
        m1aVar.c = M - m1aVar.f;
        m1aVar.d = an.M(14.0f) + i2;
        m1aVar.e = i3;
    }

    public final int j0() {
        return cz6.d(12.66f, this.d0.b.getHeight() + an.M(14.0f), an.M(27.82f));
    }

    public final void k0() {
        n1a n1aVar = this.a;
        n1aVar.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        n1aVar.s = true;
        n1aVar.P();
        View view = n1aVar.Q;
        if (view != null) {
            view.invalidate();
        }
        vf2 vf2Var = n1aVar.E;
        of2 of2Var = n1aVar.F;
        if (vf2Var == null || of2Var == null) {
            return;
        }
        of2Var.r1(vf2Var, true, true);
    }

    @Override // j0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        j0a.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // j0a
    public final boolean v(CharacterStyle characterStyle, int i, b0a b0aVar) {
        if (!this.d0.o(characterStyle, b0aVar)) {
            return false;
        }
        Rect rect = this.b;
        b0aVar.e = (an.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        b0aVar.f = an.M(14.0f) + i + rect.top;
        return true;
    }
}

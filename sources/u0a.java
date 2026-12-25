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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u0a extends o0a {
    public final TL_iv.pageBlockDetails c0;
    public final r1a d0;
    public final r1a[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public t71 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public u0a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(s1aVar, rect, i);
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        r1a r1aVar = new r1a(s1aVar, spannableStringBuilder, y50.d(16.0f, this.c - cn.M(53.0f), 0));
        this.d0 = r1aVar;
        this.e0 = new r1a[]{r1aVar};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(d7c.u0(s1aVar.D() ? d7c.nl : d7c.ml, s1aVar.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // o0a
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        s1a s1aVar = this.a;
        rect.set(i4 - s1aVar.S, i3, (s1aVar.C + s1aVar.T) - rect2.right, j0() + i3);
    }

    @Override // o0a
    public final int C() {
        return 1;
    }

    @Override // o0a
    public final CharSequence D() {
        return uo6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // o0a
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? o0a.i0(staticLayout.getText()) : null;
        return TextUtils.concat(uo6.M0(2131753940, null), ", ", uo6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // o0a
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // o0a
    public final int K() {
        return L();
    }

    @Override // o0a
    public final int L() {
        Rect rect = this.b;
        return cn.M(16.0f) + this.d0.r() + cn.M(53.0f) + rect.left + rect.right;
    }

    @Override // o0a
    public final p5c[] M() {
        return this.e0;
    }

    @Override // o0a
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // o0a
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // o0a
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override // o0a
    public final void X(Canvas canvas) {
        t71 t71Var = this.h0;
        float a = t71Var != null ? t71Var.a(0.02f) : 1.0f;
        s1a s1aVar = this.a;
        float f = -s1aVar.S;
        int i = s1aVar.C + s1aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = d7c.u0(s1aVar.D() ? d7c.nl : d7c.ml, s1aVar.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(cn.O(22.6f) + f, cn.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(cn.M(53.0f) + f, cn.M(14.0f));
        r1a r1aVar = this.d0;
        r1aVar.d(canvas, r1aVar.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || s1aVar.s) {
            return;
        }
        int u02 = d7c.u0(s1aVar.D() ? d7c.pl : d7c.ol, s1aVar.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // o0a
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        s1a s1aVar = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            t71 t71Var = this.h0;
            if (t71Var == null && (view = s1aVar.Q) != null) {
                t71Var = new t71(view);
                this.h0 = t71Var;
            }
            if (t71Var != null) {
                t71Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                t71 t71Var2 = this.h0;
                if (t71Var2 != null) {
                    t71Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        t71 t71Var3 = this.h0;
        if (t71Var3 != null) {
            t71Var3.c(false);
        }
        View view2 = s1aVar.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // o0a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = cn.M(53.0f) + (i - this.a.S);
        r1a r1aVar = this.d0;
        r1aVar.c = M - r1aVar.f;
        r1aVar.d = cn.M(14.0f) + i2;
        r1aVar.e = i3;
    }

    public final int j0() {
        return jz6.d(12.66f, this.d0.b.getHeight() + cn.M(14.0f), cn.M(27.82f));
    }

    public final void k0() {
        s1a s1aVar = this.a;
        s1aVar.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        s1aVar.s = true;
        s1aVar.P();
        View view = s1aVar.Q;
        if (view != null) {
            view.invalidate();
        }
        dg2 dg2Var = s1aVar.E;
        wf2 wf2Var = s1aVar.F;
        if (dg2Var == null || wf2Var == null) {
            return;
        }
        wf2Var.o1(dg2Var, true, true);
    }

    @Override // o0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        o0a.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // o0a
    public final boolean v(CharacterStyle characterStyle, int i, g0a g0aVar) {
        if (!this.d0.o(characterStyle, g0aVar)) {
            return false;
        }
        Rect rect = this.b;
        g0aVar.e = (cn.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        g0aVar.f = cn.M(14.0f) + i + rect.top;
        return true;
    }
}

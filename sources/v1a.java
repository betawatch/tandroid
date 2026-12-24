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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v1a extends p1a {
    public final TL_iv.pageBlockDetails c0;
    public final s2a d0;
    public final s2a[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public v71 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public v1a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(t2aVar, rect, i);
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        s2a s2aVar = new s2a(t2aVar, spannableStringBuilder, y50.d(16.0f, this.c - cn.M(53.0f), 0));
        this.d0 = s2aVar;
        this.e0 = new s2a[]{s2aVar};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(l8c.u0(t2aVar.D() ? l8c.nl : l8c.ml, t2aVar.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // p1a
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        t2a t2aVar = this.a;
        rect.set(i4 - t2aVar.S, i3, (t2aVar.C + t2aVar.T) - rect2.right, j0() + i3);
    }

    @Override // p1a
    public final int C() {
        return 1;
    }

    @Override // p1a
    public final CharSequence D() {
        return xo6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // p1a
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? p1a.i0(staticLayout.getText()) : null;
        return TextUtils.concat(xo6.M0(2131753940, null), ", ", xo6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // p1a
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // p1a
    public final int K() {
        return L();
    }

    @Override // p1a
    public final int L() {
        Rect rect = this.b;
        return cn.M(16.0f) + this.d0.r() + cn.M(53.0f) + rect.left + rect.right;
    }

    @Override // p1a
    public final w6c[] M() {
        return this.e0;
    }

    @Override // p1a
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // p1a
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // p1a
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override // p1a
    public final void X(Canvas canvas) {
        v71 v71Var = this.h0;
        float a = v71Var != null ? v71Var.a(0.02f) : 1.0f;
        t2a t2aVar = this.a;
        float f = -t2aVar.S;
        int i = t2aVar.C + t2aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = l8c.u0(t2aVar.D() ? l8c.nl : l8c.ml, t2aVar.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(cn.O(22.6f) + f, cn.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(cn.M(53.0f) + f, cn.M(14.0f));
        s2a s2aVar = this.d0;
        s2aVar.d(canvas, s2aVar.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || t2aVar.s) {
            return;
        }
        int u02 = l8c.u0(t2aVar.D() ? l8c.pl : l8c.ol, t2aVar.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // p1a
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        t2a t2aVar = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            v71 v71Var = this.h0;
            if (v71Var == null && (view = t2aVar.Q) != null) {
                v71Var = new v71(view);
                this.h0 = v71Var;
            }
            if (v71Var != null) {
                v71Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                v71 v71Var2 = this.h0;
                if (v71Var2 != null) {
                    v71Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        v71 v71Var3 = this.h0;
        if (v71Var3 != null) {
            v71Var3.c(false);
        }
        View view2 = t2aVar.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // p1a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = cn.M(53.0f) + (i - this.a.S);
        s2a s2aVar = this.d0;
        s2aVar.c = M - s2aVar.f;
        s2aVar.d = cn.M(14.0f) + i2;
        s2aVar.e = i3;
    }

    public final int j0() {
        return yz6.c(12.66f, this.d0.b.getHeight() + cn.M(14.0f), cn.M(27.82f));
    }

    public final void k0() {
        t2a t2aVar = this.a;
        t2aVar.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        t2aVar.s = true;
        t2aVar.P();
        View view = t2aVar.Q;
        if (view != null) {
            view.invalidate();
        }
        eg2 eg2Var = t2aVar.E;
        xf2 xf2Var = t2aVar.F;
        if (eg2Var == null || xf2Var == null) {
            return;
        }
        xf2Var.p1(eg2Var, true, true);
    }

    @Override // p1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        p1a.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // p1a
    public final boolean v(CharacterStyle characterStyle, int i, h1a h1aVar) {
        if (!this.d0.o(characterStyle, h1aVar)) {
            return false;
        }
        Rect rect = this.b;
        h1aVar.e = (cn.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        h1aVar.f = cn.M(14.0f) + i + rect.top;
        return true;
    }
}

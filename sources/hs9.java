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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hs9 extends bs9 {
    public final TL_iv.pageBlockDetails c0;
    public final et9 d0;
    public final et9[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public l61 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public hs9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(ft9Var, rect, i);
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        et9 et9Var = new et9(ft9Var, spannableStringBuilder, h50.d(16.0f, this.c - nm.M(53.0f), 0));
        this.d0 = et9Var;
        this.e0 = new et9[]{et9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(aje.u0(ft9Var.D() ? aje.nl : aje.ml, ft9Var.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // bs9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        ft9 ft9Var = this.a;
        rect.set(i4 - ft9Var.S, i3, (ft9Var.C + ft9Var.T) - rect2.right, j0() + i3);
    }

    @Override // bs9
    public final int C() {
        return 1;
    }

    @Override // bs9
    public final CharSequence D() {
        return ki6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // bs9
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? bs9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(ki6.M0(2131753940, null), ", ", ki6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // bs9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // bs9
    public final int K() {
        return L();
    }

    @Override // bs9
    public final int L() {
        Rect rect = this.b;
        return nm.M(16.0f) + this.d0.r() + nm.M(53.0f) + rect.left + rect.right;
    }

    @Override // bs9
    public final mhe[] M() {
        return this.e0;
    }

    @Override // bs9
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // bs9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // bs9
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override // bs9
    public final void X(Canvas canvas) {
        l61 l61Var = this.h0;
        float a = l61Var != null ? l61Var.a(0.02f) : 1.0f;
        ft9 ft9Var = this.a;
        float f = -ft9Var.S;
        int i = ft9Var.C + ft9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = aje.u0(ft9Var.D() ? aje.nl : aje.ml, ft9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(nm.O(22.6f) + f, nm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(nm.M(53.0f) + f, nm.M(14.0f));
        et9 et9Var = this.d0;
        et9Var.d(canvas, et9Var.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || ft9Var.s) {
            return;
        }
        int u02 = aje.u0(ft9Var.D() ? aje.pl : aje.ol, ft9Var.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // bs9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        ft9 ft9Var = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            l61 l61Var = this.h0;
            if (l61Var == null && (view = ft9Var.Q) != null) {
                l61Var = new l61(view);
                this.h0 = l61Var;
            }
            if (l61Var != null) {
                l61Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                l61 l61Var2 = this.h0;
                if (l61Var2 != null) {
                    l61Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        l61 l61Var3 = this.h0;
        if (l61Var3 != null) {
            l61Var3.c(false);
        }
        View view2 = ft9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // bs9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = nm.M(53.0f) + (i - this.a.S);
        et9 et9Var = this.d0;
        et9Var.c = M - et9Var.f;
        et9Var.d = nm.M(14.0f) + i2;
        et9Var.e = i3;
    }

    public final int j0() {
        return ss6.e(12.66f, this.d0.b.getHeight() + nm.M(14.0f), nm.M(27.82f));
    }

    public final void k0() {
        ft9 ft9Var = this.a;
        ft9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        ft9Var.s = true;
        ft9Var.P();
        View view = ft9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        od2 od2Var = ft9Var.E;
        hd2 hd2Var = ft9Var.F;
        if (od2Var == null || hd2Var == null) {
            return;
        }
        hd2Var.y1(od2Var, true, true);
    }

    @Override // bs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bs9.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // bs9
    public final boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        if (!this.d0.o(characterStyle, tr9Var)) {
            return false;
        }
        Rect rect = this.b;
        tr9Var.e = (nm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        tr9Var.f = nm.M(14.0f) + i + rect.top;
        return true;
    }
}

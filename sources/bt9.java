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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bt9 extends vs9 {
    public final TL_iv.pageBlockDetails Z;
    public final yt9 a0;
    public final yt9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public e61 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public bt9(zt9 zt9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(zt9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        yt9 yt9Var = new yt9(zt9Var, spannableStringBuilder, o40.d(16.0f, this.c - bm.M(53.0f), 0));
        this.a0 = yt9Var;
        this.b0 = new yt9[]{yt9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(vxb.u0(zt9Var.D() ? vxb.nl : vxb.ml, zt9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // vs9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        zt9 zt9Var = this.a;
        rect.set(i4 - zt9Var.S, i3, (zt9Var.C + zt9Var.T) - rect2.right, j0() + i3);
    }

    @Override // vs9
    public final int D() {
        return 1;
    }

    @Override // vs9
    public final CharSequence E() {
        return fi6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // vs9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? vs9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(fi6.M0(2131753972, null), ", ", fi6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // vs9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // vs9
    public final int K() {
        return L();
    }

    @Override // vs9
    public final int L() {
        Rect rect = this.b;
        return bm.M(16.0f) + this.a0.r() + bm.M(53.0f) + rect.left + rect.right;
    }

    @Override // vs9
    public final iwb[] M() {
        return this.b0;
    }

    @Override // vs9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // vs9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // vs9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // vs9
    public final void X(Canvas canvas) {
        e61 e61Var = this.e0;
        float a = e61Var != null ? e61Var.a(0.02f) : 1.0f;
        zt9 zt9Var = this.a;
        float f = -zt9Var.S;
        int i = zt9Var.C + zt9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = vxb.u0(zt9Var.D() ? vxb.nl : vxb.ml, zt9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(bm.O(22.6f) + f, bm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(bm.M(53.0f) + f, bm.M(14.0f));
        yt9 yt9Var = this.a0;
        yt9Var.d(canvas, yt9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || zt9Var.s) {
            return;
        }
        int u02 = vxb.u0(zt9Var.D() ? vxb.pl : vxb.ol, zt9Var.D);
        Paint paint = this.d0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // vs9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        zt9 zt9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            e61 e61Var = this.e0;
            if (e61Var == null && (view = zt9Var.Q) != null) {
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
        View view2 = zt9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // vs9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = bm.M(53.0f) + (i - this.a.S);
        yt9 yt9Var = this.a0;
        yt9Var.c = M - yt9Var.f;
        yt9Var.d = bm.M(14.0f) + i2;
        yt9Var.e = i3;
    }

    public final int j0() {
        return a37.e(12.66f, this.a0.b.getHeight() + bm.M(14.0f), bm.M(27.82f));
    }

    public final void k0() {
        zt9 zt9Var = this.a;
        zt9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        zt9Var.s = true;
        zt9Var.P();
        View view = zt9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yd2 yd2Var = zt9Var.E;
        sd2 sd2Var = zt9Var.F;
        if (yd2Var == null || sd2Var == null) {
            return;
        }
        sd2Var.H1(yd2Var, true, true);
    }

    @Override // vs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        vs9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // vs9
    public final boolean v(CharacterStyle characterStyle, int i, ns9 ns9Var) {
        if (!this.a0.o(characterStyle, ns9Var)) {
            return false;
        }
        Rect rect = this.b;
        ns9Var.e = (bm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        ns9Var.f = bm.M(14.0f) + i + rect.top;
        return true;
    }
}

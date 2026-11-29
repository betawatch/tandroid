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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bn9 extends vm9 {
    public final TL_iv.pageBlockDetails X;
    public final yn9 Y;
    public final yn9[] Z;
    public final AnimatedArrowDrawable a0;
    public final Paint b0;
    public v51 c0;
    public boolean d0;
    public float e0;
    public float f0;

    public bn9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(zn9Var, rect, i);
        this.b0 = new Paint(1);
        this.X = pageblockdetails;
        yn9 yn9Var = new yn9(zn9Var, spannableStringBuilder, b10.d(16.0f, this.c - hm.L(53.0f), 0));
        this.Y = yn9Var;
        this.Z = new yn9[]{yn9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(brb.v0(zn9Var.D() ? brb.vl : brb.ul, zn9Var.D));
        this.a0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // vm9
    public final int B() {
        return 1;
    }

    @Override // vm9
    public final CharSequence C() {
        return nd6.M0(this.X.open ? 2131754878 : 2131754888, null);
    }

    @Override // vm9
    public final CharSequence D(int i) {
        StaticLayout staticLayout = this.Y.b;
        CharSequence g0 = staticLayout != null ? vm9.g0(staticLayout.getText()) : null;
        return TextUtils.concat(nd6.M0(2131753948, null), ", ", nd6.M0(this.X.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(g0) ? "" : TextUtils.concat(", ", g0));
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        return h0() + rect.top + rect.bottom;
    }

    @Override // vm9
    public final int I() {
        return J();
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        return hm.L(16.0f) + this.Y.r() + hm.L(53.0f) + rect.left + rect.right;
    }

    @Override // vm9
    public final mpb[] K() {
        return this.Z;
    }

    @Override // vm9
    public final void S() {
        this.Y.i(this.W);
    }

    @Override // vm9
    public final boolean T(int i, View view) {
        i0();
        return true;
    }

    @Override // vm9
    public final void U() {
        this.Y.f(this.W);
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        v51 v51Var = this.c0;
        float a = v51Var != null ? v51Var.a(0.02f) : 1.0f;
        zn9 zn9Var = this.a;
        float f = -zn9Var.S;
        int i = zn9Var.C + zn9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, h0() / 2.0f);
        }
        int v0 = brb.v0(zn9Var.D() ? brb.vl : brb.ul, zn9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.a0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(hm.N(22.6f) + f, hm.N(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(hm.L(53.0f) + f, hm.L(14.0f));
        yn9 yn9Var = this.Y;
        yn9Var.d(canvas, yn9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.X.open || zn9Var.s) {
            return;
        }
        int v02 = brb.v0(zn9Var.D() ? brb.xl : brb.wl, zn9Var.D);
        Paint paint = this.b0;
        paint.setColor(v02);
        canvas.drawRect(f, h0() - 1.0f, f2, h0(), paint);
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        zn9 zn9Var = this.a;
        if (actionMasked == 0) {
            this.d0 = true;
            v51 v51Var = this.c0;
            if (v51Var == null && (view = zn9Var.Q) != null) {
                v51Var = new v51(view);
                this.c0 = v51Var;
            }
            if (v51Var != null) {
                v51Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.d0 = false;
                v51 v51Var2 = this.c0;
                if (v51Var2 != null) {
                    v51Var2.c(false);
                }
            }
            return this.d0;
        }
        if (!this.d0) {
            return false;
        }
        this.d0 = false;
        v51 v51Var3 = this.c0;
        if (v51Var3 != null) {
            v51Var3.c(false);
        }
        View view2 = zn9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        i0();
        return true;
    }

    @Override // vm9
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        int L = hm.L(53.0f) + (i - this.a.S);
        yn9 yn9Var = this.Y;
        yn9Var.c = L - yn9Var.f;
        yn9Var.d = hm.L(14.0f) + i2;
        yn9Var.e = i3;
    }

    public final int h0() {
        return ow6.e(12.66f, this.Y.b.getHeight() + hm.L(14.0f), hm.L(27.82f));
    }

    public final void i0() {
        zn9 zn9Var = this.a;
        zn9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.X;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.a0.a(!z ? 0.0f : 1.0f);
        zn9Var.s = true;
        zn9Var.P();
        View view = zn9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        bd2 bd2Var = zn9Var.E;
        vc2 vc2Var = zn9Var.F;
        if (bd2Var == null || vc2Var == null) {
            return;
        }
        vc2Var.r1(bd2Var, true, true);
    }

    @Override // vm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        vm9.k(spannableStringBuilder, this.Y, this.Z);
    }

    @Override // vm9
    public final boolean t(CharacterStyle characterStyle, int i, nm9 nm9Var) {
        if (!this.Y.o(characterStyle, nm9Var)) {
            return false;
        }
        Rect rect = this.b;
        nm9Var.e = (hm.L(53.0f) + (rect.left - this.a.S)) - r0.f;
        nm9Var.f = hm.L(14.0f) + i + rect.top;
        return true;
    }

    @Override // vm9
    public final void z(int i, Rect rect) {
        int i2 = (int) this.N;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        zn9 zn9Var = this.a;
        rect.set(i4 - zn9Var.S, i3, (zn9Var.C + zn9Var.T) - rect2.right, h0() + i3);
    }
}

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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class tp9 extends np9 {
    public final TL_iv.pageBlockDetails Z;
    public final qq9 a0;
    public final qq9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public t51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public tp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(rq9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        qq9 qq9Var = new qq9(rq9Var, spannableStringBuilder, z00.d(16.0f, this.c - ol.M(53.0f), 0));
        this.a0 = qq9Var;
        this.b0 = new qq9[]{qq9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(xtb.v0(rq9Var.D() ? xtb.vl : xtb.ul, rq9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // np9
    public final void C(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        rq9 rq9Var = this.a;
        rect.set(i4 - rq9Var.S, i3, (rq9Var.C + rq9Var.T) - rect2.right, j0() + i3);
    }

    @Override // np9
    public final int D() {
        return 1;
    }

    @Override // np9
    public final CharSequence E() {
        return pf6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // np9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? np9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(pf6.M0(2131753972, null), ", ", pf6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // np9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // np9
    public final int K() {
        return L();
    }

    @Override // np9
    public final int L() {
        Rect rect = this.b;
        return ol.M(16.0f) + this.a0.r() + ol.M(53.0f) + rect.left + rect.right;
    }

    @Override // np9
    public final jsb[] M() {
        return this.b0;
    }

    @Override // np9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // np9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // np9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // np9
    public final void X(Canvas canvas) {
        t51 t51Var = this.e0;
        float a = t51Var != null ? t51Var.a(0.02f) : 1.0f;
        rq9 rq9Var = this.a;
        float f = -rq9Var.S;
        int i = rq9Var.C + rq9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int v0 = xtb.v0(rq9Var.D() ? xtb.vl : xtb.ul, rq9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(ol.O(22.6f) + f, ol.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(ol.M(53.0f) + f, ol.M(14.0f));
        qq9 qq9Var = this.a0;
        qq9Var.d(canvas, qq9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || rq9Var.s) {
            return;
        }
        int v02 = xtb.v0(rq9Var.D() ? xtb.xl : xtb.wl, rq9Var.D);
        Paint paint = this.d0;
        paint.setColor(v02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // np9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        rq9 rq9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            t51 t51Var = this.e0;
            if (t51Var == null && (view = rq9Var.Q) != null) {
                t51Var = new t51(view);
                this.e0 = t51Var;
            }
            if (t51Var != null) {
                t51Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                t51 t51Var2 = this.e0;
                if (t51Var2 != null) {
                    t51Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        t51 t51Var3 = this.e0;
        if (t51Var3 != null) {
            t51Var3.c(false);
        }
        View view2 = rq9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // np9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = ol.M(53.0f) + (i - this.a.S);
        qq9 qq9Var = this.a0;
        qq9Var.c = M - qq9Var.f;
        qq9Var.d = ol.M(14.0f) + i2;
        qq9Var.e = i3;
    }

    public final int j0() {
        return ny6.e(12.66f, this.a0.b.getHeight() + ol.M(14.0f), ol.M(27.82f));
    }

    public final void k0() {
        rq9 rq9Var = this.a;
        rq9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        rq9Var.s = true;
        rq9Var.P();
        View view = rq9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        ld2 ld2Var = rq9Var.E;
        fd2 fd2Var = rq9Var.F;
        if (ld2Var == null || fd2Var == null) {
            return;
        }
        fd2Var.r1(ld2Var, true, true);
    }

    @Override // np9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        np9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // np9
    public final boolean v(CharacterStyle characterStyle, int i, fp9 fp9Var) {
        if (!this.a0.o(characterStyle, fp9Var)) {
            return false;
        }
        Rect rect = this.b;
        fp9Var.e = (ol.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        fp9Var.f = ol.M(14.0f) + i + rect.top;
        return true;
    }
}

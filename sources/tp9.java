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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class tp9 extends np9 {
    public final TL_iv.pageBlockDetails Z;
    public final qq9 a0;
    public final qq9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public u51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public tp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(rq9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        qq9 qq9Var = new qq9(rq9Var, spannableStringBuilder, a10.d(16.0f, this.c - pl.M(53.0f), 0));
        this.a0 = qq9Var;
        this.b0 = new qq9[]{qq9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(wtb.v0(rq9Var.D() ? wtb.vl : wtb.ul, rq9Var.D));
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
        return qf6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // np9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? np9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(qf6.M0(2131753972, null), ", ", qf6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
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
        return pl.M(16.0f) + this.a0.r() + pl.M(53.0f) + rect.left + rect.right;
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
        u51 u51Var = this.e0;
        float a = u51Var != null ? u51Var.a(0.02f) : 1.0f;
        rq9 rq9Var = this.a;
        float f = -rq9Var.S;
        int i = rq9Var.C + rq9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int v0 = wtb.v0(rq9Var.D() ? wtb.vl : wtb.ul, rq9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(pl.O(22.6f) + f, pl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(pl.M(53.0f) + f, pl.M(14.0f));
        qq9 qq9Var = this.a0;
        qq9Var.d(canvas, qq9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || rq9Var.s) {
            return;
        }
        int v02 = wtb.v0(rq9Var.D() ? wtb.xl : wtb.wl, rq9Var.D);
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
            u51 u51Var = this.e0;
            if (u51Var == null && (view = rq9Var.Q) != null) {
                u51Var = new u51(view);
                this.e0 = u51Var;
            }
            if (u51Var != null) {
                u51Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                u51 u51Var2 = this.e0;
                if (u51Var2 != null) {
                    u51Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        u51 u51Var3 = this.e0;
        if (u51Var3 != null) {
            u51Var3.c(false);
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
        int M = pl.M(53.0f) + (i - this.a.S);
        qq9 qq9Var = this.a0;
        qq9Var.c = M - qq9Var.f;
        qq9Var.d = pl.M(14.0f) + i2;
        qq9Var.e = i3;
    }

    public final int j0() {
        return x07.e(12.66f, this.a0.b.getHeight() + pl.M(14.0f), pl.M(27.82f));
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
        md2 md2Var = rq9Var.E;
        gd2 gd2Var = rq9Var.F;
        if (md2Var == null || gd2Var == null) {
            return;
        }
        gd2Var.r1(md2Var, true, true);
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
        fp9Var.e = (pl.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        fp9Var.f = pl.M(14.0f) + i + rect.top;
        return true;
    }
}

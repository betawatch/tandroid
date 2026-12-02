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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class dp9 extends xo9 {
    public final TL_iv.pageBlockDetails Z;
    public final aq9 a0;
    public final aq9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public h51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public dp9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(bq9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        aq9 aq9Var = new aq9(bq9Var, spannableStringBuilder, m00.d(16.0f, this.c - gl.M(53.0f), 0));
        this.a0 = aq9Var;
        this.b0 = new aq9[]{aq9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(etb.v0(bq9Var.D() ? etb.vl : etb.ul, bq9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // xo9
    public final void C(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        bq9 bq9Var = this.a;
        rect.set(i4 - bq9Var.S, i3, (bq9Var.C + bq9Var.T) - rect2.right, j0() + i3);
    }

    @Override // xo9
    public final int D() {
        return 1;
    }

    @Override // xo9
    public final CharSequence E() {
        return ue6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // xo9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? xo9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(ue6.M0(2131753972, null), ", ", ue6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // xo9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // xo9
    public final int K() {
        return L();
    }

    @Override // xo9
    public final int L() {
        Rect rect = this.b;
        return gl.M(16.0f) + this.a0.r() + gl.M(53.0f) + rect.left + rect.right;
    }

    @Override // xo9
    public final qrb[] M() {
        return this.b0;
    }

    @Override // xo9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // xo9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // xo9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // xo9
    public final void X(Canvas canvas) {
        h51 h51Var = this.e0;
        float a = h51Var != null ? h51Var.a(0.02f) : 1.0f;
        bq9 bq9Var = this.a;
        float f = -bq9Var.S;
        int i = bq9Var.C + bq9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int v0 = etb.v0(bq9Var.D() ? etb.vl : etb.ul, bq9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(gl.O(22.6f) + f, gl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(gl.M(53.0f) + f, gl.M(14.0f));
        aq9 aq9Var = this.a0;
        aq9Var.d(canvas, aq9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || bq9Var.s) {
            return;
        }
        int v02 = etb.v0(bq9Var.D() ? etb.xl : etb.wl, bq9Var.D);
        Paint paint = this.d0;
        paint.setColor(v02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // xo9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        bq9 bq9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            h51 h51Var = this.e0;
            if (h51Var == null && (view = bq9Var.Q) != null) {
                h51Var = new h51(view);
                this.e0 = h51Var;
            }
            if (h51Var != null) {
                h51Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                h51 h51Var2 = this.e0;
                if (h51Var2 != null) {
                    h51Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        h51 h51Var3 = this.e0;
        if (h51Var3 != null) {
            h51Var3.c(false);
        }
        View view2 = bq9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // xo9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = gl.M(53.0f) + (i - this.a.S);
        aq9 aq9Var = this.a0;
        aq9Var.c = M - aq9Var.f;
        aq9Var.d = gl.M(14.0f) + i2;
        aq9Var.e = i3;
    }

    public final int j0() {
        return rw6.e(12.66f, this.a0.b.getHeight() + gl.M(14.0f), gl.M(27.82f));
    }

    public final void k0() {
        bq9 bq9Var = this.a;
        bq9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        bq9Var.s = true;
        bq9Var.P();
        View view = bq9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yc2 yc2Var = bq9Var.E;
        sc2 sc2Var = bq9Var.F;
        if (yc2Var == null || sc2Var == null) {
            return;
        }
        sc2Var.u1(yc2Var, true, true);
    }

    @Override // xo9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        xo9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // xo9
    public final boolean v(CharacterStyle characterStyle, int i, po9 po9Var) {
        if (!this.a0.o(characterStyle, po9Var)) {
            return false;
        }
        Rect rect = this.b;
        po9Var.e = (gl.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        po9Var.f = gl.M(14.0f) + i + rect.top;
        return true;
    }
}

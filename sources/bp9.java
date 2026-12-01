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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bp9 extends vo9 {
    public final TL_iv.pageBlockDetails Z;
    public final yp9 a0;
    public final yp9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public h51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public bp9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(zp9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        yp9 yp9Var = new yp9(zp9Var, spannableStringBuilder, m00.d(16.0f, this.c - gl.M(53.0f), 0));
        this.a0 = yp9Var;
        this.b0 = new yp9[]{yp9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(ctb.v0(zp9Var.D() ? ctb.vl : ctb.ul, zp9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // vo9
    public final void C(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        zp9 zp9Var = this.a;
        rect.set(i4 - zp9Var.S, i3, (zp9Var.C + zp9Var.T) - rect2.right, j0() + i3);
    }

    @Override // vo9
    public final int D() {
        return 1;
    }

    @Override // vo9
    public final CharSequence E() {
        return ve6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // vo9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? vo9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(ve6.M0(2131753972, null), ", ", ve6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // vo9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // vo9
    public final int K() {
        return L();
    }

    @Override // vo9
    public final int L() {
        Rect rect = this.b;
        return gl.M(16.0f) + this.a0.r() + gl.M(53.0f) + rect.left + rect.right;
    }

    @Override // vo9
    public final orb[] M() {
        return this.b0;
    }

    @Override // vo9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // vo9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // vo9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // vo9
    public final void X(Canvas canvas) {
        h51 h51Var = this.e0;
        float a = h51Var != null ? h51Var.a(0.02f) : 1.0f;
        zp9 zp9Var = this.a;
        float f = -zp9Var.S;
        int i = zp9Var.C + zp9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int v0 = ctb.v0(zp9Var.D() ? ctb.vl : ctb.ul, zp9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(gl.O(22.6f) + f, gl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(gl.M(53.0f) + f, gl.M(14.0f));
        yp9 yp9Var = this.a0;
        yp9Var.d(canvas, yp9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || zp9Var.s) {
            return;
        }
        int v02 = ctb.v0(zp9Var.D() ? ctb.xl : ctb.wl, zp9Var.D);
        Paint paint = this.d0;
        paint.setColor(v02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // vo9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        zp9 zp9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            h51 h51Var = this.e0;
            if (h51Var == null && (view = zp9Var.Q) != null) {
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
        View view2 = zp9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // vo9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = gl.M(53.0f) + (i - this.a.S);
        yp9 yp9Var = this.a0;
        yp9Var.c = M - yp9Var.f;
        yp9Var.d = gl.M(14.0f) + i2;
        yp9Var.e = i3;
    }

    public final int j0() {
        return sw6.e(12.66f, this.a0.b.getHeight() + gl.M(14.0f), gl.M(27.82f));
    }

    public final void k0() {
        zp9 zp9Var = this.a;
        zp9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        zp9Var.s = true;
        zp9Var.P();
        View view = zp9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yc2 yc2Var = zp9Var.E;
        sc2 sc2Var = zp9Var.F;
        if (yc2Var == null || sc2Var == null) {
            return;
        }
        sc2Var.u1(yc2Var, true, true);
    }

    @Override // vo9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        vo9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // vo9
    public final boolean v(CharacterStyle characterStyle, int i, no9 no9Var) {
        if (!this.a0.o(characterStyle, no9Var)) {
            return false;
        }
        Rect rect = this.b;
        no9Var.e = (gl.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        no9Var.f = gl.M(14.0f) + i + rect.top;
        return true;
    }
}

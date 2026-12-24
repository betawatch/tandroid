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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cv9 extends wu9 {
    public final TL_iv.pageBlockDetails Z;
    public final zv9 a0;
    public final zv9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public b61 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public cv9(aw9 aw9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(aw9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        zv9 zv9Var = new zv9(aw9Var, spannableStringBuilder, o40.d(16.0f, this.c - bm.M(53.0f), 0));
        this.a0 = zv9Var;
        this.b0 = new zv9[]{zv9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(p0c.u0(aw9Var.D() ? p0c.nl : p0c.ml, aw9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // wu9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        aw9 aw9Var = this.a;
        rect.set(i4 - aw9Var.S, i3, (aw9Var.C + aw9Var.T) - rect2.right, j0() + i3);
    }

    @Override // wu9
    public final int D() {
        return 1;
    }

    @Override // wu9
    public final CharSequence E() {
        return wi6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // wu9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? wu9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(wi6.M0(2131753972, null), ", ", wi6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // wu9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // wu9
    public final int K() {
        return L();
    }

    @Override // wu9
    public final int L() {
        Rect rect = this.b;
        return bm.M(16.0f) + this.a0.r() + bm.M(53.0f) + rect.left + rect.right;
    }

    @Override // wu9
    public final azb[] M() {
        return this.b0;
    }

    @Override // wu9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // wu9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // wu9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // wu9
    public final void X(Canvas canvas) {
        b61 b61Var = this.e0;
        float a = b61Var != null ? b61Var.a(0.02f) : 1.0f;
        aw9 aw9Var = this.a;
        float f = -aw9Var.S;
        int i = aw9Var.C + aw9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = p0c.u0(aw9Var.D() ? p0c.nl : p0c.ml, aw9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(bm.O(22.6f) + f, bm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(bm.M(53.0f) + f, bm.M(14.0f));
        zv9 zv9Var = this.a0;
        zv9Var.d(canvas, zv9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || aw9Var.s) {
            return;
        }
        int u02 = p0c.u0(aw9Var.D() ? p0c.pl : p0c.ol, aw9Var.D);
        Paint paint = this.d0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // wu9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        aw9 aw9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            b61 b61Var = this.e0;
            if (b61Var == null && (view = aw9Var.Q) != null) {
                b61Var = new b61(view);
                this.e0 = b61Var;
            }
            if (b61Var != null) {
                b61Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.f0 = false;
                b61 b61Var2 = this.e0;
                if (b61Var2 != null) {
                    b61Var2.c(false);
                }
            }
            return this.f0;
        }
        if (!this.f0) {
            return false;
        }
        this.f0 = false;
        b61 b61Var3 = this.e0;
        if (b61Var3 != null) {
            b61Var3.c(false);
        }
        View view2 = aw9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // wu9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = bm.M(53.0f) + (i - this.a.S);
        zv9 zv9Var = this.a0;
        zv9Var.c = M - zv9Var.f;
        zv9Var.d = bm.M(14.0f) + i2;
        zv9Var.e = i3;
    }

    public final int j0() {
        return j47.e(12.66f, this.a0.b.getHeight() + bm.M(14.0f), bm.M(27.82f));
    }

    public final void k0() {
        aw9 aw9Var = this.a;
        aw9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        aw9Var.s = true;
        aw9Var.P();
        View view = aw9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yd2 yd2Var = aw9Var.E;
        rd2 rd2Var = aw9Var.F;
        if (yd2Var == null || rd2Var == null) {
            return;
        }
        rd2Var.B1(yd2Var, true, true);
    }

    @Override // wu9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wu9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // wu9
    public final boolean v(CharacterStyle characterStyle, int i, ou9 ou9Var) {
        if (!this.a0.o(characterStyle, ou9Var)) {
            return false;
        }
        Rect rect = this.b;
        ou9Var.e = (bm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        ou9Var.f = bm.M(14.0f) + i + rect.top;
        return true;
    }
}

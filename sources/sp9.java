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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sp9 extends mp9 {
    public final TL_iv.pageBlockDetails Z;
    public final pq9 a0;
    public final pq9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public t51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public sp9(qq9 qq9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(qq9Var, rect, i);
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        pq9 pq9Var = new pq9(qq9Var, spannableStringBuilder, z00.d(16.0f, this.c - ol.M(53.0f), 0));
        this.a0 = pq9Var;
        this.b0 = new pq9[]{pq9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(wtb.v0(qq9Var.D() ? wtb.vl : wtb.ul, qq9Var.D));
        this.c0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // mp9
    public final void C(int i, Rect rect) {
        int i2 = (int) this.P;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        qq9 qq9Var = this.a;
        rect.set(i4 - qq9Var.S, i3, (qq9Var.C + qq9Var.T) - rect2.right, j0() + i3);
    }

    @Override // mp9
    public final int D() {
        return 1;
    }

    @Override // mp9
    public final CharSequence E() {
        return of6.M0(this.Z.open ? 2131754878 : 2131754888, null);
    }

    @Override // mp9
    public final CharSequence F(int i) {
        StaticLayout staticLayout = this.a0.b;
        CharSequence i0 = staticLayout != null ? mp9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(of6.M0(2131753972, null), ", ", of6.M0(this.Z.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // mp9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // mp9
    public final int K() {
        return L();
    }

    @Override // mp9
    public final int L() {
        Rect rect = this.b;
        return ol.M(16.0f) + this.a0.r() + ol.M(53.0f) + rect.left + rect.right;
    }

    @Override // mp9
    public final isb[] M() {
        return this.b0;
    }

    @Override // mp9
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override // mp9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // mp9
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override // mp9
    public final void X(Canvas canvas) {
        t51 t51Var = this.e0;
        float a = t51Var != null ? t51Var.a(0.02f) : 1.0f;
        qq9 qq9Var = this.a;
        float f = -qq9Var.S;
        int i = qq9Var.C + qq9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int v0 = wtb.v0(qq9Var.D() ? wtb.vl : wtb.ul, qq9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(ol.O(22.6f) + f, ol.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(ol.M(53.0f) + f, ol.M(14.0f));
        pq9 pq9Var = this.a0;
        pq9Var.d(canvas, pq9Var.T);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.Z.open || qq9Var.s) {
            return;
        }
        int v02 = wtb.v0(qq9Var.D() ? wtb.xl : wtb.wl, qq9Var.D);
        Paint paint = this.d0;
        paint.setColor(v02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // mp9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        qq9 qq9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            t51 t51Var = this.e0;
            if (t51Var == null && (view = qq9Var.Q) != null) {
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
        View view2 = qq9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // mp9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = ol.M(53.0f) + (i - this.a.S);
        pq9 pq9Var = this.a0;
        pq9Var.c = M - pq9Var.f;
        pq9Var.d = ol.M(14.0f) + i2;
        pq9Var.e = i3;
    }

    public final int j0() {
        return my6.e(12.66f, this.a0.b.getHeight() + ol.M(14.0f), ol.M(27.82f));
    }

    public final void k0() {
        qq9 qq9Var = this.a;
        qq9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.c0.a(!z ? 0.0f : 1.0f);
        qq9Var.s = true;
        qq9Var.P();
        View view = qq9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        ld2 ld2Var = qq9Var.E;
        fd2 fd2Var = qq9Var.F;
        if (ld2Var == null || fd2Var == null) {
            return;
        }
        fd2Var.r1(ld2Var, true, true);
    }

    @Override // mp9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        mp9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override // mp9
    public final boolean v(CharacterStyle characterStyle, int i, ep9 ep9Var) {
        if (!this.a0.o(characterStyle, ep9Var)) {
            return false;
        }
        Rect rect = this.b;
        ep9Var.e = (ol.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        ep9Var.f = ol.M(14.0f) + i + rect.top;
        return true;
    }
}

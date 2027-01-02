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
import org.telegram.ui.Components.AnimatedArrowDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ck9 extends wj9 {
    public final ejc c0;
    public final zk9 d0;
    public final zk9[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public u51 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public ck9(al9 al9Var, Rect rect, int i, ejc ejcVar, SpannableStringBuilder spannableStringBuilder) {
        super(al9Var, rect, i);
        this.g0 = new Paint(1);
        this.c0 = ejcVar;
        zk9 zk9Var = new zk9(al9Var, spannableStringBuilder, b50.d(16.0f, this.c - pm.M(53.0f), 0));
        this.d0 = zk9Var;
        this.e0 = new zk9[]{zk9Var};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(eve.u0(al9Var.D() ? eve.nl : eve.ml, al9Var.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(ejcVar.open ? 0.0f : 1.0f);
    }

    @Override // wj9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        al9 al9Var = this.a;
        rect.set(i4 - al9Var.S, i3, (al9Var.C + al9Var.T) - rect2.right, j0() + i3);
    }

    @Override // wj9
    public final int C() {
        return 1;
    }

    @Override // wj9
    public final CharSequence D() {
        return md6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // wj9
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? wj9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(md6.M0(2131753940, null), ", ", md6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // wj9
    public final int K() {
        return L();
    }

    @Override // wj9
    public final int L() {
        Rect rect = this.b;
        return pm.M(16.0f) + this.d0.r() + pm.M(53.0f) + rect.left + rect.right;
    }

    @Override // wj9
    public final ote[] M() {
        return this.e0;
    }

    @Override // wj9
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // wj9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // wj9
    public final void W() {
        this.d0.f(this.b0);
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        u51 u51Var = this.h0;
        float a = u51Var != null ? u51Var.a(0.02f) : 1.0f;
        al9 al9Var = this.a;
        float f = -al9Var.S;
        int i = al9Var.C + al9Var.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = eve.u0(al9Var.D() ? eve.nl : eve.ml, al9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(pm.O(22.6f) + f, pm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(pm.M(53.0f) + f, pm.M(14.0f));
        zk9 zk9Var = this.d0;
        zk9Var.d(canvas, zk9Var.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || al9Var.s) {
            return;
        }
        int u02 = eve.u0(al9Var.D() ? eve.pl : eve.ol, al9Var.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // wj9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        al9 al9Var = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            u51 u51Var = this.h0;
            if (u51Var == null && (view = al9Var.Q) != null) {
                u51Var = new u51(view);
                this.h0 = u51Var;
            }
            if (u51Var != null) {
                u51Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                u51 u51Var2 = this.h0;
                if (u51Var2 != null) {
                    u51Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        u51 u51Var3 = this.h0;
        if (u51Var3 != null) {
            u51Var3.c(false);
        }
        View view2 = al9Var.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // wj9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = pm.M(53.0f) + (i - this.a.S);
        zk9 zk9Var = this.d0;
        zk9Var.c = M - zk9Var.f;
        zk9Var.d = pm.M(14.0f) + i2;
        zk9Var.e = i3;
    }

    public final int j0() {
        return tm6.g(12.66f, this.d0.b.getHeight() + pm.M(14.0f), pm.M(27.82f));
    }

    public final void k0() {
        al9 al9Var = this.a;
        al9Var.W();
        ejc ejcVar = this.c0;
        boolean z = ejcVar.open;
        ejcVar.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        al9Var.s = true;
        al9Var.P();
        View view = al9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        nb2 nb2Var = al9Var.E;
        gb2 gb2Var = al9Var.F;
        if (nb2Var == null || gb2Var == null) {
            return;
        }
        gb2Var.b2(nb2Var, true, true);
    }

    @Override // wj9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wj9.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // wj9
    public final boolean v(CharacterStyle characterStyle, int i, pj9 pj9Var) {
        if (!this.d0.o(characterStyle, pj9Var)) {
            return false;
        }
        Rect rect = this.b;
        pj9Var.e = (pm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        pj9Var.f = pm.M(14.0f) + i + rect.top;
        return true;
    }
}

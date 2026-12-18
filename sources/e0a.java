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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e0a extends yz9 {
    public final TL_iv.pageBlockDetails c0;
    public final c1a d0;
    public final c1a[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public v61 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public e0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(d1aVar, rect, i);
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        c1a c1aVar = new c1a(d1aVar, spannableStringBuilder, y40.d(16.0f, this.c - cm.M(53.0f), 0));
        this.d0 = c1aVar;
        this.e0 = new c1a[]{c1aVar};
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(j6c.u0(d1aVar.D() ? j6c.nl : j6c.ml, d1aVar.D));
        this.f0 = animatedArrowDrawable;
        animatedArrowDrawable.setAnimationProgress(pageblockdetails.open ? 0.0f : 1.0f);
    }

    @Override // yz9
    public final void B(int i, Rect rect) {
        int i2 = (int) this.S;
        Rect rect2 = this.b;
        int i3 = i2 + rect2.top;
        int i4 = rect2.left;
        d1a d1aVar = this.a;
        rect.set(i4 - d1aVar.S, i3, (d1aVar.C + d1aVar.T) - rect2.right, j0() + i3);
    }

    @Override // yz9
    public final int C() {
        return 1;
    }

    @Override // yz9
    public final CharSequence D() {
        return on6.M0(this.c0.open ? 2131754878 : 2131754888, null);
    }

    @Override // yz9
    public final CharSequence E(int i) {
        StaticLayout staticLayout = this.d0.b;
        CharSequence i0 = staticLayout != null ? yz9.i0(staticLayout.getText()) : null;
        return TextUtils.concat(on6.M0(2131753972, null), ", ", on6.M0(this.c0.open ? 2131754878 : 2131754888, null), TextUtils.isEmpty(i0) ? "" : TextUtils.concat(", ", i0));
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override // yz9
    public final int K() {
        return L();
    }

    @Override // yz9
    public final int L() {
        Rect rect = this.b;
        return cm.M(16.0f) + this.d0.r() + cm.M(53.0f) + rect.left + rect.right;
    }

    @Override // yz9
    public final u4c[] M() {
        return this.e0;
    }

    @Override // yz9
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override // yz9
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override // yz9
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        v61 v61Var = this.h0;
        float a = v61Var != null ? v61Var.a(0.02f) : 1.0f;
        d1a d1aVar = this.a;
        float f = -d1aVar.S;
        int i = d1aVar.C + d1aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (a != 1.0f) {
            canvas.save();
            canvas.scale(a, a, (f + f2) / 2.0f, j0() / 2.0f);
        }
        int u0 = j6c.u0(d1aVar.D() ? j6c.nl : j6c.ml, d1aVar.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(cm.O(22.6f) + f, cm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(cm.M(53.0f) + f, cm.M(14.0f));
        c1a c1aVar = this.d0;
        c1aVar.d(canvas, c1aVar.W);
        canvas.restore();
        if (a != 1.0f) {
            canvas.restore();
        }
        if (this.c0.open || d1aVar.s) {
            return;
        }
        int u02 = j6c.u0(d1aVar.D() ? j6c.pl : j6c.ol, d1aVar.D);
        Paint paint = this.g0;
        paint.setColor(u02);
        canvas.drawRect(f, j0() - 1.0f, f2, j0(), paint);
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        d1a d1aVar = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            v61 v61Var = this.h0;
            if (v61Var == null && (view = d1aVar.Q) != null) {
                v61Var = new v61(view);
                this.h0 = v61Var;
            }
            if (v61Var != null) {
                v61Var.c(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.i0 = false;
                v61 v61Var2 = this.h0;
                if (v61Var2 != null) {
                    v61Var2.c(false);
                }
            }
            return this.i0;
        }
        if (!this.i0) {
            return false;
        }
        this.i0 = false;
        v61 v61Var3 = this.h0;
        if (v61Var3 != null) {
            v61Var3.c(false);
        }
        View view2 = d1aVar.Q;
        if (view2 != null) {
            view2.playSoundEffect(0);
        }
        k0();
        return true;
    }

    @Override // yz9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int M = cm.M(53.0f) + (i - this.a.S);
        c1a c1aVar = this.d0;
        c1aVar.c = M - c1aVar.f;
        c1aVar.d = cm.M(14.0f) + i2;
        c1aVar.e = i3;
    }

    public final int j0() {
        return ny6.c(12.66f, this.d0.b.getHeight() + cm.M(14.0f), cm.M(27.82f));
    }

    public final void k0() {
        d1a d1aVar = this.a;
        d1aVar.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        this.f0.a(!z ? 0.0f : 1.0f);
        d1aVar.s = true;
        d1aVar.P();
        View view = d1aVar.Q;
        if (view != null) {
            view.invalidate();
        }
        bf2 bf2Var = d1aVar.E;
        ve2 ve2Var = d1aVar.F;
        if (bf2Var == null || ve2Var == null) {
            return;
        }
        ve2Var.q1(bf2Var, true, true);
    }

    @Override // yz9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        yz9.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override // yz9
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        if (!this.d0.o(characterStyle, qz9Var)) {
            return false;
        }
        Rect rect = this.b;
        qz9Var.e = (cm.M(53.0f) + (rect.left - this.a.S)) - r0.f;
        qz9Var.f = cm.M(14.0f) + i + rect.top;
        return true;
    }
}

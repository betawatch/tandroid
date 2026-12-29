// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class pu9 extends tt9 {
    public final wu9 c0;
    public final wu9 d0;
    public final wu9[] e0;
    public final boolean f0;

    public pu9(xu9 xu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(xu9Var, rect, i);
        this.f0 = alignment == Layout.Alignment.ALIGN_CENTER;
        wu9 wu9Var = new wu9(xu9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = wu9Var;
        wu9 wu9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new wu9(xu9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.d0 = wu9Var2;
        this.e0 = wu9Var2 == null ? new wu9[]{wu9Var} : new wu9[]{wu9Var, wu9Var2};
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        wu9 wu9Var = this.d0;
        return j0 + (wu9Var != null ? wu9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // tt9
    public final int K() {
        wu9 wu9Var = this.d0;
        if (wu9Var == null) {
            wu9Var = this.c0;
        }
        Rect rect = this.b;
        return wu9Var.q() + rect.left + rect.right;
    }

    @Override // tt9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.c0.r();
        wu9 wu9Var = this.d0;
        return Math.max(r, wu9Var != null ? wu9Var.r() : 0) + i + rect.right;
    }

    @Override // tt9
    public final ike[] M() {
        return this.e0;
    }

    @Override // tt9
    public final void U() {
        this.c0.k(this.b0);
        wu9 wu9Var = this.d0;
        if (wu9Var != null) {
            wu9Var.k(this.b0);
        }
    }

    @Override // tt9
    public final void W() {
        this.c0.h(this.b0);
        wu9 wu9Var = this.d0;
        if (wu9Var != null) {
            wu9Var.h(this.b0);
        }
    }

    @Override // tt9
    public final void X(Canvas canvas) {
        canvas.save();
        wu9 wu9Var = this.c0;
        canvas.translate(k0(wu9Var), 0.0f);
        wu9Var.d(canvas, wu9Var.W);
        canvas.restore();
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            canvas.save();
            canvas.translate(k0(wu9Var2), j0() + wu9Var.b.getHeight());
            wu9Var2.d(canvas, wu9Var2.W);
            canvas.restore();
        }
    }

    @Override // tt9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        wu9 wu9Var = this.c0;
        int height = wu9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            wu9Var = this.d0;
            if (wu9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(wu9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(wu9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = wu9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // tt9, kq7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // tt9
    public final void a0(int i, int i2, int i3) {
        wu9 wu9Var = this.c0;
        wu9Var.c = (k0(wu9Var) + i) - wu9Var.f;
        wu9Var.d = i2;
        wu9Var.e = i3;
        wu9 wu9Var2 = this.d0;
        if (wu9Var2 != null) {
            wu9Var2.c = (k0(wu9Var2) + i) - wu9Var2.f;
            wu9Var2.d = j0() + wu9Var.b.getHeight() + i2;
            wu9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return nm.M(2.0f);
        }
        return 0;
    }

    public final int k0(wu9 wu9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        xu9 xu9Var = this.a;
        if (z) {
            M = (((xu9Var.C + xu9Var.T) - xu9Var.S) - wu9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!xu9Var.H()) {
                return 0;
            }
            M = (((xu9Var.C + xu9Var.T) - nm.M(14.0f)) - rect.right) - rect.left;
            r = wu9Var.r();
        }
        return M - r;
    }

    @Override // tt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        tt9.m(spannableStringBuilder, null, this.e0);
    }

    @Override // tt9
    public final boolean v(CharacterStyle characterStyle, int i, lt9 lt9Var) {
        boolean o = this.c0.o(characterStyle, lt9Var);
        Rect rect = this.b;
        if (o) {
            lt9Var.e = (k0(r0) + rect.left) - r0.f;
            lt9Var.f = i + rect.top;
            return true;
        }
        wu9 wu9Var = this.d0;
        if (wu9Var == null || !wu9Var.o(characterStyle, lt9Var)) {
            return false;
        }
        lt9Var.e = (k0(wu9Var) + rect.left) - wu9Var.f;
        lt9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // tt9
    public final boolean w() {
        return this.f0;
    }
}

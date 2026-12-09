// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ts9 extends xr9 {
    public final at9 Z;
    public final at9 a0;
    public final at9[] b0;
    public final boolean c0;

    public ts9(bt9 bt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(bt9Var, rect, i);
        this.c0 = alignment == Layout.Alignment.ALIGN_CENTER;
        at9 at9Var = new at9(bt9Var, spannableStringBuilder, this.c, alignment);
        this.Z = at9Var;
        at9 at9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new at9(bt9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.a0 = at9Var2;
        this.b0 = at9Var2 == null ? new at9[]{at9Var} : new at9[]{at9Var, at9Var2};
    }

    @Override // xr9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        at9 at9Var = this.a0;
        return j0 + (at9Var != null ? at9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // xr9
    public final int K() {
        at9 at9Var = this.a0;
        if (at9Var == null) {
            at9Var = this.Z;
        }
        Rect rect = this.b;
        return at9Var.q() + rect.left + rect.right;
    }

    @Override // xr9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Z.r();
        at9 at9Var = this.a0;
        return Math.max(r, at9Var != null ? at9Var.r() : 0) + i + rect.right;
    }

    @Override // xr9
    public final zub[] M() {
        return this.b0;
    }

    @Override // xr9
    public final void U() {
        this.Z.k(this.Y);
        at9 at9Var = this.a0;
        if (at9Var != null) {
            at9Var.k(this.Y);
        }
    }

    @Override // xr9
    public final void W() {
        this.Z.h(this.Y);
        at9 at9Var = this.a0;
        if (at9Var != null) {
            at9Var.h(this.Y);
        }
    }

    @Override // xr9
    public final void X(Canvas canvas) {
        canvas.save();
        at9 at9Var = this.Z;
        canvas.translate(k0(at9Var), 0.0f);
        at9Var.d(canvas, at9Var.T);
        canvas.restore();
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            canvas.save();
            canvas.translate(k0(at9Var2), j0() + at9Var.b.getHeight());
            at9Var2.d(canvas, at9Var2.T);
            canvas.restore();
        }
    }

    @Override // xr9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        at9 at9Var = this.Z;
        int height = at9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            at9Var = this.a0;
            if (at9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(at9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(at9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = at9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // xr9, so7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // xr9
    public final void a0(int i, int i2, int i3) {
        at9 at9Var = this.Z;
        at9Var.c = (k0(at9Var) + i) - at9Var.f;
        at9Var.d = i2;
        at9Var.e = i3;
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            at9Var2.c = (k0(at9Var2) + i) - at9Var2.f;
            at9Var2.d = j0() + at9Var.b.getHeight() + i2;
            at9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(at9 at9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        bt9 bt9Var = this.a;
        if (z) {
            M = (((bt9Var.C + bt9Var.T) - bt9Var.S) - at9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!bt9Var.H()) {
                return 0;
            }
            M = (((bt9Var.C + bt9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = at9Var.r();
        }
        return M - r;
    }

    @Override // xr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        xr9.n(spannableStringBuilder, null, this.b0);
    }

    @Override // xr9
    public final boolean v(CharacterStyle characterStyle, int i, pr9 pr9Var) {
        boolean o = this.Z.o(characterStyle, pr9Var);
        Rect rect = this.b;
        if (o) {
            pr9Var.e = (k0(r0) + rect.left) - r0.f;
            pr9Var.f = i + rect.top;
            return true;
        }
        at9 at9Var = this.a0;
        if (at9Var == null || !at9Var.o(characterStyle, pr9Var)) {
            return false;
        }
        pr9Var.e = (k0(at9Var) + rect.left) - at9Var.f;
        pr9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // xr9
    public final boolean w() {
        return this.c0;
    }
}

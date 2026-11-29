// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class rn9 extends vm9 {
    public final yn9 X;
    public final yn9 Y;
    public final yn9[] Z;
    public final boolean a0;

    public rn9(zn9 zn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(zn9Var, rect, i);
        this.a0 = alignment == Layout.Alignment.ALIGN_CENTER;
        yn9 yn9Var = new yn9(zn9Var, spannableStringBuilder, this.c, alignment);
        this.X = yn9Var;
        yn9 yn9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new yn9(zn9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.Y = yn9Var2;
        this.Z = yn9Var2 == null ? new yn9[]{yn9Var} : new yn9[]{yn9Var, yn9Var2};
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        int h0 = h0() + this.X.b.getHeight() + rect.top;
        yn9 yn9Var = this.Y;
        return h0 + (yn9Var != null ? yn9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // vm9
    public final int I() {
        yn9 yn9Var = this.Y;
        if (yn9Var == null) {
            yn9Var = this.X;
        }
        Rect rect = this.b;
        return yn9Var.q() + rect.left + rect.right;
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.X.r();
        yn9 yn9Var = this.Y;
        return Math.max(r, yn9Var != null ? yn9Var.r() : 0) + i + rect.right;
    }

    @Override // vm9
    public final mpb[] K() {
        return this.Z;
    }

    @Override // vm9
    public final void S() {
        this.X.i(this.W);
        yn9 yn9Var = this.Y;
        if (yn9Var != null) {
            yn9Var.i(this.W);
        }
    }

    @Override // vm9
    public final void U() {
        this.X.f(this.W);
        yn9 yn9Var = this.Y;
        if (yn9Var != null) {
            yn9Var.f(this.W);
        }
    }

    @Override // vm9
    public final void V(Canvas canvas) {
        canvas.save();
        yn9 yn9Var = this.X;
        canvas.translate(i0(yn9Var), 0.0f);
        yn9Var.d(canvas, yn9Var.T);
        canvas.restore();
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            canvas.save();
            canvas.translate(i0(yn9Var2), h0() + yn9Var.b.getHeight());
            yn9Var2.d(canvas, yn9Var2.T);
            canvas.restore();
        }
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        int i;
        yn9 yn9Var = this.X;
        int height = yn9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            yn9Var = this.Y;
            if (yn9Var == null || y < h0() + height) {
                return false;
            }
            int i0 = i0(yn9Var);
            i2 = h0() + height;
            i = i0;
        } else {
            i = i0(yn9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = yn9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // vm9
    public final void Y(int i, int i2, int i3) {
        yn9 yn9Var = this.X;
        yn9Var.c = (i0(yn9Var) + i) - yn9Var.f;
        yn9Var.d = i2;
        yn9Var.e = i3;
        yn9 yn9Var2 = this.Y;
        if (yn9Var2 != null) {
            yn9Var2.c = (i0(yn9Var2) + i) - yn9Var2.f;
            yn9Var2.d = h0() + yn9Var.b.getHeight() + i2;
            yn9Var2.e = i3;
        }
    }

    @Override // vm9, xk7
    public final Layout a() {
        return this.X.b;
    }

    public final int h0() {
        if (this.Y != null) {
            return hm.L(2.0f);
        }
        return 0;
    }

    public final int i0(yn9 yn9Var) {
        int L;
        int r;
        Rect rect = this.b;
        boolean z = this.a0;
        zn9 zn9Var = this.a;
        if (z) {
            L = (((zn9Var.C + zn9Var.T) - zn9Var.S) - yn9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!zn9Var.H()) {
                return 0;
            }
            L = (((zn9Var.C + zn9Var.T) - hm.L(14.0f)) - rect.right) - rect.left;
            r = yn9Var.r();
        }
        return L - r;
    }

    @Override // vm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        vm9.k(spannableStringBuilder, null, this.Z);
    }

    @Override // vm9
    public final boolean t(CharacterStyle characterStyle, int i, nm9 nm9Var) {
        boolean o = this.X.o(characterStyle, nm9Var);
        Rect rect = this.b;
        if (o) {
            nm9Var.e = (i0(r0) + rect.left) - r0.f;
            nm9Var.f = i + rect.top;
            return true;
        }
        yn9 yn9Var = this.Y;
        if (yn9Var == null || !yn9Var.o(characterStyle, nm9Var)) {
            return false;
        }
        nm9Var.e = (i0(yn9Var) + rect.left) - yn9Var.f;
        nm9Var.f = h0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // vm9
    public final boolean u() {
        return this.a0;
    }
}

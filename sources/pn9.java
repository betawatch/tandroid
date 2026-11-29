// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class pn9 extends vm9 {
    public final yn9 X;
    public final yn9[] Y;
    public final boolean Z;
    public int a0;
    public int b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn9(zn9 zn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(zn9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.c0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.Z = false;
        yn9 yn9Var = new yn9(zn9Var, spannableStringBuilder, this.c, alignment);
        this.X = yn9Var;
        this.Y = new yn9[]{yn9Var};
    }

    @Override // vm9
    public final int G() {
        return this.a0;
    }

    @Override // vm9
    public int H() {
        Rect rect = this.b;
        return this.X.b.getHeight() + rect.top + this.a0 + this.b0 + rect.bottom;
    }

    @Override // vm9
    public final int I() {
        Rect rect = this.b;
        return this.X.q() + rect.left + rect.right;
    }

    @Override // vm9
    public final int J() {
        Rect rect = this.b;
        return this.X.r() + rect.left + rect.right;
    }

    @Override // vm9
    public final mpb[] K() {
        return this.Y;
    }

    @Override // vm9
    public final void S() {
        this.X.i(this.W);
    }

    @Override // vm9
    public final void U() {
        this.X.f(this.W);
    }

    @Override // vm9
    public void V(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.a0);
        int h0 = h0();
        yn9 yn9Var = this.X;
        if (h0 != 0) {
            yn9Var.c = (this.b.left + h0) - yn9Var.f;
            canvas.save();
            canvas.translate(h0, 0.0f);
            yn9Var.d(canvas, yn9Var.T);
            canvas.restore();
        } else {
            yn9Var.d(canvas, yn9Var.T);
        }
        canvas.restore();
    }

    @Override // vm9
    public final void W(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.a0);
        int h0 = h0();
        yn9 yn9Var = this.X;
        if (h0 != 0) {
            yn9Var.c = (this.b.left + h0) - yn9Var.f;
            canvas.save();
            canvas.translate(h0, 0.0f);
            yn9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            yn9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // vm9
    public boolean X(MotionEvent motionEvent) {
        int h0 = h0();
        motionEvent.offsetLocation(-h0, -this.a0);
        boolean t = this.X.t(motionEvent);
        motionEvent.offsetLocation(h0, this.a0);
        return t;
    }

    @Override // vm9
    public final void Y(int i, int i2, int i3) {
        super.Y(i, i2 + this.a0, i3);
        int h0 = h0();
        if (h0 != 0) {
            yn9 yn9Var = this.X;
            yn9Var.c = (i + h0) - yn9Var.f;
        }
    }

    @Override // vm9, xk7
    public final Layout a() {
        return this.X.b;
    }

    public final int h0() {
        int L;
        int r;
        Rect rect = this.b;
        yn9 yn9Var = this.X;
        boolean z = this.Z;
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

    public final void i0(int i, int i2) {
        this.a0 = i;
        this.b0 = i2;
        f0();
    }

    @Override // vm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        vm9.k(spannableStringBuilder, this.X, this.Y);
    }

    @Override // vm9
    public final boolean t(CharacterStyle characterStyle, int i, nm9 nm9Var) {
        if (!this.X.o(characterStyle, nm9Var)) {
            return false;
        }
        Rect rect = this.b;
        nm9Var.e = (h0() + rect.left) - r0.f;
        nm9Var.f = i + rect.top + this.a0;
        return true;
    }

    @Override // vm9
    public final boolean u() {
        return this.Z;
    }
}

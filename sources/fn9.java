// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class fn9 extends lm9 {
    public final on9 X;
    public final on9[] Y;
    public final boolean Z;
    public int a0;
    public int b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn9(pn9 pn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(pn9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.c0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.Z = false;
        on9 on9Var = new on9(pn9Var, spannableStringBuilder, this.c, alignment);
        this.X = on9Var;
        this.Y = new on9[]{on9Var};
    }

    @Override // lm9
    public final int G() {
        return this.a0;
    }

    @Override // lm9
    public int H() {
        Rect rect = this.b;
        return this.X.b.getHeight() + rect.top + this.a0 + this.b0 + rect.bottom;
    }

    @Override // lm9
    public final int I() {
        Rect rect = this.b;
        return this.X.q() + rect.left + rect.right;
    }

    @Override // lm9
    public final int J() {
        Rect rect = this.b;
        return this.X.r() + rect.left + rect.right;
    }

    @Override // lm9
    public final apb[] K() {
        return this.Y;
    }

    @Override // lm9
    public final void S() {
        this.X.i(this.W);
    }

    @Override // lm9
    public final void U() {
        this.X.f(this.W);
    }

    @Override // lm9
    public void V(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.a0);
        int h0 = h0();
        on9 on9Var = this.X;
        if (h0 != 0) {
            on9Var.c = (this.b.left + h0) - on9Var.f;
            canvas.save();
            canvas.translate(h0, 0.0f);
            on9Var.d(canvas, on9Var.T);
            canvas.restore();
        } else {
            on9Var.d(canvas, on9Var.T);
        }
        canvas.restore();
    }

    @Override // lm9
    public final void W(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.a0);
        int h0 = h0();
        on9 on9Var = this.X;
        if (h0 != 0) {
            on9Var.c = (this.b.left + h0) - on9Var.f;
            canvas.save();
            canvas.translate(h0, 0.0f);
            on9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            on9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // lm9
    public boolean X(MotionEvent motionEvent) {
        int h0 = h0();
        motionEvent.offsetLocation(-h0, -this.a0);
        boolean t = this.X.t(motionEvent);
        motionEvent.offsetLocation(h0, this.a0);
        return t;
    }

    @Override // lm9
    public final void Y(int i, int i2, int i3) {
        super.Y(i, i2 + this.a0, i3);
        int h0 = h0();
        if (h0 != 0) {
            on9 on9Var = this.X;
            on9Var.c = (i + h0) - on9Var.f;
        }
    }

    @Override // lm9, ck7
    public final Layout a() {
        return this.X.b;
    }

    public final int h0() {
        int M;
        int r;
        Rect rect = this.b;
        on9 on9Var = this.X;
        boolean z = this.Z;
        pn9 pn9Var = this.a;
        if (z) {
            M = (((pn9Var.C + pn9Var.T) - pn9Var.S) - on9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!pn9Var.H()) {
                return 0;
            }
            M = (((pn9Var.C + pn9Var.T) - gl.M(14.0f)) - rect.right) - rect.left;
            r = on9Var.r();
        }
        return M - r;
    }

    public final void i0(int i, int i2) {
        this.a0 = i;
        this.b0 = i2;
        f0();
    }

    @Override // lm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        lm9.k(spannableStringBuilder, this.X, this.Y);
    }

    @Override // lm9
    public final boolean t(CharacterStyle characterStyle, int i, dm9 dm9Var) {
        if (!this.X.o(characterStyle, dm9Var)) {
            return false;
        }
        Rect rect = this.b;
        dm9Var.e = (h0() + rect.left) - r0.f;
        dm9Var.f = i + rect.top + this.a0;
        return true;
    }

    @Override // lm9
    public final boolean u() {
        return this.Z;
    }
}

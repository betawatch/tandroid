// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class hq9 extends np9 {
    public final qq9 Z;
    public final qq9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq9(rq9 rq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(rq9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        qq9 qq9Var = new qq9(rq9Var, spannableStringBuilder, this.c, alignment);
        this.Z = qq9Var;
        this.a0 = new qq9[]{qq9Var};
    }

    @Override // np9
    public final int I() {
        return this.c0;
    }

    @Override // np9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // np9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // np9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // np9
    public final jsb[] M() {
        return this.a0;
    }

    @Override // np9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // np9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // np9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        qq9 qq9Var = this.Z;
        if (j0 != 0) {
            qq9Var.c = (this.b.left + j0) - qq9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            qq9Var.d(canvas, qq9Var.T);
            canvas.restore();
        } else {
            qq9Var.d(canvas, qq9Var.T);
        }
        canvas.restore();
    }

    @Override // np9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        qq9 qq9Var = this.Z;
        if (j0 != 0) {
            qq9Var.c = (this.b.left + j0) - qq9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            qq9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            qq9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // np9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // np9, um7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // np9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            qq9 qq9Var = this.Z;
            qq9Var.c = (i + j0) - qq9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        qq9 qq9Var = this.Z;
        boolean z = this.b0;
        rq9 rq9Var = this.a;
        if (z) {
            M = (((rq9Var.C + rq9Var.T) - rq9Var.S) - qq9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!rq9Var.H()) {
                return 0;
            }
            M = (((rq9Var.C + rq9Var.T) - pl.M(14.0f)) - rect.right) - rect.left;
            r = qq9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // np9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        np9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // np9
    public final boolean v(CharacterStyle characterStyle, int i, fp9 fp9Var) {
        if (!this.Z.o(characterStyle, fp9Var)) {
            return false;
        }
        Rect rect = this.b;
        fp9Var.e = (j0() + rect.left) - r0.f;
        fp9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // np9
    public final boolean w() {
        return this.b0;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class rp9 extends xo9 {
    public final aq9 Z;
    public final aq9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp9(bq9 bq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(bq9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        aq9 aq9Var = new aq9(bq9Var, spannableStringBuilder, this.c, alignment);
        this.Z = aq9Var;
        this.a0 = new aq9[]{aq9Var};
    }

    @Override // xo9
    public final int I() {
        return this.c0;
    }

    @Override // xo9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // xo9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // xo9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // xo9
    public final qrb[] M() {
        return this.a0;
    }

    @Override // xo9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // xo9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // xo9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        aq9 aq9Var = this.Z;
        if (j0 != 0) {
            aq9Var.c = (this.b.left + j0) - aq9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            aq9Var.d(canvas, aq9Var.T);
            canvas.restore();
        } else {
            aq9Var.d(canvas, aq9Var.T);
        }
        canvas.restore();
    }

    @Override // xo9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        aq9 aq9Var = this.Z;
        if (j0 != 0) {
            aq9Var.c = (this.b.left + j0) - aq9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            aq9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            aq9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // xo9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // xo9, em7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // xo9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            aq9 aq9Var = this.Z;
            aq9Var.c = (i + j0) - aq9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        aq9 aq9Var = this.Z;
        boolean z = this.b0;
        bq9 bq9Var = this.a;
        if (z) {
            M = (((bq9Var.C + bq9Var.T) - bq9Var.S) - aq9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!bq9Var.H()) {
                return 0;
            }
            M = (((bq9Var.C + bq9Var.T) - gl.M(14.0f)) - rect.right) - rect.left;
            r = aq9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // xo9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        xo9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // xo9
    public final boolean v(CharacterStyle characterStyle, int i, po9 po9Var) {
        if (!this.Z.o(characterStyle, po9Var)) {
            return false;
        }
        Rect rect = this.b;
        po9Var.e = (j0() + rect.left) - r0.f;
        po9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // xo9
    public final boolean w() {
        return this.b0;
    }
}

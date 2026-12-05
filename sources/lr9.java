// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class lr9 extends rq9 {
    public final ur9 Z;
    public final ur9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr9(vr9 vr9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(vr9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        ur9 ur9Var = new ur9(vr9Var, spannableStringBuilder, this.c, alignment);
        this.Z = ur9Var;
        this.a0 = new ur9[]{ur9Var};
    }

    @Override // rq9
    public final int I() {
        return this.c0;
    }

    @Override // rq9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // rq9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // rq9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // rq9
    public final wtb[] M() {
        return this.a0;
    }

    @Override // rq9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // rq9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // rq9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        ur9 ur9Var = this.Z;
        if (j0 != 0) {
            ur9Var.c = (this.b.left + j0) - ur9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            ur9Var.d(canvas, ur9Var.T);
            canvas.restore();
        } else {
            ur9Var.d(canvas, ur9Var.T);
        }
        canvas.restore();
    }

    @Override // rq9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        ur9 ur9Var = this.Z;
        if (j0 != 0) {
            ur9Var.c = (this.b.left + j0) - ur9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            ur9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            ur9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // rq9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // rq9, fn7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // rq9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            ur9 ur9Var = this.Z;
            ur9Var.c = (i + j0) - ur9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        ur9 ur9Var = this.Z;
        boolean z = this.b0;
        vr9 vr9Var = this.a;
        if (z) {
            M = (((vr9Var.C + vr9Var.T) - vr9Var.S) - ur9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!vr9Var.H()) {
                return 0;
            }
            M = (((vr9Var.C + vr9Var.T) - pl.M(14.0f)) - rect.right) - rect.left;
            r = ur9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // rq9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        rq9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // rq9
    public final boolean v(CharacterStyle characterStyle, int i, jq9 jq9Var) {
        if (!this.Z.o(characterStyle, jq9Var)) {
            return false;
        }
        Rect rect = this.b;
        jq9Var.e = (j0() + rect.left) - r0.f;
        jq9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // rq9
    public final boolean w() {
        return this.b0;
    }
}

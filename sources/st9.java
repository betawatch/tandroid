// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class st9 extends ys9 {
    public final bu9 Z;
    public final bu9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st9(cu9 cu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(cu9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        bu9 bu9Var = new bu9(cu9Var, spannableStringBuilder, this.c, alignment);
        this.Z = bu9Var;
        this.a0 = new bu9[]{bu9Var};
    }

    @Override // ys9
    public final int I() {
        return this.c0;
    }

    @Override // ys9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // ys9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // ys9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // ys9
    public final pwb[] M() {
        return this.a0;
    }

    @Override // ys9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // ys9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // ys9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        bu9 bu9Var = this.Z;
        if (j0 != 0) {
            bu9Var.c = (this.b.left + j0) - bu9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            bu9Var.d(canvas, bu9Var.T);
            canvas.restore();
        } else {
            bu9Var.d(canvas, bu9Var.T);
        }
        canvas.restore();
    }

    @Override // ys9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        bu9 bu9Var = this.Z;
        if (j0 != 0) {
            bu9Var.c = (this.b.left + j0) - bu9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            bu9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            bu9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // ys9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // ys9, ep7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // ys9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            bu9 bu9Var = this.Z;
            bu9Var.c = (i + j0) - bu9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        bu9 bu9Var = this.Z;
        boolean z = this.b0;
        cu9 cu9Var = this.a;
        if (z) {
            M = (((cu9Var.C + cu9Var.T) - cu9Var.S) - bu9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!cu9Var.H()) {
                return 0;
            }
            M = (((cu9Var.C + cu9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = bu9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // ys9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        ys9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // ys9
    public final boolean v(CharacterStyle characterStyle, int i, qs9 qs9Var) {
        if (!this.Z.o(characterStyle, qs9Var)) {
            return false;
        }
        Rect rect = this.b;
        qs9Var.e = (j0() + rect.left) - r0.f;
        qs9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // ys9
    public final boolean w() {
        return this.b0;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class pt9 extends vs9 {
    public final yt9 Z;
    public final yt9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt9(zt9 zt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(zt9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        yt9 yt9Var = new yt9(zt9Var, spannableStringBuilder, this.c, alignment);
        this.Z = yt9Var;
        this.a0 = new yt9[]{yt9Var};
    }

    @Override // vs9
    public final int I() {
        return this.c0;
    }

    @Override // vs9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // vs9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // vs9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // vs9
    public final iwb[] M() {
        return this.a0;
    }

    @Override // vs9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // vs9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // vs9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        yt9 yt9Var = this.Z;
        if (j0 != 0) {
            yt9Var.c = (this.b.left + j0) - yt9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            yt9Var.d(canvas, yt9Var.T);
            canvas.restore();
        } else {
            yt9Var.d(canvas, yt9Var.T);
        }
        canvas.restore();
    }

    @Override // vs9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        yt9 yt9Var = this.Z;
        if (j0 != 0) {
            yt9Var.c = (this.b.left + j0) - yt9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            yt9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            yt9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // vs9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // vs9, bp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // vs9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            yt9 yt9Var = this.Z;
            yt9Var.c = (i + j0) - yt9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        yt9 yt9Var = this.Z;
        boolean z = this.b0;
        zt9 zt9Var = this.a;
        if (z) {
            M = (((zt9Var.C + zt9Var.T) - zt9Var.S) - yt9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!zt9Var.H()) {
                return 0;
            }
            M = (((zt9Var.C + zt9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = yt9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // vs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        vs9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // vs9
    public final boolean v(CharacterStyle characterStyle, int i, ns9 ns9Var) {
        if (!this.Z.o(characterStyle, ns9Var)) {
            return false;
        }
        Rect rect = this.b;
        ns9Var.e = (j0() + rect.left) - r0.f;
        ns9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // vs9
    public final boolean w() {
        return this.b0;
    }
}

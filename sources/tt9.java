// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class tt9 extends zs9 {
    public final cu9 Z;
    public final cu9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt9(du9 du9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(du9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        cu9 cu9Var = new cu9(du9Var, spannableStringBuilder, this.c, alignment);
        this.Z = cu9Var;
        this.a0 = new cu9[]{cu9Var};
    }

    @Override // zs9
    public final int I() {
        return this.c0;
    }

    @Override // zs9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // zs9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // zs9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // zs9
    public final rwb[] M() {
        return this.a0;
    }

    @Override // zs9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // zs9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // zs9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        cu9 cu9Var = this.Z;
        if (j0 != 0) {
            cu9Var.c = (this.b.left + j0) - cu9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            cu9Var.d(canvas, cu9Var.T);
            canvas.restore();
        } else {
            cu9Var.d(canvas, cu9Var.T);
        }
        canvas.restore();
    }

    @Override // zs9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        cu9 cu9Var = this.Z;
        if (j0 != 0) {
            cu9Var.c = (this.b.left + j0) - cu9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            cu9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            cu9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // zs9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // zs9, fp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // zs9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            cu9 cu9Var = this.Z;
            cu9Var.c = (i + j0) - cu9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        cu9 cu9Var = this.Z;
        boolean z = this.b0;
        du9 du9Var = this.a;
        if (z) {
            M = (((du9Var.C + du9Var.T) - du9Var.S) - cu9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!du9Var.H()) {
                return 0;
            }
            M = (((du9Var.C + du9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
            r = cu9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // zs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        zs9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // zs9
    public final boolean v(CharacterStyle characterStyle, int i, rs9 rs9Var) {
        if (!this.Z.o(characterStyle, rs9Var)) {
            return false;
        }
        Rect rect = this.b;
        rs9Var.e = (j0() + rect.left) - r0.f;
        rs9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // zs9
    public final boolean w() {
        return this.b0;
    }
}

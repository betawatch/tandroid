// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ks9 extends qr9 {
    public final ts9 Z;
    public final ts9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks9(us9 us9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(us9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        ts9 ts9Var = new ts9(us9Var, spannableStringBuilder, this.c, alignment);
        this.Z = ts9Var;
        this.a0 = new ts9[]{ts9Var};
    }

    @Override // qr9
    public final int I() {
        return this.c0;
    }

    @Override // qr9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // qr9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // qr9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // qr9
    public final vub[] M() {
        return this.a0;
    }

    @Override // qr9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // qr9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // qr9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        ts9 ts9Var = this.Z;
        if (j0 != 0) {
            ts9Var.c = (this.b.left + j0) - ts9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            ts9Var.d(canvas, ts9Var.T);
            canvas.restore();
        } else {
            ts9Var.d(canvas, ts9Var.T);
        }
        canvas.restore();
    }

    @Override // qr9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        ts9 ts9Var = this.Z;
        if (j0 != 0) {
            ts9Var.c = (this.b.left + j0) - ts9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            ts9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            ts9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // qr9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // qr9, fo7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // qr9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            ts9 ts9Var = this.Z;
            ts9Var.c = (i + j0) - ts9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        ts9 ts9Var = this.Z;
        boolean z = this.b0;
        us9 us9Var = this.a;
        if (z) {
            M = (((us9Var.C + us9Var.T) - us9Var.S) - ts9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!us9Var.H()) {
                return 0;
            }
            M = (((us9Var.C + us9Var.T) - am.M(14.0f)) - rect.right) - rect.left;
            r = ts9Var.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // qr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        qr9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // qr9
    public final boolean v(CharacterStyle characterStyle, int i, ir9 ir9Var) {
        if (!this.Z.o(characterStyle, ir9Var)) {
            return false;
        }
        Rect rect = this.b;
        ir9Var.e = (j0() + rect.left) - r0.f;
        ir9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // qr9
    public final boolean w() {
        return this.b0;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class rp9 extends vo9 {
    public final yp9 Z;
    public final yp9 a0;
    public final yp9[] b0;
    public final boolean c0;

    public rp9(zp9 zp9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(zp9Var, rect, i);
        this.c0 = alignment == Layout.Alignment.ALIGN_CENTER;
        yp9 yp9Var = new yp9(zp9Var, spannableStringBuilder, this.c, alignment);
        this.Z = yp9Var;
        yp9 yp9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new yp9(zp9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.a0 = yp9Var2;
        this.b0 = yp9Var2 == null ? new yp9[]{yp9Var} : new yp9[]{yp9Var, yp9Var2};
    }

    @Override // vo9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        yp9 yp9Var = this.a0;
        return j0 + (yp9Var != null ? yp9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // vo9
    public final int K() {
        yp9 yp9Var = this.a0;
        if (yp9Var == null) {
            yp9Var = this.Z;
        }
        Rect rect = this.b;
        return yp9Var.q() + rect.left + rect.right;
    }

    @Override // vo9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Z.r();
        yp9 yp9Var = this.a0;
        return Math.max(r, yp9Var != null ? yp9Var.r() : 0) + i + rect.right;
    }

    @Override // vo9
    public final orb[] M() {
        return this.b0;
    }

    @Override // vo9
    public final void U() {
        this.Z.k(this.Y);
        yp9 yp9Var = this.a0;
        if (yp9Var != null) {
            yp9Var.k(this.Y);
        }
    }

    @Override // vo9
    public final void W() {
        this.Z.h(this.Y);
        yp9 yp9Var = this.a0;
        if (yp9Var != null) {
            yp9Var.h(this.Y);
        }
    }

    @Override // vo9
    public final void X(Canvas canvas) {
        canvas.save();
        yp9 yp9Var = this.Z;
        canvas.translate(k0(yp9Var), 0.0f);
        yp9Var.d(canvas, yp9Var.T);
        canvas.restore();
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 != null) {
            canvas.save();
            canvas.translate(k0(yp9Var2), j0() + yp9Var.b.getHeight());
            yp9Var2.d(canvas, yp9Var2.T);
            canvas.restore();
        }
    }

    @Override // vo9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        yp9 yp9Var = this.Z;
        int height = yp9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            yp9Var = this.a0;
            if (yp9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(yp9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(yp9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = yp9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // vo9, em7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // vo9
    public final void a0(int i, int i2, int i3) {
        yp9 yp9Var = this.Z;
        yp9Var.c = (k0(yp9Var) + i) - yp9Var.f;
        yp9Var.d = i2;
        yp9Var.e = i3;
        yp9 yp9Var2 = this.a0;
        if (yp9Var2 != null) {
            yp9Var2.c = (k0(yp9Var2) + i) - yp9Var2.f;
            yp9Var2.d = j0() + yp9Var.b.getHeight() + i2;
            yp9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return gl.M(2.0f);
        }
        return 0;
    }

    public final int k0(yp9 yp9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        zp9 zp9Var = this.a;
        if (z) {
            M = (((zp9Var.C + zp9Var.T) - zp9Var.S) - yp9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!zp9Var.H()) {
                return 0;
            }
            M = (((zp9Var.C + zp9Var.T) - gl.M(14.0f)) - rect.right) - rect.left;
            r = yp9Var.r();
        }
        return M - r;
    }

    @Override // vo9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        vo9.n(spannableStringBuilder, null, this.b0);
    }

    @Override // vo9
    public final boolean v(CharacterStyle characterStyle, int i, no9 no9Var) {
        boolean o = this.Z.o(characterStyle, no9Var);
        Rect rect = this.b;
        if (o) {
            no9Var.e = (k0(r0) + rect.left) - r0.f;
            no9Var.f = i + rect.top;
            return true;
        }
        yp9 yp9Var = this.a0;
        if (yp9Var == null || !yp9Var.o(characterStyle, no9Var)) {
            return false;
        }
        no9Var.e = (k0(yp9Var) + rect.left) - yp9Var.f;
        no9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // vo9
    public final boolean w() {
        return this.c0;
    }
}

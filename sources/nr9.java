// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class nr9 extends rq9 {
    public final ur9 Z;
    public final ur9 a0;
    public final ur9[] b0;
    public final boolean c0;

    public nr9(vr9 vr9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(vr9Var, rect, i);
        this.c0 = alignment == Layout.Alignment.ALIGN_CENTER;
        ur9 ur9Var = new ur9(vr9Var, spannableStringBuilder, this.c, alignment);
        this.Z = ur9Var;
        ur9 ur9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new ur9(vr9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.a0 = ur9Var2;
        this.b0 = ur9Var2 == null ? new ur9[]{ur9Var} : new ur9[]{ur9Var, ur9Var2};
    }

    @Override // rq9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        ur9 ur9Var = this.a0;
        return j0 + (ur9Var != null ? ur9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // rq9
    public final int K() {
        ur9 ur9Var = this.a0;
        if (ur9Var == null) {
            ur9Var = this.Z;
        }
        Rect rect = this.b;
        return ur9Var.q() + rect.left + rect.right;
    }

    @Override // rq9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Z.r();
        ur9 ur9Var = this.a0;
        return Math.max(r, ur9Var != null ? ur9Var.r() : 0) + i + rect.right;
    }

    @Override // rq9
    public final wtb[] M() {
        return this.b0;
    }

    @Override // rq9
    public final void U() {
        this.Z.k(this.Y);
        ur9 ur9Var = this.a0;
        if (ur9Var != null) {
            ur9Var.k(this.Y);
        }
    }

    @Override // rq9
    public final void W() {
        this.Z.h(this.Y);
        ur9 ur9Var = this.a0;
        if (ur9Var != null) {
            ur9Var.h(this.Y);
        }
    }

    @Override // rq9
    public final void X(Canvas canvas) {
        canvas.save();
        ur9 ur9Var = this.Z;
        canvas.translate(k0(ur9Var), 0.0f);
        ur9Var.d(canvas, ur9Var.T);
        canvas.restore();
        ur9 ur9Var2 = this.a0;
        if (ur9Var2 != null) {
            canvas.save();
            canvas.translate(k0(ur9Var2), j0() + ur9Var.b.getHeight());
            ur9Var2.d(canvas, ur9Var2.T);
            canvas.restore();
        }
    }

    @Override // rq9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        ur9 ur9Var = this.Z;
        int height = ur9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            ur9Var = this.a0;
            if (ur9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(ur9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(ur9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = ur9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // rq9, fn7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // rq9
    public final void a0(int i, int i2, int i3) {
        ur9 ur9Var = this.Z;
        ur9Var.c = (k0(ur9Var) + i) - ur9Var.f;
        ur9Var.d = i2;
        ur9Var.e = i3;
        ur9 ur9Var2 = this.a0;
        if (ur9Var2 != null) {
            ur9Var2.c = (k0(ur9Var2) + i) - ur9Var2.f;
            ur9Var2.d = j0() + ur9Var.b.getHeight() + i2;
            ur9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return pl.M(2.0f);
        }
        return 0;
    }

    public final int k0(ur9 ur9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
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

    @Override // rq9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        rq9.n(spannableStringBuilder, null, this.b0);
    }

    @Override // rq9
    public final boolean v(CharacterStyle characterStyle, int i, jq9 jq9Var) {
        boolean o = this.Z.o(characterStyle, jq9Var);
        Rect rect = this.b;
        if (o) {
            jq9Var.e = (k0(r0) + rect.left) - r0.f;
            jq9Var.f = i + rect.top;
            return true;
        }
        ur9 ur9Var = this.a0;
        if (ur9Var == null || !ur9Var.o(characterStyle, jq9Var)) {
            return false;
        }
        jq9Var.e = (k0(ur9Var) + rect.left) - ur9Var.f;
        jq9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // rq9
    public final boolean w() {
        return this.c0;
    }
}

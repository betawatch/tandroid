// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sk9 extends wj9 {
    public final zk9 c0;
    public final zk9 d0;
    public final zk9[] e0;
    public final boolean f0;

    public sk9(al9 al9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(al9Var, rect, i);
        this.f0 = alignment == Layout.Alignment.ALIGN_CENTER;
        zk9 zk9Var = new zk9(al9Var, spannableStringBuilder, this.c, alignment);
        this.c0 = zk9Var;
        zk9 zk9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new zk9(al9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.d0 = zk9Var2;
        this.e0 = zk9Var2 == null ? new zk9[]{zk9Var} : new zk9[]{zk9Var, zk9Var2};
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        zk9 zk9Var = this.d0;
        return j0 + (zk9Var != null ? zk9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // wj9
    public final int K() {
        zk9 zk9Var = this.d0;
        if (zk9Var == null) {
            zk9Var = this.c0;
        }
        Rect rect = this.b;
        return zk9Var.q() + rect.left + rect.right;
    }

    @Override // wj9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.c0.r();
        zk9 zk9Var = this.d0;
        return Math.max(r, zk9Var != null ? zk9Var.r() : 0) + i + rect.right;
    }

    @Override // wj9
    public final ote[] M() {
        return this.e0;
    }

    @Override // wj9
    public final void U() {
        this.c0.k(this.b0);
        zk9 zk9Var = this.d0;
        if (zk9Var != null) {
            zk9Var.k(this.b0);
        }
    }

    @Override // wj9
    public final void W() {
        this.c0.f(this.b0);
        zk9 zk9Var = this.d0;
        if (zk9Var != null) {
            zk9Var.f(this.b0);
        }
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        canvas.save();
        zk9 zk9Var = this.c0;
        canvas.translate(k0(zk9Var), 0.0f);
        zk9Var.d(canvas, zk9Var.W);
        canvas.restore();
        zk9 zk9Var2 = this.d0;
        if (zk9Var2 != null) {
            canvas.save();
            canvas.translate(k0(zk9Var2), j0() + zk9Var.b.getHeight());
            zk9Var2.d(canvas, zk9Var2.W);
            canvas.restore();
        }
    }

    @Override // wj9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        zk9 zk9Var = this.c0;
        int height = zk9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            zk9Var = this.d0;
            if (zk9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(zk9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(zk9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = zk9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // wj9, pj7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // wj9
    public final void a0(int i, int i2, int i3) {
        zk9 zk9Var = this.c0;
        zk9Var.c = (k0(zk9Var) + i) - zk9Var.f;
        zk9Var.d = i2;
        zk9Var.e = i3;
        zk9 zk9Var2 = this.d0;
        if (zk9Var2 != null) {
            zk9Var2.c = (k0(zk9Var2) + i) - zk9Var2.f;
            zk9Var2.d = j0() + zk9Var.b.getHeight() + i2;
            zk9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return pm.M(2.0f);
        }
        return 0;
    }

    public final int k0(zk9 zk9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        al9 al9Var = this.a;
        if (z) {
            M = (((al9Var.C + al9Var.T) - al9Var.S) - zk9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!al9Var.H()) {
                return 0;
            }
            M = (((al9Var.C + al9Var.T) - pm.M(14.0f)) - rect.right) - rect.left;
            r = zk9Var.r();
        }
        return M - r;
    }

    @Override // wj9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wj9.m(spannableStringBuilder, null, this.e0);
    }

    @Override // wj9
    public final boolean v(CharacterStyle characterStyle, int i, pj9 pj9Var) {
        boolean o = this.c0.o(characterStyle, pj9Var);
        Rect rect = this.b;
        if (o) {
            pj9Var.e = (k0(r0) + rect.left) - r0.f;
            pj9Var.f = i + rect.top;
            return true;
        }
        zk9 zk9Var = this.d0;
        if (zk9Var == null || !zk9Var.o(characterStyle, pj9Var)) {
            return false;
        }
        pj9Var.e = (k0(zk9Var) + rect.left) - zk9Var.f;
        pj9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // wj9
    public final boolean w() {
        return this.f0;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class oo9 extends sn9 {
    public final vo9 Z;
    public final vo9 a0;
    public final vo9[] b0;
    public final boolean c0;

    public oo9(wo9 wo9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(wo9Var, rect, i);
        this.c0 = alignment == Layout.Alignment.ALIGN_CENTER;
        vo9 vo9Var = new vo9(wo9Var, spannableStringBuilder, this.c, alignment);
        this.Z = vo9Var;
        vo9 vo9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new vo9(wo9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.a0 = vo9Var2;
        this.b0 = vo9Var2 == null ? new vo9[]{vo9Var} : new vo9[]{vo9Var, vo9Var2};
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        vo9 vo9Var = this.a0;
        return j0 + (vo9Var != null ? vo9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // sn9
    public final int K() {
        vo9 vo9Var = this.a0;
        if (vo9Var == null) {
            vo9Var = this.Z;
        }
        Rect rect = this.b;
        return vo9Var.q() + rect.left + rect.right;
    }

    @Override // sn9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Z.r();
        vo9 vo9Var = this.a0;
        return Math.max(r, vo9Var != null ? vo9Var.r() : 0) + i + rect.right;
    }

    @Override // sn9
    public final iqb[] N() {
        return this.b0;
    }

    @Override // sn9
    public final void U() {
        this.Z.k(this.Y);
        vo9 vo9Var = this.a0;
        if (vo9Var != null) {
            vo9Var.k(this.Y);
        }
    }

    @Override // sn9
    public final void W() {
        this.Z.h(this.Y);
        vo9 vo9Var = this.a0;
        if (vo9Var != null) {
            vo9Var.h(this.Y);
        }
    }

    @Override // sn9
    public final void X(Canvas canvas) {
        canvas.save();
        vo9 vo9Var = this.Z;
        canvas.translate(k0(vo9Var), 0.0f);
        vo9Var.d(canvas, vo9Var.T);
        canvas.restore();
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            canvas.save();
            canvas.translate(k0(vo9Var2), j0() + vo9Var.b.getHeight());
            vo9Var2.d(canvas, vo9Var2.T);
            canvas.restore();
        }
    }

    @Override // sn9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        vo9 vo9Var = this.Z;
        int height = vo9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            vo9Var = this.a0;
            if (vo9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(vo9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(vo9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = vo9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // sn9, el7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // sn9
    public final void a0(int i, int i2, int i3) {
        vo9 vo9Var = this.Z;
        vo9Var.c = (k0(vo9Var) + i) - vo9Var.f;
        vo9Var.d = i2;
        vo9Var.e = i3;
        vo9 vo9Var2 = this.a0;
        if (vo9Var2 != null) {
            vo9Var2.c = (k0(vo9Var2) + i) - vo9Var2.f;
            vo9Var2.d = j0() + vo9Var.b.getHeight() + i2;
            vo9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return hl.M(2.0f);
        }
        return 0;
    }

    public final int k0(vo9 vo9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        wo9 wo9Var = this.a;
        if (z) {
            M = (((wo9Var.C + wo9Var.T) - wo9Var.S) - vo9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!wo9Var.H()) {
                return 0;
            }
            M = (((wo9Var.C + wo9Var.T) - hl.M(14.0f)) - rect.right) - rect.left;
            r = vo9Var.r();
        }
        return M - r;
    }

    @Override // sn9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        sn9.n(spannableStringBuilder, null, this.b0);
    }

    @Override // sn9
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        boolean o = this.Z.o(characterStyle, kn9Var);
        Rect rect = this.b;
        if (o) {
            kn9Var.e = (k0(r0) + rect.left) - r0.f;
            kn9Var.f = i + rect.top;
            return true;
        }
        vo9 vo9Var = this.a0;
        if (vo9Var == null || !vo9Var.o(characterStyle, kn9Var)) {
            return false;
        }
        kn9Var.e = (k0(vo9Var) + rect.left) - vo9Var.f;
        kn9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // sn9
    public final boolean w() {
        return this.c0;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class mo9 extends sn9 {
    public final vo9 Z;
    public final vo9[] a0;
    public final boolean b0;
    public int c0;
    public int d0;
    public int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo9(wo9 wo9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(wo9Var, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.b0 = false;
        vo9 vo9Var = new vo9(wo9Var, spannableStringBuilder, this.c, alignment);
        this.Z = vo9Var;
        this.a0 = new vo9[]{vo9Var};
    }

    @Override // sn9
    public final int I() {
        return this.c0;
    }

    @Override // sn9
    public int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + this.c0 + this.d0 + rect.bottom;
    }

    @Override // sn9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // sn9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // sn9
    public final iqb[] N() {
        return this.a0;
    }

    @Override // sn9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // sn9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // sn9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        vo9 vo9Var = this.Z;
        if (j0 != 0) {
            vo9Var.c = (this.b.left + j0) - vo9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            vo9Var.d(canvas, vo9Var.T);
            canvas.restore();
        } else {
            vo9Var.d(canvas, vo9Var.T);
        }
        canvas.restore();
    }

    @Override // sn9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.c0);
        int j0 = j0();
        vo9 vo9Var = this.Z;
        if (j0 != 0) {
            vo9Var.c = (this.b.left + j0) - vo9Var.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            vo9Var.m(canvas, i, f);
            canvas.restore();
        } else {
            vo9Var.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // sn9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.c0);
        boolean t = this.Z.t(motionEvent);
        motionEvent.offsetLocation(j0, this.c0);
        return t;
    }

    @Override // sn9, el7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // sn9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.c0, i3);
        int j0 = j0();
        if (j0 != 0) {
            vo9 vo9Var = this.Z;
            vo9Var.c = (i + j0) - vo9Var.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        vo9 vo9Var = this.Z;
        boolean z = this.b0;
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

    public final void k0(int i, int i2) {
        this.c0 = i;
        this.d0 = i2;
        h0();
    }

    @Override // sn9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        sn9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // sn9
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        if (!this.Z.o(characterStyle, kn9Var)) {
            return false;
        }
        Rect rect = this.b;
        kn9Var.e = (j0() + rect.left) - r0.f;
        kn9Var.f = i + rect.top + this.c0;
        return true;
    }

    @Override // sn9
    public final boolean w() {
        return this.b0;
    }
}

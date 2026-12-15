// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class rt9 extends vs9 {
    public final yt9 Z;
    public final yt9 a0;
    public final yt9[] b0;
    public final boolean c0;

    public rt9(zt9 zt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(zt9Var, rect, i);
        this.c0 = alignment == Layout.Alignment.ALIGN_CENTER;
        yt9 yt9Var = new yt9(zt9Var, spannableStringBuilder, this.c, alignment);
        this.Z = yt9Var;
        yt9 yt9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new yt9(zt9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.a0 = yt9Var2;
        this.b0 = yt9Var2 == null ? new yt9[]{yt9Var} : new yt9[]{yt9Var, yt9Var2};
    }

    @Override // vs9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        yt9 yt9Var = this.a0;
        return j0 + (yt9Var != null ? yt9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // vs9
    public final int K() {
        yt9 yt9Var = this.a0;
        if (yt9Var == null) {
            yt9Var = this.Z;
        }
        Rect rect = this.b;
        return yt9Var.q() + rect.left + rect.right;
    }

    @Override // vs9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Z.r();
        yt9 yt9Var = this.a0;
        return Math.max(r, yt9Var != null ? yt9Var.r() : 0) + i + rect.right;
    }

    @Override // vs9
    public final iwb[] M() {
        return this.b0;
    }

    @Override // vs9
    public final void U() {
        this.Z.k(this.Y);
        yt9 yt9Var = this.a0;
        if (yt9Var != null) {
            yt9Var.k(this.Y);
        }
    }

    @Override // vs9
    public final void W() {
        this.Z.h(this.Y);
        yt9 yt9Var = this.a0;
        if (yt9Var != null) {
            yt9Var.h(this.Y);
        }
    }

    @Override // vs9
    public final void X(Canvas canvas) {
        canvas.save();
        yt9 yt9Var = this.Z;
        canvas.translate(k0(yt9Var), 0.0f);
        yt9Var.d(canvas, yt9Var.T);
        canvas.restore();
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            canvas.save();
            canvas.translate(k0(yt9Var2), j0() + yt9Var.b.getHeight());
            yt9Var2.d(canvas, yt9Var2.T);
            canvas.restore();
        }
    }

    @Override // vs9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        yt9 yt9Var = this.Z;
        int height = yt9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            yt9Var = this.a0;
            if (yt9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(yt9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(yt9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = yt9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // vs9, bp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // vs9
    public final void a0(int i, int i2, int i3) {
        yt9 yt9Var = this.Z;
        yt9Var.c = (k0(yt9Var) + i) - yt9Var.f;
        yt9Var.d = i2;
        yt9Var.e = i3;
        yt9 yt9Var2 = this.a0;
        if (yt9Var2 != null) {
            yt9Var2.c = (k0(yt9Var2) + i) - yt9Var2.f;
            yt9Var2.d = j0() + yt9Var.b.getHeight() + i2;
            yt9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return bm.M(2.0f);
        }
        return 0;
    }

    public final int k0(yt9 yt9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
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

    @Override // vs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        vs9.n(spannableStringBuilder, null, this.b0);
    }

    @Override // vs9
    public final boolean v(CharacterStyle characterStyle, int i, ns9 ns9Var) {
        boolean o = this.Z.o(characterStyle, ns9Var);
        Rect rect = this.b;
        if (o) {
            ns9Var.e = (k0(r0) + rect.left) - r0.f;
            ns9Var.f = i + rect.top;
            return true;
        }
        yt9 yt9Var = this.a0;
        if (yt9Var == null || !yt9Var.o(characterStyle, ns9Var)) {
            return false;
        }
        ns9Var.e = (k0(yt9Var) + rect.left) - yt9Var.f;
        ns9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // vs9
    public final boolean w() {
        return this.c0;
    }
}

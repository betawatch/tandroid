// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class iq9 extends mp9 {
    public final pq9 Z;
    public final pq9 a0;
    public final pq9[] b0;
    public final boolean c0;

    public iq9(qq9 qq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(qq9Var, rect, i);
        this.c0 = alignment == Layout.Alignment.ALIGN_CENTER;
        pq9 pq9Var = new pq9(qq9Var, spannableStringBuilder, this.c, alignment);
        this.Z = pq9Var;
        pq9 pq9Var2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new pq9(qq9Var, spannableStringBuilder2, this.c, alignment) : null;
        this.a0 = pq9Var2;
        this.b0 = pq9Var2 == null ? new pq9[]{pq9Var} : new pq9[]{pq9Var, pq9Var2};
    }

    @Override // mp9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.Z.b.getHeight() + rect.top;
        pq9 pq9Var = this.a0;
        return j0 + (pq9Var != null ? pq9Var.b.getHeight() : 0) + rect.bottom;
    }

    @Override // mp9
    public final int K() {
        pq9 pq9Var = this.a0;
        if (pq9Var == null) {
            pq9Var = this.Z;
        }
        Rect rect = this.b;
        return pq9Var.q() + rect.left + rect.right;
    }

    @Override // mp9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.Z.r();
        pq9 pq9Var = this.a0;
        return Math.max(r, pq9Var != null ? pq9Var.r() : 0) + i + rect.right;
    }

    @Override // mp9
    public final isb[] M() {
        return this.b0;
    }

    @Override // mp9
    public final void U() {
        this.Z.k(this.Y);
        pq9 pq9Var = this.a0;
        if (pq9Var != null) {
            pq9Var.k(this.Y);
        }
    }

    @Override // mp9
    public final void W() {
        this.Z.h(this.Y);
        pq9 pq9Var = this.a0;
        if (pq9Var != null) {
            pq9Var.h(this.Y);
        }
    }

    @Override // mp9
    public final void X(Canvas canvas) {
        canvas.save();
        pq9 pq9Var = this.Z;
        canvas.translate(k0(pq9Var), 0.0f);
        pq9Var.d(canvas, pq9Var.T);
        canvas.restore();
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            canvas.save();
            canvas.translate(k0(pq9Var2), j0() + pq9Var.b.getHeight());
            pq9Var2.d(canvas, pq9Var2.T);
            canvas.restore();
        }
    }

    @Override // mp9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        pq9 pq9Var = this.Z;
        int height = pq9Var.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            pq9Var = this.a0;
            if (pq9Var == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(pq9Var);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(pq9Var);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = pq9Var.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // mp9, tm7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // mp9
    public final void a0(int i, int i2, int i3) {
        pq9 pq9Var = this.Z;
        pq9Var.c = (k0(pq9Var) + i) - pq9Var.f;
        pq9Var.d = i2;
        pq9Var.e = i3;
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            pq9Var2.c = (k0(pq9Var2) + i) - pq9Var2.f;
            pq9Var2.d = j0() + pq9Var.b.getHeight() + i2;
            pq9Var2.e = i3;
        }
    }

    public final int j0() {
        if (this.a0 != null) {
            return ol.M(2.0f);
        }
        return 0;
    }

    public final int k0(pq9 pq9Var) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.c0;
        qq9 qq9Var = this.a;
        if (z) {
            M = (((qq9Var.C + qq9Var.T) - qq9Var.S) - pq9Var.r()) / 2;
            r = rect.left;
        } else {
            if (!qq9Var.H()) {
                return 0;
            }
            M = (((qq9Var.C + qq9Var.T) - ol.M(14.0f)) - rect.right) - rect.left;
            r = pq9Var.r();
        }
        return M - r;
    }

    @Override // mp9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        mp9.n(spannableStringBuilder, null, this.b0);
    }

    @Override // mp9
    public final boolean v(CharacterStyle characterStyle, int i, ep9 ep9Var) {
        boolean o = this.Z.o(characterStyle, ep9Var);
        Rect rect = this.b;
        if (o) {
            ep9Var.e = (k0(r0) + rect.left) - r0.f;
            ep9Var.f = i + rect.top;
            return true;
        }
        pq9 pq9Var = this.a0;
        if (pq9Var == null || !pq9Var.o(characterStyle, ep9Var)) {
            return false;
        }
        ep9Var.e = (k0(pq9Var) + rect.left) - pq9Var.f;
        ep9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // mp9
    public final boolean w() {
        return this.c0;
    }
}

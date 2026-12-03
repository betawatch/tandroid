// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qp9 extends mp9 {
    public final pq9 Z;
    public final pq9 a0;
    public final boolean b0;
    public final isb[] c0;

    public qp9(qq9 qq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(qq9Var, rect, i);
        pq9 pq9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new pq9(qq9Var, spannableStringBuilder, this.c) : null;
        this.Z = pq9Var;
        pq9 pq9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new pq9(qq9Var, spannableStringBuilder2, this.c);
        this.a0 = pq9Var2;
        this.b0 = qq9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (pq9Var != null) {
            arrayList.add(pq9Var);
        }
        if (pq9Var2 != null) {
            arrayList.add(pq9Var2);
        }
        this.c0 = (isb[]) arrayList.toArray(new isb[0]);
    }

    @Override // mp9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        pq9 pq9Var = this.Z;
        int k0 = k0() + (pq9Var != null ? pq9Var.b.getHeight() : 0) + i;
        pq9 pq9Var2 = this.a0;
        return k0 + (pq9Var2 != null ? pq9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // mp9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        pq9 pq9Var = this.a0;
        if (pq9Var != null) {
            i = pq9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            pq9 pq9Var2 = this.Z;
            if (pq9Var2 != null) {
                return pq9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // mp9
    public final int L() {
        pq9 pq9Var = this.Z;
        int max = pq9Var != null ? Math.max(0, pq9Var.r()) : 0;
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            max = Math.max(max, pq9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // mp9
    public final isb[] M() {
        return this.c0;
    }

    @Override // mp9
    public final void U() {
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            pq9Var.k(this.Y);
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            pq9Var2.k(this.Y);
        }
    }

    @Override // mp9
    public final void W() {
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            pq9Var.h(this.Y);
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            pq9Var2.h(this.Y);
        }
    }

    @Override // mp9
    public final void X(Canvas canvas) {
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            pq9Var.d(canvas, pq9Var.T);
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (pq9Var != null ? pq9Var.b.getHeight() : 0));
            pq9Var2.d(canvas, pq9Var2.T);
            canvas.restore();
        }
    }

    @Override // mp9
    public final boolean Z(MotionEvent motionEvent) {
        pq9 pq9Var = this.Z;
        int height = pq9Var != null ? pq9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (pq9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = pq9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = pq9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // mp9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        pq9 pq9Var = this.Z;
        if (pq9Var != null) {
            pq9Var.c = i - pq9Var.f;
            pq9Var.d = i2;
            pq9Var.e = i3;
        }
        pq9 pq9Var2 = this.a0;
        if (pq9Var2 != null) {
            pq9Var2.c = (j0() + i) - pq9Var2.f;
            pq9Var2.d = k0() + (pq9Var != null ? pq9Var.b.getHeight() : 0) + i2;
            pq9Var2.e = i3;
        }
    }

    public final int j0() {
        pq9 pq9Var = this.a0;
        if (pq9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - pq9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return ol.M(4.0f);
    }

    @Override // mp9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        mp9.n(spannableStringBuilder, this.Z, null);
        pq9 pq9Var = this.a0;
        if (pq9Var == null || (staticLayout = pq9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // mp9
    public final boolean w() {
        return false;
    }
}

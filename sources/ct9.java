// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ct9 extends ys9 {
    public final bu9 Z;
    public final bu9 a0;
    public final boolean b0;
    public final pwb[] c0;

    public ct9(cu9 cu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(cu9Var, rect, i);
        bu9 bu9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new bu9(cu9Var, spannableStringBuilder, this.c) : null;
        this.Z = bu9Var;
        bu9 bu9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new bu9(cu9Var, spannableStringBuilder2, this.c);
        this.a0 = bu9Var2;
        this.b0 = cu9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (bu9Var != null) {
            arrayList.add(bu9Var);
        }
        if (bu9Var2 != null) {
            arrayList.add(bu9Var2);
        }
        this.c0 = (pwb[]) arrayList.toArray(new pwb[0]);
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        bu9 bu9Var = this.Z;
        int k0 = k0() + (bu9Var != null ? bu9Var.b.getHeight() : 0) + i;
        bu9 bu9Var2 = this.a0;
        return k0 + (bu9Var2 != null ? bu9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // ys9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        bu9 bu9Var = this.a0;
        if (bu9Var != null) {
            i = bu9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            bu9 bu9Var2 = this.Z;
            if (bu9Var2 != null) {
                return bu9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // ys9
    public final int L() {
        bu9 bu9Var = this.Z;
        int max = bu9Var != null ? Math.max(0, bu9Var.r()) : 0;
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            max = Math.max(max, bu9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // ys9
    public final pwb[] M() {
        return this.c0;
    }

    @Override // ys9
    public final void U() {
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            bu9Var.k(this.Y);
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            bu9Var2.k(this.Y);
        }
    }

    @Override // ys9
    public final void W() {
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            bu9Var.h(this.Y);
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            bu9Var2.h(this.Y);
        }
    }

    @Override // ys9
    public final void X(Canvas canvas) {
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            bu9Var.d(canvas, bu9Var.T);
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (bu9Var != null ? bu9Var.b.getHeight() : 0));
            bu9Var2.d(canvas, bu9Var2.T);
            canvas.restore();
        }
    }

    @Override // ys9
    public final boolean Z(MotionEvent motionEvent) {
        bu9 bu9Var = this.Z;
        int height = bu9Var != null ? bu9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (bu9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = bu9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = bu9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // ys9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        bu9 bu9Var = this.Z;
        if (bu9Var != null) {
            bu9Var.c = i - bu9Var.f;
            bu9Var.d = i2;
            bu9Var.e = i3;
        }
        bu9 bu9Var2 = this.a0;
        if (bu9Var2 != null) {
            bu9Var2.c = (j0() + i) - bu9Var2.f;
            bu9Var2.d = k0() + (bu9Var != null ? bu9Var.b.getHeight() : 0) + i2;
            bu9Var2.e = i3;
        }
    }

    public final int j0() {
        bu9 bu9Var = this.a0;
        if (bu9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - bu9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return bm.M(4.0f);
    }

    @Override // ys9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        ys9.n(spannableStringBuilder, this.Z, null);
        bu9 bu9Var = this.a0;
        if (bu9Var == null || (staticLayout = bu9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // ys9
    public final boolean w() {
        return false;
    }
}

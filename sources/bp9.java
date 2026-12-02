// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class bp9 extends xo9 {
    public final aq9 Z;
    public final aq9 a0;
    public final boolean b0;
    public final qrb[] c0;

    public bp9(bq9 bq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(bq9Var, rect, i);
        aq9 aq9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new aq9(bq9Var, spannableStringBuilder, this.c) : null;
        this.Z = aq9Var;
        aq9 aq9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new aq9(bq9Var, spannableStringBuilder2, this.c);
        this.a0 = aq9Var2;
        this.b0 = bq9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (aq9Var != null) {
            arrayList.add(aq9Var);
        }
        if (aq9Var2 != null) {
            arrayList.add(aq9Var2);
        }
        this.c0 = (qrb[]) arrayList.toArray(new qrb[0]);
    }

    @Override // xo9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        aq9 aq9Var = this.Z;
        int k0 = k0() + (aq9Var != null ? aq9Var.b.getHeight() : 0) + i;
        aq9 aq9Var2 = this.a0;
        return k0 + (aq9Var2 != null ? aq9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // xo9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        aq9 aq9Var = this.a0;
        if (aq9Var != null) {
            i = aq9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            aq9 aq9Var2 = this.Z;
            if (aq9Var2 != null) {
                return aq9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // xo9
    public final int L() {
        aq9 aq9Var = this.Z;
        int max = aq9Var != null ? Math.max(0, aq9Var.r()) : 0;
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            max = Math.max(max, aq9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // xo9
    public final qrb[] M() {
        return this.c0;
    }

    @Override // xo9
    public final void U() {
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            aq9Var.k(this.Y);
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            aq9Var2.k(this.Y);
        }
    }

    @Override // xo9
    public final void W() {
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            aq9Var.h(this.Y);
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            aq9Var2.h(this.Y);
        }
    }

    @Override // xo9
    public final void X(Canvas canvas) {
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            aq9Var.d(canvas, aq9Var.T);
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (aq9Var != null ? aq9Var.b.getHeight() : 0));
            aq9Var2.d(canvas, aq9Var2.T);
            canvas.restore();
        }
    }

    @Override // xo9
    public final boolean Z(MotionEvent motionEvent) {
        aq9 aq9Var = this.Z;
        int height = aq9Var != null ? aq9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (aq9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = aq9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = aq9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // xo9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        aq9 aq9Var = this.Z;
        if (aq9Var != null) {
            aq9Var.c = i - aq9Var.f;
            aq9Var.d = i2;
            aq9Var.e = i3;
        }
        aq9 aq9Var2 = this.a0;
        if (aq9Var2 != null) {
            aq9Var2.c = (j0() + i) - aq9Var2.f;
            aq9Var2.d = k0() + (aq9Var != null ? aq9Var.b.getHeight() : 0) + i2;
            aq9Var2.e = i3;
        }
    }

    public final int j0() {
        aq9 aq9Var = this.a0;
        if (aq9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - aq9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return gl.M(4.0f);
    }

    @Override // xo9
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        xo9.n(spannableStringBuilder, this.Z, null);
        aq9 aq9Var = this.a0;
        if (aq9Var == null || (staticLayout = aq9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // xo9
    public final boolean w() {
        return false;
    }
}

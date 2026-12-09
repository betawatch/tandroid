// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bs9 extends xr9 {
    public final at9 Z;
    public final at9 a0;
    public final boolean b0;
    public final zub[] c0;

    public bs9(bt9 bt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(bt9Var, rect, i);
        at9 at9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new at9(bt9Var, spannableStringBuilder, this.c) : null;
        this.Z = at9Var;
        at9 at9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new at9(bt9Var, spannableStringBuilder2, this.c);
        this.a0 = at9Var2;
        this.b0 = bt9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (at9Var != null) {
            arrayList.add(at9Var);
        }
        if (at9Var2 != null) {
            arrayList.add(at9Var2);
        }
        this.c0 = (zub[]) arrayList.toArray(new zub[0]);
    }

    @Override // xr9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        at9 at9Var = this.Z;
        int k0 = k0() + (at9Var != null ? at9Var.b.getHeight() : 0) + i;
        at9 at9Var2 = this.a0;
        return k0 + (at9Var2 != null ? at9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // xr9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        at9 at9Var = this.a0;
        if (at9Var != null) {
            i = at9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            at9 at9Var2 = this.Z;
            if (at9Var2 != null) {
                return at9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // xr9
    public final int L() {
        at9 at9Var = this.Z;
        int max = at9Var != null ? Math.max(0, at9Var.r()) : 0;
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            max = Math.max(max, at9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // xr9
    public final zub[] M() {
        return this.c0;
    }

    @Override // xr9
    public final void U() {
        at9 at9Var = this.Z;
        if (at9Var != null) {
            at9Var.k(this.Y);
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            at9Var2.k(this.Y);
        }
    }

    @Override // xr9
    public final void W() {
        at9 at9Var = this.Z;
        if (at9Var != null) {
            at9Var.h(this.Y);
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            at9Var2.h(this.Y);
        }
    }

    @Override // xr9
    public final void X(Canvas canvas) {
        at9 at9Var = this.Z;
        if (at9Var != null) {
            at9Var.d(canvas, at9Var.T);
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (at9Var != null ? at9Var.b.getHeight() : 0));
            at9Var2.d(canvas, at9Var2.T);
            canvas.restore();
        }
    }

    @Override // xr9
    public final boolean Z(MotionEvent motionEvent) {
        at9 at9Var = this.Z;
        int height = at9Var != null ? at9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (at9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = at9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = at9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // xr9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        at9 at9Var = this.Z;
        if (at9Var != null) {
            at9Var.c = i - at9Var.f;
            at9Var.d = i2;
            at9Var.e = i3;
        }
        at9 at9Var2 = this.a0;
        if (at9Var2 != null) {
            at9Var2.c = (j0() + i) - at9Var2.f;
            at9Var2.d = k0() + (at9Var != null ? at9Var.b.getHeight() : 0) + i2;
            at9Var2.e = i3;
        }
    }

    public final int j0() {
        at9 at9Var = this.a0;
        if (at9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - at9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return bm.M(4.0f);
    }

    @Override // xr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        xr9.n(spannableStringBuilder, this.Z, null);
        at9 at9Var = this.a0;
        if (at9Var == null || (staticLayout = at9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // xr9
    public final boolean w() {
        return false;
    }
}

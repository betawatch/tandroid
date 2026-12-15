// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dt9 extends zs9 {
    public final cu9 Z;
    public final cu9 a0;
    public final boolean b0;
    public final rwb[] c0;

    public dt9(du9 du9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(du9Var, rect, i);
        cu9 cu9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new cu9(du9Var, spannableStringBuilder, this.c) : null;
        this.Z = cu9Var;
        cu9 cu9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new cu9(du9Var, spannableStringBuilder2, this.c);
        this.a0 = cu9Var2;
        this.b0 = du9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (cu9Var != null) {
            arrayList.add(cu9Var);
        }
        if (cu9Var2 != null) {
            arrayList.add(cu9Var2);
        }
        this.c0 = (rwb[]) arrayList.toArray(new rwb[0]);
    }

    @Override // zs9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        cu9 cu9Var = this.Z;
        int k0 = k0() + (cu9Var != null ? cu9Var.b.getHeight() : 0) + i;
        cu9 cu9Var2 = this.a0;
        return k0 + (cu9Var2 != null ? cu9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // zs9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        cu9 cu9Var = this.a0;
        if (cu9Var != null) {
            i = cu9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            cu9 cu9Var2 = this.Z;
            if (cu9Var2 != null) {
                return cu9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // zs9
    public final int L() {
        cu9 cu9Var = this.Z;
        int max = cu9Var != null ? Math.max(0, cu9Var.r()) : 0;
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            max = Math.max(max, cu9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // zs9
    public final rwb[] M() {
        return this.c0;
    }

    @Override // zs9
    public final void U() {
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            cu9Var.k(this.Y);
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            cu9Var2.k(this.Y);
        }
    }

    @Override // zs9
    public final void W() {
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            cu9Var.h(this.Y);
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            cu9Var2.h(this.Y);
        }
    }

    @Override // zs9
    public final void X(Canvas canvas) {
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            cu9Var.d(canvas, cu9Var.T);
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (cu9Var != null ? cu9Var.b.getHeight() : 0));
            cu9Var2.d(canvas, cu9Var2.T);
            canvas.restore();
        }
    }

    @Override // zs9
    public final boolean Z(MotionEvent motionEvent) {
        cu9 cu9Var = this.Z;
        int height = cu9Var != null ? cu9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (cu9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = cu9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = cu9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // zs9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        cu9 cu9Var = this.Z;
        if (cu9Var != null) {
            cu9Var.c = i - cu9Var.f;
            cu9Var.d = i2;
            cu9Var.e = i3;
        }
        cu9 cu9Var2 = this.a0;
        if (cu9Var2 != null) {
            cu9Var2.c = (j0() + i) - cu9Var2.f;
            cu9Var2.d = k0() + (cu9Var != null ? cu9Var.b.getHeight() : 0) + i2;
            cu9Var2.e = i3;
        }
    }

    public final int j0() {
        cu9 cu9Var = this.a0;
        if (cu9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - cu9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return bm.M(4.0f);
    }

    @Override // zs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        zs9.n(spannableStringBuilder, this.Z, null);
        cu9 cu9Var = this.a0;
        if (cu9Var == null || (staticLayout = cu9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // zs9
    public final boolean w() {
        return false;
    }
}

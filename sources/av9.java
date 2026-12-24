// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class av9 extends wu9 {
    public final zv9 Z;
    public final zv9 a0;
    public final boolean b0;
    public final azb[] c0;

    public av9(aw9 aw9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(aw9Var, rect, i);
        zv9 zv9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new zv9(aw9Var, spannableStringBuilder, this.c) : null;
        this.Z = zv9Var;
        zv9 zv9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new zv9(aw9Var, spannableStringBuilder2, this.c);
        this.a0 = zv9Var2;
        this.b0 = aw9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (zv9Var != null) {
            arrayList.add(zv9Var);
        }
        if (zv9Var2 != null) {
            arrayList.add(zv9Var2);
        }
        this.c0 = (azb[]) arrayList.toArray(new azb[0]);
    }

    @Override // wu9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        zv9 zv9Var = this.Z;
        int k0 = k0() + (zv9Var != null ? zv9Var.b.getHeight() : 0) + i;
        zv9 zv9Var2 = this.a0;
        return k0 + (zv9Var2 != null ? zv9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // wu9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        zv9 zv9Var = this.a0;
        if (zv9Var != null) {
            i = zv9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            zv9 zv9Var2 = this.Z;
            if (zv9Var2 != null) {
                return zv9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // wu9
    public final int L() {
        zv9 zv9Var = this.Z;
        int max = zv9Var != null ? Math.max(0, zv9Var.r()) : 0;
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            max = Math.max(max, zv9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // wu9
    public final azb[] M() {
        return this.c0;
    }

    @Override // wu9
    public final void U() {
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            zv9Var.k(this.Y);
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            zv9Var2.k(this.Y);
        }
    }

    @Override // wu9
    public final void W() {
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            zv9Var.h(this.Y);
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            zv9Var2.h(this.Y);
        }
    }

    @Override // wu9
    public final void X(Canvas canvas) {
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            zv9Var.d(canvas, zv9Var.T);
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (zv9Var != null ? zv9Var.b.getHeight() : 0));
            zv9Var2.d(canvas, zv9Var2.T);
            canvas.restore();
        }
    }

    @Override // wu9
    public final boolean Z(MotionEvent motionEvent) {
        zv9 zv9Var = this.Z;
        int height = zv9Var != null ? zv9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (zv9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = zv9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = zv9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // wu9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        zv9 zv9Var = this.Z;
        if (zv9Var != null) {
            zv9Var.c = i - zv9Var.f;
            zv9Var.d = i2;
            zv9Var.e = i3;
        }
        zv9 zv9Var2 = this.a0;
        if (zv9Var2 != null) {
            zv9Var2.c = (j0() + i) - zv9Var2.f;
            zv9Var2.d = k0() + (zv9Var != null ? zv9Var.b.getHeight() : 0) + i2;
            zv9Var2.e = i3;
        }
    }

    public final int j0() {
        zv9 zv9Var = this.a0;
        if (zv9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - zv9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return bm.M(4.0f);
    }

    @Override // wu9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        wu9.n(spannableStringBuilder, this.Z, null);
        zv9 zv9Var = this.a0;
        if (zv9Var == null || (staticLayout = zv9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // wu9
    public final boolean w() {
        return false;
    }
}

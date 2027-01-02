// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ak9 extends wj9 {
    public final zk9 c0;
    public final zk9 d0;
    public final boolean e0;
    public final ote[] f0;

    public ak9(al9 al9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(al9Var, rect, i);
        zk9 zk9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new zk9(al9Var, spannableStringBuilder, this.c) : null;
        this.c0 = zk9Var;
        zk9 zk9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new zk9(al9Var, spannableStringBuilder2, this.c);
        this.d0 = zk9Var2;
        this.e0 = al9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (zk9Var != null) {
            arrayList.add(zk9Var);
        }
        if (zk9Var2 != null) {
            arrayList.add(zk9Var2);
        }
        this.f0 = (ote[]) arrayList.toArray(new ote[0]);
    }

    @Override // wj9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        zk9 zk9Var = this.c0;
        int k0 = k0() + (zk9Var != null ? zk9Var.b.getHeight() : 0) + i;
        zk9 zk9Var2 = this.d0;
        return k0 + (zk9Var2 != null ? zk9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // wj9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        zk9 zk9Var = this.d0;
        if (zk9Var != null) {
            i = zk9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            zk9 zk9Var2 = this.c0;
            if (zk9Var2 != null) {
                return zk9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // wj9
    public final int L() {
        zk9 zk9Var = this.c0;
        int max = zk9Var != null ? Math.max(0, zk9Var.r()) : 0;
        zk9 zk9Var2 = this.d0;
        if (zk9Var2 != null) {
            max = Math.max(max, zk9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // wj9
    public final ote[] M() {
        return this.f0;
    }

    @Override // wj9
    public final void U() {
        zk9 zk9Var = this.c0;
        if (zk9Var != null) {
            zk9Var.k(this.b0);
        }
        zk9 zk9Var2 = this.d0;
        if (zk9Var2 != null) {
            zk9Var2.k(this.b0);
        }
    }

    @Override // wj9
    public final void W() {
        zk9 zk9Var = this.c0;
        if (zk9Var != null) {
            zk9Var.f(this.b0);
        }
        zk9 zk9Var2 = this.d0;
        if (zk9Var2 != null) {
            zk9Var2.f(this.b0);
        }
    }

    @Override // wj9
    public final void X(Canvas canvas) {
        zk9 zk9Var = this.c0;
        if (zk9Var != null) {
            zk9Var.d(canvas, zk9Var.W);
        }
        zk9 zk9Var2 = this.d0;
        if (zk9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (zk9Var != null ? zk9Var.b.getHeight() : 0));
            zk9Var2.d(canvas, zk9Var2.W);
            canvas.restore();
        }
    }

    @Override // wj9
    public final boolean Z(MotionEvent motionEvent) {
        zk9 zk9Var = this.c0;
        int height = zk9Var != null ? zk9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (zk9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = zk9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        zk9 zk9Var2 = this.d0;
        if (zk9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = zk9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // wj9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        zk9 zk9Var = this.c0;
        if (zk9Var != null) {
            zk9Var.c = i - zk9Var.f;
            zk9Var.d = i2;
            zk9Var.e = i3;
        }
        zk9 zk9Var2 = this.d0;
        if (zk9Var2 != null) {
            zk9Var2.c = (j0() + i) - zk9Var2.f;
            zk9Var2.d = k0() + (zk9Var != null ? zk9Var.b.getHeight() : 0) + i2;
            zk9Var2.e = i3;
        }
    }

    public final int j0() {
        zk9 zk9Var = this.d0;
        if (zk9Var == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - zk9Var.r());
    }

    public final int k0() {
        if (this.c0 == null || this.d0 == null) {
            return 0;
        }
        return pm.M(4.0f);
    }

    @Override // wj9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        wj9.m(spannableStringBuilder, this.c0, null);
        zk9 zk9Var = this.d0;
        if (zk9Var == null || (staticLayout = zk9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // wj9
    public final boolean w() {
        return false;
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ur9 extends qr9 {
    public final ts9 Z;
    public final ts9 a0;
    public final boolean b0;
    public final vub[] c0;

    public ur9(us9 us9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(us9Var, rect, i);
        ts9 ts9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new ts9(us9Var, spannableStringBuilder, this.c) : null;
        this.Z = ts9Var;
        ts9 ts9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new ts9(us9Var, spannableStringBuilder2, this.c);
        this.a0 = ts9Var2;
        this.b0 = us9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (ts9Var != null) {
            arrayList.add(ts9Var);
        }
        if (ts9Var2 != null) {
            arrayList.add(ts9Var2);
        }
        this.c0 = (vub[]) arrayList.toArray(new vub[0]);
    }

    @Override // qr9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        ts9 ts9Var = this.Z;
        int k0 = k0() + (ts9Var != null ? ts9Var.b.getHeight() : 0) + i;
        ts9 ts9Var2 = this.a0;
        return k0 + (ts9Var2 != null ? ts9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // qr9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        ts9 ts9Var = this.a0;
        if (ts9Var != null) {
            i = ts9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            ts9 ts9Var2 = this.Z;
            if (ts9Var2 != null) {
                return ts9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // qr9
    public final int L() {
        ts9 ts9Var = this.Z;
        int max = ts9Var != null ? Math.max(0, ts9Var.r()) : 0;
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 != null) {
            max = Math.max(max, ts9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // qr9
    public final vub[] M() {
        return this.c0;
    }

    @Override // qr9
    public final void U() {
        ts9 ts9Var = this.Z;
        if (ts9Var != null) {
            ts9Var.k(this.Y);
        }
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 != null) {
            ts9Var2.k(this.Y);
        }
    }

    @Override // qr9
    public final void W() {
        ts9 ts9Var = this.Z;
        if (ts9Var != null) {
            ts9Var.h(this.Y);
        }
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 != null) {
            ts9Var2.h(this.Y);
        }
    }

    @Override // qr9
    public final void X(Canvas canvas) {
        ts9 ts9Var = this.Z;
        if (ts9Var != null) {
            ts9Var.d(canvas, ts9Var.T);
        }
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (ts9Var != null ? ts9Var.b.getHeight() : 0));
            ts9Var2.d(canvas, ts9Var2.T);
            canvas.restore();
        }
    }

    @Override // qr9
    public final boolean Z(MotionEvent motionEvent) {
        ts9 ts9Var = this.Z;
        int height = ts9Var != null ? ts9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (ts9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = ts9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = ts9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // qr9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        ts9 ts9Var = this.Z;
        if (ts9Var != null) {
            ts9Var.c = i - ts9Var.f;
            ts9Var.d = i2;
            ts9Var.e = i3;
        }
        ts9 ts9Var2 = this.a0;
        if (ts9Var2 != null) {
            ts9Var2.c = (j0() + i) - ts9Var2.f;
            ts9Var2.d = k0() + (ts9Var != null ? ts9Var.b.getHeight() : 0) + i2;
            ts9Var2.e = i3;
        }
    }

    public final int j0() {
        ts9 ts9Var = this.a0;
        if (ts9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - ts9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return am.M(4.0f);
    }

    @Override // qr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        qr9.n(spannableStringBuilder, this.Z, null);
        ts9 ts9Var = this.a0;
        if (ts9Var == null || (staticLayout = ts9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // qr9
    public final boolean w() {
        return false;
    }
}

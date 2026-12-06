// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gr9 extends cr9 {
    public final fs9 Z;
    public final fs9 a0;
    public final boolean b0;
    public final dub[] c0;

    public gr9(gs9 gs9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(gs9Var, rect, i);
        fs9 fs9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new fs9(gs9Var, spannableStringBuilder, this.c) : null;
        this.Z = fs9Var;
        fs9 fs9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new fs9(gs9Var, spannableStringBuilder2, this.c);
        this.a0 = fs9Var2;
        this.b0 = gs9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (fs9Var != null) {
            arrayList.add(fs9Var);
        }
        if (fs9Var2 != null) {
            arrayList.add(fs9Var2);
        }
        this.c0 = (dub[]) arrayList.toArray(new dub[0]);
    }

    @Override // cr9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        fs9 fs9Var = this.Z;
        int k0 = k0() + (fs9Var != null ? fs9Var.b.getHeight() : 0) + i;
        fs9 fs9Var2 = this.a0;
        return k0 + (fs9Var2 != null ? fs9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // cr9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        fs9 fs9Var = this.a0;
        if (fs9Var != null) {
            i = fs9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            fs9 fs9Var2 = this.Z;
            if (fs9Var2 != null) {
                return fs9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // cr9
    public final int L() {
        fs9 fs9Var = this.Z;
        int max = fs9Var != null ? Math.max(0, fs9Var.r()) : 0;
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 != null) {
            max = Math.max(max, fs9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // cr9
    public final dub[] M() {
        return this.c0;
    }

    @Override // cr9
    public final void U() {
        fs9 fs9Var = this.Z;
        if (fs9Var != null) {
            fs9Var.k(this.Y);
        }
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 != null) {
            fs9Var2.k(this.Y);
        }
    }

    @Override // cr9
    public final void W() {
        fs9 fs9Var = this.Z;
        if (fs9Var != null) {
            fs9Var.h(this.Y);
        }
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 != null) {
            fs9Var2.h(this.Y);
        }
    }

    @Override // cr9
    public final void X(Canvas canvas) {
        fs9 fs9Var = this.Z;
        if (fs9Var != null) {
            fs9Var.d(canvas, fs9Var.T);
        }
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (fs9Var != null ? fs9Var.b.getHeight() : 0));
            fs9Var2.d(canvas, fs9Var2.T);
            canvas.restore();
        }
    }

    @Override // cr9
    public final boolean Z(MotionEvent motionEvent) {
        fs9 fs9Var = this.Z;
        int height = fs9Var != null ? fs9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (fs9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = fs9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = fs9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // cr9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        fs9 fs9Var = this.Z;
        if (fs9Var != null) {
            fs9Var.c = i - fs9Var.f;
            fs9Var.d = i2;
            fs9Var.e = i3;
        }
        fs9 fs9Var2 = this.a0;
        if (fs9Var2 != null) {
            fs9Var2.c = (j0() + i) - fs9Var2.f;
            fs9Var2.d = k0() + (fs9Var != null ? fs9Var.b.getHeight() : 0) + i2;
            fs9Var2.e = i3;
        }
    }

    public final int j0() {
        fs9 fs9Var = this.a0;
        if (fs9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - fs9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return ul.M(4.0f);
    }

    @Override // cr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        cr9.n(spannableStringBuilder, this.Z, null);
        fs9 fs9Var = this.a0;
        if (fs9Var == null || (staticLayout = fs9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // cr9
    public final boolean w() {
        return false;
    }
}

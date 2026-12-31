// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class db8 implements b99 {
    public final /* synthetic */ xb8 a;

    public db8(xb8 xb8Var) {
        this.a = xb8Var;
    }

    @Override // b99
    public final boolean C0() {
        ((web) this.a.u1).b(false);
        return false;
    }

    @Override // b99
    public final boolean O1() {
        return false;
    }

    @Override // b99
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        ky7 ky7Var = new ky7(this, p99Var, view, (byte) 12);
        if (z) {
            ky7Var.run();
        } else {
            this.a.X(ky7Var);
        }
    }

    @Override // b99
    public final boolean p0() {
        return true;
    }

    @Override // b99
    public final void p1() {
    }

    @Override // b99
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

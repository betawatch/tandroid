// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lm8 implements ul9 {
    public final /* synthetic */ fn8 a;

    public lm8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override // ul9
    public final boolean F0() {
        return false;
    }

    @Override // ul9
    public final boolean S() {
        ((vvb) this.a.u1).b(false);
        return false;
    }

    @Override // ul9
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        m98 m98Var = new m98(this, jm9Var, view, (byte) 10);
        if (z) {
            m98Var.run();
        } else {
            this.a.X(m98Var);
        }
    }

    @Override // ul9
    public final boolean v() {
        return true;
    }

    @Override // ul9
    public final void x0() {
    }

    @Override // ul9
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

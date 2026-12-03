// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ra8 implements p99 {
    public final /* synthetic */ nb8 a;

    public ra8(nb8 nb8Var) {
        this.a = nb8Var;
    }

    @Override // p99
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        th7 th7Var = new th7(this, ea9Var, view, (byte) 29);
        if (z) {
            th7Var.run();
        } else {
            this.a.f0(th7Var);
        }
    }

    @Override // p99
    public final boolean l() {
        return true;
    }

    @Override // p99
    public final boolean m() {
        ((xhb) this.a.K1).b(false);
        return false;
    }

    @Override // p99
    public final boolean u() {
        return false;
    }

    @Override // p99
    public final void r() {
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

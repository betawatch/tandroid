// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ba8 implements x89 {
    public final /* synthetic */ xa8 a;

    public ba8(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override // x89
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        zg7 zg7Var = new zg7(this, m99Var, view, (byte) 28);
        if (z) {
            zg7Var.run();
        } else {
            this.a.d0(zg7Var);
        }
    }

    @Override // x89
    public final boolean k() {
        return true;
    }

    @Override // x89
    public final boolean l() {
        ((ehb) this.a.G1).b(false);
        return false;
    }

    @Override // x89
    public final boolean t() {
        return false;
    }

    @Override // x89
    public final void r() {
    }

    @Override // x89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

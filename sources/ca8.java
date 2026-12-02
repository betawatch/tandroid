// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ca8 implements z89 {
    public final /* synthetic */ ya8 a;

    public ca8(ya8 ya8Var) {
        this.a = ya8Var;
    }

    @Override // z89
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        ah7 ah7Var = new ah7(this, o99Var, view, (byte) 29);
        if (z) {
            ah7Var.run();
        } else {
            this.a.d0(ah7Var);
        }
    }

    @Override // z89
    public final boolean k() {
        return true;
    }

    @Override // z89
    public final boolean l() {
        ((fhb) this.a.G1).b(false);
        return false;
    }

    @Override // z89
    public final boolean t() {
        return false;
    }

    @Override // z89
    public final void r() {
    }

    @Override // z89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nd8 implements mc9 {
    public final /* synthetic */ ie8 a;

    public nd8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override // mc9
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        sj7 sj7Var = new sj7(this, bd9Var, view, (byte) 29);
        if (z) {
            sj7Var.run();
        } else {
            this.a.X(sj7Var);
        }
    }

    @Override // mc9
    public final boolean n() {
        return true;
    }

    @Override // mc9
    public final boolean o() {
        ((qkb) this.a.q1).b(false);
        return false;
    }

    @Override // mc9
    public final boolean t() {
        return false;
    }

    @Override // mc9
    public final void s() {
    }

    @Override // mc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

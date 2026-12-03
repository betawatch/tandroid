// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sa8 implements r99 {
    public final /* synthetic */ ob8 a;

    public sa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // r99
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        vh7 vh7Var = new vh7(this, ga9Var, view, (byte) 29);
        if (z) {
            vh7Var.run();
        } else {
            this.a.f0(vh7Var);
        }
    }

    @Override // r99
    public final boolean l() {
        return true;
    }

    @Override // r99
    public final boolean m() {
        ((yhb) this.a.K1).b(false);
        return false;
    }

    @Override // r99
    public final boolean u() {
        return false;
    }

    @Override // r99
    public final void r() {
    }

    @Override // r99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

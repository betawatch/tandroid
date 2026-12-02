// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sa8 implements q99 {
    public final /* synthetic */ ob8 a;

    public sa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // q99
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        uh7 uh7Var = new uh7(this, fa9Var, view, (byte) 29);
        if (z) {
            uh7Var.run();
        } else {
            this.a.f0(uh7Var);
        }
    }

    @Override // q99
    public final boolean l() {
        return true;
    }

    @Override // q99
    public final boolean m() {
        ((yhb) this.a.K1).b(false);
        return false;
    }

    @Override // q99
    public final boolean u() {
        return false;
    }

    @Override // q99
    public final void r() {
    }

    @Override // q99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

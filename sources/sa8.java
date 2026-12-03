// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

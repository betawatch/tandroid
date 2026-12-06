// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jc8 implements hb9 {
    public final /* synthetic */ dd8 a;

    public jc8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    @Override // hb9
    public final boolean E() {
        return false;
    }

    @Override // hb9
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        ic8 ic8Var = new ic8(this, wb9Var, view, (byte) 0);
        if (z) {
            ic8Var.run();
        } else {
            this.a.X(ic8Var);
        }
    }

    @Override // hb9
    public final boolean r() {
        return true;
    }

    @Override // hb9
    public final boolean s() {
        ((ujb) this.a.q1).b(false);
        return false;
    }

    @Override // hb9
    public final void z() {
    }

    @Override // hb9
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}

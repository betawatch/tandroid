// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class s71 implements ib9 {
    public final /* synthetic */ ub9 a;
    public final /* synthetic */ t71 b;

    public s71(t71 t71Var, ub9 ub9Var) {
        this.b = t71Var;
        this.a = ub9Var;
    }

    @Override // ib9
    public final void c(int i, View view) {
        i81 i81Var = this.b.f;
        ub9 ub9Var = this.a;
        u71 u71Var = (u71) ub9Var.getAdapter();
        b81 b81Var = (b81) u71Var.e.get(i);
        if (view instanceof joa) {
            int i2 = i81.H;
            i81Var.c(b81Var, (d81) u71Var, ub9Var);
        } else {
            x71 x71Var = i81Var.G;
            if (x71Var != null) {
                x71Var.m(b81Var.c, b81Var.d, false);
            }
        }
    }
}

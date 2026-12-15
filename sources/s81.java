// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s81 implements rf9 {
    public final /* synthetic */ dg9 a;
    public final /* synthetic */ t81 b;

    public s81(t81 t81Var, dg9 dg9Var) {
        this.b = t81Var;
        this.a = dg9Var;
    }

    @Override // rf9
    public final void c(int i, View view) {
        j91 j91Var = this.b.f;
        dg9 dg9Var = this.a;
        u81 u81Var = (u81) dg9Var.getAdapter();
        c91 c91Var = (c91) u81Var.e.get(i);
        if (view instanceof tsa) {
            int i2 = j91.H;
            j91Var.c(c91Var, (e91) u81Var, dg9Var);
        } else {
            y81 y81Var = j91Var.G;
            if (y81Var != null) {
                y81Var.c(c91Var.c, c91Var.d, false);
            }
        }
    }
}

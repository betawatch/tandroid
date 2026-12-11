// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p81 implements me9 {
    public final /* synthetic */ ye9 a;
    public final /* synthetic */ q81 b;

    public p81(q81 q81Var, ye9 ye9Var) {
        this.b = q81Var;
        this.a = ye9Var;
    }

    @Override // me9
    public final void d(int i, View view) {
        g91 g91Var = this.b.f;
        ye9 ye9Var = this.a;
        r81 r81Var = (r81) ye9Var.getAdapter();
        z81 z81Var = (z81) r81Var.e.get(i);
        if (view instanceof hra) {
            int i2 = g91.H;
            g91Var.c(z81Var, (b91) r81Var, ye9Var);
        } else {
            v81 v81Var = g91Var.G;
            if (v81Var != null) {
                v81Var.k(z81Var.c, z81Var.d, false);
            }
        }
    }
}

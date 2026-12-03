// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f81 implements ac9 {
    public final /* synthetic */ mc9 a;
    public final /* synthetic */ g81 b;

    public f81(g81 g81Var, mc9 mc9Var) {
        this.b = g81Var;
        this.a = mc9Var;
    }

    @Override // ac9
    public final void c(int i, View view) {
        v81 v81Var = this.b.f;
        mc9 mc9Var = this.a;
        h81 h81Var = (h81) mc9Var.getAdapter();
        o81 o81Var = (o81) h81Var.e.get(i);
        if (view instanceof yoa) {
            int i2 = v81.H;
            v81Var.c(o81Var, (q81) h81Var, mc9Var);
        } else {
            k81 k81Var = v81Var.G;
            if (k81Var != null) {
                k81Var.h(o81Var.c, o81Var.d, false);
            }
        }
    }
}

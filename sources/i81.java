// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i81 implements o79 {
    public final /* synthetic */ a89 a;
    public final /* synthetic */ j81 b;

    public i81(j81 j81Var, a89 a89Var) {
        this.b = j81Var;
        this.a = a89Var;
    }

    @Override // o79
    public final void f(int i, View view) {
        y81 y81Var = this.b.f;
        a89 a89Var = this.a;
        k81 k81Var = (k81) a89Var.getAdapter();
        r81 r81Var = (r81) k81Var.e.get(i);
        if (view instanceof bha) {
            int i2 = y81.K;
            y81Var.c(r81Var, (t81) k81Var, a89Var);
        } else {
            n81 n81Var = y81Var.J;
            if (n81Var != null) {
                n81Var.r(r81Var.c, r81Var.d, false);
            }
        }
    }
}

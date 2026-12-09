// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p81 implements ve9 {
    public final /* synthetic */ hf9 a;
    public final /* synthetic */ q81 b;

    public p81(q81 q81Var, hf9 hf9Var) {
        this.b = q81Var;
        this.a = hf9Var;
    }

    @Override // ve9
    public final void d(int i, View view) {
        g91 g91Var = this.b.f;
        hf9 hf9Var = this.a;
        r81 r81Var = (r81) hf9Var.getAdapter();
        z81 z81Var = (z81) r81Var.e.get(i);
        if (view instanceof ora) {
            int i2 = g91.H;
            g91Var.c(z81Var, (b91) r81Var, hf9Var);
        } else {
            v81 v81Var = g91Var.G;
            if (v81Var != null) {
                v81Var.k(z81Var.c, z81Var.d, false);
            }
        }
    }
}

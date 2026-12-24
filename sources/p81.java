// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p81 implements ph9 {
    public final /* synthetic */ bi9 a;
    public final /* synthetic */ q81 b;

    public p81(q81 q81Var, bi9 bi9Var) {
        this.b = q81Var;
        this.a = bi9Var;
    }

    @Override // ph9
    public final void e(int i, View view) {
        g91 g91Var = this.b.f;
        bi9 bi9Var = this.a;
        r81 r81Var = (r81) bi9Var.getAdapter();
        z81 z81Var = (z81) r81Var.e.get(i);
        if (view instanceof nua) {
            int i2 = g91.H;
            g91Var.c(z81Var, (b91) r81Var, bi9Var);
        } else {
            v81 v81Var = g91Var.G;
            if (v81Var != null) {
                v81Var.d(z81Var.c, z81Var.d, false);
            }
        }
    }
}

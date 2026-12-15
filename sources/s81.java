// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s81 implements uf9 {
    public final /* synthetic */ gg9 a;
    public final /* synthetic */ t81 b;

    public s81(t81 t81Var, gg9 gg9Var) {
        this.b = t81Var;
        this.a = gg9Var;
    }

    @Override // uf9
    public final void c(int i, View view) {
        j91 j91Var = this.b.f;
        gg9 gg9Var = this.a;
        u81 u81Var = (u81) gg9Var.getAdapter();
        c91 c91Var = (c91) u81Var.e.get(i);
        if (view instanceof wsa) {
            int i2 = j91.H;
            j91Var.c(c91Var, (e91) u81Var, gg9Var);
        } else {
            y81 y81Var = j91Var.G;
            if (y81Var != null) {
                y81Var.c(c91Var.c, c91Var.d, false);
            }
        }
    }
}

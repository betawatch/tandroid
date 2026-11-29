// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g81 implements i99 {
    public final /* synthetic */ u99 a;
    public final /* synthetic */ h81 b;

    public g81(h81 h81Var, u99 u99Var) {
        this.b = h81Var;
        this.a = u99Var;
    }

    @Override // i99
    public final void d(int i, View view) {
        x81 x81Var = this.b.f;
        u99 u99Var = this.a;
        i81 i81Var = (i81) u99Var.getAdapter();
        q81 q81Var = (q81) i81Var.e.get(i);
        if (view instanceof dma) {
            int i2 = x81.H;
            x81Var.c(q81Var, (s81) i81Var, u99Var);
        } else {
            m81 m81Var = x81Var.G;
            if (m81Var != null) {
                m81Var.g(q81Var.c, q81Var.d, false);
            }
        }
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k81 implements qd9 {
    public final /* synthetic */ ce9 a;
    public final /* synthetic */ l81 b;

    public k81(l81 l81Var, ce9 ce9Var) {
        this.b = l81Var;
        this.a = ce9Var;
    }

    @Override // qd9
    public final void d(int i, View view) {
        a91 a91Var = this.b.f;
        ce9 ce9Var = this.a;
        m81 m81Var = (m81) ce9Var.getAdapter();
        t81 t81Var = (t81) m81Var.e.get(i);
        if (view instanceof sqa) {
            int i2 = a91.H;
            a91Var.c(t81Var, (v81) m81Var, ce9Var);
        } else {
            p81 p81Var = a91Var.G;
            if (p81Var != null) {
                p81Var.g(t81Var.c, t81Var.d, false);
            }
        }
    }
}

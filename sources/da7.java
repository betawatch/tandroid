// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class da7 implements qd9 {
    public final /* synthetic */ ga7 a;

    public da7(ga7 ga7Var) {
        this.a = ga7Var;
    }

    @Override // qd9
    public final void d(int i, View view) {
        ga7 ga7Var = this.a;
        if (ga7Var.a != 1 || ga7Var.r.f.size() <= 1) {
            return;
        }
        int f1 = ((k97) ga7Var.r.f.get(i)).f1();
        boolean z = ga7Var.r.g.get(f1, false);
        boolean z2 = !z;
        if (ga7Var.r.g.size() == 1 && z) {
            return;
        }
        m97 m97Var = ga7Var.r;
        if (z) {
            m97Var.g.delete(f1);
        } else {
            m97Var.g.put(f1, z2);
        }
        if (view instanceof qd2) {
            ((qd2) view).l3(z2, z2, true);
        }
        ga7Var.l(true);
    }
}

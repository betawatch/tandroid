// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rs0 {
    public final /* synthetic */ us0 a;

    public rs0(us0 us0Var) {
        this.a = us0Var;
    }

    public final void a() {
        t25 t25Var;
        us0 us0Var = this.a;
        os0 os0Var = us0Var.n;
        t25Var = ((e) us0Var).glassEngine;
        t25Var.g();
        ku kuVar = us0Var.c;
        if (kuVar != null) {
            kuVar.invalidate();
        }
        if (us0Var.s == null) {
            ul.r(os0Var);
            ul.f3(os0Var, 300L);
        }
    }
}

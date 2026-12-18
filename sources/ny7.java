// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny7 implements em9, i68 {
    public final /* synthetic */ pz7 a;

    public /* synthetic */ ny7(pz7 pz7Var) {
        this.a = pz7Var;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        int i = I0.d;
        pz7 pz7Var = this.a;
        pz7Var.K = i;
        pz7Var.T = codVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        pz7Var.h2(false);
        view.post(new qy7(pz7Var, (byte) 2));
        return cod.b;
    }

    @Override // em9
    public final void e() {
        this.a.m2();
    }
}

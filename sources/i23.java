// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i23 implements ly4, i68 {
    public final /* synthetic */ n23 a;

    public /* synthetic */ i23(n23 n23Var) {
        this.a = n23Var;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        WindowInsets g = codVar.g();
        n23 n23Var = this.a;
        n23Var.l0(g);
        n23Var.S1.a(codVar.a.f(8).d > 0, true);
        return cod.b;
    }

    @Override // ly4
    public final void a(int i) {
        int min = Math.min(i, cm.M(144.0f));
        if (i > 0) {
            min -= cm.M(8.0f);
        }
        n23 n23Var = this.a;
        if (n23Var.f2 != min) {
            n23Var.f2 = min;
            n23Var.R1.a(min);
            n23Var.b2.postOnAnimation(new og2(n23Var, (byte) 19));
        }
    }
}

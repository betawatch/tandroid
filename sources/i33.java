// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i33 implements nz4, a78 {
    public final /* synthetic */ n33 a;

    public /* synthetic */ i33(n33 n33Var) {
        this.a = n33Var;
    }

    @Override // nz4
    public final void c(int i) {
        int min = Math.min(i, cn.M(144.0f));
        if (i > 0) {
            min -= cn.M(8.0f);
        }
        n33 n33Var = this.a;
        if (n33Var.f2 != min) {
            n33Var.f2 = min;
            n33Var.R1.a(min);
            n33Var.b2.postOnAnimation(new dd2(n33Var, (byte) 22));
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        WindowInsets g = ipdVar.g();
        n33 n33Var = this.a;
        n33Var.m0(g);
        n33Var.S1.a(ipdVar.a.f(8).d > 0, true);
        return ipd.b;
    }
}

// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy2 implements ws4, lx7 {
    public final /* synthetic */ zy2 a;

    public /* synthetic */ uy2(zy2 zy2Var) {
        this.a = zy2Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        WindowInsets g = qbgVar.g();
        zy2 zy2Var = this.a;
        zy2Var.m0(g);
        zy2Var.S1.a(qbgVar.a.f(8).d > 0, true);
        return qbg.b;
    }

    @Override // ws4
    public final void a(int i) {
        int min = Math.min(i, pm.M(144.0f));
        if (i > 0) {
            min -= pm.M(8.0f);
        }
        zy2 zy2Var = this.a;
        if (zy2Var.f2 != min) {
            zy2Var.f2 = min;
            zy2Var.R1.a(min);
            zy2Var.b2.postOnAnimation(new p92(zy2Var, (byte) 22));
        }
    }
}

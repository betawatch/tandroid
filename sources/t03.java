// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t03 implements cu4, gz7 {
    public final /* synthetic */ y03 a;

    public /* synthetic */ t03(y03 y03Var) {
        this.a = y03Var;
    }

    @Override // cu4
    public final void a(int i) {
        int min = Math.min(i, bm.M(144.0f));
        if (i > 0) {
            min -= bm.M(8.0f);
        }
        y03 y03Var = this.a;
        if (y03Var.c2 != min) {
            y03Var.c2 = min;
            y03Var.O1.a(min);
            y03Var.Y1.postOnAnimation(new ab2(y03Var, (byte) 22));
        }
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        WindowInsets g = sbdVar.g();
        y03 y03Var = this.a;
        y03Var.m0(g);
        y03Var.P1.a(sbdVar.a.f(8).d > 0, true);
        return sbd.b;
    }
}

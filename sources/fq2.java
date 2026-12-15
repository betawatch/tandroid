// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq2 implements xmc, ymc, wz7, rl7 {
    public final /* synthetic */ iq2 a;

    public /* synthetic */ fq2(iq2 iq2Var) {
        this.a = iq2Var;
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.e0(iicVar, view));
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((iic) obj);
    }

    @Override // rl7
    public final void n(boolean z) {
        iq2 iq2Var = this.a;
        iq2Var.finishFragment();
        iq2Var.getNotificationCenter().k(sv7.L2, Long.valueOf(-iq2Var.c), null, iq2Var.J, Boolean.valueOf(z));
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        vw5 f = pddVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return pdd.b;
    }
}

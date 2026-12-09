// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up2 implements elc, flc, gz7, dl7 {
    public final /* synthetic */ xp2 a;

    public /* synthetic */ up2(xp2 xp2Var) {
        this.a = xp2Var;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        yv5 f = sbdVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return sbd.b;
    }

    @Override // dl7
    public final void g(boolean z) {
        xp2 xp2Var = this.a;
        xp2Var.finishFragment();
        xp2Var.getNotificationCenter().k(dv7.L2, Long.valueOf(-xp2Var.c), null, xp2Var.J, Boolean.valueOf(z));
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((sgc) obj);
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(sgcVar, view));
    }
}

// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class do2 implements wjf, xjf, lx7, ni7 {
    public final /* synthetic */ go2 a;

    public /* synthetic */ do2(go2 go2Var) {
        this.a = go2Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        ut5 f = qbgVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return qbg.b;
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(affVar, view));
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((aff) obj);
    }

    @Override // ni7
    public final void s(boolean z) {
        go2 go2Var = this.a;
        go2Var.finishFragment();
        go2Var.getNotificationCenter().k(ws7.L2, Long.valueOf(-go2Var.c), null, go2Var.M, Boolean.valueOf(z));
    }
}

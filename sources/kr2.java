// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr2 implements wvc, xvc, i68, jr7 {
    public final /* synthetic */ nr2 a;

    public /* synthetic */ kr2(nr2 nr2Var) {
        this.a = nr2Var;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        u16 f = codVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return cod.b;
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(zqcVar, view));
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((zqc) obj);
    }

    @Override // jr7
    public final void m(boolean z) {
        nr2 nr2Var = this.a;
        nr2Var.finishFragment();
        nr2Var.getNotificationCenter().k(v18.L2, Long.valueOf(-nr2Var.c), null, nr2Var.M, Boolean.valueOf(z));
    }
}

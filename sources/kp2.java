// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp2 implements nic, oic, kw7, fj7 {
    public final /* synthetic */ np2 a;

    public /* synthetic */ kp2(np2 np2Var) {
        this.a = np2Var;
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(becVar, view));
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((bec) obj);
    }

    @Override // fj7
    public final void i(boolean z) {
        np2 np2Var = this.a;
        np2Var.finishFragment();
        np2Var.getNotificationCenter().k(ds7.J2, Long.valueOf(-np2Var.c), null, np2Var.J, Boolean.valueOf(z));
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        eu5 f = d9dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return d9d.b;
    }
}

// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo2 implements lgc, mgc, qu7, mh7 {
    public final /* synthetic */ ho2 a;

    public /* synthetic */ eo2(ho2 ho2Var) {
        this.a = ho2Var;
    }

    @Override // mh7
    public final void A(boolean z) {
        ho2 ho2Var = this.a;
        ho2Var.finishFragment();
        ho2Var.getNotificationCenter().k(lq7.J2, Long.valueOf(-ho2Var.c), null, ho2Var.J, Boolean.valueOf(z));
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        os5 f = a7dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return a7d.b;
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(accVar, view));
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((acc) obj);
    }
}

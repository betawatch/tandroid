// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do2 implements efc, ffc, it7, jg7 {
    public final /* synthetic */ go2 a;

    public /* synthetic */ do2(go2 go2Var) {
        this.a = go2Var;
    }

    @Override // jg7
    public final void A(boolean z) {
        go2 go2Var = this.a;
        go2Var.finishFragment();
        go2Var.getNotificationCenter().k(ep7.K2, Long.valueOf(-go2Var.c), null, go2Var.J, Boolean.valueOf(z));
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        lr5 f = i5dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return i5d.b;
    }

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(tacVar, view));
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.a0((tac) obj);
    }
}

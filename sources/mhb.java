// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mhb extends yhc {
    public static final /* synthetic */ int c = 0;
    public it2 b;

    static {
        yhc.h(new mhb());
    }

    @Override // yhc
    public final void a(ag9 ag9Var, View view, zhc zhcVar) {
        ((qsa) view).l(zhcVar != null && zhcVar.h, false);
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        qsa qsaVar = (qsa) view;
        qsaVar.k(zhcVar.w, (xa7) zhcVar.H, false);
        qsaVar.i(zhcVar.e, false);
        qsaVar.l(zhcVar.h, false);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        if (this.b == null) {
            this.b = new it2(context, rxbVar);
        }
        qsa qsaVar = new qsa(context, this.b, i);
        qsaVar.x0 = true;
        qsaVar.e0 = true;
        return qsaVar;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.r == zhcVar2.r && zhcVar.e == zhcVar2.e && zhcVar.C == zhcVar2.C;
    }
}

// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qka extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new qka());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((rka) view).set(zhcVar.A);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.A == zhcVar2.A;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new rka(context, rxbVar);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }
}

// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class co2 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new co2());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        view.requestLayout();
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        do2 do2Var = new do2(context, rxbVar, (byte) 0);
        do2Var.setIsSingleCell(true);
        do2Var.setViewType(35);
        return do2Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}

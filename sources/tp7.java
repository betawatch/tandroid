// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class tp7 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new tp7());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        up7 up7Var = (up7) view;
        up7Var.a(zhcVar.d, zhcVar.A, (whb) zhcVar.H);
        up7Var.b(zhcVar.e, false);
        boolean z2 = zhcVar.f;
        if (up7Var.h != z2) {
            up7Var.h = z2;
            up7Var.G.a(z2);
            up7Var.invalidate();
        }
        up7Var.setOnCheckboxClick(zhcVar.E);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new up7(context, rxbVar);
    }
}

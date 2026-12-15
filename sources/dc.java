// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dc extends yhc {
    static {
        yhc.h(new dc());
    }

    public static zhc i(int i, String str, String str2) {
        zhc M = zhc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((ec) view).a(zhcVar.k, zhcVar.m, zhcVar.n);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new ec(rxbVar, context, false);
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}

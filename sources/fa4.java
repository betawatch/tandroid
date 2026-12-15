// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fa4 extends yhc {
    static {
        yhc.h(new fa4());
    }

    public static zhc i(String str, CharSequence charSequence, int i) {
        zhc M = zhc.M(fa4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((ga4) view).a(zhcVar.A, zhcVar.m, zhcVar.n);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new ga4(0, rxbVar, context);
    }
}

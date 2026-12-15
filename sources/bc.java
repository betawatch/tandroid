// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bc extends yhc {
    static {
        yhc.h(new bc());
    }

    public static zhc i(int i, int i2, CharSequence charSequence, String str) {
        zhc M = zhc.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = R.drawable.filled_earn_stars;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((cc) view).a(zhcVar.A, zhcVar.k, zhcVar.m, zhcVar.n);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new cc(context, rxbVar);
    }
}

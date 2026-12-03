// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ac extends aec {
    static {
        aec.h(new ac());
    }

    public static bec i(int i, String str, String str2) {
        bec L = bec.L(ac.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((bc) view).a(becVar.k, becVar.m, becVar.n);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new bc(rtbVar, context, false);
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}

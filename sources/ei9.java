// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ei9 extends aec {
    static {
        aec.h(new ei9());
    }

    public static bec i(String str) {
        bec L = bec.L(ei9.class);
        L.m = str;
        return L;
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((fi9) view).set(becVar.m);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new fi9(context, rtbVar);
    }
}

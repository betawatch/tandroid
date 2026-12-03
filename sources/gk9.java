// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class gk9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new gk9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((hk9) view).i((jl0) becVar.H, (rn9) becVar.I);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        hk9 hk9Var = new hk9(i, rtbVar, context);
        hk9Var.setBackground(new dm9(wtb.v0(wtb.d6, rtbVar)));
        return hk9Var;
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}

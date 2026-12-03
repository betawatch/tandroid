// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ok9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new ok9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        pk9 pk9Var = (pk9) view;
        jl0 jl0Var = (jl0) becVar.H;
        nk9 nk9Var = (nk9) becVar.I;
        pk9Var.a = jl0Var;
        pk9Var.F = nk9Var;
        pk9Var.c(jl0Var);
        pk9Var.i();
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        pk9 pk9Var = new pk9(i, rtbVar, context);
        pk9Var.setBackground(new dm9(wtb.v0(wtb.d6, rtbVar)));
        return pk9Var;
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}

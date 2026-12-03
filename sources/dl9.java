// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class dl9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new dl9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        el9 el9Var = (el9) view;
        jl0 jl0Var = (jl0) becVar.H;
        vm9 vm9Var = (vm9) becVar.I;
        el9Var.a = jl0Var;
        el9Var.w = vm9Var;
        el9Var.x = of6.a0;
        el9Var.c(jl0Var);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new el9(context, rtbVar);
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}

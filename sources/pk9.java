// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class pk9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new pk9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        qk9 qk9Var = (qk9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        ok9 ok9Var = (ok9) cecVar.I;
        qk9Var.a = kl0Var;
        qk9Var.F = ok9Var;
        qk9Var.c(kl0Var);
        qk9Var.i();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        qk9 qk9Var = new qk9(i, stbVar, context);
        qk9Var.setBackground(new em9(wtb.v0(wtb.d6, stbVar)));
        return qk9Var;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}

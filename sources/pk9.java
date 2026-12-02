// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class pk9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new pk9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        qk9 qk9Var = (qk9) view;
        jl0 jl0Var = (jl0) cecVar.H;
        ok9 ok9Var = (ok9) cecVar.I;
        qk9Var.a = jl0Var;
        qk9Var.F = ok9Var;
        qk9Var.c(jl0Var);
        qk9Var.i();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        qk9 qk9Var = new qk9(i, stbVar, context);
        qk9Var.setBackground(new em9(xtb.v0(xtb.d6, stbVar)));
        return qk9Var;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}

// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class an9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new an9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        bn9 bn9Var = (bn9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        zm9 zm9Var = (zm9) sgcVar.I;
        bn9Var.a = vl0Var;
        bn9Var.F = zm9Var;
        bn9Var.c(vl0Var);
        bn9Var.i();
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        bn9 bn9Var = new bn9(i, iwbVar, context);
        bn9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        return bn9Var;
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}

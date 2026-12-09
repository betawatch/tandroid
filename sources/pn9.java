// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class pn9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new pn9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        qn9 qn9Var = (qn9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        hp9 hp9Var = (hp9) sgcVar.I;
        qn9Var.a = vl0Var;
        qn9Var.w = hp9Var;
        qn9Var.x = kh6.a0;
        qn9Var.c(vl0Var);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new qn9(context, iwbVar);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}

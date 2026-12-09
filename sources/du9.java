// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class du9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new du9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((fu9) view).d((vl0) sgcVar.H, (cu9) sgcVar.I, sgcVar.s);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        fu9 fu9Var = new fu9(context, iwbVar);
        fu9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        return fu9Var;
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}

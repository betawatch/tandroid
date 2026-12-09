// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class tm9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new tm9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((um9) view).i((vl0) sgcVar.H, (dq9) sgcVar.I);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        um9 um9Var = new um9(i, iwbVar, context);
        um9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        return um9Var;
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}

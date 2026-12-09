// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class cf6 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new cf6());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((df6) view).set((if6) sgcVar.H);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        df6 df6Var = new df6(i, context, false);
        df6Var.setLayoutParams(new uf9(-2, -2));
        return df6Var;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.H == sgcVar2.H;
    }
}

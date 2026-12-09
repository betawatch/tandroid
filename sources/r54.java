// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r54 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new r54());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        s54 s54Var = (s54) view;
        s54Var.n = (glc) sgcVar.H;
        s54Var.r = sgcVar;
        s54Var.b(sgcVar.A, false);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new s54(context, iwbVar);
    }
}

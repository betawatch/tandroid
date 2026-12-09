// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cka extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new cka());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        Object obj = sgcVar.H;
        if (obj instanceof n09) {
            n09 n09Var = (n09) obj;
            ((eka) view).b(sgcVar.m, n09Var.d, n09Var.e, z);
        } else if (obj instanceof ki7) {
            ((eka) view).a(sgcVar.m, ((ki7) obj).b, true, z);
        }
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new eka(context);
    }
}

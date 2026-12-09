// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dc extends rgc {
    static {
        rgc.h(new dc());
    }

    public static sgc i(int i, String str, String str2) {
        sgc L = sgc.L(dc.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((ec) view).a(sgcVar.k, sgcVar.m, sgcVar.n);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new ec(iwbVar, context, false);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}

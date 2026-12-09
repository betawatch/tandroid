// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s94 extends rgc {
    static {
        rgc.h(new s94());
    }

    public static sgc i(String str, CharSequence charSequence, int i) {
        sgc L = sgc.L(s94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((t94) view).a(sgcVar.A, sgcVar.m, sgcVar.n);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new t94(0, iwbVar, context);
    }
}

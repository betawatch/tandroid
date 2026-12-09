// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bc extends rgc {
    static {
        rgc.h(new bc());
    }

    public static sgc i(int i, int i2, CharSequence charSequence, String str) {
        sgc L = sgc.L(bc.class);
        L.d = i;
        L.A = i2;
        L.k = R.drawable.filled_earn_stars;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((cc) view).a(sgcVar.A, sgcVar.k, sgcVar.m, sgcVar.n);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new cc(context, iwbVar);
    }
}

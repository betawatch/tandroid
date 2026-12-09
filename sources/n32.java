// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n32 extends rgc {
    static {
        rgc.h(new n32());
    }

    public static sgc i(CharSequence charSequence, String str) {
        sgc L = sgc.L(n32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        o32 o32Var = (o32) view;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        o32Var.b.setText(charSequence);
        o32Var.c.setText(charSequence2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new o32(context, iwbVar);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}

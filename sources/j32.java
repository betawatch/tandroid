// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j32 extends jic {
    static {
        jic.h(new j32());
    }

    public static kic i(CharSequence charSequence, String str) {
        kic M = kic.M(j32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new k32(context, cybVar);
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}

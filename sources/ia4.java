// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ia4 extends jic {
    static {
        jic.h(new ia4());
    }

    public static kic i(String str, CharSequence charSequence, int i) {
        kic M = kic.M(ia4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((ja4) view).a(kicVar.A, kicVar.m, kicVar.n);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new ja4(0, cybVar, context);
    }
}

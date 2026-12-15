// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dc extends jic {
    static {
        jic.h(new dc());
    }

    public static kic i(int i, String str, String str2) {
        kic M = kic.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((ec) view).a(kicVar.k, kicVar.m, kicVar.n);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new ec(cybVar, context, false);
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}

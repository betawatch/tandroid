// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dc extends yqc {
    static {
        yqc.h(new dc());
    }

    public static zqc i(int i, String str, String str2) {
        zqc M = zqc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((ec) view).a(zqcVar.k, zqcVar.m, zqcVar.n);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ec(f6cVar, context, false);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}

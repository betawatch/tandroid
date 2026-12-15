// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dc extends fic {
    static {
        fic.h(new dc());
    }

    public static gic i(int i, String str, String str2) {
        gic M = gic.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((ec) view).a(gicVar.k, gicVar.m, gicVar.n);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ec(yxbVar, context, false);
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}

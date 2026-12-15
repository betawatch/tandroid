// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ha4 extends fic {
    static {
        fic.h(new ha4());
    }

    public static gic i(String str, CharSequence charSequence, int i) {
        gic M = gic.M(ha4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((ia4) view).a(gicVar.A, gicVar.m, gicVar.n);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ia4(0, yxbVar, context);
    }
}

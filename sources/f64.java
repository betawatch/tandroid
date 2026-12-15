// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f64 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new f64());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        g64 g64Var = (g64) view;
        g64Var.n = (xmc) gicVar.H;
        g64Var.r = gicVar;
        g64Var.b(gicVar.A, false);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new g64(context, yxbVar);
    }
}

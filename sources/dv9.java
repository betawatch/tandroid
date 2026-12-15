// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class dv9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new dv9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((fv9) view).d((wl0) gicVar.H, (cv9) gicVar.I, gicVar.s);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        fv9 fv9Var = new fv9(context, yxbVar);
        fv9Var.setBackground(new qp9(cyb.u0(cyb.X5, yxbVar)));
        return fv9Var;
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}

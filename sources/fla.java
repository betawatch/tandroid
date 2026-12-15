// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fla extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new fla());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        Object obj = zhcVar.H;
        if (obj instanceof f19) {
            f19 f19Var = (f19) obj;
            ((hla) view).b(zhcVar.m, f19Var.d, f19Var.e, z);
        } else if (obj instanceof ui7) {
            ((hla) view).a(zhcVar.m, ((ui7) obj).b, true, z);
        }
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new hla(context);
    }
}

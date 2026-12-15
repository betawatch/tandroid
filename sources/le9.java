// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class le9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new le9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        gc7 gc7Var = (gc7) view;
        gc7Var.a((TLObject) zhcVar.H, zhcVar.A, true);
        gc7Var.setOnClickListener(zhcVar.E);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.C == zhcVar2.C;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        gc7 gc7Var = new gc7(context);
        gc7Var.setBackground(vxb.K0(false));
        return gc7Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.C == zhcVar2.C;
    }
}

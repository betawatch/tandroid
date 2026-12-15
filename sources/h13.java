// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h13 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new h13());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        qba qbaVar = (qba) view;
        qbaVar.w = (TLRPC.TL_help_country) zhcVar.H;
        qbaVar.f();
        qbaVar.setDivider(z);
        qbaVar.c(zhcVar.e, false);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.K(zhcVar2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        qba qbaVar = new qba(context, rxbVar);
        qbaVar.setBackground(null);
        return qbaVar;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.L(zhcVar2);
    }
}

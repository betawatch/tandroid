// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n03 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new n03());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        f8a f8aVar = (f8a) view;
        f8aVar.w = (TLRPC.TL_help_country) becVar.H;
        f8aVar.f();
        f8aVar.setDivider(z);
        f8aVar.c(becVar.e, false);
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.J(becVar2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        f8a f8aVar = new f8a(context, rtbVar);
        f8aVar.setBackground(null);
        return f8aVar;
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.K(becVar2);
    }
}

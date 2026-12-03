// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ldb extends aec {
    public static final /* synthetic */ int c = 0;
    public ns2 b;

    static {
        aec.h(new ldb());
    }

    @Override // aec
    public final void a(lc9 lc9Var, View view, bec becVar) {
        ((xoa) view).l(becVar != null && becVar.h, false);
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        xoa xoaVar = (xoa) view;
        xoaVar.k(becVar.w, (s87) becVar.H, false);
        xoaVar.i(becVar.e, false);
        xoaVar.l(becVar.h, false);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        if (this.b == null) {
            this.b = new ns2(context, rtbVar);
        }
        xoa xoaVar = new xoa(context, this.b, i);
        xoaVar.x0 = true;
        xoaVar.e0 = true;
        return xoaVar;
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.r == becVar2.r && becVar.e == becVar2.e && becVar.C == becVar2.C;
    }
}

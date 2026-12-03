// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cb4 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new cb4());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        db4 db4Var = (db4) view;
        db4Var.a((TLRPC.StickerSetCovered) becVar.H, z, becVar.u, false);
        db4Var.f.a(becVar.u, false);
        db4Var.setAddOnClickListener(becVar.E);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new db4(context, rtbVar);
    }
}

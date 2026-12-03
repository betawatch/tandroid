// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class db4 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new db4());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        eb4 eb4Var = (eb4) view;
        eb4Var.a((TLRPC.StickerSetCovered) cecVar.H, z, cecVar.u, false);
        eb4Var.f.a(cecVar.u, false);
        eb4Var.setAddOnClickListener(cecVar.E);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new eb4(context, stbVar);
    }
}

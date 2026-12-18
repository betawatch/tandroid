// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nf4 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new nf4());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        of4 of4Var = (of4) view;
        of4Var.a((TLRPC.StickerSetCovered) zqcVar.H, z, zqcVar.u, false);
        of4Var.f.a(zqcVar.u, false);
        of4Var.setAddOnClickListener(zqcVar.E);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new of4(context, f6cVar);
    }
}

// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kb4 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new kb4());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        lb4 lb4Var = (lb4) view;
        lb4Var.a((TLRPC.StickerSetCovered) sgcVar.H, z, sgcVar.u, false);
        lb4Var.f.a(sgcVar.u, false);
        lb4Var.setAddOnClickListener(sgcVar.E);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new lb4(context, iwbVar);
    }
}

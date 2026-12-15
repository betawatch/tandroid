// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ac4 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new ac4());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        bc4 bc4Var = (bc4) view;
        bc4Var.a((TLRPC.StickerSetCovered) kicVar.H, z, kicVar.u, false);
        bc4Var.f.a(kicVar.u, false);
        bc4Var.setAddOnClickListener(kicVar.E);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new bc4(context, cybVar);
    }
}

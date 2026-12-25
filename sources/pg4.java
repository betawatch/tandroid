// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pg4 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new pg4());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qg4 qg4Var = (qg4) view;
        qg4Var.a((TLRPC.StickerSetCovered) yrcVar.H, z, yrcVar.u, false);
        qg4Var.f.a(yrcVar.u, false);
        qg4Var.setAddOnClickListener(yrcVar.E);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new qg4(context, z6cVar);
    }
}

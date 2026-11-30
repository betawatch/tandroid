// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l94 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new l94());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        m94 m94Var = (m94) view;
        m94Var.a((TLRPC.StickerSetCovered) tacVar.H, z, tacVar.u, false);
        m94Var.f.a(tacVar.u, false);
        m94Var.setAddOnClickListener(tacVar.E);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new m94(context, kqbVar);
    }
}

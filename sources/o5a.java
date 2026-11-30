// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o5a extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new o5a());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        p5a p5aVar = (p5a) view;
        p5aVar.setUser((TLRPC.User) tacVar.H);
        p5aVar.c(tacVar.e, false);
        p5aVar.setDivider(z);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new p5a(context, true, false, kqbVar, false);
    }
}

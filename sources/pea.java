// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pea extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new pea());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        Object obj = tacVar.H;
        if (obj instanceof ku8) {
            ku8 ku8Var = (ku8) obj;
            ((rea) view).b(tacVar.m, ku8Var.d, ku8Var.e, z);
        } else if (obj instanceof pd7) {
            ((rea) view).a(tacVar.m, ((pd7) obj).b, true, z);
        }
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new rea(context);
    }
}

// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hab extends sac {
    public static final /* synthetic */ int c = 0;
    public ce4 b;

    static {
        sac.h(new hab());
    }

    @Override // sac
    public final void a(l99 l99Var, View view, tac tacVar) {
        ((vla) view).l(tacVar != null && tacVar.h, false);
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        vla vlaVar = (vla) view;
        vlaVar.k(tacVar.w, (y57) tacVar.H, false);
        vlaVar.i(tacVar.e, false);
        vlaVar.l(tacVar.h, false);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        if (this.b == null) {
            this.b = new ce4(context, kqbVar);
        }
        vla vlaVar = new vla(context, this.b, i);
        vlaVar.x0 = true;
        vlaVar.e0 = true;
        return vlaVar;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.r == tacVar2.r && tacVar.e == tacVar2.e && tacVar.C == tacVar2.C;
    }
}

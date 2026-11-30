// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class hr0 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new hr0());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ir0 ir0Var = (ir0) view;
        k7c k7cVar = (k7c) tacVar.H;
        ir0Var.a.setText(k7cVar.b);
        ir0Var.b.setText(k7cVar.c);
        if (ir0Var.c != z) {
            ir0Var.invalidate();
        }
        ir0Var.c = z;
        ir0Var.setWillNotDraw(!z);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ir0(context);
    }
}

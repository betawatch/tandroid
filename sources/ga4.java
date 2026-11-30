// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ga4 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new ga4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        la4 la4Var = (la4) view;
        la4Var.Q = z;
        la4Var.setHost(hccVar instanceof ia4 ? (ia4) hccVar : null);
        if (la4Var.h0 != 0.0f) {
            la4Var.h0 = 0.0f;
            la4Var.invalidate();
        }
        la4Var.setScrimHidden(false);
        la4Var.p((y57) tacVar.H, (ArrayList) tacVar.I);
        la4Var.invalidate();
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.H == tacVar2.H && Objects.equals(tacVar.I, tacVar2.I) && tacVar.j == tacVar2.j;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new la4(i, kqbVar, context);
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d && tacVar.C == tacVar2.C;
    }
}

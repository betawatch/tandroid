// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g33 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new g33());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ala alaVar = (ala) view;
        alaVar.w = (TLRPC.TL_help_country) lceVar.H;
        alaVar.f();
        alaVar.setDivider(z);
        alaVar.c(lceVar.e, false);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.K(lceVar2);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        ala alaVar = new ala(context, krdVar);
        alaVar.setBackground(null);
        return alaVar;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.L(lceVar2);
    }
}

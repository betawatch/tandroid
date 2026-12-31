// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bn7 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new bn7());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        cn7 cn7Var = (cn7) view;
        cn7Var.a(affVar.d, affVar.A, (bbb) affVar.H);
        cn7Var.b(affVar.e, false);
        boolean z2 = affVar.f;
        if (cn7Var.h != z2) {
            cn7Var.h = z2;
            cn7Var.J.a(z2);
            cn7Var.invalidate();
        }
        cn7Var.setOnCheckboxClick(affVar.E);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new cn7(context, wueVar);
    }
}

// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qb4 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new qb4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        xb4 xb4Var = (xb4) view;
        xb4Var.f0 = z;
        xb4Var.setHost(pgfVar instanceof tb4 ? (tb4) pgfVar : null);
        if (xb4Var.N0 != 0.0f) {
            xb4Var.N0 = 0.0f;
            xb4Var.invalidate();
        }
        xb4Var.setScrimHidden(false);
        xb4Var.x((z77) affVar.H, (ArrayList) affVar.I);
        xb4Var.invalidate();
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.H == affVar2.H && Objects.equals(affVar.I, affVar2.I) && affVar.j == affVar2.j;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new xb4(i, wueVar, context);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d && affVar.C == affVar2.C;
    }
}

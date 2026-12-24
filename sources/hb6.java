// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hb6 implements View.OnClickListener {
    public final /* synthetic */ ib6 a;

    public hb6(ib6 ib6Var) {
        this.a = ib6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        qb6 qb6Var = this.a.c;
        int i = qb6.N2;
        qb6Var.k1(arrayList);
    }
}

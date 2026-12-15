// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qa6 implements View.OnClickListener {
    public final /* synthetic */ ra6 a;

    public qa6(ra6 ra6Var) {
        this.a = ra6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        za6 za6Var = this.a.c;
        int i = za6.N2;
        za6Var.j1(arrayList);
    }
}

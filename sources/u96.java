// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u96 implements View.OnClickListener {
    public final /* synthetic */ v96 a;

    public u96(v96 v96Var) {
        this.a = v96Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mb mbVar = (mb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(mbVar.getCurrentChannel());
        da6 da6Var = this.a.c;
        int i = da6.N2;
        da6Var.j1(arrayList);
    }
}

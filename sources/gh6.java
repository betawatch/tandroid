// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gh6 implements View.OnClickListener {
    public final /* synthetic */ hh6 a;

    public gh6(hh6 hh6Var) {
        this.a = hh6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        ph6 ph6Var = this.a.c;
        int i = ph6.Q2;
        ph6Var.k1(arrayList);
    }
}

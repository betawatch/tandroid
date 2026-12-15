// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sa6 implements View.OnClickListener {
    public final /* synthetic */ ta6 a;

    public sa6(ta6 ta6Var) {
        this.a = ta6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        bb6 bb6Var = this.a.c;
        int i = bb6.N2;
        bb6Var.j1(arrayList);
    }
}

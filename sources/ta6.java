// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ta6 implements View.OnClickListener {
    public final /* synthetic */ ua6 a;

    public ta6(ua6 ua6Var) {
        this.a = ua6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        cb6 cb6Var = this.a.c;
        int i = cb6.N2;
        cb6Var.j1(arrayList);
    }
}

// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class f76 implements View.OnClickListener {
    public final /* synthetic */ g76 a;

    public f76(g76 g76Var) {
        this.a = g76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jb jbVar = (jb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(jbVar.getCurrentChannel());
        o76 o76Var = this.a.c;
        int i = o76.N2;
        o76Var.j1(arrayList);
    }
}

// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

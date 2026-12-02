// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

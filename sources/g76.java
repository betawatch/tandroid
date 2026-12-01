// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g76 implements View.OnClickListener {
    public final /* synthetic */ h76 a;

    public g76(h76 h76Var) {
        this.a = h76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jb jbVar = (jb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(jbVar.getCurrentChannel());
        p76 p76Var = this.a.c;
        int i = p76.N2;
        p76Var.j1(arrayList);
    }
}

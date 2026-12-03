// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class b86 implements View.OnClickListener {
    public final /* synthetic */ c86 a;

    public b86(c86 c86Var) {
        this.a = c86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kb kbVar = (kb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(kbVar.getCurrentChannel());
        k86 k86Var = this.a.c;
        int i = k86.N2;
        k86Var.j1(arrayList);
    }
}

// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l86 implements View.OnClickListener {
    public final /* synthetic */ m86 a;

    public l86(m86 m86Var) {
        this.a = m86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kb kbVar = (kb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(kbVar.getCurrentChannel());
        u86 u86Var = this.a.c;
        int i = u86.N2;
        u86Var.j1(arrayList);
    }
}

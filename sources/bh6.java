// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bh6 implements View.OnClickListener {
    public final /* synthetic */ ch6 a;

    public bh6(ch6 ch6Var) {
        this.a = ch6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        kh6 kh6Var = this.a.c;
        int i = kh6.Q2;
        kh6Var.k1(arrayList);
    }
}

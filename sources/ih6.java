// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ih6 implements View.OnClickListener {
    public final /* synthetic */ jh6 a;

    public ih6(jh6 jh6Var) {
        this.a = jh6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        rh6 rh6Var = this.a.c;
        int i = rh6.Q2;
        rh6Var.k1(arrayList);
    }
}

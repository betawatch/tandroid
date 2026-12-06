// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q86 implements View.OnClickListener {
    public final /* synthetic */ r86 a;

    public q86(r86 r86Var) {
        this.a = r86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mb mbVar = (mb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(mbVar.getCurrentChannel());
        z86 z86Var = this.a.c;
        int i = z86.N2;
        z86Var.j1(arrayList);
    }
}

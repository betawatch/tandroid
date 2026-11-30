// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j66 implements View.OnClickListener {
    public final /* synthetic */ k66 a;

    public j66(k66 k66Var) {
        this.a = k66Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kb kbVar = (kb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(kbVar.getCurrentChannel());
        s66 s66Var = this.a.c;
        int i = s66.R2;
        s66Var.p1(arrayList);
    }
}

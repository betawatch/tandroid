// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f56 implements View.OnClickListener {
    public final /* synthetic */ g56 a;

    public f56(g56 g56Var) {
        this.a = g56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jb jbVar = (jb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(jbVar.getCurrentChannel());
        o56 o56Var = this.a.c;
        int i = o56.R2;
        o56Var.p1(arrayList);
    }
}

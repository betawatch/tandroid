// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a66 implements View.OnClickListener {
    public final /* synthetic */ b66 a;

    public a66(b66 b66Var) {
        this.a = b66Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kb kbVar = (kb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(kbVar.getCurrentChannel());
        j66 j66Var = this.a.c;
        int i = j66.R2;
        j66Var.p1(arrayList);
    }
}

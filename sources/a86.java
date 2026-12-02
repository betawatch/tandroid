// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class a86 implements View.OnClickListener {
    public final /* synthetic */ b86 a;

    public a86(b86 b86Var) {
        this.a = b86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kb kbVar = (kb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(kbVar.getCurrentChannel());
        j86 j86Var = this.a.c;
        int i = j86.N2;
        j86Var.j1(arrayList);
    }
}

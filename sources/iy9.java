// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class iy9 {
    public final /* synthetic */ az9 a;

    public iy9(az9 az9Var) {
        this.a = az9Var;
    }

    public final void a(mn0 mn0Var) {
        az9 az9Var = this.a;
        ArrayList arrayList = az9Var.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf < 0 || !az9.C3(mn0Var)) {
            return;
        }
        int V3 = az9Var.V3(indexOf);
        if (V3 >= arrayList.size()) {
            V3 = arrayList.size() - 1;
        }
        ox9 ox9Var = az9Var.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        while (V3 >= indexOf) {
            arrayList.remove(V3);
            V3--;
        }
        mn0 mn0Var2 = null;
        mn0 mn0Var3 = indexOf > 0 ? (mn0) arrayList.get(indexOf - 1) : null;
        if (mn0Var3 != null && !mn0Var3.i && !az9.C3(mn0Var3) && !az9.J3(mn0Var3.b)) {
            mn0Var2 = mn0Var3;
        }
        if (arrayList.isEmpty()) {
            mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(mn0Var2);
        }
        az9Var.j3.O(false);
        ox9 ox9Var2 = az9Var.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        if (mn0Var2 != null) {
            az9Var.post(new vx9(az9Var, mn0Var2, (byte) 23));
        }
    }
}

// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class qk9 {
    public final /* synthetic */ hl9 a;

    public qk9(hl9 hl9Var) {
        this.a = hl9Var;
    }

    public final void a(ml0 ml0Var) {
        hl9 hl9Var = this.a;
        ArrayList arrayList = hl9Var.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf < 0 || !hl9.v3(ml0Var)) {
            return;
        }
        int O3 = hl9Var.O3(indexOf);
        if (O3 >= arrayList.size()) {
            O3 = arrayList.size() - 1;
        }
        uj9 uj9Var = hl9Var.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        while (O3 >= indexOf) {
            arrayList.remove(O3);
            O3--;
        }
        ml0 ml0Var2 = null;
        ml0 ml0Var3 = indexOf > 0 ? (ml0) arrayList.get(indexOf - 1) : null;
        if (ml0Var3 != null && !ml0Var3.i && !hl9.v3(ml0Var3) && !hl9.C3(ml0Var3.b)) {
            ml0Var2 = ml0Var3;
        }
        if (arrayList.isEmpty()) {
            ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(ml0Var2);
        }
        hl9Var.g3.O(false);
        uj9 uj9Var2 = hl9Var.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        if (ml0Var2 != null) {
            hl9Var.post(new bk9(hl9Var, ml0Var2, (byte) 23));
        }
    }
}

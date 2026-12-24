// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class qs9 {
    public final /* synthetic */ ht9 a;

    public qs9(ht9 ht9Var) {
        this.a = ht9Var;
    }

    public final void a(vl0 vl0Var) {
        ht9 ht9Var = this.a;
        ArrayList arrayList = ht9Var.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf < 0 || !ht9.B3(vl0Var)) {
            return;
        }
        int U3 = ht9Var.U3(indexOf);
        if (U3 >= arrayList.size()) {
            U3 = arrayList.size() - 1;
        }
        wr9 wr9Var = ht9Var.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        while (U3 >= indexOf) {
            arrayList.remove(U3);
            U3--;
        }
        vl0 vl0Var2 = null;
        vl0 vl0Var3 = indexOf > 0 ? (vl0) arrayList.get(indexOf - 1) : null;
        if (vl0Var3 != null && !vl0Var3.i && !ht9.B3(vl0Var3) && !ht9.I3(vl0Var3.b)) {
            vl0Var2 = vl0Var3;
        }
        if (arrayList.isEmpty()) {
            vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(vl0Var2);
        }
        ht9Var.g3.O(false);
        wr9 wr9Var2 = ht9Var.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        if (vl0Var2 != null) {
            ht9Var.post(new ds9(ht9Var, vl0Var2, (byte) 23));
        }
    }
}

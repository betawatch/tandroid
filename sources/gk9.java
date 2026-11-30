// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class gk9 {
    public final /* synthetic */ xk9 a;

    public gk9(xk9 xk9Var) {
        this.a = xk9Var;
    }

    public final void a(mk0 mk0Var) {
        xk9 xk9Var = this.a;
        ArrayList arrayList = xk9Var.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf < 0 || !xk9.w3(mk0Var)) {
            return;
        }
        int P3 = xk9Var.P3(indexOf);
        if (P3 >= arrayList.size()) {
            P3 = arrayList.size() - 1;
        }
        kj9 kj9Var = xk9Var.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        while (P3 >= indexOf) {
            arrayList.remove(P3);
            P3--;
        }
        mk0 mk0Var2 = null;
        mk0 mk0Var3 = indexOf > 0 ? (mk0) arrayList.get(indexOf - 1) : null;
        if (mk0Var3 != null && !mk0Var3.i && !xk9.w3(mk0Var3) && !xk9.D3(mk0Var3.b)) {
            mk0Var2 = mk0Var3;
        }
        if (arrayList.isEmpty()) {
            mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(mk0Var2);
        }
        xk9Var.g3.O(false);
        kj9 kj9Var2 = xk9Var.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        if (mk0Var2 != null) {
            xk9Var.post(new rj9(xk9Var, mk0Var2, (byte) 23));
        }
    }
}

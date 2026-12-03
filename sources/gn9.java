// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class gn9 {
    public final /* synthetic */ xn9 a;

    public gn9(xn9 xn9Var) {
        this.a = xn9Var;
    }

    public final void a(kl0 kl0Var) {
        xn9 xn9Var = this.a;
        ArrayList arrayList = xn9Var.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf < 0 || !xn9.A3(kl0Var)) {
            return;
        }
        int T3 = xn9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        lm9 lm9Var = xn9Var.R3;
        if (lm9Var != null) {
            lm9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        kl0 kl0Var2 = null;
        kl0 kl0Var3 = indexOf > 0 ? (kl0) arrayList.get(indexOf - 1) : null;
        if (kl0Var3 != null && !kl0Var3.i && !xn9.A3(kl0Var3) && !xn9.H3(kl0Var3.b)) {
            kl0Var2 = kl0Var3;
        }
        if (arrayList.isEmpty()) {
            kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(kl0Var2);
        }
        xn9Var.g3.O(false);
        lm9 lm9Var2 = xn9Var.R3;
        if (lm9Var2 != null) {
            lm9Var2.h();
        }
        if (kl0Var2 != null) {
            xn9Var.post(new sm9(xn9Var, kl0Var2, (byte) 23));
        }
    }
}

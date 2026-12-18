// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class sx9 {
    public final /* synthetic */ ky9 a;

    public sx9(ky9 ky9Var) {
        this.a = ky9Var;
    }

    public final void a(mm0 mm0Var) {
        ky9 ky9Var = this.a;
        ArrayList arrayList = ky9Var.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf < 0 || !ky9.A3(mm0Var)) {
            return;
        }
        int T3 = ky9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        xw9 xw9Var = ky9Var.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        mm0 mm0Var2 = null;
        mm0 mm0Var3 = indexOf > 0 ? (mm0) arrayList.get(indexOf - 1) : null;
        if (mm0Var3 != null && !mm0Var3.i && !ky9.A3(mm0Var3) && !ky9.H3(mm0Var3.b)) {
            mm0Var2 = mm0Var3;
        }
        if (arrayList.isEmpty()) {
            mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(mm0Var2);
        }
        ky9Var.k3.O(false);
        xw9 xw9Var2 = ky9Var.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        if (mm0Var2 != null) {
            ky9Var.post(new ex9(ky9Var, mm0Var2, (byte) 23));
        }
    }
}

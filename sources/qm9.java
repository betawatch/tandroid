// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class qm9 {
    public final /* synthetic */ hn9 a;

    public qm9(hn9 hn9Var) {
        this.a = hn9Var;
    }

    public final void a(xk0 xk0Var) {
        hn9 hn9Var = this.a;
        ArrayList arrayList = hn9Var.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf < 0 || !hn9.z3(xk0Var)) {
            return;
        }
        int S3 = hn9Var.S3(indexOf);
        if (S3 >= arrayList.size()) {
            S3 = arrayList.size() - 1;
        }
        ul9 ul9Var = hn9Var.R3;
        if (ul9Var != null) {
            ul9Var.d();
        }
        while (S3 >= indexOf) {
            arrayList.remove(S3);
            S3--;
        }
        xk0 xk0Var2 = null;
        xk0 xk0Var3 = indexOf > 0 ? (xk0) arrayList.get(indexOf - 1) : null;
        if (xk0Var3 != null && !xk0Var3.i && !hn9.z3(xk0Var3) && !hn9.G3(xk0Var3.b)) {
            xk0Var2 = xk0Var3;
        }
        if (arrayList.isEmpty()) {
            xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(xk0Var2);
        }
        hn9Var.g3.O(false);
        ul9 ul9Var2 = hn9Var.R3;
        if (ul9Var2 != null) {
            ul9Var2.h();
        }
        if (xk0Var2 != null) {
            hn9Var.post(new bm9(hn9Var, xk0Var2, (byte) 23));
        }
    }
}

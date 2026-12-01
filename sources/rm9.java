// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class rm9 {
    public final /* synthetic */ in9 a;

    public rm9(in9 in9Var) {
        this.a = in9Var;
    }

    public final void a(xk0 xk0Var) {
        in9 in9Var = this.a;
        ArrayList arrayList = in9Var.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf < 0 || !in9.z3(xk0Var)) {
            return;
        }
        int S3 = in9Var.S3(indexOf);
        if (S3 >= arrayList.size()) {
            S3 = arrayList.size() - 1;
        }
        vl9 vl9Var = in9Var.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        while (S3 >= indexOf) {
            arrayList.remove(S3);
            S3--;
        }
        xk0 xk0Var2 = null;
        xk0 xk0Var3 = indexOf > 0 ? (xk0) arrayList.get(indexOf - 1) : null;
        if (xk0Var3 != null && !xk0Var3.i && !in9.z3(xk0Var3) && !in9.G3(xk0Var3.b)) {
            xk0Var2 = xk0Var3;
        }
        if (arrayList.isEmpty()) {
            xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(xk0Var2);
        }
        in9Var.g3.O(false);
        vl9 vl9Var2 = in9Var.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        if (xk0Var2 != null) {
            in9Var.post(new cm9(in9Var, xk0Var2, (byte) 23));
        }
    }
}

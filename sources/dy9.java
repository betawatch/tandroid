// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dy9 {
    public final /* synthetic */ uy9 a;

    public dy9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    public final void a(jn0 jn0Var) {
        uy9 uy9Var = this.a;
        ArrayList arrayList = uy9Var.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf < 0 || !uy9.C3(jn0Var)) {
            return;
        }
        int V3 = uy9Var.V3(indexOf);
        if (V3 >= arrayList.size()) {
            V3 = arrayList.size() - 1;
        }
        jx9 jx9Var = uy9Var.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        while (V3 >= indexOf) {
            arrayList.remove(V3);
            V3--;
        }
        jn0 jn0Var2 = null;
        jn0 jn0Var3 = indexOf > 0 ? (jn0) arrayList.get(indexOf - 1) : null;
        if (jn0Var3 != null && !jn0Var3.i && !uy9.C3(jn0Var3) && !uy9.J3(jn0Var3.b)) {
            jn0Var2 = jn0Var3;
        }
        if (arrayList.isEmpty()) {
            jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(jn0Var2);
        }
        uy9Var.j3.O(false);
        jx9 jx9Var2 = uy9Var.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        if (jn0Var2 != null) {
            uy9Var.post(new qx9(uy9Var, jn0Var2, (byte) 23));
        }
    }
}

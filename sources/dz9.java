// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dz9 {
    public final /* synthetic */ uz9 a;

    public dz9(uz9 uz9Var) {
        this.a = uz9Var;
    }

    public final void a(jn0 jn0Var) {
        uz9 uz9Var = this.a;
        ArrayList arrayList = uz9Var.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf < 0 || !uz9.C3(jn0Var)) {
            return;
        }
        int V3 = uz9Var.V3(indexOf);
        if (V3 >= arrayList.size()) {
            V3 = arrayList.size() - 1;
        }
        iy9 iy9Var = uz9Var.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        while (V3 >= indexOf) {
            arrayList.remove(V3);
            V3--;
        }
        jn0 jn0Var2 = null;
        jn0 jn0Var3 = indexOf > 0 ? (jn0) arrayList.get(indexOf - 1) : null;
        if (jn0Var3 != null && !jn0Var3.i && !uz9.C3(jn0Var3) && !uz9.J3(jn0Var3.b)) {
            jn0Var2 = jn0Var3;
        }
        if (arrayList.isEmpty()) {
            jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(jn0Var2);
        }
        uz9Var.j3.O(false);
        iy9 iy9Var2 = uz9Var.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        if (jn0Var2 != null) {
            uz9Var.post(new py9(uz9Var, jn0Var2, (byte) 23));
        }
    }
}

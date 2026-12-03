// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class gn9 {
    public final /* synthetic */ xn9 a;

    public gn9(xn9 xn9Var) {
        this.a = xn9Var;
    }

    public final void a(jl0 jl0Var) {
        xn9 xn9Var = this.a;
        ArrayList arrayList = xn9Var.t3;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf < 0 || !xn9.A3(jl0Var)) {
            return;
        }
        int T3 = xn9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        km9 km9Var = xn9Var.R3;
        if (km9Var != null) {
            km9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        jl0 jl0Var2 = null;
        jl0 jl0Var3 = indexOf > 0 ? (jl0) arrayList.get(indexOf - 1) : null;
        if (jl0Var3 != null && !jl0Var3.i && !xn9.A3(jl0Var3) && !xn9.H3(jl0Var3.b)) {
            jl0Var2 = jl0Var3;
        }
        if (arrayList.isEmpty()) {
            jl0Var2 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(jl0Var2);
        }
        xn9Var.g3.O(false);
        km9 km9Var2 = xn9Var.R3;
        if (km9Var2 != null) {
            km9Var2.h();
        }
        if (jl0Var2 != null) {
            xn9Var.post(new rm9(xn9Var, jl0Var2, (byte) 23));
        }
    }
}

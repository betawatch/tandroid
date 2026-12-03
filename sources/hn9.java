// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class hn9 {
    public final /* synthetic */ yn9 a;

    public hn9(yn9 yn9Var) {
        this.a = yn9Var;
    }

    public final void a(jl0 jl0Var) {
        yn9 yn9Var = this.a;
        ArrayList arrayList = yn9Var.t3;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf < 0 || !yn9.A3(jl0Var)) {
            return;
        }
        int T3 = yn9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        lm9 lm9Var = yn9Var.R3;
        if (lm9Var != null) {
            lm9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        jl0 jl0Var2 = null;
        jl0 jl0Var3 = indexOf > 0 ? (jl0) arrayList.get(indexOf - 1) : null;
        if (jl0Var3 != null && !jl0Var3.i && !yn9.A3(jl0Var3) && !yn9.H3(jl0Var3.b)) {
            jl0Var2 = jl0Var3;
        }
        if (arrayList.isEmpty()) {
            jl0Var2 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(jl0Var2);
        }
        yn9Var.g3.O(false);
        lm9 lm9Var2 = yn9Var.R3;
        if (lm9Var2 != null) {
            lm9Var2.h();
        }
        if (jl0Var2 != null) {
            yn9Var.post(new sm9(yn9Var, jl0Var2, (byte) 23));
        }
    }
}

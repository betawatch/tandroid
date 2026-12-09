// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class st5 extends gu5 {
    public static st5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        rt5 rt5Var = new rt5(entrySet != null ? entrySet.size() : 4);
        rt5Var.G(entrySet);
        return rt5Var.D();
    }

    @Override // gu5
    /* renamed from: f */
    public final wt5 values() {
        lh9 lh9Var = ((lh9) this).n;
        ou5 ou5Var = lh9Var.b;
        if (ou5Var != null) {
            return ou5Var;
        }
        ph9 d = lh9Var.d();
        lh9Var.b = d;
        return d;
    }

    @Override // gu5, java.util.Map
    public final Collection values() {
        lh9 lh9Var = ((lh9) this).n;
        ou5 ou5Var = lh9Var.b;
        if (ou5Var != null) {
            return ou5Var;
        }
        ph9 d = lh9Var.d();
        lh9Var.b = d;
        return d;
    }
}

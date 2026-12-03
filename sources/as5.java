// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class as5 extends os5 {
    public static as5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        zr5 zr5Var = new zr5(entrySet != null ? entrySet.size() : 4);
        zr5Var.G(entrySet);
        return zr5Var.E();
    }

    @Override // os5
    /* renamed from: f */
    public final es5 values() {
        se9 se9Var = ((se9) this).n;
        ws5 ws5Var = se9Var.b;
        if (ws5Var != null) {
            return ws5Var;
        }
        we9 d = se9Var.d();
        se9Var.b = d;
        return d;
    }

    @Override // os5, java.util.Map
    public final Collection values() {
        se9 se9Var = ((se9) this).n;
        ws5 ws5Var = se9Var.b;
        if (ws5Var != null) {
            return ws5Var;
        }
        we9 d = se9Var.d();
        se9Var.b = d;
        return d;
    }
}

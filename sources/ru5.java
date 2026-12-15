// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ru5 extends fv5 {
    public static ru5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        qu5 qu5Var = new qu5(entrySet != null ? entrySet.size() : 4);
        qu5Var.E(entrySet);
        return qu5Var.C();
    }

    @Override // fv5
    /* renamed from: f */
    public final vu5 values() {
        ki9 ki9Var = ((ki9) this).n;
        nv5 nv5Var = ki9Var.b;
        if (nv5Var != null) {
            return nv5Var;
        }
        oi9 d = ki9Var.d();
        ki9Var.b = d;
        return d;
    }

    @Override // fv5, java.util.Map
    public final Collection values() {
        ki9 ki9Var = ((ki9) this).n;
        nv5 nv5Var = ki9Var.b;
        if (nv5Var != null) {
            return nv5Var;
        }
        oi9 d = ki9Var.d();
        ki9Var.b = d;
        return d;
    }
}

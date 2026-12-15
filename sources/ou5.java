// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ou5 extends cv5 {
    public static ou5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        nu5 nu5Var = new nu5(entrySet != null ? entrySet.size() : 4);
        nu5Var.E(entrySet);
        return nu5Var.C();
    }

    @Override // cv5
    /* renamed from: f */
    public final su5 values() {
        hi9 hi9Var = ((hi9) this).n;
        kv5 kv5Var = hi9Var.b;
        if (kv5Var != null) {
            return kv5Var;
        }
        li9 d = hi9Var.d();
        hi9Var.b = d;
        return d;
    }

    @Override // cv5, java.util.Map
    public final Collection values() {
        hi9 hi9Var = ((hi9) this).n;
        kv5 kv5Var = hi9Var.b;
        if (kv5Var != null) {
            return kv5Var;
        }
        li9 d = hi9Var.d();
        hi9Var.b = d;
        return d;
    }
}

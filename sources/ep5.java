// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ep5 extends sp5 {
    public static ep5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        dp5 dp5Var = new dp5(entrySet != null ? entrySet.size() : 4);
        dp5Var.G(entrySet);
        return dp5Var.D();
    }

    @Override // sp5
    /* renamed from: f */
    public final ip5 values() {
        qb9 qb9Var = ((qb9) this).n;
        aq5 aq5Var = qb9Var.b;
        if (aq5Var != null) {
            return aq5Var;
        }
        ub9 d = qb9Var.d();
        qb9Var.b = d;
        return d;
    }

    @Override // sp5, java.util.Map
    public final Collection values() {
        qb9 qb9Var = ((qb9) this).n;
        aq5 aq5Var = qb9Var.b;
        if (aq5Var != null) {
            return aq5Var;
        }
        ub9 d = qb9Var.d();
        qb9Var.b = d;
        return d;
    }
}

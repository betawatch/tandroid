// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class fr5 extends tr5 {
    public static fr5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        er5 er5Var = new er5(entrySet != null ? entrySet.size() : 4);
        er5Var.F(entrySet);
        return er5Var.D();
    }

    @Override // tr5
    /* renamed from: f */
    public final jr5 values() {
        be9 be9Var = ((be9) this).n;
        bs5 bs5Var = be9Var.b;
        if (bs5Var != null) {
            return bs5Var;
        }
        fe9 d = be9Var.d();
        be9Var.b = d;
        return d;
    }

    @Override // tr5, java.util.Map
    public final Collection values() {
        be9 be9Var = ((be9) this).n;
        bs5 bs5Var = be9Var.b;
        if (bs5Var != null) {
            return bs5Var;
        }
        fe9 d = be9Var.d();
        be9Var.b = d;
        return d;
    }
}

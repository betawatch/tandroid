// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class bv5 extends pv5 {
    public static bv5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        av5 av5Var = new av5(entrySet != null ? entrySet.size() : 4);
        av5Var.F(entrySet);
        return av5Var.D();
    }

    @Override // pv5
    /* renamed from: f */
    public final fv5 values() {
        fk9 fk9Var = ((fk9) this).n;
        xv5 xv5Var = fk9Var.b;
        if (xv5Var != null) {
            return xv5Var;
        }
        jk9 d = fk9Var.d();
        fk9Var.b = d;
        return d;
    }

    @Override // pv5, java.util.Map
    public final Collection values() {
        fk9 fk9Var = ((fk9) this).n;
        xv5 xv5Var = fk9Var.b;
        if (xv5Var != null) {
            return xv5Var;
        }
        jk9 d = fk9Var.d();
        fk9Var.b = d;
        return d;
    }
}

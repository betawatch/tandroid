// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class pu5 extends dv5 {
    public static pu5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        ou5 ou5Var = new ou5(entrySet != null ? entrySet.size() : 4);
        ou5Var.E(entrySet);
        return ou5Var.C();
    }

    @Override // dv5
    /* renamed from: f */
    public final tu5 values() {
        ii9 ii9Var = ((ii9) this).n;
        lv5 lv5Var = ii9Var.b;
        if (lv5Var != null) {
            return lv5Var;
        }
        mi9 d = ii9Var.d();
        ii9Var.b = d;
        return d;
    }

    @Override // dv5, java.util.Map
    public final Collection values() {
        ii9 ii9Var = ((ii9) this).n;
        lv5 lv5Var = ii9Var.b;
        if (lv5Var != null) {
            return lv5Var;
        }
        mi9 d = ii9Var.d();
        ii9Var.b = d;
        return d;
    }
}

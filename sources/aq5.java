// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class aq5 extends oq5 {
    public static aq5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        zp5 zp5Var = new zp5(entrySet != null ? entrySet.size() : 4);
        zp5Var.G(entrySet);
        return zp5Var.E();
    }

    @Override // oq5
    /* renamed from: f */
    public final eq5 values() {
        ac9 ac9Var = ((ac9) this).n;
        wq5 wq5Var = ac9Var.b;
        if (wq5Var != null) {
            return wq5Var;
        }
        ec9 d = ac9Var.d();
        ac9Var.b = d;
        return d;
    }

    @Override // oq5, java.util.Map
    public final Collection values() {
        ac9 ac9Var = ((ac9) this).n;
        wq5 wq5Var = ac9Var.b;
        if (wq5Var != null) {
            return wq5Var;
        }
        ec9 d = ac9Var.d();
        ac9Var.b = d;
        return d;
    }
}

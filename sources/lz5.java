// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class lz5 extends yz5 {
    public static lz5 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        kz5 kz5Var = new kz5(entrySet != null ? entrySet.size() : 4);
        kz5Var.F(entrySet);
        return kz5Var.D();
    }

    @Override // yz5
    /* renamed from: i */
    public final pz5 values() {
        return ((gp9) this).n.keySet();
    }

    @Override // yz5, java.util.Map
    public final Collection values() {
        return ((gp9) this).n.keySet();
    }
}

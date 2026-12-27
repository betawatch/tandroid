// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class k06 extends x06 {
    public static k06 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        j06 j06Var = new j06(entrySet != null ? entrySet.size() : 4);
        j06Var.G(entrySet);
        return j06Var.E();
    }

    @Override // x06
    /* renamed from: i */
    public final o06 values() {
        return ((sq9) this).n.keySet();
    }

    @Override // x06, java.util.Map
    public final Collection values() {
        return ((sq9) this).n.keySet();
    }
}

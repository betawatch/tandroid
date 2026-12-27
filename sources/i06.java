// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class i06 extends v06 {
    public static i06 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        h06 h06Var = new h06(entrySet != null ? entrySet.size() : 4);
        h06Var.G(entrySet);
        return h06Var.E();
    }

    @Override // v06
    /* renamed from: i */
    public final m06 values() {
        return ((tp9) this).n.keySet();
    }

    @Override // v06, java.util.Map
    public final Collection values() {
        return ((tp9) this).n.keySet();
    }
}

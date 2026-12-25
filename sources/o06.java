// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class o06 extends b16 {
    public static o06 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        n06 n06Var = new n06(entrySet != null ? entrySet.size() : 4);
        n06Var.F(entrySet);
        return n06Var.D();
    }

    @Override // b16
    /* renamed from: i */
    public final s06 values() {
        return ((yp9) this).n.keySet();
    }

    @Override // b16, java.util.Map
    public final Collection values() {
        return ((yp9) this).n.keySet();
    }
}

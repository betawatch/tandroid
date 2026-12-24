// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class s06 extends f16 {
    public static s06 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        r06 r06Var = new r06(entrySet != null ? entrySet.size() : 4);
        r06Var.F(entrySet);
        return r06Var.D();
    }

    @Override // f16
    /* renamed from: i */
    public final w06 values() {
        return ((yq9) this).n.keySet();
    }

    @Override // f16, java.util.Map
    public final Collection values() {
        return ((yq9) this).n.keySet();
    }
}

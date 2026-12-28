// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class uu5 extends hv5 {
    public static uu5 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        tu5 tu5Var = new tu5(entrySet != null ? entrySet.size() : 4);
        tu5Var.F(entrySet);
        return tu5Var.D();
    }

    @Override // hv5
    /* renamed from: i */
    public final yu5 values() {
        return ((nh9) this).n.keySet();
    }

    @Override // hv5, java.util.Map
    public final Collection values() {
        return ((nh9) this).n.keySet();
    }
}

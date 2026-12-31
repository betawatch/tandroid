// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class nr5 extends zr5 {
    public static nr5 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        mr5 mr5Var = new mr5(entrySet != null ? entrySet.size() : 4, (byte) 6);
        mr5Var.K(entrySet);
        return mr5Var.H();
    }

    @Override // zr5
    /* renamed from: i */
    public final rr5 values() {
        return ((vd9) this).n.keySet();
    }

    @Override // zr5, java.util.Map
    public final Collection values() {
        return ((vd9) this).n.keySet();
    }
}

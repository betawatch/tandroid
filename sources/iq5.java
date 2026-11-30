// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class iq5 extends wq5 {
    public static iq5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        hq5 hq5Var = new hq5(entrySet != null ? entrySet.size() : 4);
        hq5Var.G(entrySet);
        return hq5Var.E();
    }

    @Override // wq5
    /* renamed from: f */
    public final mq5 values() {
        xc9 xc9Var = ((xc9) this).n;
        er5 er5Var = xc9Var.b;
        if (er5Var != null) {
            return er5Var;
        }
        bd9 d = xc9Var.d();
        xc9Var.b = d;
        return d;
    }

    @Override // wq5, java.util.Map
    public final Collection values() {
        xc9 xc9Var = ((xc9) this).n;
        er5 er5Var = xc9Var.b;
        if (er5Var != null) {
            return er5Var;
        }
        bd9 d = xc9Var.d();
        xc9Var.b = d;
        return d;
    }
}

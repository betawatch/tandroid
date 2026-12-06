// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class os5 extends ct5 {
    public static os5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        ns5 ns5Var = new ns5(entrySet != null ? entrySet.size() : 4);
        ns5Var.G(entrySet);
        return ns5Var.E();
    }

    @Override // ct5
    /* renamed from: f */
    public final ss5 values() {
        hg9 hg9Var = ((hg9) this).n;
        kt5 kt5Var = hg9Var.b;
        if (kt5Var != null) {
            return kt5Var;
        }
        lg9 d = hg9Var.d();
        hg9Var.b = d;
        return d;
    }

    @Override // ct5, java.util.Map
    public final Collection values() {
        hg9 hg9Var = ((hg9) this).n;
        kt5 kt5Var = hg9Var.b;
        if (kt5Var != null) {
            return kt5Var;
        }
        lg9 d = hg9Var.d();
        hg9Var.b = d;
        return d;
    }
}

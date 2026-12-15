// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class mu5 extends av5 {
    public static mu5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        lu5 lu5Var = new lu5(entrySet != null ? entrySet.size() : 4);
        lu5Var.E(entrySet);
        return lu5Var.C();
    }

    @Override // av5
    /* renamed from: f */
    public final qu5 values() {
        ei9 ei9Var = ((ei9) this).n;
        iv5 iv5Var = ei9Var.b;
        if (iv5Var != null) {
            return iv5Var;
        }
        ii9 d = ei9Var.d();
        ei9Var.b = d;
        return d;
    }

    @Override // av5, java.util.Map
    public final Collection values() {
        ei9 ei9Var = ((ei9) this).n;
        iv5 iv5Var = ei9Var.b;
        if (iv5Var != null) {
            return iv5Var;
        }
        ii9 d = ei9Var.d();
        ei9Var.b = d;
        return d;
    }
}

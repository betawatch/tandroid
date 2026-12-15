// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class id6 implements r36 {
    public final r36 a;
    public final hd6 b;

    public id6(r36 r36Var) {
        vmb vmbVar = vmb.a;
        this.a = r36Var;
        this.b = new hd6(vmb.b, r36Var.d());
    }

    @Override // r36
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        hd6 hd6Var = this.b;
        k40 a = k40Var.a(hd6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(hd6Var, i, vmb.a, key);
            i += 2;
            a.i(hd6Var, i2, this.a, value);
        }
        a.l(hd6Var);
    }

    @Override // r36
    public final Object c(ovf ovfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        ovf a = ovfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            vmb vmbVar = vmb.a;
            hd6 hd6Var = this.b;
            Object k = a.k(hd6Var, i, vmbVar, null);
            int b2 = a.b(hd6Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                r36 r36Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (r36Var.d().e() instanceof hv8)) ? a.k(hd6Var, b2, r36Var, null) : a.k(hd6Var, b2, r36Var, lr6.a(linkedHashMap2, k)));
            } else {
                gja.j(o40.i(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // r36
    public final lha d() {
        return this.b;
    }
}

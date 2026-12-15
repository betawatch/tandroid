// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ld6 implements u36 {
    public final u36 a;
    public final kd6 b;

    public ld6(u36 u36Var) {
        fnb fnbVar = fnb.a;
        this.a = u36Var;
        this.b = new kd6(fnb.b, u36Var.d());
    }

    @Override // u36
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        kd6 kd6Var = this.b;
        k40 a = k40Var.a(kd6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(kd6Var, i, fnb.a, key);
            i += 2;
            a.i(kd6Var, i2, this.a, value);
        }
        a.l(kd6Var);
    }

    @Override // u36
    public final Object c(awf awfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        awf a = awfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            fnb fnbVar = fnb.a;
            kd6 kd6Var = this.b;
            Object k = a.k(kd6Var, i, fnbVar, null);
            int b2 = a.b(kd6Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                u36 u36Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (u36Var.d().e() instanceof lv8)) ? a.k(kd6Var, b2, u36Var, null) : a.k(kd6Var, b2, u36Var, or6.a(linkedHashMap2, k)));
            } else {
                kja.j(o40.i(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // u36
    public final pha d() {
        return this.b;
    }
}

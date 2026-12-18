// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ri6 implements a96 {
    public final a96 a;
    public final qi6 b;

    public ri6(a96 a96Var) {
        zub zubVar = zub.a;
        this.a = a96Var;
        this.b = new qi6(zub.b, a96Var.d());
    }

    @Override // a96
    public final void b(u40 u40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        qi6 qi6Var = this.b;
        u40 a = u40Var.a(qi6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(qi6Var, i, zub.a, key);
            i += 2;
            a.i(qi6Var, i2, this.a, value);
        }
        a.l(qi6Var);
    }

    @Override // a96
    public final Object c(i6g i6gVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        i6g a = i6gVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            zub zubVar = zub.a;
            qi6 qi6Var = this.b;
            Object k = a.k(qi6Var, i, zubVar, null);
            int b2 = a.b(qi6Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                a96 a96Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (a96Var.d().e() instanceof g29)) ? a.k(qi6Var, b2, a96Var, null) : a.k(qi6Var, b2, a96Var, kx6.a(linkedHashMap2, k)));
            } else {
                ffa.l(y40.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // a96
    public final opa d() {
        return this.b;
    }
}

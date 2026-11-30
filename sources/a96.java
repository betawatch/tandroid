// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a96 implements lz5 {
    public final lz5 a;
    public final z86 b;

    public a96(lz5 lz5Var) {
        ygb ygbVar = ygb.a;
        this.a = lz5Var;
        this.b = new z86(ygb.b, lz5Var.d());
    }

    @Override // lz5
    public final void b(c30 c30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        z86 z86Var = this.b;
        c30 a = c30Var.a(z86Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(z86Var, i, ygb.a, key);
            i += 2;
            a.i(z86Var, i2, this.a, value);
        }
        a.l(z86Var);
    }

    @Override // lz5
    public final Object c(npf npfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        npf a = npfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            ygb ygbVar = ygb.a;
            z86 z86Var = this.b;
            Object k = a.k(z86Var, i, ygbVar, null);
            int b2 = a.b(z86Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                lz5 lz5Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (lz5Var.d().e() instanceof aq8)) ? a.k(z86Var, b2, lz5Var, null) : a.k(z86Var, b2, lz5Var, dn6.a(linkedHashMap2, k)));
            } else {
                qja.h(b00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // lz5
    public final hca d() {
        return this.b;
    }
}

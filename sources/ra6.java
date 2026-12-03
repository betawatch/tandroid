// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ra6 implements c16 {
    public final c16 a;
    public final qa6 b;

    public ra6(c16 c16Var) {
        wib wibVar = wib.a;
        this.a = c16Var;
        this.b = new qa6(wib.b, c16Var.d());
    }

    @Override // c16
    public final void b(z30 z30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        qa6 qa6Var = this.b;
        z30 a = z30Var.a(qa6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(qa6Var, i, wib.a, key);
            i += 2;
            a.i(qa6Var, i2, this.a, value);
        }
        a.l(qa6Var);
    }

    @Override // c16
    public final Object c(prf prfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        prf a = prfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            wib wibVar = wib.a;
            qa6 qa6Var = this.b;
            Object k = a.k(qa6Var, i, wibVar, null);
            int b2 = a.b(qa6Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                c16 c16Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (c16Var.d().e() instanceof tr8)) ? a.k(qa6Var, b2, c16Var, null) : a.k(qa6Var, b2, c16Var, to6.a(linkedHashMap2, k)));
            } else {
                bqa.h(z00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // c16
    public final aea d() {
        return this.b;
    }
}

// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ta6 implements e16 {
    public final e16 a;
    public final sa6 b;

    public ta6(e16 e16Var) {
        xib xibVar = xib.a;
        this.a = e16Var;
        this.b = new sa6(xib.b, e16Var.d());
    }

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        sa6 sa6Var = this.b;
        a40 a = a40Var.a(sa6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(sa6Var, i, xib.a, key);
            i += 2;
            a.i(sa6Var, i2, this.a, value);
        }
        a.l(sa6Var);
    }

    @Override // e16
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
            xib xibVar = xib.a;
            sa6 sa6Var = this.b;
            Object k = a.k(sa6Var, i, xibVar, null);
            int b2 = a.b(sa6Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                e16 e16Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (e16Var.d().e() instanceof ur8)) ? a.k(sa6Var, b2, e16Var, null) : a.k(sa6Var, b2, e16Var, vo6.a(linkedHashMap2, k)));
            } else {
                cqa.h(a10.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // e16
    public final bea d() {
        return this.b;
    }
}

// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class td6 implements e46 {
    public final e46 a;
    public final sd6 b;

    public td6(e46 e46Var) {
        fnb fnbVar = fnb.a;
        this.a = e46Var;
        this.b = new sd6(fnb.b, e46Var.d());
    }

    @Override // e46
    public final void b(d50 d50Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        sd6 sd6Var = this.b;
        d50 a = d50Var.a(sd6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(sd6Var, i, fnb.a, key);
            i += 2;
            a.i(sd6Var, i2, this.a, value);
        }
        a.l(sd6Var);
    }

    @Override // e46
    public final Object c(cmi cmiVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        cmi a = cmiVar.a(d());
        while (true) {
            int c = a.c(d());
            if (c == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = c + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            fnb fnbVar = fnb.a;
            sd6 sd6Var = this.b;
            Object k = a.k(sd6Var, i, fnbVar, null);
            int c2 = a.c(sd6Var);
            if (c2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                e46 e46Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (e46Var.d().e() instanceof uw8)) ? a.k(sd6Var, c2, e46Var, null) : a.k(sd6Var, c2, e46Var, ws6.a(linkedHashMap2, k)));
            } else {
                xha.n(h50.h(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // e46
    public final oia d() {
        return this.b;
    }
}

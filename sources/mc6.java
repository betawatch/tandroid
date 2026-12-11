// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mc6 implements v26 {
    public final v26 a;
    public final lc6 b;

    public mc6(v26 v26Var) {
        jlb jlbVar = jlb.a;
        this.a = v26Var;
        this.b = new lc6(jlb.b, v26Var.d());
    }

    @Override // v26
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        lc6 lc6Var = this.b;
        k40 a = k40Var.a(lc6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(lc6Var, i, jlb.a, key);
            i += 2;
            a.i(lc6Var, i2, this.a, value);
        }
        a.l(lc6Var);
    }

    @Override // v26
    public final Object c(vtf vtfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        vtf b = vtfVar.b(d());
        while (true) {
            int c = b.c(d());
            if (c == -1) {
                b.o(d());
                return linkedHashMap;
            }
            int i = c + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            jlb jlbVar = jlb.a;
            lc6 lc6Var = this.b;
            Object k = b.k(lc6Var, i, jlbVar, null);
            int c2 = b.c(lc6Var);
            if (c2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                v26 v26Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (v26Var.d().e() instanceof hu8)) ? b.k(lc6Var, c2, v26Var, null) : b.k(lc6Var, c2, v26Var, rq6.a(linkedHashMap2, k)));
            } else {
                sma.i(j10.h(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // v26
    public final gga d() {
        return this.b;
    }
}

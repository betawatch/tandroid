// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sj6 implements y96 {
    public final y96 a;
    public final rj6 b;

    public sj6(y96 y96Var) {
        vvb vvbVar = vvb.a;
        this.a = y96Var;
        this.b = new rj6(vvb.b, y96Var.d());
    }

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        rj6 rj6Var = this.b;
        s50 a = s50Var.a(rj6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(rj6Var, i, vvb.a, key);
            i += 2;
            a.i(rj6Var, i2, this.a, value);
        }
        a.l(rj6Var);
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        mqh b = mqhVar.b(d());
        while (true) {
            int c = b.c(d());
            if (c == -1) {
                b.o(d());
                return linkedHashMap;
            }
            int i = c + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            vvb vvbVar = vvb.a;
            rj6 rj6Var = this.b;
            Object k = b.k(rj6Var, i, vvbVar, null);
            int c2 = b.c(rj6Var);
            if (c2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                y96 y96Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (y96Var.d().e() instanceof o29)) ? b.k(rj6Var, c2, y96Var, null) : b.k(rj6Var, c2, y96Var, zx6.a(linkedHashMap2, k)));
            } else {
                pfa.p(w50.h(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // y96
    public final ypa d() {
        return this.b;
    }
}

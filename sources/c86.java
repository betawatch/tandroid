// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c86 implements ry5 {
    public final ry5 a;
    public final b86 b;

    public c86(ry5 ry5Var) {
        nab nabVar = nab.a;
        this.a = ry5Var;
        this.b = new b86(nab.b, ry5Var.d());
    }

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        b86 b86Var = this.b;
        x40 a = x40Var.a(b86Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(b86Var, i, nab.a, key);
            i += 2;
            a.i(b86Var, i2, this.a, value);
        }
        a.l(b86Var);
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        gti a = gtiVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            nab nabVar = nab.a;
            b86 b86Var = this.b;
            Object k = a.k(b86Var, i, nabVar, null);
            int b2 = a.b(b86Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                ry5 ry5Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (ry5Var.d().e() instanceof so8)) ? a.k(b86Var, b2, ry5Var, null) : a.k(b86Var, b2, ry5Var, vm6.a(linkedHashMap2, k)));
            } else {
                d7a.n(b50.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // ry5
    public final u7a d() {
        return this.b;
    }
}

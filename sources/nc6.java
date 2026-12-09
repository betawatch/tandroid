// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nc6 implements x26 {
    public final x26 a;
    public final mc6 b;

    public nc6(x26 x26Var) {
        olb olbVar = olb.a;
        this.a = x26Var;
        this.b = new mc6(olb.b, x26Var.d());
    }

    @Override // x26
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        mc6 mc6Var = this.b;
        k40 a = k40Var.a(mc6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(mc6Var, i, olb.a, key);
            i += 2;
            a.i(mc6Var, i2, this.a, value);
        }
        a.l(mc6Var);
    }

    @Override // x26
    public final Object c(duf dufVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        duf b = dufVar.b(d());
        while (true) {
            int c = b.c(d());
            if (c == -1) {
                b.o(d());
                return linkedHashMap;
            }
            int i = c + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            olb olbVar = olb.a;
            mc6 mc6Var = this.b;
            Object k = b.k(mc6Var, i, olbVar, null);
            int c2 = b.c(mc6Var);
            if (c2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                x26 x26Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (x26Var.d().e() instanceof qu8)) ? b.k(mc6Var, c2, x26Var, null) : b.k(mc6Var, c2, x26Var, sq6.a(linkedHashMap2, k)));
            } else {
                zma.i(k10.h(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // x26
    public final oga d() {
        return this.b;
    }
}

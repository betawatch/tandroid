// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fa6 implements t06 {
    public final t06 a;
    public final ea6 b;

    public fa6(t06 t06Var) {
        wfb wfbVar = wfb.a;
        this.a = t06Var;
        this.b = new ea6(wfb.b, t06Var.d());
    }

    @Override // t06
    public final void b(y40 y40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        ea6 ea6Var = this.b;
        y40 a = y40Var.a(ea6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(ea6Var, i, wfb.a, key);
            i += 2;
            a.i(ea6Var, i2, this.a, value);
        }
        a.l(ea6Var);
    }

    @Override // t06
    public final Object c(nti ntiVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        nti b = ntiVar.b(d());
        while (true) {
            int c = b.c(d());
            if (c == -1) {
                b.o(d());
                return linkedHashMap;
            }
            int i = c + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            wfb wfbVar = wfb.a;
            ea6 ea6Var = this.b;
            Object k = b.k(ea6Var, i, wfbVar, null);
            int c2 = b.c(ea6Var);
            if (c2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                t06 t06Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (t06Var.d().e() instanceof vr8)) ? b.k(ea6Var, c2, t06Var, null) : b.k(ea6Var, c2, t06Var, bp6.a(linkedHashMap2, k)));
            } else {
                qba.n(c50.h(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // t06
    public final hca d() {
        return this.b;
    }
}

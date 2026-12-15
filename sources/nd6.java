// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nd6 implements w36 {
    public final w36 a;
    public final md6 b;

    public nd6(w36 w36Var) {
        hnb hnbVar = hnb.a;
        this.a = w36Var;
        this.b = new md6(hnb.b, w36Var.d());
    }

    @Override // w36
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        md6 md6Var = this.b;
        k40 a = k40Var.a(md6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(md6Var, i, hnb.a, key);
            i += 2;
            a.i(md6Var, i2, this.a, value);
        }
        a.l(md6Var);
    }

    @Override // w36
    public final Object c(cwf cwfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        cwf a = cwfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            hnb hnbVar = hnb.a;
            md6 md6Var = this.b;
            Object k = a.k(md6Var, i, hnbVar, null);
            int b2 = a.b(md6Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                w36 w36Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (w36Var.d().e() instanceof nv8)) ? a.k(md6Var, b2, w36Var, null) : a.k(md6Var, b2, w36Var, qr6.a(linkedHashMap2, k)));
            } else {
                mja.j(o40.i(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // w36
    public final rha d() {
        return this.b;
    }
}

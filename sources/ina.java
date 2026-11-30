// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ina extends vjb implements mt4 {
    public /* synthetic */ lna a;
    public /* synthetic */ dm7 b;

    @Override // mt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        ina inaVar = new ina(3, (kx2) obj3);
        inaVar.a = (lna) obj;
        inaVar.b = (dm7) obj2;
        return inaVar.invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        e2f.b(obj);
        lna lnaVar = this.a;
        dm7 dm7Var = this.b;
        Set keySet = dm7Var.a().keySet();
        ArrayList arrayList = new ArrayList(em2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((kn8) it.next()).a);
        }
        Map<String, ?> all = lnaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = lnaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(dn6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = cm2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        dm7 dm7Var2 = new dm7(new LinkedHashMap(dm7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                dm7Var2.d(new kn8(str), (Set) value2);
            }
        }
        return new dm7(new LinkedHashMap(dm7Var2.a()), true);
    }
}

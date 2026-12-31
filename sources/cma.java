// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cma extends ajb implements xu4 {
    public /* synthetic */ fma a;
    public /* synthetic */ in7 b;

    @Override // xu4
    public final Object a(Object obj, Object obj2, Object obj3) {
        cma cmaVar = new cma(3, (hx2) obj3);
        cmaVar.a = (fma) obj;
        cmaVar.b = (in7) obj2;
        return cmaVar.invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        x7i.b(obj);
        fma fmaVar = this.a;
        in7 in7Var = this.b;
        Set keySet = in7Var.a().keySet();
        ArrayList arrayList = new ArrayList(bm2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((hp8) it.next()).a);
        }
        Map<String, ?> all = fmaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = fmaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(bp6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = zl2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        in7 in7Var2 = new in7(new LinkedHashMap(in7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                in7Var2.d(new hp8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                in7Var2.d(new hp8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                in7Var2.d(new hp8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                in7Var2.d(new hp8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                in7Var2.d(new hp8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                in7Var2.d(new hp8(str), (Set) value2);
            }
        }
        return new in7(new LinkedHashMap(in7Var2.a()), true);
    }
}

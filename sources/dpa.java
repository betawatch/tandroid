// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dpa extends tlb implements bv4 {
    public /* synthetic */ gpa a;
    public /* synthetic */ sn7 b;

    @Override // bv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        dpa dpaVar = new dpa(3, (wy2) obj3);
        dpaVar.a = (gpa) obj;
        dpaVar.b = (sn7) obj2;
        return dpaVar.invokeSuspend(ffc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        gpa gpaVar = this.a;
        sn7 sn7Var = this.b;
        Set keySet = sn7Var.a().keySet();
        ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((ep8) it.next()).a);
        }
        Map<String, ?> all = gpaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = gpaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(to6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = jn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        sn7 sn7Var2 = new sn7(new LinkedHashMap(sn7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                sn7Var2.d(new ep8(str), (Set) value2);
            }
        }
        return new sn7(new LinkedHashMap(sn7Var2.a()), true);
    }
}

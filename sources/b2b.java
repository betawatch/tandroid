// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b2b extends b0c implements m15 {
    public /* synthetic */ e2b a;
    public /* synthetic */ mx7 b;

    @Override // m15
    public final Object a(Object obj, Object obj2, Object obj3) {
        b2b b2bVar = new b2b(3, (p13) obj3);
        b2bVar.a = (e2b) obj;
        b2bVar.b = (mx7) obj2;
        return b2bVar.invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        q5h.b(obj);
        e2b e2bVar = this.a;
        mx7 mx7Var = this.b;
        Set keySet = mx7Var.a().keySet();
        ArrayList arrayList = new ArrayList(dq2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((x09) it.next()).a);
        }
        Map<String, ?> all = e2bVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = e2bVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ny6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = bq2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        mx7 mx7Var2 = new mx7(new LinkedHashMap(mx7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                mx7Var2.d(new x09(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                mx7Var2.d(new x09(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                mx7Var2.d(new x09(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                mx7Var2.d(new x09(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                mx7Var2.d(new x09(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                mx7Var2.d(new x09(str), (Set) value2);
            }
        }
        return new mx7(new LinkedHashMap(mx7Var2.a()), true);
    }
}

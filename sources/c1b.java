// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c1b extends uyb implements l15 {
    public /* synthetic */ f1b a;
    public /* synthetic */ yw7 b;

    @Override // l15
    public final Object a(Object obj, Object obj2, Object obj3) {
        c1b c1bVar = new c1b(3, (o13) obj3);
        c1bVar.a = (f1b) obj;
        c1bVar.b = (yw7) obj2;
        return c1bVar.invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        c4h.b(obj);
        f1b f1bVar = this.a;
        yw7 yw7Var = this.b;
        Set keySet = yw7Var.a().keySet();
        ArrayList arrayList = new ArrayList(cq2.d(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((xz8) it.next()).a);
        }
        Map<String, ?> all = f1bVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = f1bVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(zx6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = aq2.n((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        yw7 yw7Var2 = new yw7(new LinkedHashMap(yw7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                yw7Var2.d(new xz8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                yw7Var2.d(new xz8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                yw7Var2.d(new xz8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                yw7Var2.d(new xz8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                yw7Var2.d(new xz8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                yw7Var2.d(new xz8(str), (Set) value2);
            }
        }
        return new yw7(new LinkedHashMap(yw7Var2.a()), true);
    }
}

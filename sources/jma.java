// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jma extends yib implements mt4 {
    public /* synthetic */ nma a;
    public /* synthetic */ wl7 b;

    @Override // mt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        jma jmaVar = new jma(3, (fy2) obj3);
        jmaVar.a = (nma) obj;
        jmaVar.b = (wl7) obj2;
        return jmaVar.invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        w0f.b(obj);
        nma nmaVar = this.a;
        wl7 wl7Var = this.b;
        Set keySet = wl7Var.a().keySet();
        ArrayList arrayList = new ArrayList(bn2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((lm8) it.next()).a);
        }
        Map<String, ?> all = nmaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = nmaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(um6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = zm2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        wl7 wl7Var2 = new wl7(new LinkedHashMap(wl7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                wl7Var2.d(new lm8(str), (Set) value2);
            }
        }
        return new wl7(new LinkedHashMap(wl7Var2.a()), true);
    }
}

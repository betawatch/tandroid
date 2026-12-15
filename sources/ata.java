// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ata extends dqb implements jw4 {
    public /* synthetic */ dta a;
    public /* synthetic */ eq7 b;

    @Override // jw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        ata ataVar = new ata(3, (qz2) obj3);
        ataVar.a = (dta) obj;
        ataVar.b = (eq7) obj2;
        return ataVar.invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        c9f.b(obj);
        dta dtaVar = this.a;
        eq7 eq7Var = this.b;
        Set keySet = eq7Var.a().keySet();
        ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((us8) it.next()).a);
        }
        Map<String, ?> all = dtaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = dtaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(or6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = eo2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        eq7 eq7Var2 = new eq7(new LinkedHashMap(eq7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                eq7Var2.d(new us8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                eq7Var2.d(new us8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                eq7Var2.d(new us8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                eq7Var2.d(new us8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                eq7Var2.d(new us8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                eq7Var2.d(new us8(str), (Set) value2);
            }
        }
        return new eq7(new LinkedHashMap(eq7Var2.a()), true);
    }
}

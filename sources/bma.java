// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bma extends oib implements ht4 {
    public /* synthetic */ ema a;
    public /* synthetic */ bl7 b;

    @Override // ht4
    public final Object a(Object obj, Object obj2, Object obj3) {
        bma bmaVar = new bma(3, (ix2) obj3);
        bmaVar.a = (ema) obj;
        bmaVar.b = (bl7) obj2;
        return bmaVar.invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        k0f.b(obj);
        ema emaVar = this.a;
        bl7 bl7Var = this.b;
        Set keySet = bl7Var.a().keySet();
        ArrayList arrayList = new ArrayList(dm2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((bm8) it.next()).a);
        }
        Map<String, ?> all = emaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = emaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(zl6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = bm2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        bl7 bl7Var2 = new bl7(new LinkedHashMap(bl7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                bl7Var2.d(new bm8(str), (Set) value2);
            }
        }
        return new bl7(new LinkedHashMap(bl7Var2.a()), true);
    }
}

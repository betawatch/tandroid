// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class j2b extends i0c implements s15 {
    public /* synthetic */ m2b a;
    public /* synthetic */ qx7 b;

    @Override // s15
    public final Object a(Object obj, Object obj2, Object obj3) {
        j2b j2bVar = new j2b(3, (x13) obj3);
        j2bVar.a = (m2b) obj;
        j2bVar.b = (qx7) obj2;
        return j2bVar.invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        jmf.b(obj);
        m2b m2bVar = this.a;
        qx7 qx7Var = this.b;
        Set keySet = qx7Var.a().keySet();
        ArrayList arrayList = new ArrayList(lq2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((a19) it.next()).a);
        }
        Map<String, ?> all = m2bVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = m2bVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(uy6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = jq2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        qx7 qx7Var2 = new qx7(new LinkedHashMap(qx7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                qx7Var2.d(new a19(str), (Set) value2);
            }
        }
        return new qx7(new LinkedHashMap(qx7Var2.a()), true);
    }
}

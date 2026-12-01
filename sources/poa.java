// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class poa extends blb implements iu4 {
    public /* synthetic */ soa a;
    public /* synthetic */ dn7 b;

    @Override // iu4
    public final Object a(Object obj, Object obj2, Object obj3) {
        poa poaVar = new poa(3, (dy2) obj3);
        poaVar.a = (soa) obj;
        poaVar.b = (dn7) obj2;
        return poaVar.invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        m3f.b(obj);
        soa soaVar = this.a;
        dn7 dn7Var = this.b;
        Set keySet = dn7Var.a().keySet();
        ArrayList arrayList = new ArrayList(xm2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((qo8) it.next()).a);
        }
        Map<String, ?> all = soaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = soaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ao6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = vm2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        dn7 dn7Var2 = new dn7(new LinkedHashMap(dn7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                dn7Var2.d(new qo8(str), (Set) value2);
            }
        }
        return new dn7(new LinkedHashMap(dn7Var2.a()), true);
    }
}

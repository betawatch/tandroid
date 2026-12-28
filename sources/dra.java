// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dra extends dob implements mx4 {
    public /* synthetic */ gra a;
    public /* synthetic */ iq7 b;

    @Override // mx4
    public final Object a(Object obj, Object obj2, Object obj3) {
        dra draVar = new dra(3, (uy2) obj3);
        draVar.a = (gra) obj;
        draVar.b = (iq7) obj2;
        return draVar.invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        gwh.b(obj);
        gra graVar = this.a;
        iq7 iq7Var = this.b;
        Set keySet = iq7Var.a().keySet();
        ArrayList arrayList = new ArrayList(on2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((ms8) it.next()).a);
        }
        Map<String, ?> all = graVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = graVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(pr6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = mn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        iq7 iq7Var2 = new iq7(new LinkedHashMap(iq7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                iq7Var2.d(new ms8(str), (Set) value2);
            }
        }
        return new iq7(new LinkedHashMap(iq7Var2.a()), true);
    }
}

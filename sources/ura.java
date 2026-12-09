// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ura extends lob implements vv4 {
    public /* synthetic */ xra a;
    public /* synthetic */ rp7 b;

    @Override // vv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        ura uraVar = new ura(3, (gz2) obj3);
        uraVar.a = (xra) obj;
        uraVar.b = (rp7) obj2;
        return uraVar.invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        f7f.b(obj);
        xra xraVar = this.a;
        rp7 rp7Var = this.b;
        Set keySet = rp7Var.a().keySet();
        ArrayList arrayList = new ArrayList(un2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((as8) it.next()).a);
        }
        Map<String, ?> all = xraVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = xraVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(sq6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = sn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        rp7 rp7Var2 = new rp7(new LinkedHashMap(rp7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                rp7Var2.d(new as8(str), (Set) value2);
            }
        }
        return new rp7(new LinkedHashMap(rp7Var2.a()), true);
    }
}

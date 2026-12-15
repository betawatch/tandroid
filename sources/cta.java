// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cta extends fqb implements lw4 {
    public /* synthetic */ fta a;
    public /* synthetic */ gq7 b;

    @Override // lw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        cta ctaVar = new cta(3, (qz2) obj3);
        ctaVar.a = (fta) obj;
        ctaVar.b = (gq7) obj2;
        return ctaVar.invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        e9f.b(obj);
        fta ftaVar = this.a;
        gq7 gq7Var = this.b;
        Set keySet = gq7Var.a().keySet();
        ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((ws8) it.next()).a);
        }
        Map<String, ?> all = ftaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = ftaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(qr6.b(linkedHashMap.size()));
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
        gq7 gq7Var2 = new gq7(new LinkedHashMap(gq7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                gq7Var2.d(new ws8(str), (Set) value2);
            }
        }
        return new gq7(new LinkedHashMap(gq7Var2.a()), true);
    }
}

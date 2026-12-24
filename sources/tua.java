// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tua extends lsb implements qw4 {
    public /* synthetic */ wua a;
    public /* synthetic */ ir7 b;

    @Override // qw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        tua tuaVar = new tua(3, (nz2) obj3);
        tuaVar.a = (wua) obj;
        tuaVar.b = (ir7) obj2;
        return tuaVar.invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        jcf.b(obj);
        wua wuaVar = this.a;
        ir7 ir7Var = this.b;
        Set keySet = ir7Var.a().keySet();
        ArrayList arrayList = new ArrayList(eo2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((mu8) it.next()).a);
        }
        Map<String, ?> all = wuaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = wuaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ss6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = co2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        ir7 ir7Var2 = new ir7(new LinkedHashMap(ir7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                ir7Var2.d(new mu8(str), (Set) value2);
            }
        }
        return new ir7(new LinkedHashMap(ir7Var2.a()), true);
    }
}

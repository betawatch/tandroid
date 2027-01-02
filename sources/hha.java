// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hha extends sdb implements dt4 {
    public /* synthetic */ kha a;
    public /* synthetic */ tk7 b;

    @Override // dt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        hha hhaVar = new hha(3, (iw2) obj3);
        hhaVar.a = (kha) obj;
        hhaVar.b = (tk7) obj2;
        return hhaVar.invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        d8i.b(obj);
        kha khaVar = this.a;
        tk7 tk7Var = this.b;
        Set keySet = tk7Var.a().keySet();
        ArrayList arrayList = new ArrayList(fl2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((hm8) it.next()).a);
        }
        Map<String, ?> all = khaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = khaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(vm6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = dl2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        tk7 tk7Var2 = new tk7(new LinkedHashMap(tk7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                tk7Var2.d(new hm8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                tk7Var2.d(new hm8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                tk7Var2.d(new hm8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                tk7Var2.d(new hm8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                tk7Var2.d(new hm8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                tk7Var2.d(new hm8(str), (Set) value2);
            }
        }
        return new tk7(new LinkedHashMap(tk7Var2.a()), true);
    }
}

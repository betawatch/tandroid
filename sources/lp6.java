// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class lp6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof dp6) {
            return ((dp6) map).a();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int b(int i) {
        return i < 0 ? i : i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public static Map c(e48... e48VarArr) {
        if (e48VarArr.length <= 0) {
            return g54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(e48VarArr.length));
        d(linkedHashMap, e48VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, e48[] e48VarArr) {
        for (e48 e48Var : e48VarArr) {
            linkedHashMap.put(e48Var.a, e48Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return g54.a;
        }
        int i = 0;
        if (size == 1) {
            e48 e48Var = (e48) arrayList.get(0);
            e48Var.getClass();
            Map singletonMap = Collections.singletonMap(e48Var.a, e48Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            e48 e48Var2 = (e48) obj;
            linkedHashMap.put(e48Var2.a, e48Var2.b);
        }
        return linkedHashMap;
    }
}

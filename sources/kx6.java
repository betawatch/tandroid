// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class kx6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof cx6) {
            return ((cx6) map).a();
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

    public static Map c(wc8... wc8VarArr) {
        if (wc8VarArr.length <= 0) {
            return s84.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(wc8VarArr.length));
        d(linkedHashMap, wc8VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, wc8[] wc8VarArr) {
        for (wc8 wc8Var : wc8VarArr) {
            linkedHashMap.put(wc8Var.a, wc8Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return s84.a;
        }
        int i = 0;
        if (size == 1) {
            wc8 wc8Var = (wc8) arrayList.get(0);
            wc8Var.getClass();
            Map singletonMap = Collections.singletonMap(wc8Var.a, wc8Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            wc8 wc8Var2 = (wc8) obj;
            linkedHashMap.put(wc8Var2.a, wc8Var2.b);
        }
        return linkedHashMap;
    }
}

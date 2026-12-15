// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class or6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof gr6) {
            return ((gr6) map).a();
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

    public static Map c(g68... g68VarArr) {
        if (g68VarArr.length <= 0) {
            return z54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(g68VarArr.length));
        d(linkedHashMap, g68VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, g68[] g68VarArr) {
        for (g68 g68Var : g68VarArr) {
            linkedHashMap.put(g68Var.a, g68Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return z54.a;
        }
        int i = 0;
        if (size == 1) {
            g68 g68Var = (g68) arrayList.get(0);
            g68Var.getClass();
            Map singletonMap = Collections.singletonMap(g68Var.a, g68Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            g68 g68Var2 = (g68) obj;
            linkedHashMap.put(g68Var2.a, g68Var2.b);
        }
        return linkedHashMap;
    }
}

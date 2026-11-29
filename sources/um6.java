// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class um6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof mm6) {
            return ((mm6) map).a();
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

    public static Map c(a08... a08VarArr) {
        if (a08VarArr.length <= 0) {
            return d44.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(a08VarArr.length));
        d(linkedHashMap, a08VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, a08[] a08VarArr) {
        for (a08 a08Var : a08VarArr) {
            linkedHashMap.put(a08Var.a, a08Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return d44.a;
        }
        int i = 0;
        if (size == 1) {
            a08 a08Var = (a08) arrayList.get(0);
            a08Var.getClass();
            Map singletonMap = Collections.singletonMap(a08Var.a, a08Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            a08 a08Var2 = (a08) obj;
            linkedHashMap.put(a08Var2.a, a08Var2.b);
        }
        return linkedHashMap;
    }
}

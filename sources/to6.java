// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class to6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof lo6) {
            return ((lo6) map).a();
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

    public static Map c(p28... p28VarArr) {
        if (p28VarArr.length <= 0) {
            return b54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(p28VarArr.length));
        d(linkedHashMap, p28VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, p28[] p28VarArr) {
        for (p28 p28Var : p28VarArr) {
            linkedHashMap.put(p28Var.a, p28Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return b54.a;
        }
        int i = 0;
        if (size == 1) {
            p28 p28Var = (p28) arrayList.get(0);
            p28Var.getClass();
            Map singletonMap = Collections.singletonMap(p28Var.a, p28Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            p28 p28Var2 = (p28) obj;
            linkedHashMap.put(p28Var2.a, p28Var2.b);
        }
        return linkedHashMap;
    }
}

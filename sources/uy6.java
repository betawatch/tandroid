// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class uy6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof my6) {
            return ((my6) map).a();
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

    public static Map c(le8... le8VarArr) {
        if (le8VarArr.length <= 0) {
            return z94.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(le8VarArr.length));
        d(linkedHashMap, le8VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, le8[] le8VarArr) {
        for (le8 le8Var : le8VarArr) {
            linkedHashMap.put(le8Var.a, le8Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return z94.a;
        }
        int i = 0;
        if (size == 1) {
            le8 le8Var = (le8) arrayList.get(0);
            le8Var.getClass();
            Map singletonMap = Collections.singletonMap(le8Var.a, le8Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            le8 le8Var2 = (le8) obj;
            linkedHashMap.put(le8Var2.a, le8Var2.b);
        }
        return linkedHashMap;
    }
}

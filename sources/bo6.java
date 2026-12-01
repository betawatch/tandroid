// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class bo6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof tn6) {
            return ((tn6) map).a();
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

    public static Map c(z18... z18VarArr) {
        if (z18VarArr.length <= 0) {
            return h44.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(z18VarArr.length));
        d(linkedHashMap, z18VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, z18[] z18VarArr) {
        for (z18 z18Var : z18VarArr) {
            linkedHashMap.put(z18Var.a, z18Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return h44.a;
        }
        int i = 0;
        if (size == 1) {
            z18 z18Var = (z18) arrayList.get(0);
            z18Var.getClass();
            Map singletonMap = Collections.singletonMap(z18Var.a, z18Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            z18 z18Var2 = (z18) obj;
            linkedHashMap.put(z18Var2.a, z18Var2.b);
        }
        return linkedHashMap;
    }
}

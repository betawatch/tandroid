// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class fp6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof xo6) {
            return ((xo6) map).a();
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

    public static Map c(y38... y38VarArr) {
        if (y38VarArr.length <= 0) {
            return c54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(y38VarArr.length));
        d(linkedHashMap, y38VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, y38[] y38VarArr) {
        for (y38 y38Var : y38VarArr) {
            linkedHashMap.put(y38Var.a, y38Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return c54.a;
        }
        int i = 0;
        if (size == 1) {
            y38 y38Var = (y38) arrayList.get(0);
            y38Var.getClass();
            Map singletonMap = Collections.singletonMap(y38Var.a, y38Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            y38 y38Var2 = (y38) obj;
            linkedHashMap.put(y38Var2.a, y38Var2.b);
        }
        return linkedHashMap;
    }
}

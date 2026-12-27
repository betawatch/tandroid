// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ny6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof fy6) {
            return ((fy6) map).a();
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

    public static Map c(ge8... ge8VarArr) {
        if (ge8VarArr.length <= 0) {
            return t94.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(ge8VarArr.length));
        d(linkedHashMap, ge8VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, ge8[] ge8VarArr) {
        for (ge8 ge8Var : ge8VarArr) {
            linkedHashMap.put(ge8Var.a, ge8Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return t94.a;
        }
        int i = 0;
        if (size == 1) {
            ge8 ge8Var = (ge8) arrayList.get(0);
            ge8Var.getClass();
            Map singletonMap = Collections.singletonMap(ge8Var.a, ge8Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            ge8 ge8Var2 = (ge8) obj;
            linkedHashMap.put(ge8Var2.a, ge8Var2.b);
        }
        return linkedHashMap;
    }
}

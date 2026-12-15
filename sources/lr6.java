// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class lr6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof dr6) {
            return ((dr6) map).a();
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

    public static Map c(c68... c68VarArr) {
        if (c68VarArr.length <= 0) {
            return w54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(c68VarArr.length));
        d(linkedHashMap, c68VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, c68[] c68VarArr) {
        for (c68 c68Var : c68VarArr) {
            linkedHashMap.put(c68Var.a, c68Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return w54.a;
        }
        int i = 0;
        if (size == 1) {
            c68 c68Var = (c68) arrayList.get(0);
            c68Var.getClass();
            Map singletonMap = Collections.singletonMap(c68Var.a, c68Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            c68 c68Var2 = (c68) obj;
            linkedHashMap.put(c68Var2.a, c68Var2.b);
        }
        return linkedHashMap;
    }
}

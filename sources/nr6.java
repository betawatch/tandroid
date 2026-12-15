// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class nr6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof fr6) {
            return ((fr6) map).a();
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

    public static Map c(f68... f68VarArr) {
        if (f68VarArr.length <= 0) {
            return y54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(f68VarArr.length));
        d(linkedHashMap, f68VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, f68[] f68VarArr) {
        for (f68 f68Var : f68VarArr) {
            linkedHashMap.put(f68Var.a, f68Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return y54.a;
        }
        int i = 0;
        if (size == 1) {
            f68 f68Var = (f68) arrayList.get(0);
            f68Var.getClass();
            Map singletonMap = Collections.singletonMap(f68Var.a, f68Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            f68 f68Var2 = (f68) obj;
            linkedHashMap.put(f68Var2.a, f68Var2.b);
        }
        return linkedHashMap;
    }
}

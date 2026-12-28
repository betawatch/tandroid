// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class pr6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof hr6) {
            return ((hr6) map).a();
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

    public static Map c(m68... m68VarArr) {
        if (m68VarArr.length <= 0) {
            return d64.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(m68VarArr.length));
        d(linkedHashMap, m68VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, m68[] m68VarArr) {
        for (m68 m68Var : m68VarArr) {
            linkedHashMap.put(m68Var.a, m68Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return d64.a;
        }
        int i = 0;
        if (size == 1) {
            m68 m68Var = (m68) arrayList.get(0);
            m68Var.getClass();
            Map singletonMap = Collections.singletonMap(m68Var.a, m68Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            m68 m68Var2 = (m68) obj;
            linkedHashMap.put(m68Var2.a, m68Var2.b);
        }
        return linkedHashMap;
    }
}

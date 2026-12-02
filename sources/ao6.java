// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class ao6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof sn6) {
            return ((sn6) map).a();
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

    public static Map c(a28... a28VarArr) {
        if (a28VarArr.length <= 0) {
            return g44.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(a28VarArr.length));
        d(linkedHashMap, a28VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, a28[] a28VarArr) {
        for (a28 a28Var : a28VarArr) {
            linkedHashMap.put(a28Var.a, a28Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return g44.a;
        }
        int i = 0;
        if (size == 1) {
            a28 a28Var = (a28) arrayList.get(0);
            a28Var.getClass();
            Map singletonMap = Collections.singletonMap(a28Var.a, a28Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            a28 a28Var2 = (a28) obj;
            linkedHashMap.put(a28Var2.a, a28Var2.b);
        }
        return linkedHashMap;
    }
}

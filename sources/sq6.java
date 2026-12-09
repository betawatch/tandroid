// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class sq6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof kq6) {
            return ((kq6) map).a();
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

    public static Map c(m58... m58VarArr) {
        if (m58VarArr.length <= 0) {
            return k54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(m58VarArr.length));
        d(linkedHashMap, m58VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, m58[] m58VarArr) {
        for (m58 m58Var : m58VarArr) {
            linkedHashMap.put(m58Var.a, m58Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return k54.a;
        }
        int i = 0;
        if (size == 1) {
            m58 m58Var = (m58) arrayList.get(0);
            m58Var.getClass();
            Map singletonMap = Collections.singletonMap(m58Var.a, m58Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            m58 m58Var2 = (m58) obj;
            linkedHashMap.put(m58Var2.a, m58Var2.b);
        }
        return linkedHashMap;
    }
}

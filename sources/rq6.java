// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class rq6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof jq6) {
            return ((jq6) map).a();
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

    public static Map c(b58... b58VarArr) {
        if (b58VarArr.length <= 0) {
            return i54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(b58VarArr.length));
        d(linkedHashMap, b58VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, b58[] b58VarArr) {
        for (b58 b58Var : b58VarArr) {
            linkedHashMap.put(b58Var.a, b58Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return i54.a;
        }
        int i = 0;
        if (size == 1) {
            b58 b58Var = (b58) arrayList.get(0);
            b58Var.getClass();
            Map singletonMap = Collections.singletonMap(b58Var.a, b58Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            b58 b58Var2 = (b58) obj;
            linkedHashMap.put(b58Var2.a, b58Var2.b);
        }
        return linkedHashMap;
    }
}

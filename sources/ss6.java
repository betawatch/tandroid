// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class ss6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof ks6) {
            return ((ks6) map).a();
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

    public static Map c(z78... z78VarArr) {
        if (z78VarArr.length <= 0) {
            return x54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(z78VarArr.length));
        d(linkedHashMap, z78VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, z78[] z78VarArr) {
        for (z78 z78Var : z78VarArr) {
            linkedHashMap.put(z78Var.a, z78Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return x54.a;
        }
        int i = 0;
        if (size == 1) {
            z78 z78Var = (z78) arrayList.get(0);
            z78Var.getClass();
            Map singletonMap = Collections.singletonMap(z78Var.a, z78Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            z78 z78Var2 = (z78) obj;
            linkedHashMap.put(z78Var2.a, z78Var2.b);
        }
        return linkedHashMap;
    }
}

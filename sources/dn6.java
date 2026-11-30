// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class dn6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof vm6) {
            return ((vm6) map).a();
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

    public static Map c(v08... v08VarArr) {
        if (v08VarArr.length <= 0) {
            return k34.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(v08VarArr.length));
        d(linkedHashMap, v08VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, v08[] v08VarArr) {
        for (v08 v08Var : v08VarArr) {
            linkedHashMap.put(v08Var.a, v08Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return k34.a;
        }
        int i = 0;
        if (size == 1) {
            v08 v08Var = (v08) arrayList.get(0);
            v08Var.getClass();
            Map singletonMap = Collections.singletonMap(v08Var.a, v08Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            v08 v08Var2 = (v08) obj;
            linkedHashMap.put(v08Var2.a, v08Var2.b);
        }
        return linkedHashMap;
    }
}

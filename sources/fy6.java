// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class fy6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof xx6) {
            return ((xx6) map).a();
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

    public static Map c(ld8... ld8VarArr) {
        if (ld8VarArr.length <= 0) {
            return x94.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(ld8VarArr.length));
        d(linkedHashMap, ld8VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, ld8[] ld8VarArr) {
        for (ld8 ld8Var : ld8VarArr) {
            linkedHashMap.put(ld8Var.a, ld8Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return x94.a;
        }
        int i = 0;
        if (size == 1) {
            ld8 ld8Var = (ld8) arrayList.get(0);
            ld8Var.getClass();
            Map singletonMap = Collections.singletonMap(ld8Var.a, ld8Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            ld8 ld8Var2 = (ld8) obj;
            linkedHashMap.put(ld8Var2.a, ld8Var2.b);
        }
        return linkedHashMap;
    }
}

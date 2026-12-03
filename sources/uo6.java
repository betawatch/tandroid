// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class uo6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof mo6) {
            return ((mo6) map).a();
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

    public static Map c(q28... q28VarArr) {
        if (q28VarArr.length <= 0) {
            return b54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(q28VarArr.length));
        d(linkedHashMap, q28VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, q28[] q28VarArr) {
        for (q28 q28Var : q28VarArr) {
            linkedHashMap.put(q28Var.a, q28Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return b54.a;
        }
        int i = 0;
        if (size == 1) {
            q28 q28Var = (q28) arrayList.get(0);
            q28Var.getClass();
            Map singletonMap = Collections.singletonMap(q28Var.a, q28Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            q28 q28Var2 = (q28) obj;
            linkedHashMap.put(q28Var2.a, q28Var2.b);
        }
        return linkedHashMap;
    }
}

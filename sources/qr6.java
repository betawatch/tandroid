// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class qr6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof ir6) {
            return ((ir6) map).a();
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

    public static Map c(i68... i68VarArr) {
        if (i68VarArr.length <= 0) {
            return z54.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(i68VarArr.length));
        d(linkedHashMap, i68VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, i68[] i68VarArr) {
        for (i68 i68Var : i68VarArr) {
            linkedHashMap.put(i68Var.a, i68Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return z54.a;
        }
        int i = 0;
        if (size == 1) {
            i68 i68Var = (i68) arrayList.get(0);
            i68Var.getClass();
            Map singletonMap = Collections.singletonMap(i68Var.a, i68Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            i68 i68Var2 = (i68) obj;
            linkedHashMap.put(i68Var2.a, i68Var2.b);
        }
        return linkedHashMap;
    }
}

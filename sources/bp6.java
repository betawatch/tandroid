// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class bp6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof vo6) {
            return ((vo6) map).a();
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

    public static Map c(u38... u38VarArr) {
        if (u38VarArr.length <= 0) {
            return g44.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(u38VarArr.length));
        d(linkedHashMap, u38VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, u38[] u38VarArr) {
        for (u38 u38Var : u38VarArr) {
            linkedHashMap.put(u38Var.a, u38Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return g44.a;
        }
        int i = 0;
        if (size == 1) {
            u38 u38Var = (u38) arrayList.get(0);
            u38Var.getClass();
            Map singletonMap = Collections.singletonMap(u38Var.a, u38Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            u38 u38Var2 = (u38) obj;
            linkedHashMap.put(u38Var2.a, u38Var2.b);
        }
        return linkedHashMap;
    }
}

// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public fk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            k76 k76Var = (k76) entry.getValue();
            List list = (List) this.a.get(k76Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(k76Var, list);
            }
            list.add((gk2) entry.getKey());
        }
    }

    public static void a(List list, u76 u76Var, k76 k76Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                gk2 gk2Var = (gk2) list.get(size);
                Method method = gk2Var.b;
                try {
                    byte b = gk2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, u76Var);
                    } else if (b == 2) {
                        method.invoke(obj, u76Var, k76Var);
                    }
                } catch (IllegalAccessException e) {
                    fpb.d(e);
                    return;
                } catch (InvocationTargetException e2) {
                    lec.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}

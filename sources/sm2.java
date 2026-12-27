// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sm2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public sm2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            tf6 tf6Var = (tf6) entry.getValue();
            List list = (List) this.a.get(tf6Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(tf6Var, list);
            }
            list.add((tm2) entry.getKey());
        }
    }

    public static void a(List list, dg6 dg6Var, tf6 tf6Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                tm2 tm2Var = (tm2) list.get(size);
                Method method = tm2Var.b;
                try {
                    byte b = tm2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, dg6Var);
                    } else if (b == 2) {
                        method.invoke(obj, dg6Var, tf6Var);
                    }
                } catch (IllegalAccessException e) {
                    mvd.j(e);
                    return;
                } catch (InvocationTargetException e2) {
                    mvd.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}

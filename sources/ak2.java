// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ak2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public ak2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            u66 u66Var = (u66) entry.getValue();
            List list = (List) this.a.get(u66Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(u66Var, list);
            }
            list.add((bk2) entry.getKey());
        }
    }

    public static void a(List list, e76 e76Var, u66 u66Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                bk2 bk2Var = (bk2) list.get(size);
                Method method = bk2Var.b;
                try {
                    byte b = bk2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, e76Var);
                    } else if (b == 2) {
                        method.invoke(obj, e76Var, u66Var);
                    }
                } catch (IllegalAccessException e) {
                    jnb.h(e);
                    return;
                } catch (InvocationTargetException e2) {
                    qkc.f("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}

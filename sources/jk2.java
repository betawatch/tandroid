// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public jk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            r86 r86Var = (r86) entry.getValue();
            List list = (List) this.a.get(r86Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(r86Var, list);
            }
            list.add((kk2) entry.getKey());
        }
    }

    public static void a(List list, b96 b96Var, r86 r86Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                kk2 kk2Var = (kk2) list.get(size);
                Method method = kk2Var.b;
                try {
                    byte b = kk2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, b96Var);
                    } else if (b == 2) {
                        method.invoke(obj, b96Var, r86Var);
                    }
                } catch (IllegalAccessException e) {
                    bqb.f(e);
                    return;
                } catch (InvocationTargetException e2) {
                    ffc.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}

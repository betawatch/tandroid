// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ak2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public ak2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            f76 f76Var = (f76) entry.getValue();
            List list = (List) this.a.get(f76Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(f76Var, list);
            }
            list.add((bk2) entry.getKey());
        }
    }

    public static void a(List list, p76 p76Var, f76 f76Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                bk2 bk2Var = (bk2) list.get(size);
                Method method = bk2Var.b;
                try {
                    byte b = bk2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, p76Var);
                    } else if (b == 2) {
                        method.invoke(obj, p76Var, f76Var);
                    }
                } catch (IllegalAccessException e) {
                    xob.d(e);
                    return;
                } catch (InvocationTargetException e2) {
                    ucc.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}

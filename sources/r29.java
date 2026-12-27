// default package

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class r29 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(q29.a, 0);
        hashMap.put(q29.b, 1);
        hashMap.put(q29.c, 2);
        for (q29 q29Var : hashMap.keySet()) {
            a.append(((Integer) b.get(q29Var)).intValue(), q29Var);
        }
    }

    public static int a(q29 q29Var) {
        Integer num = (Integer) b.get(q29Var);
        if (num != null) {
            return num.intValue();
        }
        zq4.f(q29Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static q29 b(int i) {
        q29 q29Var = (q29) a.get(i);
        if (q29Var != null) {
            return q29Var;
        }
        no6.j(uwb.i(i, "Unknown Priority for value "));
        return null;
    }
}

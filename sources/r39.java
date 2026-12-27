// default package

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class r39 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(q39.a, 0);
        hashMap.put(q39.b, 1);
        hashMap.put(q39.c, 2);
        for (q39 q39Var : hashMap.keySet()) {
            a.append(((Integer) b.get(q39Var)).intValue(), q39Var);
        }
    }

    public static int a(q39 q39Var) {
        Integer num = (Integer) b.get(q39Var);
        if (num != null) {
            return num.intValue();
        }
        ar4.h(q39Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static q39 b(int i) {
        q39 q39Var = (q39) a.get(i);
        if (q39Var != null) {
            return q39Var;
        }
        po6.j(ayb.i(i, "Unknown Priority for value "));
        return null;
    }
}

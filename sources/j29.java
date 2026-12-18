// default package

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class j29 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(i29.a, 0);
        hashMap.put(i29.b, 1);
        hashMap.put(i29.c, 2);
        for (i29 i29Var : hashMap.keySet()) {
            a.append(((Integer) b.get(i29Var)).intValue(), i29Var);
        }
    }

    public static int a(i29 i29Var) {
        Integer num = (Integer) b.get(i29Var);
        if (num != null) {
            return num.intValue();
        }
        cq4.g(i29Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static i29 b(int i) {
        i29 i29Var = (i29) a.get(i);
        if (i29Var != null) {
            return i29Var;
        }
        nn6.k(le9.l(i, "Unknown Priority for value "));
        return null;
    }
}

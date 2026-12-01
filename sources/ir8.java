// default package

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class ir8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(hr8.a, 0);
        hashMap.put(hr8.b, 1);
        hashMap.put(hr8.c, 2);
        for (hr8 hr8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(hr8Var)).intValue(), hr8Var);
        }
    }

    public static int a(hr8 hr8Var) {
        Integer num = (Integer) b.get(hr8Var);
        if (num != null) {
            return num.intValue();
        }
        kk4.h(hr8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static hr8 b(int i) {
        hr8 hr8Var = (hr8) a.get(i);
        if (hr8Var != null) {
            return hr8Var;
        }
        te6.i(nm9.j(i, "Unknown Priority for value "));
        return null;
    }
}

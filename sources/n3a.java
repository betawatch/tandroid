// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n3a extends x43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, v68 v68Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(v68Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(v68Var.A() == 1);
        }
        if (i == 2) {
            return j(v68Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(v68Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(v68Var.u()));
                v68Var.O(2);
                return date;
            }
            int E = v68Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(v68Var.A(), v68Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(v68Var);
            int A = v68Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, v68Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(v68 v68Var) {
        int E = v68Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(v68Var);
            Serializable h = h(v68Var.A(), v68Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(v68 v68Var) {
        int H = v68Var.H();
        int i = v68Var.b;
        v68Var.O(H);
        return new String(v68Var.a, i, H);
    }
}

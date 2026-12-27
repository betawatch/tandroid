// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jca extends x63 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, te8 te8Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(te8Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(te8Var.A() == 1);
        }
        if (i == 2) {
            return j(te8Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(te8Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(te8Var.u()));
                te8Var.O(2);
                return date;
            }
            int E = te8Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(te8Var.A(), te8Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(te8Var);
            int A = te8Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, te8Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(te8 te8Var) {
        int E = te8Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(te8Var);
            Serializable h = h(te8Var.A(), te8Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(te8 te8Var) {
        int H = te8Var.H();
        int i = te8Var.b;
        te8Var.O(H);
        return new String(te8Var.a, i, H);
    }
}

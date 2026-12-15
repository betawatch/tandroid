// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class l3a extends x43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, t68 t68Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(t68Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(t68Var.A() == 1);
        }
        if (i == 2) {
            return j(t68Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(t68Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(t68Var.u()));
                t68Var.O(2);
                return date;
            }
            int E = t68Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(t68Var.A(), t68Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(t68Var);
            int A = t68Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, t68Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(t68 t68Var) {
        int E = t68Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(t68Var);
            Serializable h = h(t68Var.A(), t68Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(t68 t68Var) {
        int H = t68Var.H();
        int i = t68Var.b;
        t68Var.O(H);
        return new String(t68Var.a, i, H);
    }
}

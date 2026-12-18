// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dba extends b63 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, jd8 jd8Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(jd8Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(jd8Var.A() == 1);
        }
        if (i == 2) {
            return j(jd8Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(jd8Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(jd8Var.u()));
                jd8Var.O(2);
                return date;
            }
            int E = jd8Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(jd8Var.A(), jd8Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(jd8Var);
            int A = jd8Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, jd8Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(jd8 jd8Var) {
        int E = jd8Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(jd8Var);
            Serializable h = h(jd8Var.A(), jd8Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(jd8 jd8Var) {
        int H = jd8Var.H();
        int i = jd8Var.b;
        jd8Var.O(H);
        return new String(jd8Var.a, i, H);
    }
}

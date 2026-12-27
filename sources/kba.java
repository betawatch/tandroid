// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kba extends w63 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, td8 td8Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(td8Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(td8Var.A() == 1);
        }
        if (i == 2) {
            return j(td8Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(td8Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(td8Var.u()));
                td8Var.O(2);
                return date;
            }
            int E = td8Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(td8Var.A(), td8Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(td8Var);
            int A = td8Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, td8Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(td8 td8Var) {
        int E = td8Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(td8Var);
            Serializable h = h(td8Var.A(), td8Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(td8 td8Var) {
        int H = td8Var.H();
        int i = td8Var.b;
        td8Var.O(H);
        return new String(td8Var.a, i, H);
    }
}

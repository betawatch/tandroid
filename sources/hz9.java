// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hz9 extends i33 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, n28 n28Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(n28Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(n28Var.A() == 1);
        }
        if (i == 2) {
            return j(n28Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(n28Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(n28Var.u()));
                n28Var.O(2);
                return date;
            }
            int E = n28Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(n28Var.A(), n28Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(n28Var);
            int A = n28Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, n28Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(n28 n28Var) {
        int E = n28Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(n28Var);
            Serializable h = h(n28Var.A(), n28Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(n28 n28Var) {
        int H = n28Var.H();
        int i = n28Var.b;
        n28Var.O(H);
        return new String(n28Var.a, i, H);
    }
}

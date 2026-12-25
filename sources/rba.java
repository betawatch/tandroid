// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rba extends d73 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, yd8 yd8Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(yd8Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(yd8Var.A() == 1);
        }
        if (i == 2) {
            return j(yd8Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(yd8Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(yd8Var.u()));
                yd8Var.O(2);
                return date;
            }
            int E = yd8Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(yd8Var.A(), yd8Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(yd8Var);
            int A = yd8Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, yd8Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(yd8 yd8Var) {
        int E = yd8Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(yd8Var);
            Serializable h = h(yd8Var.A(), yd8Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(yd8 yd8Var) {
        int H = yd8Var.H();
        int i = yd8Var.b;
        yd8Var.O(H);
        return new String(yd8Var.a, i, H);
    }
}

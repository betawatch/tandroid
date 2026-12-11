// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b2a extends k43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, o58 o58Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(o58Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(o58Var.A() == 1);
        }
        if (i == 2) {
            return j(o58Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(o58Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(o58Var.u()));
                o58Var.O(2);
                return date;
            }
            int E = o58Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(o58Var.A(), o58Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(o58Var);
            int A = o58Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, o58Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(o58 o58Var) {
        int E = o58Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(o58Var);
            Serializable h = h(o58Var.A(), o58Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(o58 o58Var) {
        int H = o58Var.H();
        int i = o58Var.b;
        o58Var.O(H);
        return new String(o58Var.a, i, H);
    }
}

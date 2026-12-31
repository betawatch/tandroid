// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oy9 extends m23 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, h48 h48Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(h48Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(h48Var.A() == 1);
        }
        if (i == 2) {
            return j(h48Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(h48Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(h48Var.u()));
                h48Var.O(2);
                return date;
            }
            int E = h48Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(h48Var.A(), h48Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(h48Var);
            int A = h48Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, h48Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(h48 h48Var) {
        int E = h48Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(h48Var);
            Serializable h = h(h48Var.A(), h48Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(h48 h48Var) {
        int H = h48Var.H();
        int i = h48Var.b;
        h48Var.O(H);
        return new String(h48Var.a, i, H);
    }
}

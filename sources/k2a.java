// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k2a extends m43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, z58 z58Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(z58Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(z58Var.A() == 1);
        }
        if (i == 2) {
            return j(z58Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(z58Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(z58Var.u()));
                z58Var.O(2);
                return date;
            }
            int E = z58Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(z58Var.A(), z58Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(z58Var);
            int A = z58Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, z58Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(z58 z58Var) {
        int E = z58Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(z58Var);
            Serializable h = h(z58Var.A(), z58Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(z58 z58Var) {
        int H = z58Var.H();
        int i = z58Var.b;
        z58Var.O(H);
        return new String(z58Var.a, i, H);
    }
}

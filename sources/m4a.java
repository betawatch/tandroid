// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m4a extends a43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, r88 r88Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(r88Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(r88Var.A() == 1);
        }
        if (i == 2) {
            return j(r88Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(r88Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(r88Var.u()));
                r88Var.O(2);
                return date;
            }
            int E = r88Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(r88Var.A(), r88Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(r88Var);
            int A = r88Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, r88Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(r88 r88Var) {
        int E = r88Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(r88Var);
            Serializable h = h(r88Var.A(), r88Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(r88 r88Var) {
        int H = r88Var.H();
        int i = r88Var.b;
        r88Var.O(H);
        return new String(r88Var.a, i, H);
    }
}

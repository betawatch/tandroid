// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ey9 extends o23 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, i18 i18Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(i18Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(i18Var.A() == 1);
        }
        if (i == 2) {
            return j(i18Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i(i18Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(i18Var.u()));
                i18Var.O(2);
                return date;
            }
            int E = i18Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable h = h(i18Var.A(), i18Var);
                if (h != null) {
                    arrayList.add(h);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String j = j(i18Var);
            int A = i18Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable h2 = h(A, i18Var);
            if (h2 != null) {
                hashMap.put(j, h2);
            }
        }
    }

    public static HashMap i(i18 i18Var) {
        int E = i18Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(i18Var);
            Serializable h = h(i18Var.A(), i18Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(i18 i18Var) {
        int H = i18Var.H();
        int i = i18Var.b;
        i18Var.O(H);
        return new String(i18Var.a, i, H);
    }
}

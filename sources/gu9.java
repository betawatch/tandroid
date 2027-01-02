// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gu9 extends i13 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable q(int i, r18 r18Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(r18Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(r18Var.A() == 1);
        }
        if (i == 2) {
            return s(r18Var);
        }
        if (i != 3) {
            if (i == 8) {
                return r(r18Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(r18Var.u()));
                r18Var.O(2);
                return date;
            }
            int E = r18Var.E();
            ArrayList arrayList = new ArrayList(E);
            for (int i2 = 0; i2 < E; i2++) {
                Serializable q = q(r18Var.A(), r18Var);
                if (q != null) {
                    arrayList.add(q);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String s = s(r18Var);
            int A = r18Var.A();
            if (A == 9) {
                return hashMap;
            }
            Serializable q2 = q(A, r18Var);
            if (q2 != null) {
                hashMap.put(s, q2);
            }
        }
    }

    public static HashMap r(r18 r18Var) {
        int E = r18Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String s = s(r18Var);
            Serializable q = q(r18Var.A(), r18Var);
            if (q != null) {
                hashMap.put(s, q);
            }
        }
        return hashMap;
    }

    public static String s(r18 r18Var) {
        int H = r18Var.H();
        int i = r18Var.b;
        r18Var.O(H);
        return new String(r18Var.a, i, H);
    }
}

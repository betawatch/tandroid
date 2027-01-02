// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class bu9 {
    public static final Class a;
    public static final rgf b;
    public static final rgf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        hy8 hy8Var = hy8.c;
        rgf rgfVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            hy8 hy8Var2 = hy8.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                rgfVar = (rgf) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = rgfVar;
        c = new rgf();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xs5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jk2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jk2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jk2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xs5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jk2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tj6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jk2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof xs5)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += jk2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
            sr2.t(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof tj6)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += jk2.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            sr2.t(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xs5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jk2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tj6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jk2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(rgf rgfVar, Object obj, Object obj2) {
        rgfVar.getClass();
        sv4 sv4Var = (sv4) obj;
        qgf qgfVar = sv4Var.unknownFields;
        qgf qgfVar2 = ((sv4) obj2).unknownFields;
        qgf qgfVar3 = qgf.f;
        if (!qgfVar3.equals(qgfVar2)) {
            if (qgfVar3.equals(qgfVar)) {
                int i = qgfVar.a + qgfVar2.a;
                int[] copyOf = Arrays.copyOf(qgfVar.b, i);
                System.arraycopy(qgfVar2.b, 0, copyOf, qgfVar.a, qgfVar2.a);
                Object[] copyOf2 = Arrays.copyOf(qgfVar.c, i);
                System.arraycopy(qgfVar2.c, 0, copyOf2, qgfVar.a, qgfVar2.a);
                qgfVar = new qgf(i, copyOf, copyOf2, true);
            } else {
                qgfVar.getClass();
                if (!qgfVar2.equals(qgfVar3)) {
                    if (!qgfVar.e) {
                        tag.b();
                        return;
                    }
                    int i2 = qgfVar.a + qgfVar2.a;
                    qgfVar.a(i2);
                    System.arraycopy(qgfVar2.b, 0, qgfVar.b, qgfVar.a, qgfVar2.a);
                    System.arraycopy(qgfVar2.c, 0, qgfVar.c, qgfVar.a, qgfVar2.a);
                    qgfVar.a = i2;
                }
            }
        }
        sv4Var.unknownFields = qgfVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof xn0) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof eq3) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof xs5) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jk2.i(((Integer) list.get(i4)).intValue());
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof xs5) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof tj6) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof gl4) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof xs5) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jk2.i(((Integer) list.get(i4)).intValue());
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof tj6) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jk2.i(((Long) list.get(i4)).longValue());
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof xs5) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof tj6) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof xs5) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                jk2Var.B(i, (intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += jk2.h((intValue2 << 1) ^ (intValue2 >> 31));
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            jk2Var.C((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof tj6) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                jk2Var.D(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += jk2.i((longValue2 << 1) ^ (longValue2 >> 63));
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            jk2Var.E((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof xs5) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jk2.h(((Integer) list.get(i4)).intValue());
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.C(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, yhg yhgVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jk2 jk2Var = (jk2) yhgVar.b;
        if (list instanceof tj6) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jk2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jk2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jk2.i(((Long) list.get(i4)).longValue());
        }
        jk2Var.C(i3);
        while (i2 < list.size()) {
            jk2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, gt5 gt5Var, Object obj2, rgf rgfVar) {
        return obj2;
    }
}

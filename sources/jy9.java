// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class jy9 {
    public static final Class a;
    public static final sgf b;
    public static final sgf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        q19 q19Var = q19.c;
        sgf sgfVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            q19 q19Var2 = q19.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                sgfVar = (sgf) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = sgfVar;
        c = new sgf();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof wu5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fl2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fl2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fl2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof wu5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fl2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xl6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fl2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof wu5)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += fl2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
            os2.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof xl6)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += fl2.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            os2.u(list);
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
        if (list instanceof wu5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fl2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xl6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fl2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(sgf sgfVar, Object obj, Object obj2) {
        sgfVar.getClass();
        mx4 mx4Var = (mx4) obj;
        rgf rgfVar = mx4Var.unknownFields;
        rgf rgfVar2 = ((mx4) obj2).unknownFields;
        rgf rgfVar3 = rgf.f;
        if (!rgfVar3.equals(rgfVar2)) {
            if (rgfVar3.equals(rgfVar)) {
                int i = rgfVar.a + rgfVar2.a;
                int[] copyOf = Arrays.copyOf(rgfVar.b, i);
                System.arraycopy(rgfVar2.b, 0, copyOf, rgfVar.a, rgfVar2.a);
                Object[] copyOf2 = Arrays.copyOf(rgfVar.c, i);
                System.arraycopy(rgfVar2.c, 0, copyOf2, rgfVar.a, rgfVar2.a);
                rgfVar = new rgf(i, copyOf, copyOf2, true);
            } else {
                rgfVar.getClass();
                if (!rgfVar2.equals(rgfVar3)) {
                    if (!rgfVar.e) {
                        scg.a();
                        return;
                    }
                    int i2 = rgfVar.a + rgfVar2.a;
                    rgfVar.a(i2);
                    System.arraycopy(rgfVar2.b, 0, rgfVar.b, rgfVar.a, rgfVar2.a);
                    System.arraycopy(rgfVar2.c, 0, rgfVar.c, rgfVar.a, rgfVar2.a);
                    rgfVar.a = i2;
                }
            }
        }
        mx4Var.unknownFields = rgfVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof ao0) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof or3) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof wu5) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fl2.i(((Integer) list.get(i4)).intValue());
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof wu5) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof xl6) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof an4) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof wu5) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fl2.i(((Integer) list.get(i4)).intValue());
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof xl6) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fl2.i(((Long) list.get(i4)).longValue());
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof wu5) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof xl6) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof wu5) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                fl2Var.B(i, (intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += fl2.h((intValue2 << 1) ^ (intValue2 >> 31));
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            fl2Var.C((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof xl6) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                fl2Var.D(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += fl2.i((longValue2 << 1) ^ (longValue2 >> 63));
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            fl2Var.E((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof wu5) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fl2.h(((Integer) list.get(i4)).intValue());
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.C(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, tm6 tm6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fl2 fl2Var = (fl2) tm6Var.b;
        if (list instanceof xl6) {
            v8f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fl2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        fl2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fl2.i(((Long) list.get(i4)).longValue());
        }
        fl2Var.C(i3);
        while (i2 < list.size()) {
            fl2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, fv5 fv5Var, Object obj2, sgf sgfVar) {
        return obj2;
    }
}

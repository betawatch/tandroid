// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class c5a {
    public static final Class a;
    public static final smc b;
    public static final smc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        q79 q79Var = q79.c;
        smc smcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            q79 q79Var2 = q79.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                smcVar = (smc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = smcVar;
        c = new smc();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof cy5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hn2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hn2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hn2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof cy5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hn2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof gp6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hn2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof cy5)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += hn2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
            xu2.t(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof gp6)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += hn2.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            xu2.t(list);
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
        if (list instanceof cy5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hn2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof gp6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hn2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(smc smcVar, Object obj, Object obj2) {
        smcVar.getClass();
        gz4 gz4Var = (gz4) obj;
        rmc rmcVar = gz4Var.unknownFields;
        rmc rmcVar2 = ((gz4) obj2).unknownFields;
        rmc rmcVar3 = rmc.f;
        if (!rmcVar3.equals(rmcVar2)) {
            if (rmcVar3.equals(rmcVar)) {
                int i = rmcVar.a + rmcVar2.a;
                int[] copyOf = Arrays.copyOf(rmcVar.b, i);
                System.arraycopy(rmcVar2.b, 0, copyOf, rmcVar.a, rmcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(rmcVar.c, i);
                System.arraycopy(rmcVar2.c, 0, copyOf2, rmcVar.a, rmcVar2.a);
                rmcVar = new rmc(i, copyOf, copyOf2, true);
            } else {
                rmcVar.getClass();
                if (!rmcVar2.equals(rmcVar3)) {
                    if (!rmcVar.e) {
                        hed.b();
                        return;
                    }
                    int i2 = rmcVar.a + rmcVar2.a;
                    rmcVar.a(i2);
                    System.arraycopy(rmcVar2.b, 0, rmcVar.b, rmcVar.a, rmcVar2.a);
                    System.arraycopy(rmcVar2.c, 0, rmcVar.c, rmcVar.a, rmcVar2.a);
                    rmcVar.a = i2;
                }
            }
        }
        gz4Var.unknownFields = rmcVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof nn0) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof rs3) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof cy5) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hn2.i(((Integer) list.get(i4)).intValue());
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof cy5) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof gp6) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof qo4) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof cy5) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hn2.i(((Integer) list.get(i4)).intValue());
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof gp6) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hn2.i(((Long) list.get(i4)).longValue());
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof cy5) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof gp6) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof cy5) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                hn2Var.B(i, (intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += hn2.h((intValue2 << 1) ^ (intValue2 >> 31));
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            hn2Var.C((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof gp6) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                hn2Var.D(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += hn2.i((longValue2 << 1) ^ (longValue2 >> 63));
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            hn2Var.E((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof cy5) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hn2.h(((Integer) list.get(i4)).intValue());
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.C(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, mnd mndVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hn2 hn2Var = (hn2) mndVar.b;
        if (list instanceof gp6) {
            gic.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hn2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hn2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hn2.i(((Long) list.get(i4)).longValue());
        }
        hn2Var.C(i3);
        while (i2 < list.size()) {
            hn2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, ly5 ly5Var, Object obj2, smc smcVar) {
        return obj2;
    }
}

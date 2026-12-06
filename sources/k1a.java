// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class k1a {
    public static final Class a;
    public static final phc b;
    public static final phc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        o39 o39Var = o39.c;
        phc phcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            o39 o39Var2 = o39.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                phcVar = (phc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = phcVar;
        c = new phc();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ov5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (sm2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (sm2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ov5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mm6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof ov5)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += sm2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
            gu2.t(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof mm6)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += sm2.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            gu2.t(list);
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
        if (list instanceof ov5) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mm6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(phc phcVar, Object obj, Object obj2) {
        phcVar.getClass();
        hy4 hy4Var = (hy4) obj;
        ohc ohcVar = hy4Var.unknownFields;
        ohc ohcVar2 = ((hy4) obj2).unknownFields;
        ohc ohcVar3 = ohc.f;
        if (!ohcVar3.equals(ohcVar2)) {
            if (ohcVar3.equals(ohcVar)) {
                int i = ohcVar.a + ohcVar2.a;
                int[] copyOf = Arrays.copyOf(ohcVar.b, i);
                System.arraycopy(ohcVar2.b, 0, copyOf, ohcVar.a, ohcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(ohcVar.c, i);
                System.arraycopy(ohcVar2.c, 0, copyOf2, ohcVar.a, ohcVar2.a);
                ohcVar = new ohc(i, copyOf, copyOf2, true);
            } else {
                ohcVar.getClass();
                if (!ohcVar2.equals(ohcVar3)) {
                    if (!ohcVar.e) {
                        i8d.b();
                        return;
                    }
                    int i2 = ohcVar.a + ohcVar2.a;
                    ohcVar.a(i2);
                    System.arraycopy(ohcVar2.b, 0, ohcVar.b, ohcVar.a, ohcVar2.a);
                    System.arraycopy(ohcVar2.c, 0, ohcVar.c, ohcVar.a, ohcVar2.a);
                    ohcVar.a = i2;
                }
            }
        }
        hy4Var.unknownFields = ohcVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof jn0) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof vr3) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof ov5) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += sm2.i(((Integer) list.get(i4)).intValue());
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof ov5) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof mm6) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof xn4) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof ov5) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += sm2.i(((Integer) list.get(i4)).intValue());
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof mm6) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += sm2.i(((Long) list.get(i4)).longValue());
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof ov5) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof mm6) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof ov5) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                sm2Var.B(i, (intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += sm2.h((intValue2 << 1) ^ (intValue2 >> 31));
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            sm2Var.C((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof mm6) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                sm2Var.D(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += sm2.i((longValue2 << 1) ^ (longValue2 >> 63));
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            sm2Var.E((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof ov5) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += sm2.h(((Integer) list.get(i4)).intValue());
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.C(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, bu9 bu9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        sm2 sm2Var = (sm2) bu9Var.b;
        if (list instanceof mm6) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                sm2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        sm2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += sm2.i(((Long) list.get(i4)).longValue());
        }
        sm2Var.C(i3);
        while (i2 < list.size()) {
            sm2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, xv5 xv5Var, Object obj2, phc phcVar) {
        return obj2;
    }
}

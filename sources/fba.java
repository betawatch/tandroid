// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fba {
    public static final Class a;
    public static final tce b;
    public static final tce c;

    static {
        Class<?> cls;
        Class<?> cls2;
        cd9 cd9Var = cd9.c;
        tce tceVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cd9 cd9Var2 = cd9.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                tceVar = (tce) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = tceVar;
        c = new tce();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof r36) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fp2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fp2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fp2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof r36) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fp2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zu6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fp2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof r36)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += fp2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
            rw2.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof zu6)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += fp2.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            rw2.u(list);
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
        if (list instanceof r36) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fp2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zu6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fp2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(tce tceVar, Object obj, Object obj2) {
        tceVar.getClass();
        b45 b45Var = (b45) obj;
        sce sceVar = b45Var.unknownFields;
        sce sceVar2 = ((b45) obj2).unknownFields;
        sce sceVar3 = sce.f;
        if (!sceVar3.equals(sceVar2)) {
            if (sceVar3.equals(sceVar)) {
                int i = sceVar.a + sceVar2.a;
                int[] copyOf = Arrays.copyOf(sceVar.b, i);
                System.arraycopy(sceVar2.b, 0, copyOf, sceVar.a, sceVar2.a);
                Object[] copyOf2 = Arrays.copyOf(sceVar.c, i);
                System.arraycopy(sceVar2.c, 0, copyOf2, sceVar.a, sceVar2.a);
                sceVar = new sce(i, copyOf, copyOf2, true);
            } else {
                sceVar.getClass();
                if (!sceVar2.equals(sceVar3)) {
                    if (!sceVar.e) {
                        j9f.a();
                        return;
                    }
                    int i2 = sceVar.a + sceVar2.a;
                    sceVar.a(i2);
                    System.arraycopy(sceVar2.b, 0, sceVar.b, sceVar.a, sceVar2.a);
                    System.arraycopy(sceVar2.c, 0, sceVar.c, sceVar.a, sceVar2.a);
                    sceVar.a = i2;
                }
            }
        }
        b45Var.unknownFields = sceVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof cp0) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof ew3) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof r36) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fp2.i(((Integer) list.get(i4)).intValue());
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof r36) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof zu6) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof it4) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof r36) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fp2.i(((Integer) list.get(i4)).intValue());
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof zu6) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fp2.i(((Long) list.get(i4)).longValue());
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof r36) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof zu6) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof r36) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                fp2Var.B(i, (intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += fp2.h((intValue2 << 1) ^ (intValue2 >> 31));
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            fp2Var.C((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof zu6) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                fp2Var.D(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += fp2.i((longValue2 << 1) ^ (longValue2 >> 63));
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            fp2Var.E((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof r36) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fp2.h(((Integer) list.get(i4)).intValue());
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.C(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, h3a h3aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fp2 fp2Var = (fp2) h3aVar.b;
        if (list instanceof zu6) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                fp2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        fp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fp2.i(((Long) list.get(i4)).longValue());
        }
        fp2Var.C(i3);
        while (i2 < list.size()) {
            fp2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, a46 a46Var, Object obj2, tce tceVar) {
        return obj2;
    }
}

// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class brf {
    public static final Class a;
    public static final krf b;
    public static final krf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        krf krfVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                krfVar = (krf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = krfVar;
        c = new krf();
    }

    public static void a(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                oofVar.j(i << 3);
                oofVar.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += oof.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            oofVar.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                oofVar.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += oof.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            oofVar.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                oofVar.j(i << 3);
                oofVar.j(intValue);
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += oof.o(((Integer) list.get(i4)).intValue());
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oofVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += oof.p(((Long) list.get(i4)).longValue());
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof dpf)) {
            int i2 = 0;
            while (i < size) {
                i2 += oof.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        dpf dpfVar = (dpf) list;
        int i3 = 0;
        while (i < size) {
            dpfVar.i(i);
            i3 += oof.m(dpfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (oof.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (oof.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof dpf)) {
            int i2 = 0;
            while (i < size) {
                i2 += oof.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        dpf dpfVar = (dpf) list;
        int i3 = 0;
        while (i < size) {
            dpfVar.i(i);
            i3 += oof.m(dpfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gqf)) {
            int i2 = 0;
            while (i < size) {
                i2 += oof.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        gqf gqfVar = (gqf) list;
        int i3 = 0;
        while (i < size) {
            gqfVar.i(i);
            i3 += oof.p(gqfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof dpf)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += oof.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        dpf dpfVar = (dpf) list;
        int i3 = 0;
        while (i < size) {
            dpfVar.i(i);
            int i4 = dpfVar.b[i];
            i3 += oof.o((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gqf)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += oof.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        gqf gqfVar = (gqf) list;
        int i3 = 0;
        while (i < size) {
            gqfVar.i(i);
            long j = gqfVar.b[i];
            i3 += oof.p((j << 1) ^ (j >> 63));
            i++;
        }
        return i3;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof dpf)) {
            int i2 = 0;
            while (i < size) {
                i2 += oof.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        dpf dpfVar = (dpf) list;
        int i3 = 0;
        while (i < size) {
            dpfVar.i(i);
            i3 += oof.o(dpfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gqf)) {
            int i2 = 0;
            while (i < size) {
                i2 += oof.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        gqf gqfVar = (gqf) list;
        int i3 = 0;
        while (i < size) {
            gqfVar.i(i);
            i3 += oof.p(gqfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(krf krfVar, Object obj, Object obj2) {
        krfVar.getClass();
        cpf cpfVar = (cpf) obj;
        jrf jrfVar = cpfVar.zzc;
        jrf jrfVar2 = ((cpf) obj2).zzc;
        jrf jrfVar3 = jrf.e;
        if (!jrfVar3.equals(jrfVar2)) {
            if (jrfVar3.equals(jrfVar)) {
                jrfVar.getClass();
                jrfVar2.getClass();
                int[] copyOf = Arrays.copyOf(jrfVar.a, 0);
                System.arraycopy(jrfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(jrfVar.b, 0);
                System.arraycopy(jrfVar2.b, 0, copyOf2, 0, 0);
                jrfVar = new jrf(copyOf, copyOf2, true);
            } else {
                jrfVar.getClass();
                if (!jrfVar2.equals(jrfVar3)) {
                    if (!jrfVar.d) {
                        s5d.b();
                        return;
                    } else {
                        System.arraycopy(jrfVar2.a, 0, jrfVar.a, 0, 0);
                        System.arraycopy(jrfVar2.b, 0, jrfVar.b, 0, 0);
                    }
                }
            }
        }
        cpfVar.zzc = jrfVar;
    }

    public static void p(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                oofVar.j(i << 3);
                oofVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oofVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                oofVar.j(i << 3);
                if (intValue >= 0) {
                    oofVar.j(intValue);
                } else {
                    oofVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += oof.m(((Integer) list.get(i4)).intValue());
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                oofVar.j(intValue2);
            } else {
                oofVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oofVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oofVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oofVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                oofVar.j(i << 3);
                if (intValue >= 0) {
                    oofVar.j(intValue);
                } else {
                    oofVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += oof.m(((Integer) list.get(i4)).intValue());
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                oofVar.j(intValue2);
            } else {
                oofVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oofVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += oof.p(((Long) list.get(i4)).longValue());
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oofVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, jge jgeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oof oofVar = (oof) jgeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oofVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        oofVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        oofVar.j(i3);
        while (i2 < list.size()) {
            oofVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

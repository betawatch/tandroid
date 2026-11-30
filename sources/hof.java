// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class hof {
    public static final Class a;
    public static final qof b;
    public static final qof c;

    static {
        Class<?> cls;
        Class<?> cls2;
        qof qofVar = null;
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
                qofVar = (qof) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = qofVar;
        c = new qof();
    }

    public static void a(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ulfVar.j(i << 3);
                ulfVar.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += ulf.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            ulfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                ulfVar.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += ulf.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            ulfVar.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ulfVar.j(i << 3);
                ulfVar.j(intValue);
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ulf.o(((Integer) list.get(i4)).intValue());
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ulfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ulf.p(((Long) list.get(i4)).longValue());
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.l(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof jmf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ulf.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        jmf jmfVar = (jmf) list;
        int i3 = 0;
        while (i < size) {
            jmfVar.i(i);
            i3 += ulf.m(jmfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ulf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ulf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof jmf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ulf.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        jmf jmfVar = (jmf) list;
        int i3 = 0;
        while (i < size) {
            jmfVar.i(i);
            i3 += ulf.m(jmfVar.b[i]);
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
        if (!(list instanceof mnf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ulf.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        mnf mnfVar = (mnf) list;
        int i3 = 0;
        while (i < size) {
            mnfVar.i(i);
            i3 += ulf.p(mnfVar.b[i]);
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
        if (!(list instanceof jmf)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += ulf.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        jmf jmfVar = (jmf) list;
        int i3 = 0;
        while (i < size) {
            jmfVar.i(i);
            int i4 = jmfVar.b[i];
            i3 += ulf.o((i4 << 1) ^ (i4 >> 31));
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
        if (!(list instanceof mnf)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += ulf.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        mnf mnfVar = (mnf) list;
        int i3 = 0;
        while (i < size) {
            mnfVar.i(i);
            long j = mnfVar.b[i];
            i3 += ulf.p((j << 1) ^ (j >> 63));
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
        if (!(list instanceof jmf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ulf.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        jmf jmfVar = (jmf) list;
        int i3 = 0;
        while (i < size) {
            jmfVar.i(i);
            i3 += ulf.o(jmfVar.b[i]);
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
        if (!(list instanceof mnf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ulf.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        mnf mnfVar = (mnf) list;
        int i3 = 0;
        while (i < size) {
            mnfVar.i(i);
            i3 += ulf.p(mnfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(qof qofVar, Object obj, Object obj2) {
        qofVar.getClass();
        imf imfVar = (imf) obj;
        pof pofVar = imfVar.zzc;
        pof pofVar2 = ((imf) obj2).zzc;
        pof pofVar3 = pof.e;
        if (!pofVar3.equals(pofVar2)) {
            if (pofVar3.equals(pofVar)) {
                pofVar.getClass();
                pofVar2.getClass();
                int[] copyOf = Arrays.copyOf(pofVar.a, 0);
                System.arraycopy(pofVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(pofVar.b, 0);
                System.arraycopy(pofVar2.b, 0, copyOf2, 0, 0);
                pofVar = new pof(copyOf, copyOf2, true);
            } else {
                pofVar.getClass();
                if (!pofVar2.equals(pofVar3)) {
                    if (!pofVar.d) {
                        m6d.a();
                        return;
                    } else {
                        System.arraycopy(pofVar2.a, 0, pofVar.a, 0, 0);
                        System.arraycopy(pofVar2.b, 0, pofVar.b, 0, 0);
                    }
                }
            }
        }
        imfVar.zzc = pofVar;
    }

    public static void p(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                ulfVar.j(i << 3);
                ulfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ulfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ulfVar.j(i << 3);
                if (intValue >= 0) {
                    ulfVar.j(intValue);
                } else {
                    ulfVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ulf.m(((Integer) list.get(i4)).intValue());
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                ulfVar.j(intValue2);
            } else {
                ulfVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ulfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ulfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ulfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ulfVar.j(i << 3);
                if (intValue >= 0) {
                    ulfVar.j(intValue);
                } else {
                    ulfVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ulf.m(((Integer) list.get(i4)).intValue());
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                ulfVar.j(intValue2);
            } else {
                ulfVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ulfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ulf.p(((Long) list.get(i4)).longValue());
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ulfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ulf ulfVar = (ulf) ltdVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ulfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ulfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ulfVar.j(i3);
        while (i2 < list.size()) {
            ulfVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

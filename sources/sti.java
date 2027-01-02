// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sti {
    public static final Class a;
    public static final bui b;
    public static final bui c;

    static {
        Class<?> cls;
        Class<?> cls2;
        bui buiVar = null;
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
                buiVar = (bui) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = buiVar;
        c = new bui();
    }

    public static void a(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                friVar.j(i << 3);
                friVar.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += fri.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            friVar.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                friVar.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += fri.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            friVar.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                friVar.j(i << 3);
                friVar.j(intValue);
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fri.o(((Integer) list.get(i4)).intValue());
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                friVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fri.p(((Long) list.get(i4)).longValue());
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.l(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof uri)) {
            int i2 = 0;
            while (i < size) {
                i2 += fri.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        uri uriVar = (uri) list;
        int i3 = 0;
        while (i < size) {
            uriVar.g(i);
            i3 += fri.m(uriVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fri.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fri.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof uri)) {
            int i2 = 0;
            while (i < size) {
                i2 += fri.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        uri uriVar = (uri) list;
        int i3 = 0;
        while (i < size) {
            uriVar.g(i);
            i3 += fri.m(uriVar.b[i]);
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
        if (!(list instanceof xsi)) {
            int i2 = 0;
            while (i < size) {
                i2 += fri.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        xsi xsiVar = (xsi) list;
        int i3 = 0;
        while (i < size) {
            xsiVar.g(i);
            i3 += fri.p(xsiVar.b[i]);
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
        if (!(list instanceof uri)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += fri.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        uri uriVar = (uri) list;
        int i3 = 0;
        while (i < size) {
            uriVar.g(i);
            int i4 = uriVar.b[i];
            i3 += fri.o((i4 << 1) ^ (i4 >> 31));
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
        if (!(list instanceof xsi)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += fri.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        xsi xsiVar = (xsi) list;
        int i3 = 0;
        while (i < size) {
            xsiVar.g(i);
            long j = xsiVar.b[i];
            i3 += fri.p((j << 1) ^ (j >> 63));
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
        if (!(list instanceof uri)) {
            int i2 = 0;
            while (i < size) {
                i2 += fri.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        uri uriVar = (uri) list;
        int i3 = 0;
        while (i < size) {
            uriVar.g(i);
            i3 += fri.o(uriVar.b[i]);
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
        if (!(list instanceof xsi)) {
            int i2 = 0;
            while (i < size) {
                i2 += fri.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        xsi xsiVar = (xsi) list;
        int i3 = 0;
        while (i < size) {
            xsiVar.g(i);
            i3 += fri.p(xsiVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(bui buiVar, Object obj, Object obj2) {
        buiVar.getClass();
        tri triVar = (tri) obj;
        aui auiVar = triVar.zzc;
        aui auiVar2 = ((tri) obj2).zzc;
        aui auiVar3 = aui.e;
        if (!auiVar3.equals(auiVar2)) {
            if (auiVar3.equals(auiVar)) {
                auiVar.getClass();
                auiVar2.getClass();
                int[] copyOf = Arrays.copyOf(auiVar.a, 0);
                System.arraycopy(auiVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(auiVar.b, 0);
                System.arraycopy(auiVar2.b, 0, copyOf2, 0, 0);
                auiVar = new aui(copyOf, copyOf2, true);
            } else {
                auiVar.getClass();
                if (!auiVar2.equals(auiVar3)) {
                    if (!auiVar.d) {
                        tag.b();
                        return;
                    } else {
                        System.arraycopy(auiVar2.a, 0, auiVar.a, 0, 0);
                        System.arraycopy(auiVar2.b, 0, auiVar.b, 0, 0);
                    }
                }
            }
        }
        triVar.zzc = auiVar;
    }

    public static void p(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                friVar.j(i << 3);
                friVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                friVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                friVar.j(i << 3);
                if (intValue >= 0) {
                    friVar.j(intValue);
                } else {
                    friVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fri.m(((Integer) list.get(i4)).intValue());
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                friVar.j(intValue2);
            } else {
                friVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                friVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                friVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                friVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                friVar.j(i << 3);
                if (intValue >= 0) {
                    friVar.j(intValue);
                } else {
                    friVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fri.m(((Integer) list.get(i4)).intValue());
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                friVar.j(intValue2);
            } else {
                friVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                friVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += fri.p(((Long) list.get(i4)).longValue());
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                friVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fri friVar = (fri) pqfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                friVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        friVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        friVar.j(i3);
        while (i2 < list.size()) {
            friVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class awf {
    public static final Class a;
    public static final jwf b;
    public static final jwf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        jwf jwfVar = null;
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
                jwfVar = (jwf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = jwfVar;
        c = new jwf();
    }

    public static void a(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ntfVar.j(i << 3);
                ntfVar.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += ntf.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            ntfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                ntfVar.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += ntf.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            ntfVar.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ntfVar.j(i << 3);
                ntfVar.j(intValue);
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ntf.o(((Integer) list.get(i4)).intValue());
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ntfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ntf.p(((Long) list.get(i4)).longValue());
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.l(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof cuf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ntf.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cuf cufVar = (cuf) list;
        int i3 = 0;
        while (i < size) {
            cufVar.i(i);
            i3 += ntf.m(cufVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ntf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ntf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cuf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ntf.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cuf cufVar = (cuf) list;
        int i3 = 0;
        while (i < size) {
            cufVar.i(i);
            i3 += ntf.m(cufVar.b[i]);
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
        if (!(list instanceof fvf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ntf.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        fvf fvfVar = (fvf) list;
        int i3 = 0;
        while (i < size) {
            fvfVar.i(i);
            i3 += ntf.p(fvfVar.b[i]);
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
        if (!(list instanceof cuf)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += ntf.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        cuf cufVar = (cuf) list;
        int i3 = 0;
        while (i < size) {
            cufVar.i(i);
            int i4 = cufVar.b[i];
            i3 += ntf.o((i4 << 1) ^ (i4 >> 31));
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
        if (!(list instanceof fvf)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += ntf.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        fvf fvfVar = (fvf) list;
        int i3 = 0;
        while (i < size) {
            fvfVar.i(i);
            long j = fvfVar.b[i];
            i3 += ntf.p((j << 1) ^ (j >> 63));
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
        if (!(list instanceof cuf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ntf.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cuf cufVar = (cuf) list;
        int i3 = 0;
        while (i < size) {
            cufVar.i(i);
            i3 += ntf.o(cufVar.b[i]);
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
        if (!(list instanceof fvf)) {
            int i2 = 0;
            while (i < size) {
                i2 += ntf.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        fvf fvfVar = (fvf) list;
        int i3 = 0;
        while (i < size) {
            fvfVar.i(i);
            i3 += ntf.p(fvfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(jwf jwfVar, Object obj, Object obj2) {
        jwfVar.getClass();
        buf bufVar = (buf) obj;
        iwf iwfVar = bufVar.zzc;
        iwf iwfVar2 = ((buf) obj2).zzc;
        iwf iwfVar3 = iwf.e;
        if (!iwfVar3.equals(iwfVar2)) {
            if (iwfVar3.equals(iwfVar)) {
                iwfVar.getClass();
                iwfVar2.getClass();
                int[] copyOf = Arrays.copyOf(iwfVar.a, 0);
                System.arraycopy(iwfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(iwfVar.b, 0);
                System.arraycopy(iwfVar2.b, 0, copyOf2, 0, 0);
                iwfVar = new iwf(copyOf, copyOf2, true);
            } else {
                iwfVar.getClass();
                if (!iwfVar2.equals(iwfVar3)) {
                    if (!iwfVar.d) {
                        oad.b();
                        return;
                    } else {
                        System.arraycopy(iwfVar2.a, 0, iwfVar.a, 0, 0);
                        System.arraycopy(iwfVar2.b, 0, iwfVar.b, 0, 0);
                    }
                }
            }
        }
        bufVar.zzc = iwfVar;
    }

    public static void p(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                ntfVar.j(i << 3);
                ntfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ntfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ntfVar.j(i << 3);
                if (intValue >= 0) {
                    ntfVar.j(intValue);
                } else {
                    ntfVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ntf.m(((Integer) list.get(i4)).intValue());
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                ntfVar.j(intValue2);
            } else {
                ntfVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ntfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ntfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ntfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ntfVar.j(i << 3);
                if (intValue >= 0) {
                    ntfVar.j(intValue);
                } else {
                    ntfVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ntf.m(((Integer) list.get(i4)).intValue());
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                ntfVar.j(intValue2);
            } else {
                ntfVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ntfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ntf.p(((Long) list.get(i4)).longValue());
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ntfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, hle hleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ntf ntfVar = (ntf) hleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ntfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ntfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ntfVar.j(i3);
        while (i2 < list.size()) {
            ntfVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

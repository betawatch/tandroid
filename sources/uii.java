// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class uii {
    public static final Class a;
    public static final dji b;
    public static final dji c;

    static {
        Class<?> cls;
        Class<?> cls2;
        dji djiVar = null;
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
                djiVar = (dji) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = djiVar;
        c = new dji();
    }

    public static void a(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                hgiVar.j(i << 3);
                hgiVar.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += hgi.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            hgiVar.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                hgiVar.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += hgi.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            hgiVar.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                hgiVar.j(i << 3);
                hgiVar.j(intValue);
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hgi.o(((Integer) list.get(i4)).intValue());
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hgiVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hgi.p(((Long) list.get(i4)).longValue());
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.l(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof wgi)) {
            int i2 = 0;
            while (i < size) {
                i2 += hgi.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wgi wgiVar = (wgi) list;
        int i3 = 0;
        while (i < size) {
            wgiVar.g(i);
            i3 += hgi.m(wgiVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hgi.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hgi.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wgi)) {
            int i2 = 0;
            while (i < size) {
                i2 += hgi.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wgi wgiVar = (wgi) list;
        int i3 = 0;
        while (i < size) {
            wgiVar.g(i);
            i3 += hgi.m(wgiVar.b[i]);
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
        if (!(list instanceof zhi)) {
            int i2 = 0;
            while (i < size) {
                i2 += hgi.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        zhi zhiVar = (zhi) list;
        int i3 = 0;
        while (i < size) {
            zhiVar.g(i);
            i3 += hgi.p(zhiVar.b[i]);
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
        if (!(list instanceof wgi)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += hgi.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        wgi wgiVar = (wgi) list;
        int i3 = 0;
        while (i < size) {
            wgiVar.g(i);
            int i4 = wgiVar.b[i];
            i3 += hgi.o((i4 << 1) ^ (i4 >> 31));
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
        if (!(list instanceof zhi)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += hgi.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        zhi zhiVar = (zhi) list;
        int i3 = 0;
        while (i < size) {
            zhiVar.g(i);
            long j = zhiVar.b[i];
            i3 += hgi.p((j << 1) ^ (j >> 63));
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
        if (!(list instanceof wgi)) {
            int i2 = 0;
            while (i < size) {
                i2 += hgi.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wgi wgiVar = (wgi) list;
        int i3 = 0;
        while (i < size) {
            wgiVar.g(i);
            i3 += hgi.o(wgiVar.b[i]);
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
        if (!(list instanceof zhi)) {
            int i2 = 0;
            while (i < size) {
                i2 += hgi.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        zhi zhiVar = (zhi) list;
        int i3 = 0;
        while (i < size) {
            zhiVar.g(i);
            i3 += hgi.p(zhiVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(dji djiVar, Object obj, Object obj2) {
        djiVar.getClass();
        vgi vgiVar = (vgi) obj;
        cji cjiVar = vgiVar.zzc;
        cji cjiVar2 = ((vgi) obj2).zzc;
        cji cjiVar3 = cji.e;
        if (!cjiVar3.equals(cjiVar2)) {
            if (cjiVar3.equals(cjiVar)) {
                cjiVar.getClass();
                cjiVar2.getClass();
                int[] copyOf = Arrays.copyOf(cjiVar.a, 0);
                System.arraycopy(cjiVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(cjiVar.b, 0);
                System.arraycopy(cjiVar2.b, 0, copyOf2, 0, 0);
                cjiVar = new cji(copyOf, copyOf2, true);
            } else {
                cjiVar.getClass();
                if (!cjiVar2.equals(cjiVar3)) {
                    if (!cjiVar.d) {
                        i1g.a();
                        return;
                    } else {
                        System.arraycopy(cjiVar2.a, 0, cjiVar.a, 0, 0);
                        System.arraycopy(cjiVar2.b, 0, cjiVar.b, 0, 0);
                    }
                }
            }
        }
        vgiVar.zzc = cjiVar;
    }

    public static void p(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                hgiVar.j(i << 3);
                hgiVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hgiVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                hgiVar.j(i << 3);
                if (intValue >= 0) {
                    hgiVar.j(intValue);
                } else {
                    hgiVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hgi.m(((Integer) list.get(i4)).intValue());
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                hgiVar.j(intValue2);
            } else {
                hgiVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hgiVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hgiVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hgiVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                hgiVar.j(i << 3);
                if (intValue >= 0) {
                    hgiVar.j(intValue);
                } else {
                    hgiVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hgi.m(((Integer) list.get(i4)).intValue());
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                hgiVar.j(intValue2);
            } else {
                hgiVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hgiVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += hgi.p(((Long) list.get(i4)).longValue());
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hgiVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hgi hgiVar = (hgi) vrfVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hgiVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hgiVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        hgiVar.j(i3);
        while (i2 < list.size()) {
            hgiVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

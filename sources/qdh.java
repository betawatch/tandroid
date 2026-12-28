// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class qdh {
    public static final mhf a;

    static {
        kch kchVar = kch.c;
        a = new mhf();
    }

    public static void a(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        int i2 = 0;
        if (!(list instanceof l4h)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    gygVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            gygVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += gyg.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            gygVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                gygVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        l4h l4hVar = (l4h) list;
        if (!z) {
            while (i2 < l4hVar.c) {
                int g = l4hVar.g(i2);
                gygVar.n(i, (g << 1) ^ (g >> 31));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < l4hVar.c; i6++) {
            int g2 = l4hVar.g(i6);
            i5 += gyg.b((g2 << 1) ^ (g2 >> 31));
        }
        gygVar.o(i5);
        while (i2 < l4hVar.c) {
            int g3 = l4hVar.g(i2);
            gygVar.o((g3 << 1) ^ (g3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        if (list instanceof p8h) {
            wte.g();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                gygVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += gyg.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        gygVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            gygVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        int i2 = 0;
        if (!(list instanceof l4h)) {
            if (!z) {
                while (i2 < list.size()) {
                    gygVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gygVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += gyg.b(((Integer) list.get(i4)).intValue());
            }
            gygVar.o(i3);
            while (i2 < list.size()) {
                gygVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        l4h l4hVar = (l4h) list;
        if (!z) {
            while (i2 < l4hVar.c) {
                gygVar.n(i, l4hVar.g(i2));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < l4hVar.c; i6++) {
            i5 += gyg.b(l4hVar.g(i6));
        }
        gygVar.o(i5);
        while (i2 < l4hVar.c) {
            gygVar.o(l4hVar.g(i2));
            i2++;
        }
    }

    public static void d(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        if (list instanceof p8h) {
            wte.g();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gygVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gyg.c(((Long) list.get(i4)).longValue());
        }
        gygVar.o(i3);
        while (i2 < list.size()) {
            gygVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof l4h)) {
            int i2 = 0;
            while (i < size) {
                i2 += gyg.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        l4h l4hVar = (l4h) list;
        int i3 = 0;
        while (i < size) {
            i3 += gyg.c(l4hVar.g(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (gyg.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (gyg.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l4h)) {
            int i2 = 0;
            while (i < size) {
                i2 += gyg.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        l4h l4hVar = (l4h) list;
        int i3 = 0;
        while (i < size) {
            i3 += gyg.c(l4hVar.g(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof p8h) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gyg.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l4h)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += gyg.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        l4h l4hVar = (l4h) list;
        int i3 = 0;
        while (i < size) {
            int g = l4hVar.g(i);
            i3 += gyg.b((g << 1) ^ (g >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof p8h) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += gyg.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l4h)) {
            int i2 = 0;
            while (i < size) {
                i2 += gyg.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        l4h l4hVar = (l4h) list;
        int i3 = 0;
        while (i < size) {
            i3 += gyg.b(l4hVar.g(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof p8h) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gyg.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        g4h g4hVar = (g4h) obj;
        jgh jghVar = g4hVar.zzc;
        jgh jghVar2 = ((g4h) obj2).zzc;
        jgh jghVar3 = jgh.f;
        if (!jghVar3.equals(jghVar2)) {
            if (jghVar3.equals(jghVar)) {
                int i = jghVar.a + jghVar2.a;
                int[] copyOf = Arrays.copyOf(jghVar.b, i);
                System.arraycopy(jghVar2.b, 0, copyOf, jghVar.a, jghVar2.a);
                Object[] copyOf2 = Arrays.copyOf(jghVar.c, i);
                System.arraycopy(jghVar2.c, 0, copyOf2, jghVar.a, jghVar2.a);
                jghVar = new jgh(i, copyOf, copyOf2, true);
            } else {
                jghVar.getClass();
                if (!jghVar2.equals(jghVar3)) {
                    if (!jghVar.e) {
                        i1g.a();
                        return;
                    }
                    int i2 = jghVar.a + jghVar2.a;
                    jghVar.e(i2);
                    System.arraycopy(jghVar2.b, 0, jghVar.b, jghVar.a, jghVar2.a);
                    System.arraycopy(jghVar2.c, 0, jghVar.c, jghVar.a, jghVar2.a);
                    jghVar.a = i2;
                }
            }
        }
        g4hVar.zzc = jghVar;
    }

    public static void p(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        int i2 = gygVar.c;
        byte[] bArr = gygVar.b;
        if (list instanceof xug) {
            wte.g();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                gygVar.o(i << 3);
                int i4 = gygVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    gygVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new qm2(i5, i2, 1, e);
                }
            }
            return;
        }
        gygVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        gygVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = gygVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                gygVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new qm2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        if (list instanceof dzg) {
            wte.g();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gygVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        gygVar.o(i3);
        while (i2 < list.size()) {
            gygVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        int i2 = 0;
        if (!(list instanceof l4h)) {
            if (!z) {
                while (i2 < list.size()) {
                    gygVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gygVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += gyg.c(((Integer) list.get(i4)).intValue());
            }
            gygVar.o(i3);
            while (i2 < list.size()) {
                gygVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        l4h l4hVar = (l4h) list;
        if (!z) {
            while (i2 < l4hVar.c) {
                gygVar.j(i, l4hVar.g(i2));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < l4hVar.c; i6++) {
            i5 += gyg.c(l4hVar.g(i6));
        }
        gygVar.o(i5);
        while (i2 < l4hVar.c) {
            gygVar.k(l4hVar.g(i2));
            i2++;
        }
    }

    public static void s(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        int i2 = 0;
        if (!(list instanceof l4h)) {
            if (!z) {
                while (i2 < list.size()) {
                    gygVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gygVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            gygVar.o(i3);
            while (i2 < list.size()) {
                gygVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        l4h l4hVar = (l4h) list;
        if (!z) {
            while (i2 < l4hVar.c) {
                gygVar.f(i, l4hVar.g(i2));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < l4hVar.c; i6++) {
            l4hVar.g(i6);
            i5 += 4;
        }
        gygVar.o(i5);
        while (i2 < l4hVar.c) {
            gygVar.g(l4hVar.g(i2));
            i2++;
        }
    }

    public static void t(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        if (list instanceof p8h) {
            wte.g();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gygVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        gygVar.o(i3);
        while (i2 < list.size()) {
            gygVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        if (list instanceof o1h) {
            wte.g();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gygVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        gygVar.o(i3);
        while (i2 < list.size()) {
            gygVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        int i2 = 0;
        if (!(list instanceof l4h)) {
            if (!z) {
                while (i2 < list.size()) {
                    gygVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gygVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += gyg.c(((Integer) list.get(i4)).intValue());
            }
            gygVar.o(i3);
            while (i2 < list.size()) {
                gygVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        l4h l4hVar = (l4h) list;
        if (!z) {
            while (i2 < l4hVar.c) {
                gygVar.j(i, l4hVar.g(i2));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < l4hVar.c; i6++) {
            i5 += gyg.c(l4hVar.g(i6));
        }
        gygVar.o(i5);
        while (i2 < l4hVar.c) {
            gygVar.k(l4hVar.g(i2));
            i2++;
        }
    }

    public static void w(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        if (list instanceof p8h) {
            wte.g();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gygVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gyg.c(((Long) list.get(i4)).longValue());
        }
        gygVar.o(i3);
        while (i2 < list.size()) {
            gygVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        int i2 = 0;
        if (!(list instanceof l4h)) {
            if (!z) {
                while (i2 < list.size()) {
                    gygVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            gygVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            gygVar.o(i3);
            while (i2 < list.size()) {
                gygVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        l4h l4hVar = (l4h) list;
        if (!z) {
            while (i2 < l4hVar.c) {
                gygVar.f(i, l4hVar.g(i2));
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < l4hVar.c; i6++) {
            l4hVar.g(i6);
            i5 += 4;
        }
        gygVar.o(i5);
        while (i2 < l4hVar.c) {
            gygVar.g(l4hVar.g(i2));
            i2++;
        }
    }

    public static void y(int i, List list, vrf vrfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gyg gygVar = (gyg) vrfVar.b;
        if (list instanceof p8h) {
            wte.g();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gygVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gygVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        gygVar.o(i3);
        while (i2 < list.size()) {
            gygVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

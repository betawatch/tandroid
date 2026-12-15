// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class hre {
    public static final tld a;

    static {
        bqe bqeVar = bqe.c;
        a = new tld();
    }

    public static void a(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        int i2 = 0;
        if (!(list instanceof aie)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    vbeVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            vbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += vbe.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            vbeVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                vbeVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        aie aieVar = (aie) list;
        if (!z) {
            while (i2 < aieVar.c) {
                int i5 = aieVar.i(i2);
                vbeVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < aieVar.c; i7++) {
            int i8 = aieVar.i(i7);
            i6 += vbe.b((i8 << 1) ^ (i8 >> 31));
        }
        vbeVar.o(i6);
        while (i2 < aieVar.c) {
            int i9 = aieVar.i(i2);
            vbeVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        if (list instanceof fme) {
            pfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                vbeVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += vbe.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        vbeVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            vbeVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        int i2 = 0;
        if (!(list instanceof aie)) {
            if (!z) {
                while (i2 < list.size()) {
                    vbeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += vbe.b(((Integer) list.get(i4)).intValue());
            }
            vbeVar.o(i3);
            while (i2 < list.size()) {
                vbeVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        aie aieVar = (aie) list;
        if (!z) {
            while (i2 < aieVar.c) {
                vbeVar.n(i, aieVar.i(i2));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < aieVar.c; i6++) {
            i5 += vbe.b(aieVar.i(i6));
        }
        vbeVar.o(i5);
        while (i2 < aieVar.c) {
            vbeVar.o(aieVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        if (list instanceof fme) {
            pfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vbeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += vbe.c(((Long) list.get(i4)).longValue());
        }
        vbeVar.o(i3);
        while (i2 < list.size()) {
            vbeVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof aie)) {
            int i2 = 0;
            while (i < size) {
                i2 += vbe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        aie aieVar = (aie) list;
        int i3 = 0;
        while (i < size) {
            i3 += vbe.c(aieVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (vbe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (vbe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aie)) {
            int i2 = 0;
            while (i < size) {
                i2 += vbe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        aie aieVar = (aie) list;
        int i3 = 0;
        while (i < size) {
            i3 += vbe.c(aieVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += vbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aie)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += vbe.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        aie aieVar = (aie) list;
        int i3 = 0;
        while (i < size) {
            int i4 = aieVar.i(i);
            i3 += vbe.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += vbe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aie)) {
            int i2 = 0;
            while (i < size) {
                i2 += vbe.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        aie aieVar = (aie) list;
        int i3 = 0;
        while (i < size) {
            i3 += vbe.b(aieVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += vbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        vhe vheVar = (vhe) obj;
        aue aueVar = vheVar.zzc;
        aue aueVar2 = ((vhe) obj2).zzc;
        aue aueVar3 = aue.f;
        if (!aueVar3.equals(aueVar2)) {
            if (aueVar3.equals(aueVar)) {
                int i = aueVar.a + aueVar2.a;
                int[] copyOf = Arrays.copyOf(aueVar.b, i);
                System.arraycopy(aueVar2.b, 0, copyOf, aueVar.a, aueVar2.a);
                Object[] copyOf2 = Arrays.copyOf(aueVar.c, i);
                System.arraycopy(aueVar2.c, 0, copyOf2, aueVar.a, aueVar2.a);
                aueVar = new aue(i, copyOf, copyOf2, true);
            } else {
                aueVar.getClass();
                if (!aueVar2.equals(aueVar3)) {
                    if (!aueVar.e) {
                        zad.b();
                        return;
                    }
                    int i2 = aueVar.a + aueVar2.a;
                    aueVar.e(i2);
                    System.arraycopy(aueVar2.b, 0, aueVar.b, aueVar.a, aueVar2.a);
                    System.arraycopy(aueVar2.c, 0, aueVar.c, aueVar.a, aueVar2.a);
                    aueVar.a = i2;
                }
            }
        }
        vheVar.zzc = aueVar;
    }

    public static void p(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        int i2 = vbeVar.c;
        byte[] bArr = vbeVar.b;
        if (list instanceof m8e) {
            pfc.e();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                vbeVar.o(i << 3);
                int i4 = vbeVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    vbeVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new in2(i5, i2, 1, e);
                }
            }
            return;
        }
        vbeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        vbeVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = vbeVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                vbeVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new in2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        if (list instanceof sce) {
            pfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vbeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        vbeVar.o(i3);
        while (i2 < list.size()) {
            vbeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        int i2 = 0;
        if (!(list instanceof aie)) {
            if (!z) {
                while (i2 < list.size()) {
                    vbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += vbe.c(((Integer) list.get(i4)).intValue());
            }
            vbeVar.o(i3);
            while (i2 < list.size()) {
                vbeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        aie aieVar = (aie) list;
        if (!z) {
            while (i2 < aieVar.c) {
                vbeVar.j(i, aieVar.i(i2));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < aieVar.c; i6++) {
            i5 += vbe.c(aieVar.i(i6));
        }
        vbeVar.o(i5);
        while (i2 < aieVar.c) {
            vbeVar.k(aieVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        int i2 = 0;
        if (!(list instanceof aie)) {
            if (!z) {
                while (i2 < list.size()) {
                    vbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            vbeVar.o(i3);
            while (i2 < list.size()) {
                vbeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        aie aieVar = (aie) list;
        if (!z) {
            while (i2 < aieVar.c) {
                vbeVar.f(i, aieVar.i(i2));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < aieVar.c; i6++) {
            aieVar.i(i6);
            i5 += 4;
        }
        vbeVar.o(i5);
        while (i2 < aieVar.c) {
            vbeVar.g(aieVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        if (list instanceof fme) {
            pfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vbeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        vbeVar.o(i3);
        while (i2 < list.size()) {
            vbeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        if (list instanceof dfe) {
            pfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vbeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        vbeVar.o(i3);
        while (i2 < list.size()) {
            vbeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        int i2 = 0;
        if (!(list instanceof aie)) {
            if (!z) {
                while (i2 < list.size()) {
                    vbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += vbe.c(((Integer) list.get(i4)).intValue());
            }
            vbeVar.o(i3);
            while (i2 < list.size()) {
                vbeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        aie aieVar = (aie) list;
        if (!z) {
            while (i2 < aieVar.c) {
                vbeVar.j(i, aieVar.i(i2));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < aieVar.c; i6++) {
            i5 += vbe.c(aieVar.i(i6));
        }
        vbeVar.o(i5);
        while (i2 < aieVar.c) {
            vbeVar.k(aieVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        if (list instanceof fme) {
            pfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vbeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += vbe.c(((Long) list.get(i4)).longValue());
        }
        vbeVar.o(i3);
        while (i2 < list.size()) {
            vbeVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        int i2 = 0;
        if (!(list instanceof aie)) {
            if (!z) {
                while (i2 < list.size()) {
                    vbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            vbeVar.o(i3);
            while (i2 < list.size()) {
                vbeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        aie aieVar = (aie) list;
        if (!z) {
            while (i2 < aieVar.c) {
                vbeVar.f(i, aieVar.i(i2));
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < aieVar.c; i6++) {
            aieVar.i(i6);
            i5 += 4;
        }
        vbeVar.o(i5);
        while (i2 < aieVar.c) {
            vbeVar.g(aieVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, s89 s89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vbe vbeVar = (vbe) s89Var.b;
        if (list instanceof fme) {
            pfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vbeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        vbeVar.o(i3);
        while (i2 < list.size()) {
            vbeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

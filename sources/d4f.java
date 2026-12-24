// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class d4f {
    public static final s7d a;

    static {
        x2f x2fVar = x2f.c;
        a = new s7d();
    }

    public static void a(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        int i2 = 0;
        if (!(list instanceof xue)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    soeVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            soeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += soe.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            soeVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                soeVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        xue xueVar = (xue) list;
        if (!z) {
            while (i2 < xueVar.c) {
                int g = xueVar.g(i2);
                soeVar.n(i, (g << 1) ^ (g >> 31));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < xueVar.c; i6++) {
            int g2 = xueVar.g(i6);
            i5 += soe.b((g2 << 1) ^ (g2 >> 31));
        }
        soeVar.o(i5);
        while (i2 < xueVar.c) {
            int g3 = xueVar.g(i2);
            soeVar.o((g3 << 1) ^ (g3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        if (list instanceof bze) {
            w5c.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                soeVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += soe.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        soeVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            soeVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        int i2 = 0;
        if (!(list instanceof xue)) {
            if (!z) {
                while (i2 < list.size()) {
                    soeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            soeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += soe.b(((Integer) list.get(i4)).intValue());
            }
            soeVar.o(i3);
            while (i2 < list.size()) {
                soeVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xue xueVar = (xue) list;
        if (!z) {
            while (i2 < xueVar.c) {
                soeVar.n(i, xueVar.g(i2));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < xueVar.c; i6++) {
            i5 += soe.b(xueVar.g(i6));
        }
        soeVar.o(i5);
        while (i2 < xueVar.c) {
            soeVar.o(xueVar.g(i2));
            i2++;
        }
    }

    public static void d(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        if (list instanceof bze) {
            w5c.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                soeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += soe.c(((Long) list.get(i4)).longValue());
        }
        soeVar.o(i3);
        while (i2 < list.size()) {
            soeVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof xue)) {
            int i2 = 0;
            while (i < size) {
                i2 += soe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        xue xueVar = (xue) list;
        int i3 = 0;
        while (i < size) {
            i3 += soe.c(xueVar.g(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (soe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (soe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xue)) {
            int i2 = 0;
            while (i < size) {
                i2 += soe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        xue xueVar = (xue) list;
        int i3 = 0;
        while (i < size) {
            i3 += soe.c(xueVar.g(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bze) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += soe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xue)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += soe.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        xue xueVar = (xue) list;
        int i3 = 0;
        while (i < size) {
            int g = xueVar.g(i);
            i3 += soe.b((g << 1) ^ (g >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bze) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += soe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xue)) {
            int i2 = 0;
            while (i < size) {
                i2 += soe.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        xue xueVar = (xue) list;
        int i3 = 0;
        while (i < size) {
            i3 += soe.b(xueVar.g(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bze) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += soe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        sue sueVar = (sue) obj;
        w6f w6fVar = sueVar.zzc;
        w6f w6fVar2 = ((sue) obj2).zzc;
        w6f w6fVar3 = w6f.f;
        if (!w6fVar3.equals(w6fVar2)) {
            if (w6fVar3.equals(w6fVar)) {
                int i = w6fVar.a + w6fVar2.a;
                int[] copyOf = Arrays.copyOf(w6fVar.b, i);
                System.arraycopy(w6fVar2.b, 0, copyOf, w6fVar.a, w6fVar2.a);
                Object[] copyOf2 = Arrays.copyOf(w6fVar.c, i);
                System.arraycopy(w6fVar2.c, 0, copyOf2, w6fVar.a, w6fVar2.a);
                w6fVar = new w6f(i, copyOf, copyOf2, true);
            } else {
                w6fVar.getClass();
                if (!w6fVar2.equals(w6fVar3)) {
                    if (!w6fVar.e) {
                        uod.b();
                        return;
                    }
                    int i2 = w6fVar.a + w6fVar2.a;
                    w6fVar.e(i2);
                    System.arraycopy(w6fVar2.b, 0, w6fVar.b, w6fVar.a, w6fVar2.a);
                    System.arraycopy(w6fVar2.c, 0, w6fVar.c, w6fVar.a, w6fVar2.a);
                    w6fVar.a = i2;
                }
            }
        }
        sueVar.zzc = w6fVar;
    }

    public static void p(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        int i2 = soeVar.c;
        byte[] bArr = soeVar.b;
        if (list instanceof kle) {
            w5c.o();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                soeVar.o(i << 3);
                int i4 = soeVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    soeVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new np2(i5, i2, 1, e);
                }
            }
            return;
        }
        soeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        soeVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = soeVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                soeVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new np2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        if (list instanceof ppe) {
            w5c.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                soeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        soeVar.o(i3);
        while (i2 < list.size()) {
            soeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        int i2 = 0;
        if (!(list instanceof xue)) {
            if (!z) {
                while (i2 < list.size()) {
                    soeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            soeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += soe.c(((Integer) list.get(i4)).intValue());
            }
            soeVar.o(i3);
            while (i2 < list.size()) {
                soeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xue xueVar = (xue) list;
        if (!z) {
            while (i2 < xueVar.c) {
                soeVar.j(i, xueVar.g(i2));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < xueVar.c; i6++) {
            i5 += soe.c(xueVar.g(i6));
        }
        soeVar.o(i5);
        while (i2 < xueVar.c) {
            soeVar.k(xueVar.g(i2));
            i2++;
        }
    }

    public static void s(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        int i2 = 0;
        if (!(list instanceof xue)) {
            if (!z) {
                while (i2 < list.size()) {
                    soeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            soeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            soeVar.o(i3);
            while (i2 < list.size()) {
                soeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xue xueVar = (xue) list;
        if (!z) {
            while (i2 < xueVar.c) {
                soeVar.f(i, xueVar.g(i2));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < xueVar.c; i6++) {
            xueVar.g(i6);
            i5 += 4;
        }
        soeVar.o(i5);
        while (i2 < xueVar.c) {
            soeVar.g(xueVar.g(i2));
            i2++;
        }
    }

    public static void t(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        if (list instanceof bze) {
            w5c.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                soeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        soeVar.o(i3);
        while (i2 < list.size()) {
            soeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        if (list instanceof ase) {
            w5c.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                soeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        soeVar.o(i3);
        while (i2 < list.size()) {
            soeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        int i2 = 0;
        if (!(list instanceof xue)) {
            if (!z) {
                while (i2 < list.size()) {
                    soeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            soeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += soe.c(((Integer) list.get(i4)).intValue());
            }
            soeVar.o(i3);
            while (i2 < list.size()) {
                soeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xue xueVar = (xue) list;
        if (!z) {
            while (i2 < xueVar.c) {
                soeVar.j(i, xueVar.g(i2));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < xueVar.c; i6++) {
            i5 += soe.c(xueVar.g(i6));
        }
        soeVar.o(i5);
        while (i2 < xueVar.c) {
            soeVar.k(xueVar.g(i2));
            i2++;
        }
    }

    public static void w(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        if (list instanceof bze) {
            w5c.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                soeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += soe.c(((Long) list.get(i4)).longValue());
        }
        soeVar.o(i3);
        while (i2 < list.size()) {
            soeVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        int i2 = 0;
        if (!(list instanceof xue)) {
            if (!z) {
                while (i2 < list.size()) {
                    soeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            soeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            soeVar.o(i3);
            while (i2 < list.size()) {
                soeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xue xueVar = (xue) list;
        if (!z) {
            while (i2 < xueVar.c) {
                soeVar.f(i, xueVar.g(i2));
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < xueVar.c; i6++) {
            xueVar.g(i6);
            i5 += 4;
        }
        soeVar.o(i5);
        while (i2 < xueVar.c) {
            soeVar.g(xueVar.g(i2));
            i2++;
        }
    }

    public static void y(int i, List list, vld vldVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        soe soeVar = (soe) vldVar.b;
        if (list instanceof bze) {
            w5c.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                soeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        soeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        soeVar.o(i3);
        while (i2 < list.size()) {
            soeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

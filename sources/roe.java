// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class roe {
    public static final djd a;

    static {
        lne lneVar = lne.c;
        a = new djd();
    }

    public static void a(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        int i2 = 0;
        if (!(list instanceof kfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    f9eVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            f9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += f9e.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            f9eVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                f9eVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        kfe kfeVar = (kfe) list;
        if (!z) {
            while (i2 < kfeVar.c) {
                int i5 = kfeVar.i(i2);
                f9eVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < kfeVar.c; i7++) {
            int i8 = kfeVar.i(i7);
            i6 += f9e.b((i8 << 1) ^ (i8 >> 31));
        }
        f9eVar.o(i6);
        while (i2 < kfeVar.c) {
            int i9 = kfeVar.i(i2);
            f9eVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        if (list instanceof pje) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                f9eVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += f9e.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        f9eVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            f9eVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        int i2 = 0;
        if (!(list instanceof kfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    f9eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            f9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += f9e.b(((Integer) list.get(i4)).intValue());
            }
            f9eVar.o(i3);
            while (i2 < list.size()) {
                f9eVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        kfe kfeVar = (kfe) list;
        if (!z) {
            while (i2 < kfeVar.c) {
                f9eVar.n(i, kfeVar.i(i2));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < kfeVar.c; i6++) {
            i5 += f9e.b(kfeVar.i(i6));
        }
        f9eVar.o(i5);
        while (i2 < kfeVar.c) {
            f9eVar.o(kfeVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        if (list instanceof pje) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f9eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += f9e.c(((Long) list.get(i4)).longValue());
        }
        f9eVar.o(i3);
        while (i2 < list.size()) {
            f9eVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof kfe)) {
            int i2 = 0;
            while (i < size) {
                i2 += f9e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        kfe kfeVar = (kfe) list;
        int i3 = 0;
        while (i < size) {
            i3 += f9e.c(kfeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f9e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (f9e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof kfe)) {
            int i2 = 0;
            while (i < size) {
                i2 += f9e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        kfe kfeVar = (kfe) list;
        int i3 = 0;
        while (i < size) {
            i3 += f9e.c(kfeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof pje) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += f9e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof kfe)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += f9e.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        kfe kfeVar = (kfe) list;
        int i3 = 0;
        while (i < size) {
            int i4 = kfeVar.i(i);
            i3 += f9e.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof pje) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += f9e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof kfe)) {
            int i2 = 0;
            while (i < size) {
                i2 += f9e.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        kfe kfeVar = (kfe) list;
        int i3 = 0;
        while (i < size) {
            i3 += f9e.b(kfeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof pje) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += f9e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        ffe ffeVar = (ffe) obj;
        kre kreVar = ffeVar.zzc;
        kre kreVar2 = ((ffe) obj2).zzc;
        kre kreVar3 = kre.f;
        if (!kreVar3.equals(kreVar2)) {
            if (kreVar3.equals(kreVar)) {
                int i = kreVar.a + kreVar2.a;
                int[] copyOf = Arrays.copyOf(kreVar.b, i);
                System.arraycopy(kreVar2.b, 0, copyOf, kreVar.a, kreVar2.a);
                Object[] copyOf2 = Arrays.copyOf(kreVar.c, i);
                System.arraycopy(kreVar2.c, 0, copyOf2, kreVar.a, kreVar2.a);
                kreVar = new kre(i, copyOf, copyOf2, true);
            } else {
                kreVar.getClass();
                if (!kreVar2.equals(kreVar3)) {
                    if (!kreVar.e) {
                        i8d.b();
                        return;
                    }
                    int i2 = kreVar.a + kreVar2.a;
                    kreVar.e(i2);
                    System.arraycopy(kreVar2.b, 0, kreVar.b, kreVar.a, kreVar2.a);
                    System.arraycopy(kreVar2.c, 0, kreVar.c, kreVar.a, kreVar2.a);
                    kreVar.a = i2;
                }
            }
        }
        ffeVar.zzc = kreVar;
    }

    public static void p(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        int i2 = f9eVar.c;
        byte[] bArr = f9eVar.b;
        if (list instanceof w5e) {
            lec.d();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                f9eVar.o(i << 3);
                int i4 = f9eVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    f9eVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new rm2(i5, i2, 1, e);
                }
            }
            return;
        }
        f9eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        f9eVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = f9eVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                f9eVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new rm2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        if (list instanceof cae) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f9eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        f9eVar.o(i3);
        while (i2 < list.size()) {
            f9eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        int i2 = 0;
        if (!(list instanceof kfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    f9eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            f9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += f9e.c(((Integer) list.get(i4)).intValue());
            }
            f9eVar.o(i3);
            while (i2 < list.size()) {
                f9eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        kfe kfeVar = (kfe) list;
        if (!z) {
            while (i2 < kfeVar.c) {
                f9eVar.j(i, kfeVar.i(i2));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < kfeVar.c; i6++) {
            i5 += f9e.c(kfeVar.i(i6));
        }
        f9eVar.o(i5);
        while (i2 < kfeVar.c) {
            f9eVar.k(kfeVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        int i2 = 0;
        if (!(list instanceof kfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    f9eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            f9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            f9eVar.o(i3);
            while (i2 < list.size()) {
                f9eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        kfe kfeVar = (kfe) list;
        if (!z) {
            while (i2 < kfeVar.c) {
                f9eVar.f(i, kfeVar.i(i2));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < kfeVar.c; i6++) {
            kfeVar.i(i6);
            i5 += 4;
        }
        f9eVar.o(i5);
        while (i2 < kfeVar.c) {
            f9eVar.g(kfeVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        if (list instanceof pje) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f9eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        f9eVar.o(i3);
        while (i2 < list.size()) {
            f9eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        if (list instanceof nce) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f9eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        f9eVar.o(i3);
        while (i2 < list.size()) {
            f9eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        int i2 = 0;
        if (!(list instanceof kfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    f9eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            f9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += f9e.c(((Integer) list.get(i4)).intValue());
            }
            f9eVar.o(i3);
            while (i2 < list.size()) {
                f9eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        kfe kfeVar = (kfe) list;
        if (!z) {
            while (i2 < kfeVar.c) {
                f9eVar.j(i, kfeVar.i(i2));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < kfeVar.c; i6++) {
            i5 += f9e.c(kfeVar.i(i6));
        }
        f9eVar.o(i5);
        while (i2 < kfeVar.c) {
            f9eVar.k(kfeVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        if (list instanceof pje) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f9eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += f9e.c(((Long) list.get(i4)).longValue());
        }
        f9eVar.o(i3);
        while (i2 < list.size()) {
            f9eVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        int i2 = 0;
        if (!(list instanceof kfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    f9eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            f9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            f9eVar.o(i3);
            while (i2 < list.size()) {
                f9eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        kfe kfeVar = (kfe) list;
        if (!z) {
            while (i2 < kfeVar.c) {
                f9eVar.f(i, kfeVar.i(i2));
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < kfeVar.c; i6++) {
            kfeVar.i(i6);
            i5 += 4;
        }
        f9eVar.o(i5);
        while (i2 < kfeVar.c) {
            f9eVar.g(kfeVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, crd crdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        f9e f9eVar = (f9e) crdVar.a;
        if (list instanceof pje) {
            lec.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                f9eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        f9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        f9eVar.o(i3);
        while (i2 < list.size()) {
            f9eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

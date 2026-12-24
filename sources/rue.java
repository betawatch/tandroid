// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class rue {
    public static final dpd a;

    static {
        lte lteVar = lte.c;
        a = new dpd();
    }

    public static void a(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        int i2 = 0;
        if (!(list instanceof lle)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    ffeVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            ffeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += ffe.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            ffeVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                ffeVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        lle lleVar = (lle) list;
        if (!z) {
            while (i2 < lleVar.c) {
                int i5 = lleVar.i(i2);
                ffeVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < lleVar.c; i7++) {
            int i8 = lleVar.i(i7);
            i6 += ffe.b((i8 << 1) ^ (i8 >> 31));
        }
        ffeVar.o(i6);
        while (i2 < lleVar.c) {
            int i9 = lleVar.i(i2);
            ffeVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        if (list instanceof ppe) {
            xhc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                ffeVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += ffe.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        ffeVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            ffeVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        int i2 = 0;
        if (!(list instanceof lle)) {
            if (!z) {
                while (i2 < list.size()) {
                    ffeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += ffe.b(((Integer) list.get(i4)).intValue());
            }
            ffeVar.o(i3);
            while (i2 < list.size()) {
                ffeVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lle lleVar = (lle) list;
        if (!z) {
            while (i2 < lleVar.c) {
                ffeVar.n(i, lleVar.i(i2));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < lleVar.c; i6++) {
            i5 += ffe.b(lleVar.i(i6));
        }
        ffeVar.o(i5);
        while (i2 < lleVar.c) {
            ffeVar.o(lleVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        if (list instanceof ppe) {
            xhc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ffeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ffe.c(((Long) list.get(i4)).longValue());
        }
        ffeVar.o(i3);
        while (i2 < list.size()) {
            ffeVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof lle)) {
            int i2 = 0;
            while (i < size) {
                i2 += ffe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        lle lleVar = (lle) list;
        int i3 = 0;
        while (i < size) {
            i3 += ffe.c(lleVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ffe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ffe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof lle)) {
            int i2 = 0;
            while (i < size) {
                i2 += ffe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        lle lleVar = (lle) list;
        int i3 = 0;
        while (i < size) {
            i3 += ffe.c(lleVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ppe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ffe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof lle)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += ffe.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        lle lleVar = (lle) list;
        int i3 = 0;
        while (i < size) {
            int i4 = lleVar.i(i);
            i3 += ffe.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ppe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += ffe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof lle)) {
            int i2 = 0;
            while (i < size) {
                i2 += ffe.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        lle lleVar = (lle) list;
        int i3 = 0;
        while (i < size) {
            i3 += ffe.b(lleVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ppe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ffe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        gle gleVar = (gle) obj;
        kxe kxeVar = gleVar.zzc;
        kxe kxeVar2 = ((gle) obj2).zzc;
        kxe kxeVar3 = kxe.f;
        if (!kxeVar3.equals(kxeVar2)) {
            if (kxeVar3.equals(kxeVar)) {
                int i = kxeVar.a + kxeVar2.a;
                int[] copyOf = Arrays.copyOf(kxeVar.b, i);
                System.arraycopy(kxeVar2.b, 0, copyOf, kxeVar.a, kxeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(kxeVar.c, i);
                System.arraycopy(kxeVar2.c, 0, copyOf2, kxeVar.a, kxeVar2.a);
                kxeVar = new kxe(i, copyOf, copyOf2, true);
            } else {
                kxeVar.getClass();
                if (!kxeVar2.equals(kxeVar3)) {
                    if (!kxeVar.e) {
                        hed.b();
                        return;
                    }
                    int i2 = kxeVar.a + kxeVar2.a;
                    kxeVar.e(i2);
                    System.arraycopy(kxeVar2.b, 0, kxeVar.b, kxeVar.a, kxeVar2.a);
                    System.arraycopy(kxeVar2.c, 0, kxeVar.c, kxeVar.a, kxeVar2.a);
                    kxeVar.a = i2;
                }
            }
        }
        gleVar.zzc = kxeVar;
    }

    public static void p(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        int i2 = ffeVar.c;
        byte[] bArr = ffeVar.b;
        if (list instanceof wbe) {
            xhc.e();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                ffeVar.o(i << 3);
                int i4 = ffeVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    ffeVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new gn2(i5, i2, 1, e);
                }
            }
            return;
        }
        ffeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        ffeVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = ffeVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                ffeVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new gn2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        if (list instanceof dge) {
            xhc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ffeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ffeVar.o(i3);
        while (i2 < list.size()) {
            ffeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        int i2 = 0;
        if (!(list instanceof lle)) {
            if (!z) {
                while (i2 < list.size()) {
                    ffeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += ffe.c(((Integer) list.get(i4)).intValue());
            }
            ffeVar.o(i3);
            while (i2 < list.size()) {
                ffeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lle lleVar = (lle) list;
        if (!z) {
            while (i2 < lleVar.c) {
                ffeVar.j(i, lleVar.i(i2));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < lleVar.c; i6++) {
            i5 += ffe.c(lleVar.i(i6));
        }
        ffeVar.o(i5);
        while (i2 < lleVar.c) {
            ffeVar.k(lleVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        int i2 = 0;
        if (!(list instanceof lle)) {
            if (!z) {
                while (i2 < list.size()) {
                    ffeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            ffeVar.o(i3);
            while (i2 < list.size()) {
                ffeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lle lleVar = (lle) list;
        if (!z) {
            while (i2 < lleVar.c) {
                ffeVar.f(i, lleVar.i(i2));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < lleVar.c; i6++) {
            lleVar.i(i6);
            i5 += 4;
        }
        ffeVar.o(i5);
        while (i2 < lleVar.c) {
            ffeVar.g(lleVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        if (list instanceof ppe) {
            xhc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ffeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ffeVar.o(i3);
        while (i2 < list.size()) {
            ffeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        if (list instanceof oie) {
            xhc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ffeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ffeVar.o(i3);
        while (i2 < list.size()) {
            ffeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        int i2 = 0;
        if (!(list instanceof lle)) {
            if (!z) {
                while (i2 < list.size()) {
                    ffeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += ffe.c(((Integer) list.get(i4)).intValue());
            }
            ffeVar.o(i3);
            while (i2 < list.size()) {
                ffeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lle lleVar = (lle) list;
        if (!z) {
            while (i2 < lleVar.c) {
                ffeVar.j(i, lleVar.i(i2));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < lleVar.c; i6++) {
            i5 += ffe.c(lleVar.i(i6));
        }
        ffeVar.o(i5);
        while (i2 < lleVar.c) {
            ffeVar.k(lleVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        if (list instanceof ppe) {
            xhc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ffeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ffe.c(((Long) list.get(i4)).longValue());
        }
        ffeVar.o(i3);
        while (i2 < list.size()) {
            ffeVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        int i2 = 0;
        if (!(list instanceof lle)) {
            if (!z) {
                while (i2 < list.size()) {
                    ffeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            ffeVar.o(i3);
            while (i2 < list.size()) {
                ffeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        lle lleVar = (lle) list;
        if (!z) {
            while (i2 < lleVar.c) {
                ffeVar.f(i, lleVar.i(i2));
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < lleVar.c; i6++) {
            lleVar.i(i6);
            i5 += 4;
        }
        ffeVar.o(i5);
        while (i2 < lleVar.c) {
            ffeVar.g(lleVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, yfe yfeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ffe ffeVar = (ffe) yfeVar.a;
        if (list instanceof ppe) {
            xhc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ffeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ffeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ffeVar.o(i3);
        while (i2 < list.size()) {
            ffeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

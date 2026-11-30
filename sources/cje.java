// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class cje {
    public static final odd a;

    static {
        whe wheVar = whe.c;
        a = new odd();
    }

    public static void a(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        int i2 = 0;
        if (!(list instanceof u9e)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    p3eVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            p3eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += p3e.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            p3eVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                p3eVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        u9e u9eVar = (u9e) list;
        if (!z) {
            while (i2 < u9eVar.c) {
                int i5 = u9eVar.i(i2);
                p3eVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < u9eVar.c; i7++) {
            int i8 = u9eVar.i(i7);
            i6 += p3e.b((i8 << 1) ^ (i8 >> 31));
        }
        p3eVar.o(i6);
        while (i2 < u9eVar.c) {
            int i9 = u9eVar.i(i2);
            p3eVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        if (list instanceof aee) {
            wtb.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                p3eVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += p3e.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        p3eVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            p3eVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        int i2 = 0;
        if (!(list instanceof u9e)) {
            if (!z) {
                while (i2 < list.size()) {
                    p3eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            p3eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += p3e.b(((Integer) list.get(i4)).intValue());
            }
            p3eVar.o(i3);
            while (i2 < list.size()) {
                p3eVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        u9e u9eVar = (u9e) list;
        if (!z) {
            while (i2 < u9eVar.c) {
                p3eVar.n(i, u9eVar.i(i2));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < u9eVar.c; i6++) {
            i5 += p3e.b(u9eVar.i(i6));
        }
        p3eVar.o(i5);
        while (i2 < u9eVar.c) {
            p3eVar.o(u9eVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        if (list instanceof aee) {
            wtb.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                p3eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += p3e.c(((Long) list.get(i4)).longValue());
        }
        p3eVar.o(i3);
        while (i2 < list.size()) {
            p3eVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof u9e)) {
            int i2 = 0;
            while (i < size) {
                i2 += p3e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        u9e u9eVar = (u9e) list;
        int i3 = 0;
        while (i < size) {
            i3 += p3e.c(u9eVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (p3e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (p3e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u9e)) {
            int i2 = 0;
            while (i < size) {
                i2 += p3e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        u9e u9eVar = (u9e) list;
        int i3 = 0;
        while (i < size) {
            i3 += p3e.c(u9eVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof aee) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += p3e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u9e)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += p3e.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        u9e u9eVar = (u9e) list;
        int i3 = 0;
        while (i < size) {
            int i4 = u9eVar.i(i);
            i3 += p3e.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof aee) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += p3e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof u9e)) {
            int i2 = 0;
            while (i < size) {
                i2 += p3e.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        u9e u9eVar = (u9e) list;
        int i3 = 0;
        while (i < size) {
            i3 += p3e.b(u9eVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof aee) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += p3e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        p9e p9eVar = (p9e) obj;
        wle wleVar = p9eVar.zzc;
        wle wleVar2 = ((p9e) obj2).zzc;
        wle wleVar3 = wle.f;
        if (!wleVar3.equals(wleVar2)) {
            if (wleVar3.equals(wleVar)) {
                int i = wleVar.a + wleVar2.a;
                int[] copyOf = Arrays.copyOf(wleVar.b, i);
                System.arraycopy(wleVar2.b, 0, copyOf, wleVar.a, wleVar2.a);
                Object[] copyOf2 = Arrays.copyOf(wleVar.c, i);
                System.arraycopy(wleVar2.c, 0, copyOf2, wleVar.a, wleVar2.a);
                wleVar = new wle(i, copyOf, copyOf2, true);
            } else {
                wleVar.getClass();
                if (!wleVar2.equals(wleVar3)) {
                    if (!wleVar.e) {
                        m6d.a();
                        return;
                    }
                    int i2 = wleVar.a + wleVar2.a;
                    wleVar.e(i2);
                    System.arraycopy(wleVar2.b, 0, wleVar.b, wleVar.a, wleVar2.a);
                    System.arraycopy(wleVar2.c, 0, wleVar.c, wleVar.a, wleVar2.a);
                    wleVar.a = i2;
                }
            }
        }
        p9eVar.zzc = wleVar;
    }

    public static void p(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        int i2 = p3eVar.c;
        byte[] bArr = p3eVar.b;
        if (list instanceof g0e) {
            wtb.o();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                p3eVar.o(i << 3);
                int i4 = p3eVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    p3eVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new fl2(i5, i2, 1, e);
                }
            }
            return;
        }
        p3eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        p3eVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = p3eVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                p3eVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new fl2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        if (list instanceof m4e) {
            wtb.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                p3eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        p3eVar.o(i3);
        while (i2 < list.size()) {
            p3eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        int i2 = 0;
        if (!(list instanceof u9e)) {
            if (!z) {
                while (i2 < list.size()) {
                    p3eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            p3eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += p3e.c(((Integer) list.get(i4)).intValue());
            }
            p3eVar.o(i3);
            while (i2 < list.size()) {
                p3eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        u9e u9eVar = (u9e) list;
        if (!z) {
            while (i2 < u9eVar.c) {
                p3eVar.j(i, u9eVar.i(i2));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < u9eVar.c; i6++) {
            i5 += p3e.c(u9eVar.i(i6));
        }
        p3eVar.o(i5);
        while (i2 < u9eVar.c) {
            p3eVar.k(u9eVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        int i2 = 0;
        if (!(list instanceof u9e)) {
            if (!z) {
                while (i2 < list.size()) {
                    p3eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            p3eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            p3eVar.o(i3);
            while (i2 < list.size()) {
                p3eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        u9e u9eVar = (u9e) list;
        if (!z) {
            while (i2 < u9eVar.c) {
                p3eVar.f(i, u9eVar.i(i2));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < u9eVar.c; i6++) {
            u9eVar.i(i6);
            i5 += 4;
        }
        p3eVar.o(i5);
        while (i2 < u9eVar.c) {
            p3eVar.g(u9eVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        if (list instanceof aee) {
            wtb.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                p3eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        p3eVar.o(i3);
        while (i2 < list.size()) {
            p3eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        if (list instanceof x6e) {
            wtb.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                p3eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        p3eVar.o(i3);
        while (i2 < list.size()) {
            p3eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        int i2 = 0;
        if (!(list instanceof u9e)) {
            if (!z) {
                while (i2 < list.size()) {
                    p3eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            p3eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += p3e.c(((Integer) list.get(i4)).intValue());
            }
            p3eVar.o(i3);
            while (i2 < list.size()) {
                p3eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        u9e u9eVar = (u9e) list;
        if (!z) {
            while (i2 < u9eVar.c) {
                p3eVar.j(i, u9eVar.i(i2));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < u9eVar.c; i6++) {
            i5 += p3e.c(u9eVar.i(i6));
        }
        p3eVar.o(i5);
        while (i2 < u9eVar.c) {
            p3eVar.k(u9eVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        if (list instanceof aee) {
            wtb.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                p3eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += p3e.c(((Long) list.get(i4)).longValue());
        }
        p3eVar.o(i3);
        while (i2 < list.size()) {
            p3eVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        int i2 = 0;
        if (!(list instanceof u9e)) {
            if (!z) {
                while (i2 < list.size()) {
                    p3eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            p3eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            p3eVar.o(i3);
            while (i2 < list.size()) {
                p3eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        u9e u9eVar = (u9e) list;
        if (!z) {
            while (i2 < u9eVar.c) {
                p3eVar.f(i, u9eVar.i(i2));
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < u9eVar.c; i6++) {
            u9eVar.i(i6);
            i5 += 4;
        }
        p3eVar.o(i5);
        while (i2 < u9eVar.c) {
            p3eVar.g(u9eVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, ltd ltdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p3e p3eVar = (p3e) ltdVar.a;
        if (list instanceof aee) {
            wtb.o();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                p3eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        p3eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        p3eVar.o(i3);
        while (i2 < list.size()) {
            p3eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

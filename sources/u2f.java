// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class u2f {
    public static final i6d a;

    static {
        o1f o1fVar = o1f.c;
        a = new i6d();
    }

    public static void a(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        int i2 = 0;
        if (!(list instanceof ote)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    jneVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            jneVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += jne.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            jneVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                jneVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        ote oteVar = (ote) list;
        if (!z) {
            while (i2 < oteVar.c) {
                int g = oteVar.g(i2);
                jneVar.n(i, (g << 1) ^ (g >> 31));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oteVar.c; i6++) {
            int g2 = oteVar.g(i6);
            i5 += jne.b((g2 << 1) ^ (g2 >> 31));
        }
        jneVar.o(i5);
        while (i2 < oteVar.c) {
            int g3 = oteVar.g(i2);
            jneVar.o((g3 << 1) ^ (g3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        if (list instanceof sxe) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                jneVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += jne.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        jneVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            jneVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        int i2 = 0;
        if (!(list instanceof ote)) {
            if (!z) {
                while (i2 < list.size()) {
                    jneVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jneVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += jne.b(((Integer) list.get(i4)).intValue());
            }
            jneVar.o(i3);
            while (i2 < list.size()) {
                jneVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ote oteVar = (ote) list;
        if (!z) {
            while (i2 < oteVar.c) {
                jneVar.n(i, oteVar.g(i2));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oteVar.c; i6++) {
            i5 += jne.b(oteVar.g(i6));
        }
        jneVar.o(i5);
        while (i2 < oteVar.c) {
            jneVar.o(oteVar.g(i2));
            i2++;
        }
    }

    public static void d(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        if (list instanceof sxe) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jneVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jne.c(((Long) list.get(i4)).longValue());
        }
        jneVar.o(i3);
        while (i2 < list.size()) {
            jneVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof ote)) {
            int i2 = 0;
            while (i < size) {
                i2 += jne.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ote oteVar = (ote) list;
        int i3 = 0;
        while (i < size) {
            i3 += jne.c(oteVar.g(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jne.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jne.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ote)) {
            int i2 = 0;
            while (i < size) {
                i2 += jne.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ote oteVar = (ote) list;
        int i3 = 0;
        while (i < size) {
            i3 += jne.c(oteVar.g(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sxe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jne.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ote)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += jne.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        ote oteVar = (ote) list;
        int i3 = 0;
        while (i < size) {
            int g = oteVar.g(i);
            i3 += jne.b((g << 1) ^ (g >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sxe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += jne.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ote)) {
            int i2 = 0;
            while (i < size) {
                i2 += jne.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ote oteVar = (ote) list;
        int i3 = 0;
        while (i < size) {
            i3 += jne.b(oteVar.g(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sxe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jne.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        jte jteVar = (jte) obj;
        n5f n5fVar = jteVar.zzc;
        n5f n5fVar2 = ((jte) obj2).zzc;
        n5f n5fVar3 = n5f.f;
        if (!n5fVar3.equals(n5fVar2)) {
            if (n5fVar3.equals(n5fVar)) {
                int i = n5fVar.a + n5fVar2.a;
                int[] copyOf = Arrays.copyOf(n5fVar.b, i);
                System.arraycopy(n5fVar2.b, 0, copyOf, n5fVar.a, n5fVar2.a);
                Object[] copyOf2 = Arrays.copyOf(n5fVar.c, i);
                System.arraycopy(n5fVar2.c, 0, copyOf2, n5fVar.a, n5fVar2.a);
                n5fVar = new n5f(i, copyOf, copyOf2, true);
            } else {
                n5fVar.getClass();
                if (!n5fVar2.equals(n5fVar3)) {
                    if (!n5fVar.e) {
                        pod.b();
                        return;
                    }
                    int i2 = n5fVar.a + n5fVar2.a;
                    n5fVar.e(i2);
                    System.arraycopy(n5fVar2.b, 0, n5fVar.b, n5fVar.a, n5fVar2.a);
                    System.arraycopy(n5fVar2.c, 0, n5fVar.c, n5fVar.a, n5fVar2.a);
                    n5fVar.a = i2;
                }
            }
        }
        jteVar.zzc = n5fVar;
    }

    public static void p(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        int i2 = jneVar.c;
        byte[] bArr = jneVar.b;
        if (list instanceof bke) {
            qac.n();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                jneVar.o(i << 3);
                int i4 = jneVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    jneVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new lp2(i5, i2, 1, e);
                }
            }
            return;
        }
        jneVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        jneVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = jneVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                jneVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new lp2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        if (list instanceof goe) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jneVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        jneVar.o(i3);
        while (i2 < list.size()) {
            jneVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        int i2 = 0;
        if (!(list instanceof ote)) {
            if (!z) {
                while (i2 < list.size()) {
                    jneVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jneVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += jne.c(((Integer) list.get(i4)).intValue());
            }
            jneVar.o(i3);
            while (i2 < list.size()) {
                jneVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ote oteVar = (ote) list;
        if (!z) {
            while (i2 < oteVar.c) {
                jneVar.j(i, oteVar.g(i2));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oteVar.c; i6++) {
            i5 += jne.c(oteVar.g(i6));
        }
        jneVar.o(i5);
        while (i2 < oteVar.c) {
            jneVar.k(oteVar.g(i2));
            i2++;
        }
    }

    public static void s(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        int i2 = 0;
        if (!(list instanceof ote)) {
            if (!z) {
                while (i2 < list.size()) {
                    jneVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jneVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            jneVar.o(i3);
            while (i2 < list.size()) {
                jneVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ote oteVar = (ote) list;
        if (!z) {
            while (i2 < oteVar.c) {
                jneVar.f(i, oteVar.g(i2));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oteVar.c; i6++) {
            oteVar.g(i6);
            i5 += 4;
        }
        jneVar.o(i5);
        while (i2 < oteVar.c) {
            jneVar.g(oteVar.g(i2));
            i2++;
        }
    }

    public static void t(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        if (list instanceof sxe) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jneVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        jneVar.o(i3);
        while (i2 < list.size()) {
            jneVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        if (list instanceof rqe) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jneVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        jneVar.o(i3);
        while (i2 < list.size()) {
            jneVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        int i2 = 0;
        if (!(list instanceof ote)) {
            if (!z) {
                while (i2 < list.size()) {
                    jneVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jneVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += jne.c(((Integer) list.get(i4)).intValue());
            }
            jneVar.o(i3);
            while (i2 < list.size()) {
                jneVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ote oteVar = (ote) list;
        if (!z) {
            while (i2 < oteVar.c) {
                jneVar.j(i, oteVar.g(i2));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oteVar.c; i6++) {
            i5 += jne.c(oteVar.g(i6));
        }
        jneVar.o(i5);
        while (i2 < oteVar.c) {
            jneVar.k(oteVar.g(i2));
            i2++;
        }
    }

    public static void w(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        if (list instanceof sxe) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jneVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jne.c(((Long) list.get(i4)).longValue());
        }
        jneVar.o(i3);
        while (i2 < list.size()) {
            jneVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        int i2 = 0;
        if (!(list instanceof ote)) {
            if (!z) {
                while (i2 < list.size()) {
                    jneVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jneVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            jneVar.o(i3);
            while (i2 < list.size()) {
                jneVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ote oteVar = (ote) list;
        if (!z) {
            while (i2 < oteVar.c) {
                jneVar.f(i, oteVar.g(i2));
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oteVar.c; i6++) {
            oteVar.g(i6);
            i5 += 4;
        }
        jneVar.o(i5);
        while (i2 < oteVar.c) {
            jneVar.g(oteVar.g(i2));
            i2++;
        }
    }

    public static void y(int i, List list, mkd mkdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jne jneVar = (jne) mkdVar.b;
        if (list instanceof sxe) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jneVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jneVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        jneVar.o(i3);
        while (i2 < list.size()) {
            jneVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

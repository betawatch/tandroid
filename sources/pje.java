// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class pje {
    public static final aed a;

    static {
        jie jieVar = jie.c;
        a = new aed();
    }

    public static void a(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        int i2 = 0;
        if (!(list instanceof iae)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    c4eVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            c4eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += c4e.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            c4eVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                c4eVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        iae iaeVar = (iae) list;
        if (!z) {
            while (i2 < iaeVar.c) {
                int i5 = iaeVar.i(i2);
                c4eVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < iaeVar.c; i7++) {
            int i8 = iaeVar.i(i7);
            i6 += c4e.b((i8 << 1) ^ (i8 >> 31));
        }
        c4eVar.o(i6);
        while (i2 < iaeVar.c) {
            int i9 = iaeVar.i(i2);
            c4eVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        if (list instanceof mee) {
            xjc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                c4eVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += c4e.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        c4eVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            c4eVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        int i2 = 0;
        if (!(list instanceof iae)) {
            if (!z) {
                while (i2 < list.size()) {
                    c4eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c4eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += c4e.b(((Integer) list.get(i4)).intValue());
            }
            c4eVar.o(i3);
            while (i2 < list.size()) {
                c4eVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        iae iaeVar = (iae) list;
        if (!z) {
            while (i2 < iaeVar.c) {
                c4eVar.n(i, iaeVar.i(i2));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < iaeVar.c; i6++) {
            i5 += c4e.b(iaeVar.i(i6));
        }
        c4eVar.o(i5);
        while (i2 < iaeVar.c) {
            c4eVar.o(iaeVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        if (list instanceof mee) {
            xjc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c4eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += c4e.c(((Long) list.get(i4)).longValue());
        }
        c4eVar.o(i3);
        while (i2 < list.size()) {
            c4eVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof iae)) {
            int i2 = 0;
            while (i < size) {
                i2 += c4e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        iae iaeVar = (iae) list;
        int i3 = 0;
        while (i < size) {
            i3 += c4e.c(iaeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (c4e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (c4e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof iae)) {
            int i2 = 0;
            while (i < size) {
                i2 += c4e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        iae iaeVar = (iae) list;
        int i3 = 0;
        while (i < size) {
            i3 += c4e.c(iaeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mee) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += c4e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof iae)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += c4e.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        iae iaeVar = (iae) list;
        int i3 = 0;
        while (i < size) {
            int i4 = iaeVar.i(i);
            i3 += c4e.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mee) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += c4e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof iae)) {
            int i2 = 0;
            while (i < size) {
                i2 += c4e.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        iae iaeVar = (iae) list;
        int i3 = 0;
        while (i < size) {
            i3 += c4e.b(iaeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof mee) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += c4e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        dae daeVar = (dae) obj;
        ime imeVar = daeVar.zzc;
        ime imeVar2 = ((dae) obj2).zzc;
        ime imeVar3 = ime.f;
        if (!imeVar3.equals(imeVar2)) {
            if (imeVar3.equals(imeVar)) {
                int i = imeVar.a + imeVar2.a;
                int[] copyOf = Arrays.copyOf(imeVar.b, i);
                System.arraycopy(imeVar2.b, 0, copyOf, imeVar.a, imeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(imeVar.c, i);
                System.arraycopy(imeVar2.c, 0, copyOf2, imeVar.a, imeVar2.a);
                imeVar = new ime(i, copyOf, copyOf2, true);
            } else {
                imeVar.getClass();
                if (!imeVar2.equals(imeVar3)) {
                    if (!imeVar.e) {
                        w3d.b();
                        return;
                    }
                    int i2 = imeVar.a + imeVar2.a;
                    imeVar.e(i2);
                    System.arraycopy(imeVar2.b, 0, imeVar.b, imeVar.a, imeVar2.a);
                    System.arraycopy(imeVar2.c, 0, imeVar.c, imeVar.a, imeVar2.a);
                    imeVar.a = i2;
                }
            }
        }
        daeVar.zzc = imeVar;
    }

    public static void p(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        int i2 = c4eVar.c;
        byte[] bArr = c4eVar.b;
        if (list instanceof t0e) {
            xjc.d();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                c4eVar.o(i << 3);
                int i4 = c4eVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    c4eVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new dm2(i5, i2, 1, e);
                }
            }
            return;
        }
        c4eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        c4eVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = c4eVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                c4eVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new dm2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        if (list instanceof z4e) {
            xjc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c4eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        c4eVar.o(i3);
        while (i2 < list.size()) {
            c4eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        int i2 = 0;
        if (!(list instanceof iae)) {
            if (!z) {
                while (i2 < list.size()) {
                    c4eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c4eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += c4e.c(((Integer) list.get(i4)).intValue());
            }
            c4eVar.o(i3);
            while (i2 < list.size()) {
                c4eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        iae iaeVar = (iae) list;
        if (!z) {
            while (i2 < iaeVar.c) {
                c4eVar.j(i, iaeVar.i(i2));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < iaeVar.c; i6++) {
            i5 += c4e.c(iaeVar.i(i6));
        }
        c4eVar.o(i5);
        while (i2 < iaeVar.c) {
            c4eVar.k(iaeVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        int i2 = 0;
        if (!(list instanceof iae)) {
            if (!z) {
                while (i2 < list.size()) {
                    c4eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c4eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            c4eVar.o(i3);
            while (i2 < list.size()) {
                c4eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        iae iaeVar = (iae) list;
        if (!z) {
            while (i2 < iaeVar.c) {
                c4eVar.f(i, iaeVar.i(i2));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < iaeVar.c; i6++) {
            iaeVar.i(i6);
            i5 += 4;
        }
        c4eVar.o(i5);
        while (i2 < iaeVar.c) {
            c4eVar.g(iaeVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        if (list instanceof mee) {
            xjc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c4eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        c4eVar.o(i3);
        while (i2 < list.size()) {
            c4eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        if (list instanceof l7e) {
            xjc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c4eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        c4eVar.o(i3);
        while (i2 < list.size()) {
            c4eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        int i2 = 0;
        if (!(list instanceof iae)) {
            if (!z) {
                while (i2 < list.size()) {
                    c4eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c4eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += c4e.c(((Integer) list.get(i4)).intValue());
            }
            c4eVar.o(i3);
            while (i2 < list.size()) {
                c4eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        iae iaeVar = (iae) list;
        if (!z) {
            while (i2 < iaeVar.c) {
                c4eVar.j(i, iaeVar.i(i2));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < iaeVar.c; i6++) {
            i5 += c4e.c(iaeVar.i(i6));
        }
        c4eVar.o(i5);
        while (i2 < iaeVar.c) {
            c4eVar.k(iaeVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        if (list instanceof mee) {
            xjc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c4eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += c4e.c(((Long) list.get(i4)).longValue());
        }
        c4eVar.o(i3);
        while (i2 < list.size()) {
            c4eVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        int i2 = 0;
        if (!(list instanceof iae)) {
            if (!z) {
                while (i2 < list.size()) {
                    c4eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            c4eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            c4eVar.o(i3);
            while (i2 < list.size()) {
                c4eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        iae iaeVar = (iae) list;
        if (!z) {
            while (i2 < iaeVar.c) {
                c4eVar.f(i, iaeVar.i(i2));
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < iaeVar.c; i6++) {
            iaeVar.i(i6);
            i5 += 4;
        }
        c4eVar.o(i5);
        while (i2 < iaeVar.c) {
            c4eVar.g(iaeVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, ha9 ha9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c4e c4eVar = (c4e) ha9Var.b;
        if (list instanceof mee) {
            xjc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c4eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c4eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        c4eVar.o(i3);
        while (i2 < list.size()) {
            c4eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

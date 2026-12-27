// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ulg {
    public static final kpe a;

    static {
        okg okgVar = okg.c;
        a = new kpe();
    }

    public static void a(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        int i2 = 0;
        if (!(list instanceof ocg)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    k6gVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            k6gVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += k6g.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            k6gVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                k6gVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        ocg ocgVar = (ocg) list;
        if (!z) {
            while (i2 < ocgVar.c) {
                int g = ocgVar.g(i2);
                k6gVar.n(i, (g << 1) ^ (g >> 31));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ocgVar.c; i6++) {
            int g2 = ocgVar.g(i6);
            i5 += k6g.b((g2 << 1) ^ (g2 >> 31));
        }
        k6gVar.o(i5);
        while (i2 < ocgVar.c) {
            int g3 = ocgVar.g(i2);
            k6gVar.o((g3 << 1) ^ (g3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        if (list instanceof sgg) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                k6gVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += k6g.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        k6gVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            k6gVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        int i2 = 0;
        if (!(list instanceof ocg)) {
            if (!z) {
                while (i2 < list.size()) {
                    k6gVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            k6gVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += k6g.b(((Integer) list.get(i4)).intValue());
            }
            k6gVar.o(i3);
            while (i2 < list.size()) {
                k6gVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ocg ocgVar = (ocg) list;
        if (!z) {
            while (i2 < ocgVar.c) {
                k6gVar.n(i, ocgVar.g(i2));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ocgVar.c; i6++) {
            i5 += k6g.b(ocgVar.g(i6));
        }
        k6gVar.o(i5);
        while (i2 < ocgVar.c) {
            k6gVar.o(ocgVar.g(i2));
            i2++;
        }
    }

    public static void d(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        if (list instanceof sgg) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k6gVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += k6g.c(((Long) list.get(i4)).longValue());
        }
        k6gVar.o(i3);
        while (i2 < list.size()) {
            k6gVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof ocg)) {
            int i2 = 0;
            while (i < size) {
                i2 += k6g.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ocg ocgVar = (ocg) list;
        int i3 = 0;
        while (i < size) {
            i3 += k6g.c(ocgVar.g(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (k6g.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (k6g.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ocg)) {
            int i2 = 0;
            while (i < size) {
                i2 += k6g.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ocg ocgVar = (ocg) list;
        int i3 = 0;
        while (i < size) {
            i3 += k6g.c(ocgVar.g(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sgg) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += k6g.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ocg)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += k6g.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        ocg ocgVar = (ocg) list;
        int i3 = 0;
        while (i < size) {
            int g = ocgVar.g(i);
            i3 += k6g.b((g << 1) ^ (g >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sgg) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += k6g.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ocg)) {
            int i2 = 0;
            while (i < size) {
                i2 += k6g.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ocg ocgVar = (ocg) list;
        int i3 = 0;
        while (i < size) {
            i3 += k6g.b(ocgVar.g(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sgg) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += k6g.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        jcg jcgVar = (jcg) obj;
        nog nogVar = jcgVar.zzc;
        nog nogVar2 = ((jcg) obj2).zzc;
        nog nogVar3 = nog.f;
        if (!nogVar3.equals(nogVar2)) {
            if (nogVar3.equals(nogVar)) {
                int i = nogVar.a + nogVar2.a;
                int[] copyOf = Arrays.copyOf(nogVar.b, i);
                System.arraycopy(nogVar2.b, 0, copyOf, nogVar.a, nogVar2.a);
                Object[] copyOf2 = Arrays.copyOf(nogVar.c, i);
                System.arraycopy(nogVar2.c, 0, copyOf2, nogVar.a, nogVar2.a);
                nogVar = new nog(i, copyOf, copyOf2, true);
            } else {
                nogVar.getClass();
                if (!nogVar2.equals(nogVar3)) {
                    if (!nogVar.e) {
                        j9f.a();
                        return;
                    }
                    int i2 = nogVar.a + nogVar2.a;
                    nogVar.e(i2);
                    System.arraycopy(nogVar2.b, 0, nogVar.b, nogVar.a, nogVar2.a);
                    System.arraycopy(nogVar2.c, 0, nogVar.c, nogVar.a, nogVar2.a);
                    nogVar.a = i2;
                }
            }
        }
        jcgVar.zzc = nogVar;
    }

    public static void p(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        int i2 = k6gVar.c;
        byte[] bArr = k6gVar.b;
        if (list instanceof b3g) {
            mvd.f();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                k6gVar.o(i << 3);
                int i4 = k6gVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    k6gVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new ep2(i5, i2, 1, e);
                }
            }
            return;
        }
        k6gVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        k6gVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = k6gVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                k6gVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new ep2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        if (list instanceof h7g) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k6gVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        k6gVar.o(i3);
        while (i2 < list.size()) {
            k6gVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        int i2 = 0;
        if (!(list instanceof ocg)) {
            if (!z) {
                while (i2 < list.size()) {
                    k6gVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            k6gVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += k6g.c(((Integer) list.get(i4)).intValue());
            }
            k6gVar.o(i3);
            while (i2 < list.size()) {
                k6gVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ocg ocgVar = (ocg) list;
        if (!z) {
            while (i2 < ocgVar.c) {
                k6gVar.j(i, ocgVar.g(i2));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ocgVar.c; i6++) {
            i5 += k6g.c(ocgVar.g(i6));
        }
        k6gVar.o(i5);
        while (i2 < ocgVar.c) {
            k6gVar.k(ocgVar.g(i2));
            i2++;
        }
    }

    public static void s(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        int i2 = 0;
        if (!(list instanceof ocg)) {
            if (!z) {
                while (i2 < list.size()) {
                    k6gVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            k6gVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            k6gVar.o(i3);
            while (i2 < list.size()) {
                k6gVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ocg ocgVar = (ocg) list;
        if (!z) {
            while (i2 < ocgVar.c) {
                k6gVar.f(i, ocgVar.g(i2));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ocgVar.c; i6++) {
            ocgVar.g(i6);
            i5 += 4;
        }
        k6gVar.o(i5);
        while (i2 < ocgVar.c) {
            k6gVar.g(ocgVar.g(i2));
            i2++;
        }
    }

    public static void t(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        if (list instanceof sgg) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k6gVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        k6gVar.o(i3);
        while (i2 < list.size()) {
            k6gVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        if (list instanceof s9g) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k6gVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        k6gVar.o(i3);
        while (i2 < list.size()) {
            k6gVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        int i2 = 0;
        if (!(list instanceof ocg)) {
            if (!z) {
                while (i2 < list.size()) {
                    k6gVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            k6gVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += k6g.c(((Integer) list.get(i4)).intValue());
            }
            k6gVar.o(i3);
            while (i2 < list.size()) {
                k6gVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ocg ocgVar = (ocg) list;
        if (!z) {
            while (i2 < ocgVar.c) {
                k6gVar.j(i, ocgVar.g(i2));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ocgVar.c; i6++) {
            i5 += k6g.c(ocgVar.g(i6));
        }
        k6gVar.o(i5);
        while (i2 < ocgVar.c) {
            k6gVar.k(ocgVar.g(i2));
            i2++;
        }
    }

    public static void w(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        if (list instanceof sgg) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k6gVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += k6g.c(((Long) list.get(i4)).longValue());
        }
        k6gVar.o(i3);
        while (i2 < list.size()) {
            k6gVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        int i2 = 0;
        if (!(list instanceof ocg)) {
            if (!z) {
                while (i2 < list.size()) {
                    k6gVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            k6gVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            k6gVar.o(i3);
            while (i2 < list.size()) {
                k6gVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ocg ocgVar = (ocg) list;
        if (!z) {
            while (i2 < ocgVar.c) {
                k6gVar.f(i, ocgVar.g(i2));
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < ocgVar.c; i6++) {
            ocgVar.g(i6);
            i5 += 4;
        }
        k6gVar.o(i5);
        while (i2 < ocgVar.c) {
            k6gVar.g(ocgVar.g(i2));
            i2++;
        }
    }

    public static void y(int i, List list, h8a h8aVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k6g k6gVar = (k6g) h8aVar.b;
        if (list instanceof sgg) {
            mvd.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k6gVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        k6gVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        k6gVar.o(i3);
        while (i2 < list.size()) {
            k6gVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

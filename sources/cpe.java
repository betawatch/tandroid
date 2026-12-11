// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class cpe {
    public static final ojd a;

    static {
        wne wneVar = wne.c;
        a = new ojd();
    }

    public static void a(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        int i2 = 0;
        if (!(list instanceof wfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    r9eVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            r9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += r9e.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            r9eVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                r9eVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        wfe wfeVar = (wfe) list;
        if (!z) {
            while (i2 < wfeVar.c) {
                int i5 = wfeVar.i(i2);
                r9eVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < wfeVar.c; i7++) {
            int i8 = wfeVar.i(i7);
            i6 += r9e.b((i8 << 1) ^ (i8 >> 31));
        }
        r9eVar.o(i6);
        while (i2 < wfeVar.c) {
            int i9 = wfeVar.i(i2);
            r9eVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        if (list instanceof ake) {
            odc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                r9eVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += r9e.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        r9eVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            r9eVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        int i2 = 0;
        if (!(list instanceof wfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    r9eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            r9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += r9e.b(((Integer) list.get(i4)).intValue());
            }
            r9eVar.o(i3);
            while (i2 < list.size()) {
                r9eVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        wfe wfeVar = (wfe) list;
        if (!z) {
            while (i2 < wfeVar.c) {
                r9eVar.n(i, wfeVar.i(i2));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < wfeVar.c; i6++) {
            i5 += r9e.b(wfeVar.i(i6));
        }
        r9eVar.o(i5);
        while (i2 < wfeVar.c) {
            r9eVar.o(wfeVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        if (list instanceof ake) {
            odc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                r9eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += r9e.c(((Long) list.get(i4)).longValue());
        }
        r9eVar.o(i3);
        while (i2 < list.size()) {
            r9eVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof wfe)) {
            int i2 = 0;
            while (i < size) {
                i2 += r9e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wfe wfeVar = (wfe) list;
        int i3 = 0;
        while (i < size) {
            i3 += r9e.c(wfeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (r9e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (r9e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wfe)) {
            int i2 = 0;
            while (i < size) {
                i2 += r9e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wfe wfeVar = (wfe) list;
        int i3 = 0;
        while (i < size) {
            i3 += r9e.c(wfeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ake) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += r9e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wfe)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += r9e.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        wfe wfeVar = (wfe) list;
        int i3 = 0;
        while (i < size) {
            int i4 = wfeVar.i(i);
            i3 += r9e.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ake) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += r9e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wfe)) {
            int i2 = 0;
            while (i < size) {
                i2 += r9e.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        wfe wfeVar = (wfe) list;
        int i3 = 0;
        while (i < size) {
            i3 += r9e.b(wfeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ake) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += r9e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        rfe rfeVar = (rfe) obj;
        vre vreVar = rfeVar.zzc;
        vre vreVar2 = ((rfe) obj2).zzc;
        vre vreVar3 = vre.f;
        if (!vreVar3.equals(vreVar2)) {
            if (vreVar3.equals(vreVar)) {
                int i = vreVar.a + vreVar2.a;
                int[] copyOf = Arrays.copyOf(vreVar.b, i);
                System.arraycopy(vreVar2.b, 0, copyOf, vreVar.a, vreVar2.a);
                Object[] copyOf2 = Arrays.copyOf(vreVar.c, i);
                System.arraycopy(vreVar2.c, 0, copyOf2, vreVar.a, vreVar2.a);
                vreVar = new vre(i, copyOf, copyOf2, true);
            } else {
                vreVar.getClass();
                if (!vreVar2.equals(vreVar3)) {
                    if (!vreVar.e) {
                        t8d.b();
                        return;
                    }
                    int i2 = vreVar.a + vreVar2.a;
                    vreVar.e(i2);
                    System.arraycopy(vreVar2.b, 0, vreVar.b, vreVar.a, vreVar2.a);
                    System.arraycopy(vreVar2.c, 0, vreVar.c, vreVar.a, vreVar2.a);
                    vreVar.a = i2;
                }
            }
        }
        rfeVar.zzc = vreVar;
    }

    public static void p(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        int i2 = r9eVar.c;
        byte[] bArr = r9eVar.b;
        if (list instanceof i6e) {
            odc.d();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                r9eVar.o(i << 3);
                int i4 = r9eVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    r9eVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new wm2(i5, i2, 1, e);
                }
            }
            return;
        }
        r9eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        r9eVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = r9eVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                r9eVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new wm2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        if (list instanceof oae) {
            odc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                r9eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        r9eVar.o(i3);
        while (i2 < list.size()) {
            r9eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        int i2 = 0;
        if (!(list instanceof wfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    r9eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            r9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += r9e.c(((Integer) list.get(i4)).intValue());
            }
            r9eVar.o(i3);
            while (i2 < list.size()) {
                r9eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        wfe wfeVar = (wfe) list;
        if (!z) {
            while (i2 < wfeVar.c) {
                r9eVar.j(i, wfeVar.i(i2));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < wfeVar.c; i6++) {
            i5 += r9e.c(wfeVar.i(i6));
        }
        r9eVar.o(i5);
        while (i2 < wfeVar.c) {
            r9eVar.k(wfeVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        int i2 = 0;
        if (!(list instanceof wfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    r9eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            r9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            r9eVar.o(i3);
            while (i2 < list.size()) {
                r9eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        wfe wfeVar = (wfe) list;
        if (!z) {
            while (i2 < wfeVar.c) {
                r9eVar.f(i, wfeVar.i(i2));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < wfeVar.c; i6++) {
            wfeVar.i(i6);
            i5 += 4;
        }
        r9eVar.o(i5);
        while (i2 < wfeVar.c) {
            r9eVar.g(wfeVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        if (list instanceof ake) {
            odc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                r9eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        r9eVar.o(i3);
        while (i2 < list.size()) {
            r9eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        if (list instanceof zce) {
            odc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                r9eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        r9eVar.o(i3);
        while (i2 < list.size()) {
            r9eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        int i2 = 0;
        if (!(list instanceof wfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    r9eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            r9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += r9e.c(((Integer) list.get(i4)).intValue());
            }
            r9eVar.o(i3);
            while (i2 < list.size()) {
                r9eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        wfe wfeVar = (wfe) list;
        if (!z) {
            while (i2 < wfeVar.c) {
                r9eVar.j(i, wfeVar.i(i2));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < wfeVar.c; i6++) {
            i5 += r9e.c(wfeVar.i(i6));
        }
        r9eVar.o(i5);
        while (i2 < wfeVar.c) {
            r9eVar.k(wfeVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        if (list instanceof ake) {
            odc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                r9eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += r9e.c(((Long) list.get(i4)).longValue());
        }
        r9eVar.o(i3);
        while (i2 < list.size()) {
            r9eVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        int i2 = 0;
        if (!(list instanceof wfe)) {
            if (!z) {
                while (i2 < list.size()) {
                    r9eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            r9eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            r9eVar.o(i3);
            while (i2 < list.size()) {
                r9eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        wfe wfeVar = (wfe) list;
        if (!z) {
            while (i2 < wfeVar.c) {
                r9eVar.f(i, wfeVar.i(i2));
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < wfeVar.c; i6++) {
            wfeVar.i(i6);
            i5 += 4;
        }
        r9eVar.o(i5);
        while (i2 < wfeVar.c) {
            r9eVar.g(wfeVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, r6d r6dVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        r9e r9eVar = (r9e) r6dVar.b;
        if (list instanceof ake) {
            odc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                r9eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        r9eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        r9eVar.o(i3);
        while (i2 < list.size()) {
            r9eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

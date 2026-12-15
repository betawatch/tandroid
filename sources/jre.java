// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class jre {
    public static final vld a;

    static {
        dqe dqeVar = dqe.c;
        a = new vld();
    }

    public static void a(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        int i2 = 0;
        if (!(list instanceof cie)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    xbeVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            xbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += xbe.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            xbeVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                xbeVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        cie cieVar = (cie) list;
        if (!z) {
            while (i2 < cieVar.c) {
                int i5 = cieVar.i(i2);
                xbeVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < cieVar.c; i7++) {
            int i8 = cieVar.i(i7);
            i6 += xbe.b((i8 << 1) ^ (i8 >> 31));
        }
        xbeVar.o(i6);
        while (i2 < cieVar.c) {
            int i9 = cieVar.i(i2);
            xbeVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        if (list instanceof hme) {
            rfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                xbeVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += xbe.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        xbeVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            xbeVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        int i2 = 0;
        if (!(list instanceof cie)) {
            if (!z) {
                while (i2 < list.size()) {
                    xbeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += xbe.b(((Integer) list.get(i4)).intValue());
            }
            xbeVar.o(i3);
            while (i2 < list.size()) {
                xbeVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cie cieVar = (cie) list;
        if (!z) {
            while (i2 < cieVar.c) {
                xbeVar.n(i, cieVar.i(i2));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < cieVar.c; i6++) {
            i5 += xbe.b(cieVar.i(i6));
        }
        xbeVar.o(i5);
        while (i2 < cieVar.c) {
            xbeVar.o(cieVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        if (list instanceof hme) {
            rfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xbeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += xbe.c(((Long) list.get(i4)).longValue());
        }
        xbeVar.o(i3);
        while (i2 < list.size()) {
            xbeVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof cie)) {
            int i2 = 0;
            while (i < size) {
                i2 += xbe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cie cieVar = (cie) list;
        int i3 = 0;
        while (i < size) {
            i3 += xbe.c(cieVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xbe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xbe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cie)) {
            int i2 = 0;
            while (i < size) {
                i2 += xbe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cie cieVar = (cie) list;
        int i3 = 0;
        while (i < size) {
            i3 += xbe.c(cieVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cie)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += xbe.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        cie cieVar = (cie) list;
        int i3 = 0;
        while (i < size) {
            int i4 = cieVar.i(i);
            i3 += xbe.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += xbe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cie)) {
            int i2 = 0;
            while (i < size) {
                i2 += xbe.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cie cieVar = (cie) list;
        int i3 = 0;
        while (i < size) {
            i3 += xbe.b(cieVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        xhe xheVar = (xhe) obj;
        cue cueVar = xheVar.zzc;
        cue cueVar2 = ((xhe) obj2).zzc;
        cue cueVar3 = cue.f;
        if (!cueVar3.equals(cueVar2)) {
            if (cueVar3.equals(cueVar)) {
                int i = cueVar.a + cueVar2.a;
                int[] copyOf = Arrays.copyOf(cueVar.b, i);
                System.arraycopy(cueVar2.b, 0, copyOf, cueVar.a, cueVar2.a);
                Object[] copyOf2 = Arrays.copyOf(cueVar.c, i);
                System.arraycopy(cueVar2.c, 0, copyOf2, cueVar.a, cueVar2.a);
                cueVar = new cue(i, copyOf, copyOf2, true);
            } else {
                cueVar.getClass();
                if (!cueVar2.equals(cueVar3)) {
                    if (!cueVar.e) {
                        bbd.b();
                        return;
                    }
                    int i2 = cueVar.a + cueVar2.a;
                    cueVar.e(i2);
                    System.arraycopy(cueVar2.b, 0, cueVar.b, cueVar.a, cueVar2.a);
                    System.arraycopy(cueVar2.c, 0, cueVar.c, cueVar.a, cueVar2.a);
                    cueVar.a = i2;
                }
            }
        }
        xheVar.zzc = cueVar;
    }

    public static void p(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        int i2 = xbeVar.c;
        byte[] bArr = xbeVar.b;
        if (list instanceof o8e) {
            rfc.e();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                xbeVar.o(i << 3);
                int i4 = xbeVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    xbeVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new in2(i5, i2, 1, e);
                }
            }
            return;
        }
        xbeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        xbeVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = xbeVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                xbeVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new in2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        if (list instanceof uce) {
            rfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xbeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        xbeVar.o(i3);
        while (i2 < list.size()) {
            xbeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        int i2 = 0;
        if (!(list instanceof cie)) {
            if (!z) {
                while (i2 < list.size()) {
                    xbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += xbe.c(((Integer) list.get(i4)).intValue());
            }
            xbeVar.o(i3);
            while (i2 < list.size()) {
                xbeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cie cieVar = (cie) list;
        if (!z) {
            while (i2 < cieVar.c) {
                xbeVar.j(i, cieVar.i(i2));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < cieVar.c; i6++) {
            i5 += xbe.c(cieVar.i(i6));
        }
        xbeVar.o(i5);
        while (i2 < cieVar.c) {
            xbeVar.k(cieVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        int i2 = 0;
        if (!(list instanceof cie)) {
            if (!z) {
                while (i2 < list.size()) {
                    xbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            xbeVar.o(i3);
            while (i2 < list.size()) {
                xbeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cie cieVar = (cie) list;
        if (!z) {
            while (i2 < cieVar.c) {
                xbeVar.f(i, cieVar.i(i2));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < cieVar.c; i6++) {
            cieVar.i(i6);
            i5 += 4;
        }
        xbeVar.o(i5);
        while (i2 < cieVar.c) {
            xbeVar.g(cieVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        if (list instanceof hme) {
            rfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xbeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        xbeVar.o(i3);
        while (i2 < list.size()) {
            xbeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        if (list instanceof ffe) {
            rfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xbeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        xbeVar.o(i3);
        while (i2 < list.size()) {
            xbeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        int i2 = 0;
        if (!(list instanceof cie)) {
            if (!z) {
                while (i2 < list.size()) {
                    xbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += xbe.c(((Integer) list.get(i4)).intValue());
            }
            xbeVar.o(i3);
            while (i2 < list.size()) {
                xbeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cie cieVar = (cie) list;
        if (!z) {
            while (i2 < cieVar.c) {
                xbeVar.j(i, cieVar.i(i2));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < cieVar.c; i6++) {
            i5 += xbe.c(cieVar.i(i6));
        }
        xbeVar.o(i5);
        while (i2 < cieVar.c) {
            xbeVar.k(cieVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        if (list instanceof hme) {
            rfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xbeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += xbe.c(((Long) list.get(i4)).longValue());
        }
        xbeVar.o(i3);
        while (i2 < list.size()) {
            xbeVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        int i2 = 0;
        if (!(list instanceof cie)) {
            if (!z) {
                while (i2 < list.size()) {
                    xbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            xbeVar.o(i3);
            while (i2 < list.size()) {
                xbeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cie cieVar = (cie) list;
        if (!z) {
            while (i2 < cieVar.c) {
                xbeVar.f(i, cieVar.i(i2));
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < cieVar.c; i6++) {
            cieVar.i(i6);
            i5 += 4;
        }
        xbeVar.o(i5);
        while (i2 < cieVar.c) {
            xbeVar.g(cieVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, u89 u89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xbe xbeVar = (xbe) u89Var.b;
        if (list instanceof hme) {
            rfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xbeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        xbeVar.o(i3);
        while (i2 < list.size()) {
            xbeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

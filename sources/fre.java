// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class fre {
    public static final rld a;

    static {
        zpe zpeVar = zpe.c;
        a = new rld();
    }

    public static void a(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        int i2 = 0;
        if (!(list instanceof yhe)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    tbeVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            tbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += tbe.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            tbeVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                tbeVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        yhe yheVar = (yhe) list;
        if (!z) {
            while (i2 < yheVar.c) {
                int i5 = yheVar.i(i2);
                tbeVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < yheVar.c; i7++) {
            int i8 = yheVar.i(i7);
            i6 += tbe.b((i8 << 1) ^ (i8 >> 31));
        }
        tbeVar.o(i6);
        while (i2 < yheVar.c) {
            int i9 = yheVar.i(i2);
            tbeVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        if (list instanceof dme) {
            nfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                tbeVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += tbe.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        tbeVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            tbeVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        int i2 = 0;
        if (!(list instanceof yhe)) {
            if (!z) {
                while (i2 < list.size()) {
                    tbeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            tbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += tbe.b(((Integer) list.get(i4)).intValue());
            }
            tbeVar.o(i3);
            while (i2 < list.size()) {
                tbeVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yhe yheVar = (yhe) list;
        if (!z) {
            while (i2 < yheVar.c) {
                tbeVar.n(i, yheVar.i(i2));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yheVar.c; i6++) {
            i5 += tbe.b(yheVar.i(i6));
        }
        tbeVar.o(i5);
        while (i2 < yheVar.c) {
            tbeVar.o(yheVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        if (list instanceof dme) {
            nfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                tbeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += tbe.c(((Long) list.get(i4)).longValue());
        }
        tbeVar.o(i3);
        while (i2 < list.size()) {
            tbeVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof yhe)) {
            int i2 = 0;
            while (i < size) {
                i2 += tbe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        yhe yheVar = (yhe) list;
        int i3 = 0;
        while (i < size) {
            i3 += tbe.c(yheVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (tbe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (tbe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yhe)) {
            int i2 = 0;
            while (i < size) {
                i2 += tbe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        yhe yheVar = (yhe) list;
        int i3 = 0;
        while (i < size) {
            i3 += tbe.c(yheVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof dme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += tbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yhe)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += tbe.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        yhe yheVar = (yhe) list;
        int i3 = 0;
        while (i < size) {
            int i4 = yheVar.i(i);
            i3 += tbe.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof dme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += tbe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yhe)) {
            int i2 = 0;
            while (i < size) {
                i2 += tbe.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        yhe yheVar = (yhe) list;
        int i3 = 0;
        while (i < size) {
            i3 += tbe.b(yheVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof dme) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += tbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        the theVar = (the) obj;
        yte yteVar = theVar.zzc;
        yte yteVar2 = ((the) obj2).zzc;
        yte yteVar3 = yte.f;
        if (!yteVar3.equals(yteVar2)) {
            if (yteVar3.equals(yteVar)) {
                int i = yteVar.a + yteVar2.a;
                int[] copyOf = Arrays.copyOf(yteVar.b, i);
                System.arraycopy(yteVar2.b, 0, copyOf, yteVar.a, yteVar2.a);
                Object[] copyOf2 = Arrays.copyOf(yteVar.c, i);
                System.arraycopy(yteVar2.c, 0, copyOf2, yteVar.a, yteVar2.a);
                yteVar = new yte(i, copyOf, copyOf2, true);
            } else {
                yteVar.getClass();
                if (!yteVar2.equals(yteVar3)) {
                    if (!yteVar.e) {
                        xad.b();
                        return;
                    }
                    int i2 = yteVar.a + yteVar2.a;
                    yteVar.e(i2);
                    System.arraycopy(yteVar2.b, 0, yteVar.b, yteVar.a, yteVar2.a);
                    System.arraycopy(yteVar2.c, 0, yteVar.c, yteVar.a, yteVar2.a);
                    yteVar.a = i2;
                }
            }
        }
        theVar.zzc = yteVar;
    }

    public static void p(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        int i2 = tbeVar.c;
        byte[] bArr = tbeVar.b;
        if (list instanceof k8e) {
            nfc.e();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                tbeVar.o(i << 3);
                int i4 = tbeVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    tbeVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new in2(i5, i2, 1, e);
                }
            }
            return;
        }
        tbeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        tbeVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = tbeVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                tbeVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new in2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        if (list instanceof qce) {
            nfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                tbeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        tbeVar.o(i3);
        while (i2 < list.size()) {
            tbeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        int i2 = 0;
        if (!(list instanceof yhe)) {
            if (!z) {
                while (i2 < list.size()) {
                    tbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            tbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += tbe.c(((Integer) list.get(i4)).intValue());
            }
            tbeVar.o(i3);
            while (i2 < list.size()) {
                tbeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yhe yheVar = (yhe) list;
        if (!z) {
            while (i2 < yheVar.c) {
                tbeVar.j(i, yheVar.i(i2));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yheVar.c; i6++) {
            i5 += tbe.c(yheVar.i(i6));
        }
        tbeVar.o(i5);
        while (i2 < yheVar.c) {
            tbeVar.k(yheVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        int i2 = 0;
        if (!(list instanceof yhe)) {
            if (!z) {
                while (i2 < list.size()) {
                    tbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            tbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            tbeVar.o(i3);
            while (i2 < list.size()) {
                tbeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yhe yheVar = (yhe) list;
        if (!z) {
            while (i2 < yheVar.c) {
                tbeVar.f(i, yheVar.i(i2));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yheVar.c; i6++) {
            yheVar.i(i6);
            i5 += 4;
        }
        tbeVar.o(i5);
        while (i2 < yheVar.c) {
            tbeVar.g(yheVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        if (list instanceof dme) {
            nfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                tbeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        tbeVar.o(i3);
        while (i2 < list.size()) {
            tbeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        if (list instanceof bfe) {
            nfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                tbeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        tbeVar.o(i3);
        while (i2 < list.size()) {
            tbeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        int i2 = 0;
        if (!(list instanceof yhe)) {
            if (!z) {
                while (i2 < list.size()) {
                    tbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            tbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += tbe.c(((Integer) list.get(i4)).intValue());
            }
            tbeVar.o(i3);
            while (i2 < list.size()) {
                tbeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yhe yheVar = (yhe) list;
        if (!z) {
            while (i2 < yheVar.c) {
                tbeVar.j(i, yheVar.i(i2));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yheVar.c; i6++) {
            i5 += tbe.c(yheVar.i(i6));
        }
        tbeVar.o(i5);
        while (i2 < yheVar.c) {
            tbeVar.k(yheVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        if (list instanceof dme) {
            nfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                tbeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += tbe.c(((Long) list.get(i4)).longValue());
        }
        tbeVar.o(i3);
        while (i2 < list.size()) {
            tbeVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        int i2 = 0;
        if (!(list instanceof yhe)) {
            if (!z) {
                while (i2 < list.size()) {
                    tbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            tbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            tbeVar.o(i3);
            while (i2 < list.size()) {
                tbeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yhe yheVar = (yhe) list;
        if (!z) {
            while (i2 < yheVar.c) {
                tbeVar.f(i, yheVar.i(i2));
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yheVar.c; i6++) {
            yheVar.i(i6);
            i5 += 4;
        }
        tbeVar.o(i5);
        while (i2 < yheVar.c) {
            tbeVar.g(yheVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, r89 r89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        tbe tbeVar = (tbe) r89Var.b;
        if (list instanceof dme) {
            nfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                tbeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        tbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        tbeVar.o(i3);
        while (i2 < list.size()) {
            tbeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

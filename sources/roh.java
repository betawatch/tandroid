// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class roh {
    public static final ltf a;

    static {
        mnh mnhVar = mnh.c;
        a = new ltf();
    }

    public static void a(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        int i2 = 0;
        if (!(list instanceof mfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    h9hVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            h9hVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += h9h.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            h9hVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                h9hVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        mfh mfhVar = (mfh) list;
        if (!z) {
            while (i2 < mfhVar.c) {
                int g = mfhVar.g(i2);
                h9hVar.n(i, (g << 1) ^ (g >> 31));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < mfhVar.c; i6++) {
            int g2 = mfhVar.g(i6);
            i5 += h9h.b((g2 << 1) ^ (g2 >> 31));
        }
        h9hVar.o(i5);
        while (i2 < mfhVar.c) {
            int g3 = mfhVar.g(i2);
            h9hVar.o((g3 << 1) ^ (g3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        if (list instanceof qjh) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                h9hVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += h9h.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        h9hVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            h9hVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        int i2 = 0;
        if (!(list instanceof mfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    h9hVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            h9hVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += h9h.b(((Integer) list.get(i4)).intValue());
            }
            h9hVar.o(i3);
            while (i2 < list.size()) {
                h9hVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mfh mfhVar = (mfh) list;
        if (!z) {
            while (i2 < mfhVar.c) {
                h9hVar.n(i, mfhVar.g(i2));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < mfhVar.c; i6++) {
            i5 += h9h.b(mfhVar.g(i6));
        }
        h9hVar.o(i5);
        while (i2 < mfhVar.c) {
            h9hVar.o(mfhVar.g(i2));
            i2++;
        }
    }

    public static void d(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        if (list instanceof qjh) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                h9hVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += h9h.c(((Long) list.get(i4)).longValue());
        }
        h9hVar.o(i3);
        while (i2 < list.size()) {
            h9hVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof mfh)) {
            int i2 = 0;
            while (i < size) {
                i2 += h9h.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        mfh mfhVar = (mfh) list;
        int i3 = 0;
        while (i < size) {
            i3 += h9h.c(mfhVar.g(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (h9h.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (h9h.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof mfh)) {
            int i2 = 0;
            while (i < size) {
                i2 += h9h.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        mfh mfhVar = (mfh) list;
        int i3 = 0;
        while (i < size) {
            i3 += h9h.c(mfhVar.g(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qjh) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += h9h.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof mfh)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += h9h.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        mfh mfhVar = (mfh) list;
        int i3 = 0;
        while (i < size) {
            int g = mfhVar.g(i);
            i3 += h9h.b((g << 1) ^ (g >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qjh) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += h9h.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof mfh)) {
            int i2 = 0;
            while (i < size) {
                i2 += h9h.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        mfh mfhVar = (mfh) list;
        int i3 = 0;
        while (i < size) {
            i3 += h9h.b(mfhVar.g(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qjh) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += h9h.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        hfh hfhVar = (hfh) obj;
        krh krhVar = hfhVar.zzc;
        krh krhVar2 = ((hfh) obj2).zzc;
        krh krhVar3 = krh.f;
        if (!krhVar3.equals(krhVar2)) {
            if (krhVar3.equals(krhVar)) {
                int i = krhVar.a + krhVar2.a;
                int[] copyOf = Arrays.copyOf(krhVar.b, i);
                System.arraycopy(krhVar2.b, 0, copyOf, krhVar.a, krhVar2.a);
                Object[] copyOf2 = Arrays.copyOf(krhVar.c, i);
                System.arraycopy(krhVar2.c, 0, copyOf2, krhVar.a, krhVar2.a);
                krhVar = new krh(i, copyOf, copyOf2, true);
            } else {
                krhVar.getClass();
                if (!krhVar2.equals(krhVar3)) {
                    if (!krhVar.e) {
                        tag.b();
                        return;
                    }
                    int i2 = krhVar.a + krhVar2.a;
                    krhVar.e(i2);
                    System.arraycopy(krhVar2.b, 0, krhVar.b, krhVar.a, krhVar2.a);
                    System.arraycopy(krhVar2.c, 0, krhVar.c, krhVar.a, krhVar2.a);
                    krhVar.a = i2;
                }
            }
        }
        hfhVar.zzc = krhVar;
    }

    public static void p(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        int i2 = h9hVar.c;
        byte[] bArr = h9hVar.b;
        if (list instanceof z5h) {
            o7f.e();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                h9hVar.o(i << 3);
                int i4 = h9hVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    h9hVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new ik2(i5, i2, 1, e);
                }
            }
            return;
        }
        h9hVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        h9hVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = h9hVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                h9hVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new ik2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        if (list instanceof eah) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                h9hVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        h9hVar.o(i3);
        while (i2 < list.size()) {
            h9hVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        int i2 = 0;
        if (!(list instanceof mfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    h9hVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            h9hVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += h9h.c(((Integer) list.get(i4)).intValue());
            }
            h9hVar.o(i3);
            while (i2 < list.size()) {
                h9hVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mfh mfhVar = (mfh) list;
        if (!z) {
            while (i2 < mfhVar.c) {
                h9hVar.j(i, mfhVar.g(i2));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < mfhVar.c; i6++) {
            i5 += h9h.c(mfhVar.g(i6));
        }
        h9hVar.o(i5);
        while (i2 < mfhVar.c) {
            h9hVar.k(mfhVar.g(i2));
            i2++;
        }
    }

    public static void s(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        int i2 = 0;
        if (!(list instanceof mfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    h9hVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            h9hVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            h9hVar.o(i3);
            while (i2 < list.size()) {
                h9hVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mfh mfhVar = (mfh) list;
        if (!z) {
            while (i2 < mfhVar.c) {
                h9hVar.f(i, mfhVar.g(i2));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < mfhVar.c; i6++) {
            mfhVar.g(i6);
            i5 += 4;
        }
        h9hVar.o(i5);
        while (i2 < mfhVar.c) {
            h9hVar.g(mfhVar.g(i2));
            i2++;
        }
    }

    public static void t(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        if (list instanceof qjh) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                h9hVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        h9hVar.o(i3);
        while (i2 < list.size()) {
            h9hVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        if (list instanceof pch) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                h9hVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        h9hVar.o(i3);
        while (i2 < list.size()) {
            h9hVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        int i2 = 0;
        if (!(list instanceof mfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    h9hVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            h9hVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += h9h.c(((Integer) list.get(i4)).intValue());
            }
            h9hVar.o(i3);
            while (i2 < list.size()) {
                h9hVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mfh mfhVar = (mfh) list;
        if (!z) {
            while (i2 < mfhVar.c) {
                h9hVar.j(i, mfhVar.g(i2));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < mfhVar.c; i6++) {
            i5 += h9h.c(mfhVar.g(i6));
        }
        h9hVar.o(i5);
        while (i2 < mfhVar.c) {
            h9hVar.k(mfhVar.g(i2));
            i2++;
        }
    }

    public static void w(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        if (list instanceof qjh) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                h9hVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += h9h.c(((Long) list.get(i4)).longValue());
        }
        h9hVar.o(i3);
        while (i2 < list.size()) {
            h9hVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        int i2 = 0;
        if (!(list instanceof mfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    h9hVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            h9hVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            h9hVar.o(i3);
            while (i2 < list.size()) {
                h9hVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mfh mfhVar = (mfh) list;
        if (!z) {
            while (i2 < mfhVar.c) {
                h9hVar.f(i, mfhVar.g(i2));
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < mfhVar.c; i6++) {
            mfhVar.g(i6);
            i5 += 4;
        }
        h9hVar.o(i5);
        while (i2 < mfhVar.c) {
            h9hVar.g(mfhVar.g(i2));
            i2++;
        }
    }

    public static void y(int i, List list, pqf pqfVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        h9h h9hVar = (h9h) pqfVar.b;
        if (list instanceof qjh) {
            o7f.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                h9hVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        h9hVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        h9hVar.o(i3);
        while (i2 < list.size()) {
            h9hVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

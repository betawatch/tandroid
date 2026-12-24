// default package

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class igf {
    public static final Class a;
    public static final pif b;
    public static final pif c;
    public static final pif d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = d(false);
        c = d(true);
        d = new pif();
    }

    public static int A(List list) {
        return list.size() << 2;
    }

    public static void B(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                n2fVar.c(i, 0);
                n2fVar.b(intValue);
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += n2f.p(((Integer) list.get(i4)).intValue());
        }
        n2fVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            n2fVar.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return n2f.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                n2fVar.c(i, 0);
                n2fVar.g(intValue);
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += n2f.t(((Integer) list.get(i4)).intValue());
        }
        n2fVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            n2fVar.g(((Integer) list.get(i5)).intValue());
        }
    }

    public static void F(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                n2fVar.c(i, 0);
                n2fVar.g((intValue << 1) ^ (intValue >> 31));
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += n2f.t((intValue2 << 1) ^ (intValue2 >> 31));
        }
        n2fVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            int intValue3 = ((Integer) list.get(i5)).intValue();
            n2fVar.g((intValue3 << 1) ^ (intValue3 >> 31));
        }
    }

    public static void G(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                n2fVar.c(i, 5);
                n2fVar.l(intValue);
                i2++;
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        n2fVar.g(i3);
        while (i2 < list.size()) {
            n2fVar.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void H(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                n2fVar.c(i, 5);
                n2fVar.l(intValue);
                i2++;
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        n2fVar.g(i3);
        while (i2 < list.size()) {
            n2fVar.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void I(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                n2fVar.c(i, 0);
                n2fVar.b(intValue);
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += n2f.p(((Integer) list.get(i4)).intValue());
        }
        n2fVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            n2fVar.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static void J(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                n2fVar.c(i, 0);
                n2fVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        n2fVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            n2fVar.a(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static int a(int i, Object obj, agf agfVar) {
        swe sweVar = (swe) obj;
        int t = n2f.t(i << 3);
        int c2 = sweVar.c();
        if (c2 == -1) {
            c2 = agfVar.zzb(sweVar);
            sweVar.b(c2);
        }
        return m0c.A(c2, c2, t);
    }

    public static int b(int i, List list, agf agfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = n2f.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            swe sweVar = (swe) list.get(i2);
            int c2 = sweVar.c();
            if (c2 == -1) {
                c2 = agfVar.zzb(sweVar);
                sweVar.b(c2);
            }
            m = m0c.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof uaf) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += n2f.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static pif d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (pif) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, dgd dgdVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        byte[] bArr = n2fVar.b;
        if (!(list instanceof haf)) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = (String) list.get(i2);
                n2fVar.c(i, 2);
                int i3 = n2fVar.d;
                try {
                    int t = n2f.t(str.length() * 3);
                    int t2 = n2f.t(str.length());
                    if (t2 == t) {
                        int i4 = i3 + t2;
                        n2fVar.d = i4;
                        int b2 = ujf.a.b(str, bArr, i4, n2fVar.e());
                        n2fVar.d = i3;
                        n2fVar.g((b2 - i3) - t2);
                        n2fVar.d = b2;
                    } else {
                        n2fVar.g(ujf.a(str));
                        n2fVar.d = ujf.a.b(str, bArr, n2fVar.d, n2fVar.e());
                    }
                } catch (ckf e) {
                    n2fVar.d = i3;
                    n2f.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                    byte[] bytes = str.getBytes(j7f.a);
                    try {
                        n2fVar.g(bytes.length);
                        n2fVar.k(bytes, 0, bytes.length);
                    } catch (IndexOutOfBoundsException e2) {
                        throw new o2f(e2);
                    } catch (o2f e3) {
                        throw e3;
                    }
                } catch (IndexOutOfBoundsException e4) {
                    throw new o2f(e4);
                }
            }
            return;
        }
        haf hafVar = (haf) list;
        for (int i5 = 0; i5 < list.size(); i5++) {
            Object e5 = hafVar.e(i5);
            if (e5 instanceof String) {
                String str2 = (String) e5;
                n2fVar.c(i, 2);
                int i6 = n2fVar.d;
                try {
                    int t3 = n2f.t(str2.length() * 3);
                    int t4 = n2f.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        n2fVar.d = i7;
                        int b3 = ujf.a.b(str2, bArr, i7, n2fVar.e());
                        n2fVar.d = i6;
                        n2fVar.g((b3 - i6) - t4);
                        n2fVar.d = b3;
                    } else {
                        n2fVar.g(ujf.a(str2));
                        n2fVar.d = ujf.a.b(str2, bArr, n2fVar.d, n2fVar.e());
                    }
                } catch (ckf e6) {
                    n2fVar.d = i6;
                    n2f.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(j7f.a);
                    try {
                        n2fVar.g(bytes2.length);
                        n2fVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new o2f(e7);
                    } catch (o2f e8) {
                        throw e8;
                    }
                } catch (IndexOutOfBoundsException e9) {
                    throw new o2f(e9);
                }
            } else {
                u1f u1fVar = (u1f) e5;
                n2fVar.c(i, 2);
                n2fVar.g(u1fVar.i());
                n2fVar.k(u1fVar.b, u1fVar.m(), u1fVar.i());
            }
        }
    }

    public static void f(int i, List list, dgd dgdVar, agf agfVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        dgdVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            dgdVar.b(i, list.get(i2), agfVar);
        }
    }

    public static void g(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                n2fVar.c(i, 1);
                n2fVar.j(doubleToRawLongBits);
                i2++;
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        n2fVar.g(i3);
        while (i2 < list.size()) {
            n2fVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void h(pif pifVar, q6f q6fVar, q6f q6fVar2) {
        pifVar.getClass();
        tif tifVar = q6fVar.zzb;
        tif tifVar2 = q6fVar2.zzb;
        if (!tifVar2.equals(tif.f)) {
            int i = tifVar.a + tifVar2.a;
            int[] copyOf = Arrays.copyOf(tifVar.b, i);
            System.arraycopy(tifVar2.b, 0, copyOf, tifVar.a, tifVar2.a);
            Object[] copyOf2 = Arrays.copyOf(tifVar.c, i);
            System.arraycopy(tifVar2.c, 0, copyOf2, tifVar.a, tifVar2.a);
            tifVar = new tif(i, copyOf, copyOf2, true);
        }
        q6fVar.zzb = tifVar;
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int j(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int m = n2f.m(i) * size;
        if (!(list instanceof haf)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof u1f) {
                    int i3 = ((u1f) obj).i();
                    m = m0c.A(i3, i3, m);
                } else {
                    m = n2f.f((String) obj) + m;
                }
                i2++;
            }
            return m;
        }
        haf hafVar = (haf) list;
        while (i2 < size) {
            Object e = hafVar.e(i2);
            if (e instanceof u1f) {
                int i4 = ((u1f) e).i();
                m = m0c.A(i4, i4, m);
            } else {
                m = n2f.f((String) e) + m;
            }
            i2++;
        }
        return m;
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof uaf) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += n2f.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, dgd dgdVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        dgdVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            n2f n2fVar = (n2f) dgdVar.b;
            u1f u1fVar = (u1f) list.get(i2);
            n2fVar.c(i, 2);
            n2fVar.g(u1fVar.i());
            n2fVar.k(u1fVar.b, u1fVar.m(), u1fVar.i());
        }
    }

    public static void m(int i, List list, dgd dgdVar, agf agfVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        dgdVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            dgdVar.g(i, list.get(i2), agfVar);
        }
    }

    public static void n(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                n2fVar.c(i, 5);
                n2fVar.l(floatToRawIntBits);
                i2++;
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        n2fVar.g(i3);
        while (i2 < list.size()) {
            n2fVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = n2f.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((u1f) list.get(i2)).i();
            m = m0c.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof uaf)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += n2f.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            xu2.t(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static void q(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                n2fVar.c(i, 0);
                n2fVar.d(longValue);
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += n2f.o(((Long) list.get(i4)).longValue());
        }
        n2fVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            n2fVar.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z6f)) {
            int i2 = 0;
            while (i < size) {
                i2 += n2f.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        z6f z6fVar = (z6f) list;
        int i3 = 0;
        while (i < size) {
            z6fVar.j(i);
            i3 += n2f.p(z6fVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                n2fVar.c(i, 0);
                n2fVar.d(longValue);
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += n2f.o(((Long) list.get(i4)).longValue());
        }
        n2fVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            n2fVar.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z6f)) {
            int i2 = 0;
            while (i < size) {
                i2 += n2f.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        z6f z6fVar = (z6f) list;
        int i3 = 0;
        while (i < size) {
            z6fVar.j(i);
            i3 += n2f.p(z6fVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                n2fVar.c(i, 0);
                n2fVar.d((longValue << 1) ^ (longValue >> 63));
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += n2f.o((longValue2 << 1) ^ (longValue2 >> 63));
        }
        n2fVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            long longValue3 = ((Long) list.get(i5)).longValue();
            n2fVar.d((longValue3 << 1) ^ (longValue3 >> 63));
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z6f)) {
            int i2 = 0;
            while (i < size) {
                i2 += n2f.t(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        z6f z6fVar = (z6f) list;
        int i3 = 0;
        while (i < size) {
            z6fVar.j(i);
            i3 += n2f.t(z6fVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                n2fVar.c(i, 1);
                n2fVar.j(longValue);
                i2++;
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        n2fVar.g(i3);
        while (i2 < list.size()) {
            n2fVar.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z6f)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += n2f.t((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        z6f z6fVar = (z6f) list;
        int i3 = 0;
        while (i < size) {
            z6fVar.j(i);
            int i4 = z6fVar.b[i];
            i3 += n2f.t((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static void y(int i, List list, dgd dgdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        n2f n2fVar = (n2f) dgdVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                n2fVar.c(i, 1);
                n2fVar.j(longValue);
                i2++;
            }
            return;
        }
        n2fVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        n2fVar.g(i3);
        while (i2 < list.size()) {
            n2fVar.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return n2f.v(i) * size;
    }
}

// default package

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class iai {
    public static final Class a;
    public static final oci b;
    public static final oci c;
    public static final oci d;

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
        d = new oci();
    }

    public static int A(List list) {
        return list.size() << 2;
    }

    public static void B(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nwhVar.c(i, 0);
                nwhVar.b(intValue);
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += nwh.p(((Integer) list.get(i4)).intValue());
        }
        nwhVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            nwhVar.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return nwh.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nwhVar.c(i, 0);
                nwhVar.g(intValue);
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += nwh.t(((Integer) list.get(i4)).intValue());
        }
        nwhVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            nwhVar.g(((Integer) list.get(i5)).intValue());
        }
    }

    public static void F(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nwhVar.c(i, 0);
                nwhVar.g((intValue << 1) ^ (intValue >> 31));
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += nwh.t((intValue2 << 1) ^ (intValue2 >> 31));
        }
        nwhVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            int intValue3 = ((Integer) list.get(i5)).intValue();
            nwhVar.g((intValue3 << 1) ^ (intValue3 >> 31));
        }
    }

    public static void G(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nwhVar.c(i, 5);
                nwhVar.l(intValue);
                i2++;
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        nwhVar.g(i3);
        while (i2 < list.size()) {
            nwhVar.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void H(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nwhVar.c(i, 5);
                nwhVar.l(intValue);
                i2++;
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        nwhVar.g(i3);
        while (i2 < list.size()) {
            nwhVar.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void I(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                nwhVar.c(i, 0);
                nwhVar.b(intValue);
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += nwh.p(((Integer) list.get(i4)).intValue());
        }
        nwhVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            nwhVar.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static void J(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                nwhVar.c(i, 0);
                nwhVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        nwhVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            nwhVar.a(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static int a(int i, Object obj, aai aaiVar) {
        sqh sqhVar = (sqh) obj;
        int t = nwh.t(i << 3);
        int c2 = sqhVar.c();
        if (c2 == -1) {
            c2 = aaiVar.zzb(sqhVar);
            sqhVar.b(c2);
        }
        return zlg.p(c2, c2, t);
    }

    public static int b(int i, List list, aai aaiVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = nwh.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            sqh sqhVar = (sqh) list.get(i2);
            int c2 = sqhVar.c();
            if (c2 == -1) {
                c2 = aaiVar.zzb(sqhVar);
                sqhVar.b(c2);
            }
            m = zlg.p(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof t4i) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += nwh.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static oci d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (oci) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, cla claVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        byte[] bArr = nwhVar.b;
        if (!(list instanceof g4i)) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = (String) list.get(i2);
                nwhVar.c(i, 2);
                int i3 = nwhVar.d;
                try {
                    int t = nwh.t(str.length() * 3);
                    int t2 = nwh.t(str.length());
                    if (t2 == t) {
                        int i4 = i3 + t2;
                        nwhVar.d = i4;
                        int b2 = sdi.a.b(str, bArr, i4, nwhVar.e());
                        nwhVar.d = i3;
                        nwhVar.g((b2 - i3) - t2);
                        nwhVar.d = b2;
                    } else {
                        nwhVar.g(sdi.a(str));
                        nwhVar.d = sdi.a.b(str, bArr, nwhVar.d, nwhVar.e());
                    }
                } catch (bei e) {
                    nwhVar.d = i3;
                    nwh.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                    byte[] bytes = str.getBytes(i1i.a);
                    try {
                        nwhVar.g(bytes.length);
                        nwhVar.k(bytes, 0, bytes.length);
                    } catch (IndexOutOfBoundsException e2) {
                        throw new owh(e2);
                    } catch (owh e3) {
                        throw e3;
                    }
                } catch (IndexOutOfBoundsException e4) {
                    throw new owh(e4);
                }
            }
            return;
        }
        g4i g4iVar = (g4i) list;
        for (int i5 = 0; i5 < list.size(); i5++) {
            Object e5 = g4iVar.e(i5);
            if (e5 instanceof String) {
                String str2 = (String) e5;
                nwhVar.c(i, 2);
                int i6 = nwhVar.d;
                try {
                    int t3 = nwh.t(str2.length() * 3);
                    int t4 = nwh.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        nwhVar.d = i7;
                        int b3 = sdi.a.b(str2, bArr, i7, nwhVar.e());
                        nwhVar.d = i6;
                        nwhVar.g((b3 - i6) - t4);
                        nwhVar.d = b3;
                    } else {
                        nwhVar.g(sdi.a(str2));
                        nwhVar.d = sdi.a.b(str2, bArr, nwhVar.d, nwhVar.e());
                    }
                } catch (bei e6) {
                    nwhVar.d = i6;
                    nwh.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(i1i.a);
                    try {
                        nwhVar.g(bytes2.length);
                        nwhVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new owh(e7);
                    } catch (owh e8) {
                        throw e8;
                    }
                } catch (IndexOutOfBoundsException e9) {
                    throw new owh(e9);
                }
            } else {
                uvh uvhVar = (uvh) e5;
                nwhVar.c(i, 2);
                nwhVar.g(uvhVar.g());
                nwhVar.k(uvhVar.b, uvhVar.m(), uvhVar.g());
            }
        }
    }

    public static void f(int i, List list, cla claVar, aai aaiVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        claVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            claVar.A(i, list.get(i2), aaiVar);
        }
    }

    public static void g(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                nwhVar.c(i, 1);
                nwhVar.j(doubleToRawLongBits);
                i2++;
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        nwhVar.g(i3);
        while (i2 < list.size()) {
            nwhVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void h(oci ociVar, p0i p0iVar, p0i p0iVar2) {
        ociVar.getClass();
        sci sciVar = p0iVar.zzb;
        sci sciVar2 = p0iVar2.zzb;
        if (!sciVar2.equals(sci.f)) {
            int i = sciVar.a + sciVar2.a;
            int[] copyOf = Arrays.copyOf(sciVar.b, i);
            System.arraycopy(sciVar2.b, 0, copyOf, sciVar.a, sciVar2.a);
            Object[] copyOf2 = Arrays.copyOf(sciVar.c, i);
            System.arraycopy(sciVar2.c, 0, copyOf2, sciVar.a, sciVar2.a);
            sciVar = new sci(i, copyOf, copyOf2, true);
        }
        p0iVar.zzb = sciVar;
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
        int m = nwh.m(i) * size;
        if (!(list instanceof g4i)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof uvh) {
                    int g = ((uvh) obj).g();
                    m = zlg.p(g, g, m);
                } else {
                    m = nwh.f((String) obj) + m;
                }
                i2++;
            }
            return m;
        }
        g4i g4iVar = (g4i) list;
        while (i2 < size) {
            Object e = g4iVar.e(i2);
            if (e instanceof uvh) {
                int g2 = ((uvh) e).g();
                m = zlg.p(g2, g2, m);
            } else {
                m = nwh.f((String) e) + m;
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
        if (list instanceof t4i) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += nwh.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, cla claVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        claVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            nwh nwhVar = (nwh) claVar.b;
            uvh uvhVar = (uvh) list.get(i2);
            nwhVar.c(i, 2);
            nwhVar.g(uvhVar.g());
            nwhVar.k(uvhVar.b, uvhVar.m(), uvhVar.g());
        }
    }

    public static void m(int i, List list, cla claVar, aai aaiVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        claVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            claVar.D(i, list.get(i2), aaiVar);
        }
    }

    public static void n(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                nwhVar.c(i, 5);
                nwhVar.l(floatToRawIntBits);
                i2++;
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        nwhVar.g(i3);
        while (i2 < list.size()) {
            nwhVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = nwh.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((uvh) list.get(i2)).g();
            m = zlg.p(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof t4i)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += nwh.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            sr2.t(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static void q(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                nwhVar.c(i, 0);
                nwhVar.d(longValue);
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += nwh.o(((Long) list.get(i4)).longValue());
        }
        nwhVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            nwhVar.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y0i)) {
            int i2 = 0;
            while (i < size) {
                i2 += nwh.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        y0i y0iVar = (y0i) list;
        int i3 = 0;
        while (i < size) {
            y0iVar.h(i);
            i3 += nwh.p(y0iVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                nwhVar.c(i, 0);
                nwhVar.d(longValue);
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += nwh.o(((Long) list.get(i4)).longValue());
        }
        nwhVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            nwhVar.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y0i)) {
            int i2 = 0;
            while (i < size) {
                i2 += nwh.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        y0i y0iVar = (y0i) list;
        int i3 = 0;
        while (i < size) {
            y0iVar.h(i);
            i3 += nwh.p(y0iVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                nwhVar.c(i, 0);
                nwhVar.d((longValue << 1) ^ (longValue >> 63));
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += nwh.o((longValue2 << 1) ^ (longValue2 >> 63));
        }
        nwhVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            long longValue3 = ((Long) list.get(i5)).longValue();
            nwhVar.d((longValue3 << 1) ^ (longValue3 >> 63));
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y0i)) {
            int i2 = 0;
            while (i < size) {
                i2 += nwh.t(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        y0i y0iVar = (y0i) list;
        int i3 = 0;
        while (i < size) {
            y0iVar.h(i);
            i3 += nwh.t(y0iVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                nwhVar.c(i, 1);
                nwhVar.j(longValue);
                i2++;
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        nwhVar.g(i3);
        while (i2 < list.size()) {
            nwhVar.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y0i)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += nwh.t((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        y0i y0iVar = (y0i) list;
        int i3 = 0;
        while (i < size) {
            y0iVar.h(i);
            int i4 = y0iVar.b[i];
            i3 += nwh.t((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static void y(int i, List list, cla claVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nwh nwhVar = (nwh) claVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                nwhVar.c(i, 1);
                nwhVar.j(longValue);
                i2++;
            }
            return;
        }
        nwhVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        nwhVar.g(i3);
        while (i2 < list.size()) {
            nwhVar.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return nwh.v(i) * size;
    }
}

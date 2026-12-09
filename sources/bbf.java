// default package

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class bbf {
    public static final Class a;
    public static final idf b;
    public static final idf c;
    public static final idf d;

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
        d = new idf();
    }

    public static int A(List list) {
        return list.size() << 2;
    }

    public static void B(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gxeVar.c(i, 0);
                gxeVar.b(intValue);
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gxe.p(((Integer) list.get(i4)).intValue());
        }
        gxeVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            gxeVar.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return gxe.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gxeVar.c(i, 0);
                gxeVar.g(intValue);
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gxe.t(((Integer) list.get(i4)).intValue());
        }
        gxeVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            gxeVar.g(((Integer) list.get(i5)).intValue());
        }
    }

    public static void F(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gxeVar.c(i, 0);
                gxeVar.g((intValue << 1) ^ (intValue >> 31));
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += gxe.t((intValue2 << 1) ^ (intValue2 >> 31));
        }
        gxeVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            int intValue3 = ((Integer) list.get(i5)).intValue();
            gxeVar.g((intValue3 << 1) ^ (intValue3 >> 31));
        }
    }

    public static void G(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gxeVar.c(i, 5);
                gxeVar.l(intValue);
                i2++;
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        gxeVar.g(i3);
        while (i2 < list.size()) {
            gxeVar.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void H(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gxeVar.c(i, 5);
                gxeVar.l(intValue);
                i2++;
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        gxeVar.g(i3);
        while (i2 < list.size()) {
            gxeVar.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void I(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gxeVar.c(i, 0);
                gxeVar.b(intValue);
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gxe.p(((Integer) list.get(i4)).intValue());
        }
        gxeVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            gxeVar.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static void J(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                gxeVar.c(i, 0);
                gxeVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        gxeVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            gxeVar.a(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static int a(int i, Object obj, taf tafVar) {
        lre lreVar = (lre) obj;
        int t = gxe.t(i << 3);
        int c2 = lreVar.c();
        if (c2 == -1) {
            c2 = tafVar.zzb(lreVar);
            lreVar.b(c2);
        }
        return kwb.A(c2, c2, t);
    }

    public static int b(int i, List list, taf tafVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = gxe.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            lre lreVar = (lre) list.get(i2);
            int c2 = lreVar.c();
            if (c2 == -1) {
                c2 = tafVar.zzb(lreVar);
                lreVar.b(c2);
            }
            m = kwb.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof n5f) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gxe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static idf d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (idf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, zxe zxeVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        byte[] bArr = gxeVar.b;
        if (!(list instanceof a5f)) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = (String) list.get(i2);
                gxeVar.c(i, 2);
                int i3 = gxeVar.d;
                try {
                    int t = gxe.t(str.length() * 3);
                    int t2 = gxe.t(str.length());
                    if (t2 == t) {
                        int i4 = i3 + t2;
                        gxeVar.d = i4;
                        int b2 = nef.a.b(str, bArr, i4, gxeVar.e());
                        gxeVar.d = i3;
                        gxeVar.g((b2 - i3) - t2);
                        gxeVar.d = b2;
                    } else {
                        gxeVar.g(nef.a(str));
                        gxeVar.d = nef.a.b(str, bArr, gxeVar.d, gxeVar.e());
                    }
                } catch (IndexOutOfBoundsException e) {
                    throw new hxe(e);
                } catch (vef e2) {
                    gxeVar.d = i3;
                    gxe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                    byte[] bytes = str.getBytes(c2f.a);
                    try {
                        gxeVar.g(bytes.length);
                        gxeVar.k(bytes, 0, bytes.length);
                    } catch (hxe e3) {
                        throw e3;
                    } catch (IndexOutOfBoundsException e4) {
                        throw new hxe(e4);
                    }
                }
            }
            return;
        }
        a5f a5fVar = (a5f) list;
        for (int i5 = 0; i5 < list.size(); i5++) {
            Object d2 = a5fVar.d(i5);
            if (d2 instanceof String) {
                String str2 = (String) d2;
                gxeVar.c(i, 2);
                int i6 = gxeVar.d;
                try {
                    int t3 = gxe.t(str2.length() * 3);
                    int t4 = gxe.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        gxeVar.d = i7;
                        int b3 = nef.a.b(str2, bArr, i7, gxeVar.e());
                        gxeVar.d = i6;
                        gxeVar.g((b3 - i6) - t4);
                        gxeVar.d = b3;
                    } else {
                        gxeVar.g(nef.a(str2));
                        gxeVar.d = nef.a.b(str2, bArr, gxeVar.d, gxeVar.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new hxe(e5);
                } catch (vef e6) {
                    gxeVar.d = i6;
                    gxe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(c2f.a);
                    try {
                        gxeVar.g(bytes2.length);
                        gxeVar.k(bytes2, 0, bytes2.length);
                    } catch (hxe e7) {
                        throw e7;
                    } catch (IndexOutOfBoundsException e8) {
                        throw new hxe(e8);
                    }
                }
            } else {
                nwe nweVar = (nwe) d2;
                gxeVar.c(i, 2);
                gxeVar.g(nweVar.i());
                gxeVar.k(nweVar.b, nweVar.m(), nweVar.i());
            }
        }
    }

    public static void f(int i, List list, zxe zxeVar, taf tafVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zxeVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            zxeVar.a(i, list.get(i2), tafVar);
        }
    }

    public static void g(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                gxeVar.c(i, 1);
                gxeVar.j(doubleToRawLongBits);
                i2++;
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        gxeVar.g(i3);
        while (i2 < list.size()) {
            gxeVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void h(idf idfVar, j1f j1fVar, j1f j1fVar2) {
        idfVar.getClass();
        mdf mdfVar = j1fVar.zzb;
        mdf mdfVar2 = j1fVar2.zzb;
        if (!mdfVar2.equals(mdf.f)) {
            int i = mdfVar.a + mdfVar2.a;
            int[] copyOf = Arrays.copyOf(mdfVar.b, i);
            System.arraycopy(mdfVar2.b, 0, copyOf, mdfVar.a, mdfVar2.a);
            Object[] copyOf2 = Arrays.copyOf(mdfVar.c, i);
            System.arraycopy(mdfVar2.c, 0, copyOf2, mdfVar.a, mdfVar2.a);
            mdfVar = new mdf(i, copyOf, copyOf2, true);
        }
        j1fVar.zzb = mdfVar;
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
        int m = gxe.m(i) * size;
        if (!(list instanceof a5f)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof nwe) {
                    int i3 = ((nwe) obj).i();
                    m = kwb.A(i3, i3, m);
                } else {
                    m = gxe.f((String) obj) + m;
                }
                i2++;
            }
            return m;
        }
        a5f a5fVar = (a5f) list;
        while (i2 < size) {
            Object d2 = a5fVar.d(i2);
            if (d2 instanceof nwe) {
                int i4 = ((nwe) d2).i();
                m = kwb.A(i4, i4, m);
            } else {
                m = gxe.f((String) d2) + m;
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
        if (list instanceof n5f) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gxe.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, zxe zxeVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zxeVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            gxe gxeVar = (gxe) zxeVar.a;
            nwe nweVar = (nwe) list.get(i2);
            gxeVar.c(i, 2);
            gxeVar.g(nweVar.i());
            gxeVar.k(nweVar.b, nweVar.m(), nweVar.i());
        }
    }

    public static void m(int i, List list, zxe zxeVar, taf tafVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zxeVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            zxeVar.c(i, list.get(i2), tafVar);
        }
    }

    public static void n(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                gxeVar.c(i, 5);
                gxeVar.l(floatToRawIntBits);
                i2++;
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        gxeVar.g(i3);
        while (i2 < list.size()) {
            gxeVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = gxe.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((nwe) list.get(i2)).i();
            m = kwb.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof n5f)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += gxe.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            lu2.t(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static void q(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                gxeVar.c(i, 0);
                gxeVar.d(longValue);
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gxe.o(((Long) list.get(i4)).longValue());
        }
        gxeVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            gxeVar.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof s1f)) {
            int i2 = 0;
            while (i < size) {
                i2 += gxe.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        s1f s1fVar = (s1f) list;
        int i3 = 0;
        while (i < size) {
            s1fVar.j(i);
            i3 += gxe.p(s1fVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                gxeVar.c(i, 0);
                gxeVar.d(longValue);
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gxe.o(((Long) list.get(i4)).longValue());
        }
        gxeVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            gxeVar.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof s1f)) {
            int i2 = 0;
            while (i < size) {
                i2 += gxe.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        s1f s1fVar = (s1f) list;
        int i3 = 0;
        while (i < size) {
            s1fVar.j(i);
            i3 += gxe.p(s1fVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                gxeVar.c(i, 0);
                gxeVar.d((longValue << 1) ^ (longValue >> 63));
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += gxe.o((longValue2 << 1) ^ (longValue2 >> 63));
        }
        gxeVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            long longValue3 = ((Long) list.get(i5)).longValue();
            gxeVar.d((longValue3 << 1) ^ (longValue3 >> 63));
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof s1f)) {
            int i2 = 0;
            while (i < size) {
                i2 += gxe.t(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        s1f s1fVar = (s1f) list;
        int i3 = 0;
        while (i < size) {
            s1fVar.j(i);
            i3 += gxe.t(s1fVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                gxeVar.c(i, 1);
                gxeVar.j(longValue);
                i2++;
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        gxeVar.g(i3);
        while (i2 < list.size()) {
            gxeVar.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof s1f)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += gxe.t((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        s1f s1fVar = (s1f) list;
        int i3 = 0;
        while (i < size) {
            s1fVar.j(i);
            int i4 = s1fVar.b[i];
            i3 += gxe.t((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static void y(int i, List list, zxe zxeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gxe gxeVar = (gxe) zxeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                gxeVar.c(i, 1);
                gxeVar.j(longValue);
                i2++;
            }
            return;
        }
        gxeVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        gxeVar.g(i3);
        while (i2 < list.size()) {
            gxeVar.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return gxe.v(i) * size;
    }
}

// default package

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class j7h {
    public static final Class a;
    public static final q9h b;
    public static final q9h c;
    public static final q9h d;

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
        d = new q9h();
    }

    public static int A(List list) {
        return list.size() << 2;
    }

    public static void B(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                qtgVar.c(i, 0);
                qtgVar.b(intValue);
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += qtg.p(((Integer) list.get(i4)).intValue());
        }
        qtgVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            qtgVar.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return qtg.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                qtgVar.c(i, 0);
                qtgVar.g(intValue);
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += qtg.t(((Integer) list.get(i4)).intValue());
        }
        qtgVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            qtgVar.g(((Integer) list.get(i5)).intValue());
        }
    }

    public static void F(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                qtgVar.c(i, 0);
                qtgVar.g((intValue << 1) ^ (intValue >> 31));
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += qtg.t((intValue2 << 1) ^ (intValue2 >> 31));
        }
        qtgVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            int intValue3 = ((Integer) list.get(i5)).intValue();
            qtgVar.g((intValue3 << 1) ^ (intValue3 >> 31));
        }
    }

    public static void G(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                qtgVar.c(i, 5);
                qtgVar.l(intValue);
                i2++;
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        qtgVar.g(i3);
        while (i2 < list.size()) {
            qtgVar.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void H(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                qtgVar.c(i, 5);
                qtgVar.l(intValue);
                i2++;
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        qtgVar.g(i3);
        while (i2 < list.size()) {
            qtgVar.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void I(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                qtgVar.c(i, 0);
                qtgVar.b(intValue);
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += qtg.p(((Integer) list.get(i4)).intValue());
        }
        qtgVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            qtgVar.b(((Integer) list.get(i5)).intValue());
        }
    }

    public static void J(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                qtgVar.c(i, 0);
                qtgVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        qtgVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            qtgVar.a(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static int a(int i, Object obj, c7h c7hVar) {
        vng vngVar = (vng) obj;
        int t = qtg.t(i << 3);
        int c2 = vngVar.c();
        if (c2 == -1) {
            c2 = c7hVar.zzb(vngVar);
            vngVar.b(c2);
        }
        return vsf.l(c2, c2, t);
    }

    public static int b(int i, List list, c7h c7hVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = qtg.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            vng vngVar = (vng) list.get(i2);
            int c2 = vngVar.c();
            if (c2 == -1) {
                c2 = c7hVar.zzb(vngVar);
                vngVar.b(c2);
            }
            m = vsf.l(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof w1h) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += qtg.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static q9h d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (q9h) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, eff effVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        byte[] bArr = qtgVar.b;
        if (!(list instanceof j1h)) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = (String) list.get(i2);
                qtgVar.c(i, 2);
                int i3 = qtgVar.d;
                try {
                    int t = qtg.t(str.length() * 3);
                    int t2 = qtg.t(str.length());
                    if (t2 == t) {
                        int i4 = i3 + t2;
                        qtgVar.d = i4;
                        int b2 = vah.a.b(str, bArr, i4, qtgVar.e());
                        qtgVar.d = i3;
                        qtgVar.g((b2 - i3) - t2);
                        qtgVar.d = b2;
                    } else {
                        qtgVar.g(vah.a(str));
                        qtgVar.d = vah.a.b(str, bArr, qtgVar.d, qtgVar.e());
                    }
                } catch (ebh e) {
                    qtgVar.d = i3;
                    qtg.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                    byte[] bytes = str.getBytes(lyg.a);
                    try {
                        qtgVar.g(bytes.length);
                        qtgVar.k(bytes, 0, bytes.length);
                    } catch (IndexOutOfBoundsException e2) {
                        throw new rtg(e2);
                    } catch (rtg e3) {
                        throw e3;
                    }
                } catch (IndexOutOfBoundsException e4) {
                    throw new rtg(e4);
                }
            }
            return;
        }
        j1h j1hVar = (j1h) list;
        for (int i5 = 0; i5 < list.size(); i5++) {
            Object e5 = j1hVar.e(i5);
            if (e5 instanceof String) {
                String str2 = (String) e5;
                qtgVar.c(i, 2);
                int i6 = qtgVar.d;
                try {
                    int t3 = qtg.t(str2.length() * 3);
                    int t4 = qtg.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        qtgVar.d = i7;
                        int b3 = vah.a.b(str2, bArr, i7, qtgVar.e());
                        qtgVar.d = i6;
                        qtgVar.g((b3 - i6) - t4);
                        qtgVar.d = b3;
                    } else {
                        qtgVar.g(vah.a(str2));
                        qtgVar.d = vah.a.b(str2, bArr, qtgVar.d, qtgVar.e());
                    }
                } catch (ebh e6) {
                    qtgVar.d = i6;
                    qtg.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(lyg.a);
                    try {
                        qtgVar.g(bytes2.length);
                        qtgVar.k(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e7) {
                        throw new rtg(e7);
                    } catch (rtg e8) {
                        throw e8;
                    }
                } catch (IndexOutOfBoundsException e9) {
                    throw new rtg(e9);
                }
            } else {
                xsg xsgVar = (xsg) e5;
                qtgVar.c(i, 2);
                qtgVar.g(xsgVar.g());
                qtgVar.k(xsgVar.b, xsgVar.m(), xsgVar.g());
            }
        }
    }

    public static void f(int i, List list, eff effVar, c7h c7hVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        effVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            effVar.a(i, list.get(i2), c7hVar);
        }
    }

    public static void g(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                qtgVar.c(i, 1);
                qtgVar.j(doubleToRawLongBits);
                i2++;
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        qtgVar.g(i3);
        while (i2 < list.size()) {
            qtgVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void h(q9h q9hVar, sxg sxgVar, sxg sxgVar2) {
        q9hVar.getClass();
        u9h u9hVar = sxgVar.zzb;
        u9h u9hVar2 = sxgVar2.zzb;
        if (!u9hVar2.equals(u9h.f)) {
            int i = u9hVar.a + u9hVar2.a;
            int[] copyOf = Arrays.copyOf(u9hVar.b, i);
            System.arraycopy(u9hVar2.b, 0, copyOf, u9hVar.a, u9hVar2.a);
            Object[] copyOf2 = Arrays.copyOf(u9hVar.c, i);
            System.arraycopy(u9hVar2.c, 0, copyOf2, u9hVar.a, u9hVar2.a);
            u9hVar = new u9h(i, copyOf, copyOf2, true);
        }
        sxgVar.zzb = u9hVar;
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
        int m = qtg.m(i) * size;
        if (!(list instanceof j1h)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof xsg) {
                    int g = ((xsg) obj).g();
                    m = vsf.l(g, g, m);
                } else {
                    m = qtg.f((String) obj) + m;
                }
                i2++;
            }
            return m;
        }
        j1h j1hVar = (j1h) list;
        while (i2 < size) {
            Object e = j1hVar.e(i2);
            if (e instanceof xsg) {
                int g2 = ((xsg) e).g();
                m = vsf.l(g2, g2, m);
            } else {
                m = qtg.f((String) e) + m;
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
        if (list instanceof w1h) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += qtg.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, eff effVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        effVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            qtg qtgVar = (qtg) effVar.b;
            xsg xsgVar = (xsg) list.get(i2);
            qtgVar.c(i, 2);
            qtgVar.g(xsgVar.g());
            qtgVar.k(xsgVar.b, xsgVar.m(), xsgVar.g());
        }
    }

    public static void m(int i, List list, eff effVar, c7h c7hVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        effVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            effVar.c(i, list.get(i2), c7hVar);
        }
    }

    public static void n(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                qtgVar.c(i, 5);
                qtgVar.l(floatToRawIntBits);
                i2++;
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        qtgVar.g(i3);
        while (i2 < list.size()) {
            qtgVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = qtg.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((xsg) list.get(i2)).g();
            m = vsf.l(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof w1h)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += qtg.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            rw2.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static void q(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                qtgVar.c(i, 0);
                qtgVar.d(longValue);
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += qtg.o(((Long) list.get(i4)).longValue());
        }
        qtgVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            qtgVar.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof byg)) {
            int i2 = 0;
            while (i < size) {
                i2 += qtg.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        byg bygVar = (byg) list;
        int i3 = 0;
        while (i < size) {
            bygVar.h(i);
            i3 += qtg.p(bygVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                qtgVar.c(i, 0);
                qtgVar.d(longValue);
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += qtg.o(((Long) list.get(i4)).longValue());
        }
        qtgVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            qtgVar.d(((Long) list.get(i5)).longValue());
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof byg)) {
            int i2 = 0;
            while (i < size) {
                i2 += qtg.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        byg bygVar = (byg) list;
        int i3 = 0;
        while (i < size) {
            bygVar.h(i);
            i3 += qtg.p(bygVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long longValue = ((Long) list.get(i2)).longValue();
                qtgVar.c(i, 0);
                qtgVar.d((longValue << 1) ^ (longValue >> 63));
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += qtg.o((longValue2 << 1) ^ (longValue2 >> 63));
        }
        qtgVar.g(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            long longValue3 = ((Long) list.get(i5)).longValue();
            qtgVar.d((longValue3 << 1) ^ (longValue3 >> 63));
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof byg)) {
            int i2 = 0;
            while (i < size) {
                i2 += qtg.t(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        byg bygVar = (byg) list;
        int i3 = 0;
        while (i < size) {
            bygVar.h(i);
            i3 += qtg.t(bygVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                qtgVar.c(i, 1);
                qtgVar.j(longValue);
                i2++;
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        qtgVar.g(i3);
        while (i2 < list.size()) {
            qtgVar.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof byg)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += qtg.t((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        byg bygVar = (byg) list;
        int i3 = 0;
        while (i < size) {
            bygVar.h(i);
            int i4 = bygVar.b[i];
            i3 += qtg.t((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static void y(int i, List list, eff effVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        qtg qtgVar = (qtg) effVar.b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                qtgVar.c(i, 1);
                qtgVar.j(longValue);
                i2++;
            }
            return;
        }
        qtgVar.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        qtgVar.g(i3);
        while (i2 < list.size()) {
            qtgVar.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return qtg.v(i) * size;
    }
}

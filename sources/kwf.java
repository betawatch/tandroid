// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class kwf {
    public static final Class a;
    public static final twf b;
    public static final twf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        twf twfVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                twfVar = (twf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = twfVar;
        c = new twf();
    }

    public static void a(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                xtfVar.j(i << 3);
                xtfVar.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += xtf.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            xtfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                xtfVar.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += xtf.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            xtfVar.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                xtfVar.j(i << 3);
                xtfVar.j(intValue);
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += xtf.o(((Integer) list.get(i4)).intValue());
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xtfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += xtf.p(((Long) list.get(i4)).longValue());
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.l(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof muf)) {
            int i2 = 0;
            while (i < size) {
                i2 += xtf.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        muf mufVar = (muf) list;
        int i3 = 0;
        while (i < size) {
            mufVar.i(i);
            i3 += xtf.m(mufVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xtf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xtf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof muf)) {
            int i2 = 0;
            while (i < size) {
                i2 += xtf.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        muf mufVar = (muf) list;
        int i3 = 0;
        while (i < size) {
            mufVar.i(i);
            i3 += xtf.m(mufVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof pvf)) {
            int i2 = 0;
            while (i < size) {
                i2 += xtf.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        pvf pvfVar = (pvf) list;
        int i3 = 0;
        while (i < size) {
            pvfVar.i(i);
            i3 += xtf.p(pvfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof muf)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += xtf.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        muf mufVar = (muf) list;
        int i3 = 0;
        while (i < size) {
            mufVar.i(i);
            int i4 = mufVar.b[i];
            i3 += xtf.o((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof pvf)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += xtf.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        pvf pvfVar = (pvf) list;
        int i3 = 0;
        while (i < size) {
            pvfVar.i(i);
            long j = pvfVar.b[i];
            i3 += xtf.p((j << 1) ^ (j >> 63));
            i++;
        }
        return i3;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof muf)) {
            int i2 = 0;
            while (i < size) {
                i2 += xtf.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        muf mufVar = (muf) list;
        int i3 = 0;
        while (i < size) {
            mufVar.i(i);
            i3 += xtf.o(mufVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof pvf)) {
            int i2 = 0;
            while (i < size) {
                i2 += xtf.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        pvf pvfVar = (pvf) list;
        int i3 = 0;
        while (i < size) {
            pvfVar.i(i);
            i3 += xtf.p(pvfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(twf twfVar, Object obj, Object obj2) {
        twfVar.getClass();
        luf lufVar = (luf) obj;
        swf swfVar = lufVar.zzc;
        swf swfVar2 = ((luf) obj2).zzc;
        swf swfVar3 = swf.e;
        if (!swfVar3.equals(swfVar2)) {
            if (swfVar3.equals(swfVar)) {
                swfVar.getClass();
                swfVar2.getClass();
                int[] copyOf = Arrays.copyOf(swfVar.a, 0);
                System.arraycopy(swfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(swfVar.b, 0);
                System.arraycopy(swfVar2.b, 0, copyOf2, 0, 0);
                swfVar = new swf(copyOf, copyOf2, true);
            } else {
                swfVar.getClass();
                if (!swfVar2.equals(swfVar3)) {
                    if (!swfVar.d) {
                        xad.b();
                        return;
                    } else {
                        System.arraycopy(swfVar2.a, 0, swfVar.a, 0, 0);
                        System.arraycopy(swfVar2.b, 0, swfVar.b, 0, 0);
                    }
                }
            }
        }
        lufVar.zzc = swfVar;
    }

    public static void p(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                xtfVar.j(i << 3);
                xtfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xtfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                xtfVar.j(i << 3);
                if (intValue >= 0) {
                    xtfVar.j(intValue);
                } else {
                    xtfVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += xtf.m(((Integer) list.get(i4)).intValue());
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                xtfVar.j(intValue2);
            } else {
                xtfVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xtfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xtfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xtfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                xtfVar.j(i << 3);
                if (intValue >= 0) {
                    xtfVar.j(intValue);
                } else {
                    xtfVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += xtf.m(((Integer) list.get(i4)).intValue());
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                xtfVar.j(intValue2);
            } else {
                xtfVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xtfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += xtf.p(((Long) list.get(i4)).longValue());
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xtfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, rle rleVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xtf xtfVar = (xtf) rleVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                xtfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        xtfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        xtfVar.j(i3);
        while (i2 < list.size()) {
            xtfVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

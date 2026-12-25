// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class mba {
    public static final Class a;
    public static final stc b;
    public static final stc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        gd9 gd9Var = gd9.c;
        stc stcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            gd9 gd9Var2 = gd9.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                stcVar = (stc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = stcVar;
        c = new stc();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof y36) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mp2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mp2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mp2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof y36) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mp2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fv6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mp2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof y36)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += mp2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
            yw2.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof fv6)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += mp2.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
            yw2.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof y36) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mp2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fv6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mp2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(stc stcVar, Object obj, Object obj2) {
        stcVar.getClass();
        f45 f45Var = (f45) obj;
        rtc rtcVar = f45Var.unknownFields;
        rtc rtcVar2 = ((f45) obj2).unknownFields;
        rtc rtcVar3 = rtc.f;
        if (!rtcVar3.equals(rtcVar2)) {
            if (rtcVar3.equals(rtcVar)) {
                int i = rtcVar.a + rtcVar2.a;
                int[] copyOf = Arrays.copyOf(rtcVar.b, i);
                System.arraycopy(rtcVar2.b, 0, copyOf, rtcVar.a, rtcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(rtcVar.c, i);
                System.arraycopy(rtcVar2.c, 0, copyOf2, rtcVar.a, rtcVar2.a);
                rtcVar = new rtc(i, copyOf, copyOf2, true);
            } else {
                rtcVar.getClass();
                if (!rtcVar2.equals(rtcVar3)) {
                    if (!rtcVar.e) {
                        pod.b();
                        return;
                    }
                    int i2 = rtcVar.a + rtcVar2.a;
                    rtcVar.a(i2);
                    System.arraycopy(rtcVar2.b, 0, rtcVar.b, rtcVar.a, rtcVar2.a);
                    System.arraycopy(rtcVar2.c, 0, rtcVar.c, rtcVar.a, rtcVar2.a);
                    rtcVar.a = i2;
                }
            }
        }
        f45Var.unknownFields = rtcVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof fp0) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof jw3) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof y36) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += mp2.i(((Integer) list.get(i4)).intValue());
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof y36) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof fv6) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof ot4) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof y36) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += mp2.i(((Integer) list.get(i4)).intValue());
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof fv6) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += mp2.i(((Long) list.get(i4)).longValue());
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof y36) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof fv6) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof y36) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                mp2Var.B(i, (intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += mp2.h((intValue2 << 1) ^ (intValue2 >> 31));
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            mp2Var.C((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void x(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof fv6) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                mp2Var.D(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += mp2.i((longValue2 << 1) ^ (longValue2 >> 63));
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            mp2Var.E((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void y(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof y36) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += mp2.h(((Integer) list.get(i4)).intValue());
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.C(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, wvd wvdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        mp2 mp2Var = (mp2) wvdVar.b;
        if (list instanceof fv6) {
            qac.n();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                mp2Var.D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        mp2Var.A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += mp2.i(((Long) list.get(i4)).longValue());
        }
        mp2Var.C(i3);
        while (i2 < list.size()) {
            mp2Var.E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, h46 h46Var, Object obj2, stc stcVar) {
        return obj2;
    }
}

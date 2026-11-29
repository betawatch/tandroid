// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class tof {
    public static final Class a;
    public static final cpf b;
    public static final cpf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        cpf cpfVar = null;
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
                cpfVar = (cpf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = cpfVar;
        c = new cpf();
    }

    public static void a(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gmfVar.j(i << 3);
                gmfVar.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += gmf.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            gmfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                gmfVar.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += gmf.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            gmfVar.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gmfVar.j(i << 3);
                gmfVar.j(intValue);
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gmf.o(((Integer) list.get(i4)).intValue());
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gmfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gmf.p(((Long) list.get(i4)).longValue());
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.l(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof vmf)) {
            int i2 = 0;
            while (i < size) {
                i2 += gmf.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        vmf vmfVar = (vmf) list;
        int i3 = 0;
        while (i < size) {
            vmfVar.i(i);
            i3 += gmf.m(vmfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (gmf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (gmf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vmf)) {
            int i2 = 0;
            while (i < size) {
                i2 += gmf.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        vmf vmfVar = (vmf) list;
        int i3 = 0;
        while (i < size) {
            vmfVar.i(i);
            i3 += gmf.m(vmfVar.b[i]);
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
        if (!(list instanceof ynf)) {
            int i2 = 0;
            while (i < size) {
                i2 += gmf.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        ynf ynfVar = (ynf) list;
        int i3 = 0;
        while (i < size) {
            ynfVar.i(i);
            i3 += gmf.p(ynfVar.b[i]);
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
        if (!(list instanceof vmf)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += gmf.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        vmf vmfVar = (vmf) list;
        int i3 = 0;
        while (i < size) {
            vmfVar.i(i);
            int i4 = vmfVar.b[i];
            i3 += gmf.o((i4 << 1) ^ (i4 >> 31));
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
        if (!(list instanceof ynf)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += gmf.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        ynf ynfVar = (ynf) list;
        int i3 = 0;
        while (i < size) {
            ynfVar.i(i);
            long j = ynfVar.b[i];
            i3 += gmf.p((j << 1) ^ (j >> 63));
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
        if (!(list instanceof vmf)) {
            int i2 = 0;
            while (i < size) {
                i2 += gmf.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        vmf vmfVar = (vmf) list;
        int i3 = 0;
        while (i < size) {
            vmfVar.i(i);
            i3 += gmf.o(vmfVar.b[i]);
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
        if (!(list instanceof ynf)) {
            int i2 = 0;
            while (i < size) {
                i2 += gmf.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        ynf ynfVar = (ynf) list;
        int i3 = 0;
        while (i < size) {
            ynfVar.i(i);
            i3 += gmf.p(ynfVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(cpf cpfVar, Object obj, Object obj2) {
        cpfVar.getClass();
        umf umfVar = (umf) obj;
        bpf bpfVar = umfVar.zzc;
        bpf bpfVar2 = ((umf) obj2).zzc;
        bpf bpfVar3 = bpf.e;
        if (!bpfVar3.equals(bpfVar2)) {
            if (bpfVar3.equals(bpfVar)) {
                bpfVar.getClass();
                bpfVar2.getClass();
                int[] copyOf = Arrays.copyOf(bpfVar.a, 0);
                System.arraycopy(bpfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(bpfVar.b, 0);
                System.arraycopy(bpfVar2.b, 0, copyOf2, 0, 0);
                bpfVar = new bpf(copyOf, copyOf2, true);
            } else {
                bpfVar.getClass();
                if (!bpfVar2.equals(bpfVar3)) {
                    if (!bpfVar.d) {
                        w3d.b();
                        return;
                    } else {
                        System.arraycopy(bpfVar2.a, 0, bpfVar.a, 0, 0);
                        System.arraycopy(bpfVar2.b, 0, bpfVar.b, 0, 0);
                    }
                }
            }
        }
        umfVar.zzc = bpfVar;
    }

    public static void p(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                gmfVar.j(i << 3);
                gmfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gmfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gmfVar.j(i << 3);
                if (intValue >= 0) {
                    gmfVar.j(intValue);
                } else {
                    gmfVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gmf.m(((Integer) list.get(i4)).intValue());
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                gmfVar.j(intValue2);
            } else {
                gmfVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gmfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gmfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gmfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                gmfVar.j(i << 3);
                if (intValue >= 0) {
                    gmfVar.j(intValue);
                } else {
                    gmfVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gmf.m(((Integer) list.get(i4)).intValue());
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                gmfVar.j(intValue2);
            } else {
                gmfVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gmfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += gmf.p(((Long) list.get(i4)).longValue());
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gmfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, zee zeeVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gmf gmfVar = (gmf) zeeVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gmfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gmfVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        gmfVar.j(i3);
        while (i2 < list.size()) {
            gmfVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}

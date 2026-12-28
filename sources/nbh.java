// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nbh implements cdh {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final vtg e;
    public final int[] f;
    public final int g;
    public final int h;
    public final mhf i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public nbh(int[] iArr, Object[] objArr, int i, int i2, vtg vtgVar, int[] iArr2, int i3, int i4, mhf mhfVar, w9f w9fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = mhfVar;
        this.e = vtgVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof g4h) {
            return ((g4h) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) ohh.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & yv7.d4;
    }

    public static long t(long j2, Object obj) {
        return ((Long) ohh.g(obj, j2)).longValue();
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder n = emb.n("Field ", str, " for ", name, " not found. Known fields are ");
            n.append(arrays);
            throw new RuntimeException(n.toString(), e);
        }
    }

    @Override // cdh
    public final void a(Object obj, vrf vrfVar) {
        int i;
        int i2;
        nbh nbhVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = nbhVar.a;
            if (i4 >= iArr.length) {
                ((g4h) obj).zzc.d(vrfVar);
                return;
            }
            int s = nbhVar.s(i4);
            int r = r(s);
            int i7 = iArr[i4];
            Unsafe unsafe = k;
            if (r <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j2 = s & i3;
            switch (r) {
                case 0:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).h(i7, Double.doubleToRawLongBits(ohh.c.k(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).f(i7, Float.floatToRawIntBits(ohh.c.p(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        byte x = ohh.c.x(obj, j2);
                        gyg gygVar = (gyg) vrfVar.b;
                        gygVar.o(i7 << 3);
                        int i10 = gygVar.d;
                        try {
                            int i11 = i10 + 1;
                            try {
                                gygVar.b[i10] = x;
                                gygVar.d = i11;
                                break;
                            } catch (IndexOutOfBoundsException e) {
                                e = e;
                                i10 = i11;
                                throw new qm2(i10, gygVar.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                        }
                    } else {
                        continue;
                    }
                case 8:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((gyg) vrfVar.b).l(i7, (String) object);
                            break;
                        } else {
                            ((gyg) vrfVar.b).e(i7, (dxg) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        vrfVar.i(i7, unsafe.getObject(obj, j2), nbhVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).e(i7, (dxg) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).n(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        ((gyg) vrfVar.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        int i12 = unsafe.getInt(obj, j2);
                        ((gyg) vrfVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((gyg) vrfVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (nbhVar.l(obj, i4, i6, i5, i)) {
                        vrfVar.g(i7, unsafe.getObject(obj, j2), nbhVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    qdh.q(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 19:
                    qdh.u(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 20:
                    qdh.w(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 21:
                    qdh.d(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 22:
                    qdh.v(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 23:
                    qdh.t(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 24:
                    qdh.s(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 25:
                    qdh.p(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 26:
                    int i13 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j2);
                    mhf mhfVar = qdh.a;
                    if (list != null && !list.isEmpty()) {
                        gyg gygVar2 = (gyg) vrfVar.b;
                        if (list instanceof k7h) {
                            k7h k7hVar = (k7h) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object zza = k7hVar.zza();
                                if (zza instanceof String) {
                                    gygVar2.l(i13, (String) zza);
                                } else {
                                    gygVar2.e(i13, (dxg) zza);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                gygVar2.l(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    }
                    break;
                case 27:
                    int i16 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    cdh v = nbhVar.v(i4);
                    mhf mhfVar2 = qdh.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            vrfVar.i(i16, list2.get(i17), v);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    mhf mhfVar3 = qdh.a;
                    if (list3 != null && !list3.isEmpty()) {
                        vrfVar.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((gyg) vrfVar.b).e(i18, (dxg) list3.get(i19));
                        }
                        break;
                    }
                    break;
                case 29:
                    qdh.c(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case yv7.S /* 30 */:
                    qdh.r(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 31:
                    qdh.x(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 32:
                    qdh.y(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 33:
                    qdh.a(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 34:
                    qdh.b(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                    break;
                case 35:
                    qdh.q(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 36:
                    qdh.u(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 37:
                    qdh.w(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 38:
                    qdh.d(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 39:
                    qdh.v(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 40:
                    qdh.t(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 41:
                    qdh.s(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 42:
                    qdh.p(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 43:
                    qdh.c(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 44:
                    qdh.r(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 45:
                    qdh.x(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 46:
                    qdh.y(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 47:
                    qdh.a(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 48:
                    qdh.b(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                    break;
                case 49:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    cdh v2 = nbhVar.v(i4);
                    mhf mhfVar4 = qdh.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            vrfVar.g(i20, list4.get(i21), v2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        nbhVar.w(i4).getClass();
                        wte.g();
                        return;
                    }
                    break;
                case yv7.n0 /* 51 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).h(i7, Double.doubleToRawLongBits(((Double) ohh.g(obj, j2)).doubleValue()));
                        break;
                    } else {
                        break;
                    }
                case yv7.o0 /* 52 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).f(i7, Float.floatToRawIntBits(((Float) ohh.g(obj, j2)).floatValue()));
                        break;
                    } else {
                        break;
                    }
                case yv7.p0 /* 53 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case yv7.q0 /* 54 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case yv7.r0 /* 55 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case yv7.t0 /* 57 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case yv7.u0 /* 58 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        byte booleanValue = ((Boolean) ohh.g(obj, j2)).booleanValue();
                        gyg gygVar3 = (gyg) vrfVar.b;
                        gygVar3.o(i7 << 3);
                        int i22 = gygVar3.d;
                        try {
                            i2 = i22 + 1;
                        } catch (IndexOutOfBoundsException e3) {
                            e = e3;
                        }
                        try {
                            gygVar3.b[i22] = booleanValue;
                            gygVar3.d = i2;
                            break;
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                            i22 = i2;
                            throw new qm2(i22, gygVar3.c, 1, e);
                        }
                    } else {
                        continue;
                    }
                case yv7.v0 /* 59 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            ((gyg) vrfVar.b).l(i7, (String) object2);
                            break;
                        } else {
                            ((gyg) vrfVar.b).e(i7, (dxg) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case yv7.w0 /* 60 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        vrfVar.i(i7, unsafe.getObject(obj, j2), nbhVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case yv7.x0 /* 61 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).e(i7, (dxg) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case yv7.y0 /* 62 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).n(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case yv7.z0 /* 63 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (nbhVar.n(i7, i4, obj)) {
                        ((gyg) vrfVar.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case yv7.C0 /* 66 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        int p = p(j2, obj);
                        ((gyg) vrfVar.b).n(i7, (p << 1) ^ (p >> 31));
                        break;
                    } else {
                        break;
                    }
                case yv7.D0 /* 67 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        long t = t(j2, obj);
                        ((gyg) vrfVar.b).p(i7, (t << 1) ^ (t >> 63));
                        break;
                    } else {
                        break;
                    }
                case yv7.E0 /* 68 */:
                    if (nbhVar.n(i7, i4, obj)) {
                        vrfVar.g(i7, unsafe.getObject(obj, j2), nbhVar.v(i4));
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            i3 = 1048575;
            nbhVar = this;
        }
    }

    @Override // cdh
    public final void b(Object obj, byte[] bArr, int i, int i2, js6 js6Var) {
        o(obj, bArr, i, i2, 0, js6Var);
    }

    @Override // cdh
    public final boolean c(g4h g4hVar, g4h g4hVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(g4hVar, g4hVar2, i)) {
                            break;
                        } else {
                            i5f i5fVar = ohh.c;
                            if (Double.doubleToLongBits(i5fVar.k(g4hVar, j2)) != Double.doubleToLongBits(i5fVar.k(g4hVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(g4hVar, g4hVar2, i)) {
                            break;
                        } else {
                            i5f i5fVar2 = ohh.c;
                            if (Float.floatToIntBits(i5fVar2.p(g4hVar, j2)) != Float.floatToIntBits(i5fVar2.p(g4hVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(g4hVar, g4hVar2, i)) {
                            break;
                        } else {
                            i5f i5fVar3 = ohh.c;
                            if (i5fVar3.x(g4hVar, j2) != i5fVar3.x(g4hVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(g4hVar, g4hVar2, i) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(g4hVar, g4hVar2, i) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(g4hVar, g4hVar2, i) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(g4hVar, g4hVar2, i) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case yv7.S /* 30 */:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        e = qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2));
                        break;
                    case 50:
                        e = qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2));
                        break;
                    case yv7.n0 /* 51 */:
                    case yv7.o0 /* 52 */:
                    case yv7.p0 /* 53 */:
                    case yv7.q0 /* 54 */:
                    case yv7.r0 /* 55 */:
                    case 56:
                    case yv7.t0 /* 57 */:
                    case yv7.u0 /* 58 */:
                    case yv7.v0 /* 59 */:
                    case yv7.w0 /* 60 */:
                    case yv7.x0 /* 61 */:
                    case yv7.y0 /* 62 */:
                    case yv7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case yv7.C0 /* 66 */:
                    case yv7.D0 /* 67 */:
                    case yv7.E0 /* 68 */:
                        long j3 = iArr[i + 2] & 1048575;
                        if (ohh.e(g4hVar, j3) == ohh.e(g4hVar2, j3) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                }
                if (e) {
                    i += 3;
                }
            } else if (g4hVar.zzc.equals(g4hVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e6, code lost:
    
        if (r2 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01e9, code lost:
    
        r1 = r6 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01e8, code lost:
    
        r6 = 1231;
     */
    @Override // cdh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(g4h g4hVar) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                return g4hVar.zzc.hashCode() + (i6 * 53);
            }
            int s = s(i5);
            int i7 = 1048575 & s;
            int r = r(s);
            int i8 = iArr[i5];
            long j2 = i7;
            int i9 = 1237;
            int i10 = 37;
            switch (r) {
                case 0:
                    i = i6 * 53;
                    doubleToLongBits = Double.doubleToLongBits(ohh.c.k(g4hVar, j2));
                    Charset charset = l5h.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(ohh.c.p(g4hVar, j2));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = ohh.f(g4hVar, j2);
                    Charset charset2 = l5h.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = ohh.f(g4hVar, j2);
                    Charset charset3 = l5h.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.e(g4hVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = ohh.f(g4hVar, j2);
                    Charset charset4 = l5h.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.e(g4hVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean x = ohh.c.x(g4hVar, j2);
                    Charset charset5 = l5h.a;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) ohh.g(g4hVar, j2)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object g = ohh.g(g4hVar, j2);
                    if (g != null) {
                        i10 = g.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.g(g4hVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.e(g4hVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.e(g4hVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.e(g4hVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    doubleToLongBits = ohh.f(g4hVar, j2);
                    Charset charset6 = l5h.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.e(g4hVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = ohh.f(g4hVar, j2);
                    Charset charset7 = l5h.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object g2 = ohh.g(g4hVar, j2);
                    if (g2 != null) {
                        i10 = g2.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case yv7.S /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.g(g4hVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    floatToIntBits = ohh.g(g4hVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case yv7.n0 /* 51 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) ohh.g(g4hVar, j2)).doubleValue());
                        Charset charset8 = l5h.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case yv7.o0 /* 52 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) ohh.g(g4hVar, j2)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case yv7.p0 /* 53 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, g4hVar);
                        Charset charset9 = l5h.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case yv7.q0 /* 54 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, g4hVar);
                        Charset charset10 = l5h.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case yv7.r0 /* 55 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, g4hVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 56:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, g4hVar);
                        Charset charset11 = l5h.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case yv7.t0 /* 57 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, g4hVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case yv7.u0 /* 58 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) ohh.g(g4hVar, j2)).booleanValue();
                        Charset charset12 = l5h.a;
                        break;
                    }
                case yv7.v0 /* 59 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) ohh.g(g4hVar, j2)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case yv7.w0 /* 60 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ohh.g(g4hVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case yv7.x0 /* 61 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ohh.g(g4hVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case yv7.y0 /* 62 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, g4hVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case yv7.z0 /* 63 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, g4hVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 64:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, g4hVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 65:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, g4hVar);
                        Charset charset13 = l5h.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case yv7.C0 /* 66 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, g4hVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case yv7.D0 /* 67 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, g4hVar);
                        Charset charset14 = l5h.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case yv7.E0 /* 68 */:
                    if (!n(i8, i5, g4hVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ohh.g(g4hVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    @Override // cdh
    public final boolean e(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.g) {
            int i7 = this.f[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int s = s(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = k.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & s) == 0 || l(obj, i2, i, i3, i11)) {
                int r = r(s);
                if (r == 9 || r == 17) {
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(ohh.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (r != 27) {
                        if (r == 60 || r == 68) {
                            if (n(i8, i2, obj) && !v(i2).e(ohh.g(obj, s & 1048575))) {
                            }
                        } else if (r != 49) {
                            if (r == 50 && !((t9h) ohh.g(obj, s & 1048575)).isEmpty()) {
                                w(i2).getClass();
                                wte.g();
                                return false;
                            }
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) ohh.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        cdh v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.e(list.get(i13))) {
                            }
                        }
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:275:0x0575, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x062d, code lost:
    
        r8 = fhg.d(r11 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x057d, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x067d, code lost:
    
        r8 = fhg.d(r11 << 3, 4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0624, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x062b, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x067b, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    @Override // cdh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(g4h g4hVar) {
        int i;
        int b;
        int c;
        int b2;
        int h;
        int b3;
        int b4;
        int b5;
        int i2;
        int i3;
        int b6;
        int size;
        int n;
        int b7;
        int b8;
        int size2;
        int b9;
        int i4;
        int b10;
        int c2;
        int b11;
        int h2;
        nbh nbhVar = this;
        g4h g4hVar2 = g4hVar;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = nbhVar.a;
            if (i7 >= iArr.length) {
                return g4hVar2.zzc.a() + i9;
            }
            int s = nbhVar.s(i7);
            int r = r(s);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i5;
            Unsafe unsafe = k;
            if (r <= 17) {
                if (i12 != i6) {
                    i8 = i12 == i5 ? 0 : unsafe.getInt(g4hVar2, i12);
                    i6 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = s & i5;
            if (r >= h1h.b.a) {
                byte b12 = h1h.c.a;
            }
            long j2 = i13;
            switch (r) {
                case 0:
                    if (!nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    i9 = fhg.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 1:
                    break;
                case 2:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        long j3 = unsafe.getLong(g4hVar2, j2);
                        b = gyg.b(i10 << 3);
                        c = gyg.c(j3);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 3:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        long j4 = unsafe.getLong(g4hVar2, j2);
                        b = gyg.b(i10 << 3);
                        c = gyg.c(j4);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 4:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        long j5 = unsafe.getInt(g4hVar2, j2);
                        b = gyg.b(i10 << 3);
                        c = gyg.c(j5);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        i9 = fhg.d(i10 << 3, 1, i9);
                    }
                    g4hVar2 = g4hVar;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 8:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(g4hVar2, j2);
                        if (object instanceof dxg) {
                            b2 = gyg.b(i14);
                            h = ((dxg) object).h();
                            i9 = fhg.e(h, h, b2, i9);
                        } else {
                            i9 += gyg.a((String) object) + gyg.b(i14);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 9:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        Object object2 = unsafe.getObject(g4hVar2, j2);
                        cdh v = nbhVar.v(i7);
                        mhf mhfVar = qdh.a;
                        b3 = gyg.b(i10 << 3);
                        b4 = ((vtg) object2).b(v);
                        i9 = fhg.e(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 10:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        dxg dxgVar = (dxg) unsafe.getObject(g4hVar2, j2);
                        b2 = gyg.b(i10 << 3);
                        h = dxgVar.h();
                        i9 = fhg.e(h, h, b2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 11:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        i9 = fhg.d(unsafe.getInt(g4hVar2, j2), gyg.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 12:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        long j6 = unsafe.getInt(g4hVar2, j2);
                        b = gyg.b(i10 << 3);
                        c = gyg.c(j6);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        int i15 = unsafe.getInt(g4hVar2, j2);
                        b5 = gyg.b(i10 << 3);
                        i2 = (i15 << 1) ^ (i15 >> 31);
                        i9 = fhg.d(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 16:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        long j7 = unsafe.getLong(g4hVar2, j2);
                        b = gyg.b(i10 << 3);
                        c = gyg.c((j7 << 1) ^ (j7 >> 63));
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 17:
                    if (nbhVar.l(g4hVar2, i7, i6, i8, i)) {
                        i3 = gyg.r(i10, (vtg) unsafe.getObject(g4hVar2, j2), nbhVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 18:
                    i3 = qdh.h(i10, (List) unsafe.getObject(g4hVar2, j2));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 19:
                    i3 = qdh.g(i10, (List) unsafe.getObject(g4hVar2, j2));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 20:
                    List list = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar2 = qdh.a;
                    if (list.size() != 0) {
                        b6 = (gyg.b(i10 << 3) * list.size()) + qdh.j(list);
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 21:
                    List list2 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar3 = qdh.a;
                    size = list2.size();
                    if (size != 0) {
                        n = qdh.n(list2);
                        b7 = gyg.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 22:
                    List list3 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar4 = qdh.a;
                    size = list3.size();
                    if (size != 0) {
                        n = qdh.i(list3);
                        b7 = gyg.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 23:
                    i3 = qdh.h(i10, (List) unsafe.getObject(g4hVar2, j2));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 24:
                    i3 = qdh.g(i10, (List) unsafe.getObject(g4hVar2, j2));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 25:
                    List list4 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar5 = qdh.a;
                    int size3 = list4.size();
                    i9 += size3 == 0 ? 0 : (gyg.b(i10 << 3) + 1) * size3;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 26:
                    List list5 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar6 = qdh.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        b6 = gyg.b(i10 << 3) * size4;
                        if (list5 instanceof k7h) {
                            k7h k7hVar = (k7h) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object zza = k7hVar.zza();
                                if (zza instanceof dxg) {
                                    int h3 = ((dxg) zza).h();
                                    b6 = fhg.d(h3, h3, b6);
                                } else {
                                    b6 = gyg.a((String) zza) + b6;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof dxg) {
                                    int h4 = ((dxg) obj).h();
                                    b6 = fhg.d(h4, h4, b6);
                                } else {
                                    b6 = gyg.a((String) obj) + b6;
                                }
                            }
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 27:
                    List list6 = (List) unsafe.getObject(g4hVar2, j2);
                    cdh v2 = nbhVar.v(i7);
                    mhf mhfVar7 = qdh.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        b8 = 0;
                    } else {
                        b8 = gyg.b(i10 << 3) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int b13 = ((vtg) list6.get(i18)).b(v2);
                            b8 = fhg.d(b13, b13, b8);
                        }
                    }
                    i9 += b8;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 28:
                    List list7 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar8 = qdh.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        b6 = gyg.b(i10 << 3) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int h5 = ((dxg) list7.get(i19)).h();
                            b6 = fhg.d(h5, h5, b6);
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 29:
                    List list8 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar9 = qdh.a;
                    size = list8.size();
                    if (size != 0) {
                        n = qdh.m(list8);
                        b7 = gyg.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.S /* 30 */:
                    List list9 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar10 = qdh.a;
                    size = list9.size();
                    if (size != 0) {
                        n = qdh.f(list9);
                        b7 = gyg.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 31:
                    i3 = qdh.g(i10, (List) unsafe.getObject(g4hVar2, j2));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 32:
                    i3 = qdh.h(i10, (List) unsafe.getObject(g4hVar2, j2));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 33:
                    List list10 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar11 = qdh.a;
                    size = list10.size();
                    if (size != 0) {
                        n = qdh.k(list10);
                        b7 = gyg.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 34:
                    List list11 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar12 = qdh.a;
                    size = list11.size();
                    if (size != 0) {
                        n = qdh.l(list11);
                        b7 = gyg.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 35:
                    List list12 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar13 = qdh.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar14 = qdh.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 37:
                    size2 = qdh.j((List) unsafe.getObject(g4hVar2, j2));
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 38:
                    size2 = qdh.n((List) unsafe.getObject(g4hVar2, j2));
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 39:
                    size2 = qdh.i((List) unsafe.getObject(g4hVar2, j2));
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar15 = qdh.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar16 = qdh.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar17 = qdh.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 43:
                    size2 = qdh.m((List) unsafe.getObject(g4hVar2, j2));
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 44:
                    size2 = qdh.f((List) unsafe.getObject(g4hVar2, j2));
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar18 = qdh.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(g4hVar2, j2);
                    mhf mhfVar19 = qdh.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 47:
                    size2 = qdh.k((List) unsafe.getObject(g4hVar2, j2));
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 48:
                    size2 = qdh.l((List) unsafe.getObject(g4hVar2, j2));
                    if (size2 > 0) {
                        b9 = gyg.b(i10 << 3);
                        i9 = fhg.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(g4hVar2, j2);
                    cdh v3 = nbhVar.v(i7);
                    mhf mhfVar20 = qdh.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            i4 += gyg.r(i10, (vtg) list19.get(i20), v3);
                        }
                    }
                    i9 += i4;
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 50:
                    t9h t9hVar = (t9h) unsafe.getObject(g4hVar2, j2);
                    if (nbhVar.w(i7) != null) {
                        wte.g();
                        return 0;
                    }
                    if (t9hVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = t9hVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.n0 /* 51 */:
                    if (!nbhVar.n(i10, i7, g4hVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    i9 = fhg.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.o0 /* 52 */:
                    if (!nbhVar.n(i10, i7, g4hVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    i9 = fhg.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.p0 /* 53 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        long t = t(j2, g4hVar2);
                        b10 = gyg.b(i10 << 3);
                        c2 = gyg.c(t);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case yv7.q0 /* 54 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        long t2 = t(j2, g4hVar2);
                        b10 = gyg.b(i10 << 3);
                        c2 = gyg.c(t2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case yv7.r0 /* 55 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        long p = p(j2, g4hVar2);
                        b10 = gyg.b(i10 << 3);
                        c2 = gyg.c(p);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 56:
                    if (!nbhVar.n(i10, i7, g4hVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    i9 = fhg.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.t0 /* 57 */:
                    if (!nbhVar.n(i10, i7, g4hVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    i9 = fhg.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.u0 /* 58 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        i9 = fhg.d(i10 << 3, 1, i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.v0 /* 59 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        int i21 = i10 << 3;
                        Object object3 = unsafe.getObject(g4hVar2, j2);
                        if (object3 instanceof dxg) {
                            b11 = gyg.b(i21);
                            h2 = ((dxg) object3).h();
                            i9 = fhg.e(h2, h2, b11, i9);
                            i7 += 3;
                            i5 = 1048575;
                            nbhVar = this;
                        } else {
                            i3 = gyg.a((String) object3) + gyg.b(i21);
                            i9 += i3;
                            i7 += 3;
                            i5 = 1048575;
                            nbhVar = this;
                        }
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case yv7.w0 /* 60 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        Object object4 = unsafe.getObject(g4hVar2, j2);
                        cdh v4 = nbhVar.v(i7);
                        mhf mhfVar21 = qdh.a;
                        b3 = gyg.b(i10 << 3);
                        b4 = ((vtg) object4).b(v4);
                        i9 = fhg.e(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case yv7.x0 /* 61 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        dxg dxgVar2 = (dxg) unsafe.getObject(g4hVar2, j2);
                        b11 = gyg.b(i10 << 3);
                        h2 = dxgVar2.h();
                        i9 = fhg.e(h2, h2, b11, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case yv7.y0 /* 62 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        i2 = p(j2, g4hVar2);
                        b5 = gyg.b(i10 << 3);
                        i9 = fhg.d(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case yv7.z0 /* 63 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        long p2 = p(j2, g4hVar2);
                        b10 = gyg.b(i10 << 3);
                        c2 = gyg.c(p2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case 64:
                    if (!nbhVar.n(i10, i7, g4hVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    i9 = fhg.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case 65:
                    if (!nbhVar.n(i10, i7, g4hVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                    i9 = fhg.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.C0 /* 66 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        int p3 = p(j2, g4hVar2);
                        i9 = fhg.d((p3 << 1) ^ (p3 >> 31), gyg.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
                case yv7.D0 /* 67 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        long t3 = t(j2, g4hVar2);
                        b10 = gyg.b(i10 << 3);
                        c2 = gyg.c((t3 << 1) ^ (t3 >> 63));
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                case yv7.E0 /* 68 */:
                    if (nbhVar.n(i10, i7, g4hVar2)) {
                        i3 = gyg.r(i10, (vtg) unsafe.getObject(g4hVar2, j2), nbhVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        nbhVar = this;
                    }
                default:
                    i7 += 3;
                    i5 = 1048575;
                    nbhVar = this;
            }
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (k(i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                i1g.e(this.a[i], obj2);
                return;
            }
            cdh v = v(i);
            if (!k(i, obj)) {
                if (m(object)) {
                    g4h zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                g4h zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
        }
    }

    public final void h(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (n(i2, i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                i1g.e(iArr[i], obj2);
                return;
            }
            cdh v = v(i);
            if (!n(i2, i, obj)) {
                if (m(object)) {
                    g4h zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                ohh.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                g4h zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
        }
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        ohh.h(obj, j2, ohh.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(g4h g4hVar, g4h g4hVar2, int i) {
        return k(i, g4hVar) == k(i, g4hVar2);
    }

    public final boolean k(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return (ohh.e(obj, j2) & (1 << (i2 >>> 20))) != 0;
        }
        int s = s(i);
        long j3 = 1048575 & s;
        switch (r(s)) {
            case 0:
                if (Double.doubleToRawLongBits(ohh.c.k(obj, j3)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(ohh.c.p(obj, j3)) != 0) {
                }
                break;
            case 2:
                if (ohh.f(obj, j3) != 0) {
                }
                break;
            case 3:
                if (ohh.f(obj, j3) != 0) {
                }
                break;
            case 4:
                if (ohh.e(obj, j3) != 0) {
                }
                break;
            case 5:
                if (ohh.f(obj, j3) != 0) {
                }
                break;
            case 6:
                if (ohh.e(obj, j3) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = ohh.g(obj, j3);
                if (!(g instanceof String)) {
                    if (!(g instanceof dxg)) {
                        q78.d();
                        break;
                    } else if (!dxg.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (ohh.g(obj, j3) != null) {
                }
                break;
            case 10:
                if (!dxg.c.equals(ohh.g(obj, j3))) {
                }
                break;
            case 11:
                if (ohh.e(obj, j3) != 0) {
                }
                break;
            case 12:
                if (ohh.e(obj, j3) != 0) {
                }
                break;
            case 13:
                if (ohh.e(obj, j3) != 0) {
                }
                break;
            case 14:
                if (ohh.f(obj, j3) != 0) {
                }
                break;
            case 15:
                if (ohh.e(obj, j3) != 0) {
                }
                break;
            case 16:
                if (ohh.f(obj, j3) != 0) {
                }
                break;
            case 17:
                if (ohh.g(obj, j3) != null) {
                }
                break;
            default:
                q78.d();
                break;
        }
        return false;
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? k(i, obj) : (i3 & i4) != 0;
    }

    public final boolean n(int i, int i2, Object obj) {
        return ohh.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:529:0x030f, code lost:
    
        i1g.l("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x0314, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0d6b, code lost:
    
        if (r2 == 1048575) goto L549;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0376, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0d6d, code lost:
    
        r10.putInt(r8, r2, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x02bb, code lost:
    
        i1g.l("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x02c0, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0d71, code lost:
    
        r3 = r37.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0d77, code lost:
    
        if (r3 >= r37.h) goto L683;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d79, code lost:
    
        r4 = r37.f[r3];
        r6 = r30[r4];
        r6 = ohh.g(r8, s(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d8d, code lost:
    
        if (r6 == null) goto L684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d93, code lost:
    
        if (u(r4) != null) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d98, code lost:
    
        r6 = (t9h) r6;
        w(r4).getClass();
        wte.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0da6, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0d95, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0dab, code lost:
    
        if (r0 != 0) goto L564;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0dad, code lost:
    
        if (r1 == r5) goto L566;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0daf, code lost:
    
        i1g.l("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0db2, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0db7, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0db3, code lost:
    
        if (r1 > r5) goto L567;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0db5, code lost:
    
        if (r14 != r0) goto L567;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0db8, code lost:
    
        i1g.l("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0dbb, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0d12 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0d20 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x09c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x09d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0275  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o(Object obj, byte[] bArr, int i, int i2, int i3, js6 js6Var) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        Object obj2;
        int i5;
        int q;
        int i6;
        int i7;
        jgh jghVar;
        js6 js6Var2;
        int i8;
        byte[] bArr2;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr3;
        js6 js6Var3;
        int i13;
        int i14;
        int i15;
        int i16;
        Unsafe unsafe2;
        js6 js6Var4;
        Object obj3;
        Unsafe unsafe3;
        int i17;
        byte[] bArr4;
        js6 js6Var5;
        Object obj4;
        Unsafe unsafe4;
        int i18;
        int i19;
        int a;
        int f;
        int i20;
        int i21;
        int i22;
        int i23;
        t9h t9hVar;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr5;
        js6 js6Var6;
        int i28;
        int a2;
        int f2;
        int i29;
        int i30;
        int i31;
        int d;
        int f3;
        int f4;
        int h;
        e5h e5hVar;
        int i32;
        int i33;
        btg btgVar;
        int i34;
        nbh nbhVar = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i35 = i2;
        js6 js6Var7 = js6Var;
        if (!m(obj5)) {
            ji6.l("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        int i36 = i;
        int i37 = -1;
        int i38 = 0;
        int i39 = 1048575;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int[] iArr2 = nbhVar.a;
            Unsafe unsafe5 = k;
            if (i36 < i35) {
                int i42 = i36 + 1;
                int i43 = bArr6[i36];
                if (i43 < 0) {
                    i42 = e5i.g(i43, bArr6, i42, js6Var7);
                    i43 = js6Var7.b;
                }
                int i44 = i42;
                i41 = i43;
                int i45 = i41 >>> 3;
                int i46 = nbhVar.d;
                int i47 = nbhVar.c;
                if (i45 > i37) {
                    q = (i45 < i47 || i45 > i46) ? -1 : nbhVar.q(i45, i38 / 3);
                } else {
                    q = (i45 < i47 || i45 > i46) ? -1 : nbhVar.q(i45, 0);
                }
                jgh jghVar2 = jgh.f;
                if (q == -1) {
                    i4 = i3;
                    i6 = i39;
                    i7 = i40;
                    unsafe = unsafe5;
                    jghVar = jghVar2;
                    iArr = iArr2;
                    i38 = 0;
                    js6Var2 = js6Var;
                    i8 = i45;
                    obj2 = obj5;
                    bArr2 = bArr6;
                    i9 = i44;
                    i10 = i41;
                } else {
                    int i48 = i41 & 7;
                    int i49 = iArr2[q + 1];
                    int r = r(i49);
                    long j2 = i49 & 1048575;
                    Unsafe unsafe6 = k;
                    String str = "";
                    if (r <= 17) {
                        int i50 = iArr2[q + 2];
                        int i51 = 1 << (i50 >>> 20);
                        int i52 = i50 & 1048575;
                        if (i52 != i39) {
                            int i53 = 1048575;
                            i11 = i48;
                            if (i39 != 1048575) {
                                unsafe5.putInt(obj5, i39, i40);
                                i53 = 1048575;
                            }
                            i12 = i52;
                            i40 = i52 == i53 ? 0 : unsafe5.getInt(obj5, i52);
                        } else {
                            i11 = i48;
                            i12 = i39;
                        }
                        switch (r) {
                            case 0:
                                bArr3 = bArr;
                                js6Var3 = js6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    ohh.c.v(obj5, j2, Double.longBitsToDouble(e5i.l(i13, bArr3)));
                                    i35 = i2;
                                    js6Var7 = js6Var3;
                                    bArr6 = bArr3;
                                    i36 = i13 + 8;
                                    i40 = i16 | i51;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 1:
                                bArr3 = bArr;
                                js6Var3 = js6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    ohh.c.w(obj5, j2, Float.intBitsToFloat(e5i.b(bArr3, i13)));
                                    i35 = i2;
                                    js6Var7 = js6Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                js6Var3 = js6Var;
                                unsafe2 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int i54 = e5i.i(bArr3, i13, js6Var3);
                                    unsafe2.putLong(obj5, j2, js6Var3.a);
                                    i35 = i2;
                                    js6Var7 = js6Var3;
                                    bArr6 = bArr3;
                                    i36 = i54;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 4:
                            case 11:
                                bArr3 = bArr;
                                js6Var3 = js6Var;
                                unsafe2 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int f5 = e5i.f(bArr3, i13, js6Var3);
                                    unsafe2.putInt(obj5, j2, js6Var3.b);
                                    i36 = f5;
                                    js6Var7 = js6Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                    i35 = i2;
                                }
                            case 5:
                            case 14:
                                bArr3 = bArr;
                                Object obj6 = obj5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    js6Var3 = js6Var;
                                    unsafe2 = unsafe5;
                                    obj5 = obj6;
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    obj5 = obj6;
                                    unsafe5.putLong(obj5, j2, e5i.l(i13, bArr3));
                                    i35 = i2;
                                    js6Var7 = js6Var;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i36 = i13 + 8;
                                    i37 = i15;
                                    i40 = i16 | i51;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 6:
                            case 13:
                                bArr3 = bArr;
                                js6Var4 = js6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    js6Var3 = js6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    unsafe3.putInt(obj3, j2, e5i.b(bArr3, i13));
                                    i35 = i2;
                                    js6Var7 = js6Var4;
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 7:
                                bArr3 = bArr;
                                js6Var4 = js6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    js6Var3 = js6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    int i55 = i16 | i51;
                                    int i56 = e5i.i(bArr3, i13, js6Var4);
                                    ohh.c.s(obj3, j2, js6Var4.a != 0);
                                    i35 = i2;
                                    js6Var7 = js6Var4;
                                    i40 = i55;
                                    i36 = i56;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 8:
                                bArr3 = bArr;
                                js6Var4 = js6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 2) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    js6Var3 = js6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    if ((i49 & TLObject.FLAG_29) != 0) {
                                        int i57 = i16 | i51;
                                        int f6 = e5i.f(bArr3, i13, js6Var4);
                                        int i58 = js6Var4.b;
                                        if (i58 < 0) {
                                            i1g.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        if (i58 == 0) {
                                            js6Var4.d = "";
                                            i21 = i57;
                                        } else {
                                            int i59 = dih.a;
                                            int length = bArr3.length;
                                            if ((f6 | i58 | ((length - f6) - i58)) < 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(f6), Integer.valueOf(i58)));
                                            }
                                            int i60 = f6 + i58;
                                            char[] cArr = new char[i58];
                                            int i61 = 0;
                                            while (f6 < i60) {
                                                byte b = bArr3[f6];
                                                if (b >= 0) {
                                                    f6++;
                                                    cArr[i61] = (char) b;
                                                    i61++;
                                                } else {
                                                    while (f6 < i60) {
                                                        int i62 = f6 + 1;
                                                        byte b2 = bArr3[f6];
                                                        if (b2 >= 0) {
                                                            cArr[i61] = (char) b2;
                                                            i61++;
                                                            f6 = i62;
                                                            while (f6 < i60) {
                                                                byte b3 = bArr3[f6];
                                                                if (b3 >= 0) {
                                                                    f6++;
                                                                    cArr[i61] = (char) b3;
                                                                    i61++;
                                                                }
                                                            }
                                                        } else {
                                                            int i63 = i57;
                                                            if (b2 >= -32) {
                                                                int i64 = i60;
                                                                if (b2 < -16) {
                                                                    if (i62 >= i64 - 1) {
                                                                        i1g.l("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    int i65 = i61 + 1;
                                                                    int i66 = f6 + 2;
                                                                    byte b4 = bArr3[i62];
                                                                    f6 += 3;
                                                                    byte b5 = bArr3[i66];
                                                                    if (!g8i.a(b4)) {
                                                                        if (b2 == -32) {
                                                                            if (b4 < -96) {
                                                                                break;
                                                                            } else {
                                                                                b2 = -32;
                                                                            }
                                                                        }
                                                                        if (b2 == -19) {
                                                                            if (b4 >= -96) {
                                                                                break;
                                                                            } else {
                                                                                b2 = -19;
                                                                            }
                                                                        }
                                                                        if (g8i.a(b5)) {
                                                                            break;
                                                                        } else {
                                                                            cArr[i61] = (char) (((b2 & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                            i60 = i64;
                                                                            i57 = i63;
                                                                            i61 = i65;
                                                                        }
                                                                    } else {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    if (i62 >= i64 - 2) {
                                                                        i1g.l("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    byte b6 = bArr3[i62];
                                                                    int i67 = f6 + 3;
                                                                    byte b7 = bArr3[f6 + 2];
                                                                    f6 += 4;
                                                                    byte b8 = bArr3[i67];
                                                                    if (!g8i.a(b6) && (((b6 + 112) + (b2 << 28)) >> 30) == 0 && !g8i.a(b7) && !g8i.a(b8)) {
                                                                        int i68 = ((b2 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                                                                        cArr[i61] = (char) ((i68 >>> 10) + 55232);
                                                                        cArr[i61 + 1] = (char) ((i68 & 1023) + 56320);
                                                                        i61 += 2;
                                                                        i60 = i64;
                                                                    }
                                                                }
                                                            } else {
                                                                if (i62 >= i60) {
                                                                    i1g.l("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                int i69 = i61 + 1;
                                                                f6 += 2;
                                                                byte b9 = bArr3[i62];
                                                                int i70 = i60;
                                                                if (b2 >= -62 && !g8i.a(b9)) {
                                                                    cArr[i61] = (char) (((b2 & 31) << 6) | (b9 & 63));
                                                                    i60 = i70;
                                                                    i61 = i69;
                                                                }
                                                            }
                                                            i57 = i63;
                                                        }
                                                    }
                                                    int i71 = i60;
                                                    i21 = i57;
                                                    str = new String(cArr, 0, i61);
                                                    js6Var4.d = str;
                                                    f6 = i71;
                                                }
                                            }
                                            while (f6 < i60) {
                                            }
                                            int i712 = i60;
                                            i21 = i57;
                                            str = new String(cArr, 0, i61);
                                            js6Var4.d = str;
                                            f6 = i712;
                                        }
                                        f = f6;
                                        i20 = i21;
                                    } else {
                                        f = e5i.f(bArr3, i13, js6Var4);
                                        int i72 = js6Var4.b;
                                        if (i72 < 0) {
                                            i1g.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        i20 = i16 | i51;
                                        if (i72 == 0) {
                                            js6Var4.d = "";
                                        } else {
                                            str = new String(bArr3, f, i72, l5h.a);
                                            js6Var4.d = str;
                                            f += i72;
                                        }
                                    }
                                    unsafe3.putObject(obj3, j2, str);
                                    i35 = i2;
                                    i40 = i20;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i39 = i12;
                                    js6Var7 = js6Var4;
                                    i36 = f;
                                    i37 = i15;
                                    i41 = i14;
                                }
                                break;
                            case 9:
                                Object obj7 = obj5;
                                i17 = i40;
                                if (i11 != 2) {
                                    bArr3 = bArr;
                                    i13 = i44;
                                    unsafe = unsafe5;
                                    obj5 = obj7;
                                    i14 = i41;
                                    i15 = i45;
                                    js6Var3 = js6Var;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i17 | i51;
                                    Object x = nbhVar.x(q, obj7);
                                    js6Var7 = js6Var;
                                    int k2 = e5i.k(x, nbhVar.v(q), bArr, i44, i2, js6Var7);
                                    unsafe6.putObject(obj, nbhVar.s(q) & 1048575, x);
                                    nbhVar.i(q, obj);
                                    i35 = i2;
                                    i36 = k2;
                                    obj5 = obj;
                                    bArr6 = bArr;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 10:
                                bArr4 = bArr;
                                js6Var5 = js6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 2) {
                                    js6 js6Var8 = js6Var5;
                                    bArr3 = bArr4;
                                    js6Var3 = js6Var8;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = e5i.a(bArr4, i18, js6Var5);
                                    unsafe4.putObject(obj4, j2, js6Var5.d);
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    js6Var7 = js6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 12:
                                bArr4 = bArr;
                                js6Var5 = js6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    js6 js6Var82 = js6Var5;
                                    bArr3 = bArr4;
                                    js6Var3 = js6Var82;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    a = e5i.f(bArr4, i18, js6Var5);
                                    int i73 = js6Var5.b;
                                    btg u = nbhVar.u(q);
                                    if ((i49 & TLObject.FLAG_31) == 0 || u == null || u.a(i73)) {
                                        i19 = i17 | i51;
                                        unsafe4.putInt(obj4, j2, i73);
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i19;
                                        bArr6 = bArr4;
                                        js6Var7 = js6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    } else {
                                        g4h g4hVar = (g4h) obj4;
                                        jgh jghVar3 = g4hVar.zzc;
                                        if (jghVar3 == jghVar2) {
                                            jghVar3 = jgh.b();
                                            g4hVar.zzc = jghVar3;
                                        }
                                        jghVar3.c(i41, Long.valueOf(i73));
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i17;
                                        bArr6 = bArr4;
                                        js6Var7 = js6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    }
                                }
                            case 15:
                                bArr4 = bArr;
                                js6Var5 = js6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    js6 js6Var822 = js6Var5;
                                    bArr3 = bArr4;
                                    js6Var3 = js6Var822;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = e5i.f(bArr4, i18, js6Var5);
                                    int i74 = js6Var5.b;
                                    unsafe4.putInt(obj4, j2, (i74 >>> 1) ^ (-(i74 & 1)));
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    js6Var7 = js6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 16:
                                if (i11 != 0) {
                                    bArr3 = bArr;
                                    js6Var3 = js6Var;
                                    obj5 = obj5;
                                    unsafe = unsafe5;
                                    i14 = i41;
                                    i15 = i45;
                                    i13 = i44;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 |= i51;
                                    int i75 = e5i.i(bArr, i44, js6Var);
                                    long j3 = js6Var.a;
                                    unsafe5.putLong(obj5, j2, (-(j3 & 1)) ^ (j3 >>> 1));
                                    i35 = i2;
                                    bArr6 = bArr;
                                    js6Var7 = js6Var;
                                    i38 = q;
                                    i36 = i75;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            default:
                                if (i11 != 3) {
                                    bArr3 = bArr;
                                    js6Var3 = js6Var;
                                    unsafe = unsafe5;
                                    i13 = i44;
                                    i14 = i41;
                                    i15 = i45;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    jghVar = jghVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    js6Var2 = js6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    Object x2 = nbhVar.x(q, obj5);
                                    int j4 = e5i.j(x2, nbhVar.v(q), bArr, i44, i2, (i45 << 3) | 4, js6Var);
                                    bArr4 = bArr;
                                    js6Var5 = js6Var;
                                    unsafe6.putObject(obj5, nbhVar.s(q) & 1048575, x2);
                                    nbhVar.i(q, obj5);
                                    i35 = i2;
                                    i40 |= i51;
                                    i36 = j4;
                                    bArr6 = bArr4;
                                    js6Var7 = js6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                        }
                    } else {
                        i6 = i39;
                        unsafe = unsafe5;
                        i7 = i40;
                        if (r != 27) {
                            Object obj8 = obj5;
                            if (r > 49) {
                                i41 = i41;
                                i22 = i44;
                                i23 = i45;
                                iArr = iArr2;
                                if (r != 50) {
                                    obj2 = obj;
                                    long j5 = iArr[q + 2] & 1048575;
                                    switch (r) {
                                        case yv7.n0 /* 51 */:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(e5i.l(i24, bArr2))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                    i4 = i3;
                                                    i9 = i36;
                                                    i38 = i25;
                                                    i10 = i26;
                                                    break;
                                                } else {
                                                    nbhVar = this;
                                                    i35 = i2;
                                                    obj5 = obj2;
                                                    bArr6 = bArr2;
                                                    js6Var7 = js6Var2;
                                                    i37 = i8;
                                                    i38 = i25;
                                                    i41 = i26;
                                                    break;
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                        case yv7.o0 /* 52 */:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(e5i.b(bArr2, i24))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.p0 /* 53 */:
                                        case yv7.q0 /* 54 */:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = e5i.i(bArr2, i24, js6Var2);
                                                unsafe.putObject(obj2, j2, Long.valueOf(js6Var2.a));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.r0 /* 55 */:
                                        case yv7.y0 /* 62 */:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = e5i.f(bArr2, i24, js6Var2);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(js6Var2.b));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Long.valueOf(e5i.l(i24, bArr2)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.t0 /* 57 */:
                                        case 64:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Integer.valueOf(e5i.b(bArr2, i24)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.u0 /* 58 */:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 0) {
                                                i27 = e5i.i(bArr2, i24, js6Var2);
                                                jghVar = jghVar2;
                                                i26 = i41;
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(js6Var2.a != 0));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            jghVar = jghVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.v0 /* 59 */:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 2) {
                                                int f7 = e5i.f(bArr2, i24, js6Var2);
                                                int i76 = js6Var2.b;
                                                if (i76 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    int i77 = f7 + i76;
                                                    if ((i49 & TLObject.FLAG_29) != 0 && !dih.d(f7, i77, bArr2)) {
                                                        i1g.l("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr2, f7, i76, l5h.a));
                                                    f7 = i77;
                                                }
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = f7;
                                                jghVar = jghVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            }
                                            jghVar = jghVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.w0 /* 60 */:
                                            i8 = i23;
                                            if (i48 == 2) {
                                                Object y = nbhVar.y(i8, q, obj2);
                                                i24 = i22;
                                                int k3 = e5i.k(y, nbhVar.v(q), bArr, i24, i2, js6Var);
                                                unsafe6.putObject(obj2, nbhVar.s(q) & 1048575, y);
                                                ohh.h(obj2, iArr[r9] & 1048575, i8);
                                                bArr2 = bArr;
                                                js6Var2 = js6Var;
                                                i36 = k3;
                                                i25 = q;
                                                jghVar = jghVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                js6Var2 = js6Var;
                                                jghVar = jghVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        case yv7.x0 /* 61 */:
                                            bArr5 = bArr;
                                            js6Var6 = js6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 2) {
                                                a2 = e5i.a(bArr5, i28, js6Var6);
                                                unsafe.putObject(obj2, j2, js6Var6.d);
                                                unsafe.putInt(obj2, j5, i8);
                                                js6Var2 = js6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                jghVar = jghVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            js6Var2 = js6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            jghVar = jghVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.z0 /* 63 */:
                                            bArr5 = bArr;
                                            js6Var6 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                a2 = e5i.f(bArr5, i28, js6Var6);
                                                int i78 = js6Var6.b;
                                                btg u2 = nbhVar.u(q);
                                                if (u2 == null || u2.a(i78)) {
                                                    jghVar2 = jghVar;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(i78));
                                                    unsafe.putInt(obj2, j5, i8);
                                                } else {
                                                    g4h g4hVar2 = (g4h) obj2;
                                                    jgh jghVar4 = g4hVar2.zzc;
                                                    jghVar2 = jghVar;
                                                    if (jghVar4 == jghVar2) {
                                                        jghVar4 = jgh.b();
                                                        g4hVar2.zzc = jghVar4;
                                                    }
                                                    jghVar4.c(i41, Long.valueOf(i78));
                                                }
                                                js6Var2 = js6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                jghVar = jghVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            js6Var2 = js6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.C0 /* 66 */:
                                            bArr5 = bArr;
                                            js6Var6 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = e5i.f(bArr5, i28, js6Var6);
                                                int i79 = js6Var6.b;
                                                unsafe.putObject(obj2, j2, Integer.valueOf((i79 >>> 1) ^ (-(i79 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                js6Var2 = js6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            js6Var2 = js6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.D0 /* 67 */:
                                            bArr5 = bArr;
                                            js6Var6 = js6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = e5i.i(bArr5, i28, js6Var6);
                                                jghVar = jghVar2;
                                                long j6 = js6Var6.a;
                                                unsafe.putObject(obj2, j2, Long.valueOf((j6 >>> 1) ^ (-(j6 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                js6Var2 = js6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            js6Var2 = js6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            jghVar = jghVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case yv7.E0 /* 68 */:
                                            if (i48 == 3) {
                                                i8 = i23;
                                                Object y2 = nbhVar.y(i8, q, obj2);
                                                int j7 = e5i.j(y2, nbhVar.v(q), bArr, i22, i2, (i41 & (-8)) | 4, js6Var);
                                                unsafe6.putObject(obj2, nbhVar.s(q) & 1048575, y2);
                                                ohh.h(obj2, iArr[r9] & 1048575, i8);
                                                i36 = j7;
                                                bArr2 = bArr;
                                                js6Var2 = js6Var;
                                                jghVar = jghVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                i8 = i23;
                                                bArr2 = bArr;
                                                js6Var2 = js6Var;
                                                i25 = q;
                                                jghVar = jghVar2;
                                                i24 = i22;
                                                i26 = i41;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        default:
                                            bArr2 = bArr;
                                            js6Var2 = js6Var;
                                            jghVar = jghVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                    }
                                } else {
                                    if (i48 == 2) {
                                        Object w = nbhVar.w(q);
                                        Object object = unsafe.getObject(obj, j2);
                                        if (!((t9h) object).a) {
                                            t9h t9hVar2 = t9h.b;
                                            if (t9hVar2.isEmpty()) {
                                                t9hVar = new t9h();
                                            } else {
                                                t9h t9hVar3 = new t9h(t9hVar2);
                                                t9hVar3.a = true;
                                                t9hVar = t9hVar3;
                                            }
                                            w9f.a(t9hVar, object);
                                            unsafe.putObject(obj, j2, t9hVar);
                                        }
                                        w.getClass();
                                        wte.g();
                                        return 0;
                                    }
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i4 = i3;
                                    js6Var2 = js6Var;
                                    i9 = i22;
                                }
                            } else {
                                iArr = iArr2;
                                long j8 = i49;
                                e5h e5hVar2 = (e5h) unsafe.getObject(obj8, j2);
                                if (!((fug) e5hVar2).a) {
                                    e5hVar2 = e5hVar2.zzd(e5hVar2.size() << 1);
                                    unsafe.putObject(obj8, j2, e5hVar2);
                                }
                                e5h e5hVar3 = e5hVar2;
                                switch (r) {
                                    case 18:
                                    case 35:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            wte.g();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            wte.g();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                            obj2 = obj;
                                            bArr2 = bArr;
                                            i4 = i3;
                                            js6Var2 = js6Var;
                                            i9 = i36;
                                            break;
                                        } else {
                                            obj5 = obj;
                                            bArr6 = bArr;
                                            i35 = i2;
                                            js6Var7 = js6Var;
                                            i38 = q;
                                            i37 = i23;
                                            break;
                                        }
                                    case 19:
                                    case 36:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            wte.g();
                                            return 0;
                                        }
                                        if (i48 == 5) {
                                            wte.g();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            wte.g();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            wte.g();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            d = e5i.d(bArr, i30, e5hVar3, js6Var);
                                            i41 = i31;
                                            i36 = d;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                i41 = i31;
                                                i29 = i30;
                                                i36 = e5i.h(i31, bArr, i30, i2, e5hVar3, js6Var);
                                                if (i36 != i29) {
                                                }
                                            }
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i31 = i41;
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            wte.g();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            wte.g();
                                            return 0;
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            l4h l4hVar = (l4h) e5hVar3;
                                            f3 = e5i.f(bArr, i30, js6Var);
                                            int i80 = js6Var.b;
                                            int i81 = f3 + i80;
                                            if (i81 > bArr.length) {
                                                i1g.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            int i82 = (i80 / 4) + l4hVar.c;
                                            int length2 = l4hVar.b.length;
                                            if (i82 > length2) {
                                                if (length2 != 0) {
                                                    while (length2 < i82) {
                                                        length2 = Math.max(((length2 * 3) / 2) + 1, 10);
                                                    }
                                                    l4hVar.b = Arrays.copyOf(l4hVar.b, length2);
                                                } else {
                                                    l4hVar.b = new int[Math.max(i82, 10)];
                                                }
                                            }
                                            while (f3 < i81) {
                                                l4hVar.h(e5i.b(bArr, f3));
                                                f3 += 4;
                                            }
                                            if (f3 != i81) {
                                                i1g.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            i41 = i31;
                                            i36 = f3;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 5) {
                                                d = i30 + 4;
                                                l4h l4hVar2 = (l4h) e5hVar3;
                                                l4hVar2.h(e5i.b(bArr, i30));
                                                while (d < i2) {
                                                    int f8 = e5i.f(bArr, d, js6Var);
                                                    if (i31 == js6Var.b) {
                                                        l4hVar2.h(e5i.b(bArr, f8));
                                                        d = f8 + 4;
                                                    } else {
                                                        i41 = i31;
                                                        i36 = d;
                                                        i29 = i30;
                                                        if (i36 != i29) {
                                                        }
                                                    }
                                                }
                                                i41 = i31;
                                                i36 = d;
                                                i29 = i30;
                                                if (i36 != i29) {
                                                }
                                            }
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i31 = i41;
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            wte.g();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            wte.g();
                                            return 0;
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 26:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            if ((j8 & 536870912) == 0) {
                                                f4 = e5i.f(bArr, i30, js6Var);
                                                int i83 = js6Var.b;
                                                if (i83 < 0) {
                                                    i1g.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i83 == 0) {
                                                    e5hVar3.add("");
                                                } else {
                                                    e5hVar3.add(new String(bArr, f4, i83, l5h.a));
                                                    f4 += i83;
                                                }
                                                while (f4 < i2) {
                                                    int f9 = e5i.f(bArr, f4, js6Var);
                                                    if (i31 == js6Var.b) {
                                                        f4 = e5i.f(bArr, f9, js6Var);
                                                        int i84 = js6Var.b;
                                                        if (i84 < 0) {
                                                            i1g.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i84 == 0) {
                                                            e5hVar3.add("");
                                                        } else {
                                                            e5hVar3.add(new String(bArr, f4, i84, l5h.a));
                                                            f4 += i84;
                                                        }
                                                    }
                                                }
                                            } else {
                                                f4 = e5i.f(bArr, i30, js6Var);
                                                int i85 = js6Var.b;
                                                if (i85 < 0) {
                                                    i1g.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i85 == 0) {
                                                    e5hVar3.add("");
                                                } else {
                                                    int i86 = f4 + i85;
                                                    if (!dih.d(f4, i86, bArr)) {
                                                        i1g.l("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    e5hVar3.add(new String(bArr, f4, i85, l5h.a));
                                                    f4 = i86;
                                                }
                                                while (f4 < i2) {
                                                    int f10 = e5i.f(bArr, f4, js6Var);
                                                    if (i31 == js6Var.b) {
                                                        f4 = e5i.f(bArr, f10, js6Var);
                                                        int i87 = js6Var.b;
                                                        if (i87 < 0) {
                                                            i1g.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i87 == 0) {
                                                            e5hVar3.add("");
                                                        } else {
                                                            int i88 = f4 + i87;
                                                            if (!dih.d(f4, i88, bArr)) {
                                                                i1g.l("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            e5hVar3.add(new String(bArr, f4, i87, l5h.a));
                                                            f4 = i88;
                                                        }
                                                    }
                                                }
                                            }
                                            i41 = i31;
                                            i36 = f4;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 27:
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            int c = e5i.c(nbhVar.v(q), i41, bArr, i30, i2, e5hVar3, js6Var);
                                            i41 = i41;
                                            i36 = c;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i31 = i41;
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case 28:
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            f3 = e5i.f(bArr, i30, js6Var);
                                            int i89 = js6Var.b;
                                            if (i89 < 0) {
                                                i1g.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i89 > bArr.length - f3) {
                                                i1g.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            if (i89 == 0) {
                                                e5hVar3.add(dxg.c);
                                            } else {
                                                e5hVar3.add(dxg.l(f3, i89, bArr));
                                                f3 += i89;
                                            }
                                            while (f3 < i2) {
                                                int f11 = e5i.f(bArr, f3, js6Var);
                                                if (i41 == js6Var.b) {
                                                    f3 = e5i.f(bArr, f11, js6Var);
                                                    int i90 = js6Var.b;
                                                    if (i90 < 0) {
                                                        i1g.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i90 > bArr.length - f3) {
                                                        i1g.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        return 0;
                                                    }
                                                    if (i90 == 0) {
                                                        e5hVar3.add(dxg.c);
                                                    } else {
                                                        e5hVar3.add(dxg.l(f3, i90, bArr));
                                                        f3 += i90;
                                                    }
                                                } else {
                                                    i41 = i41;
                                                    i36 = f3;
                                                    i29 = i30;
                                                    if (i36 != i29) {
                                                    }
                                                }
                                            }
                                            i41 = i41;
                                            i36 = f3;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i41 = i41;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case yv7.S /* 30 */:
                                    case 44:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            h = e5i.d(bArr, i29, e5hVar3, js6Var);
                                            i30 = i29;
                                            i32 = i41;
                                            e5hVar = e5hVar3;
                                        } else {
                                            if (i48 == 0) {
                                                h = e5i.h(i41, bArr, i29, i2, e5hVar3, js6Var);
                                                i30 = i29;
                                                e5hVar = e5hVar3;
                                                i32 = i41;
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        btg u3 = nbhVar.u(q);
                                        mhf mhfVar = qdh.a;
                                        if (u3 != null) {
                                            int size = e5hVar.size();
                                            jgh jghVar5 = null;
                                            i33 = h;
                                            i23 = i45;
                                            int i91 = 0;
                                            int i92 = 0;
                                            while (i91 < size) {
                                                jgh jghVar6 = jghVar5;
                                                Integer num = (Integer) e5hVar.get(i91);
                                                int intValue = num.intValue();
                                                if (u3.a(intValue)) {
                                                    if (i91 != i92) {
                                                        e5hVar.set(i92, num);
                                                    }
                                                    i92++;
                                                    btgVar = u3;
                                                    jghVar5 = jghVar6;
                                                    i34 = i91;
                                                } else {
                                                    if (jghVar6 == null) {
                                                        nbhVar.i.getClass();
                                                        g4h g4hVar3 = (g4h) obj;
                                                        btgVar = u3;
                                                        jgh jghVar7 = g4hVar3.zzc;
                                                        if (jghVar7 == jghVar2) {
                                                            jghVar7 = jgh.b();
                                                            g4hVar3.zzc = jghVar7;
                                                        }
                                                        jghVar5 = jghVar7;
                                                    } else {
                                                        btgVar = u3;
                                                        jghVar5 = jghVar6;
                                                    }
                                                    i34 = i91;
                                                    jghVar5.c(i23 << 3, Long.valueOf(intValue));
                                                }
                                                i91 = i34 + 1;
                                                u3 = btgVar;
                                            }
                                            if (i92 != size) {
                                                e5hVar.subList(i92, size).clear();
                                            }
                                        } else {
                                            i33 = h;
                                            i23 = i45;
                                        }
                                        i36 = i33;
                                        i41 = i32;
                                        i29 = i30;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            l4h l4hVar3 = (l4h) e5hVar3;
                                            i36 = e5i.f(bArr, i29, js6Var);
                                            int i93 = js6Var.b + i36;
                                            while (i36 < i93) {
                                                int f12 = e5i.f(bArr, i36, js6Var);
                                                int i94 = js6Var.b;
                                                l4hVar3.h((i94 >>> 1) ^ (-(i94 & 1)));
                                                i36 = f12;
                                            }
                                            if (i36 != i93) {
                                                i1g.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                l4h l4hVar4 = (l4h) e5hVar3;
                                                i36 = e5i.f(bArr, i29, js6Var);
                                                int i95 = js6Var.b;
                                                l4hVar4.h((i95 >>> 1) ^ (-(i95 & 1)));
                                                while (i36 < i2) {
                                                    int f13 = e5i.f(bArr, i36, js6Var);
                                                    if (i41 == js6Var.b) {
                                                        i36 = e5i.f(bArr, f13, js6Var);
                                                        int i96 = js6Var.b;
                                                        l4hVar4.h((i96 >>> 1) ^ (-(i96 & 1)));
                                                    }
                                                }
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        i23 = i45;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i41 = i41;
                                        if (i48 == 2) {
                                            wte.g();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            wte.g();
                                            return 0;
                                        }
                                        i29 = i44;
                                        i23 = i45;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    default:
                                        if (i48 == 3) {
                                            int i97 = (i41 & (-8)) | 4;
                                            cdh v = nbhVar.v(q);
                                            g4h zze = v.zze();
                                            int i98 = i44;
                                            i41 = i41;
                                            int j9 = e5i.j(zze, v, bArr, i98, i2, i97, js6Var);
                                            int i99 = i97;
                                            js6 js6Var9 = js6Var;
                                            v.zzf(zze);
                                            js6Var9.d = zze;
                                            e5hVar3.add(zze);
                                            while (true) {
                                                if (j9 < i2) {
                                                    int i100 = i98;
                                                    int f14 = e5i.f(bArr, j9, js6Var9);
                                                    if (i41 == js6Var9.b) {
                                                        int i101 = i99;
                                                        g4h zze2 = v.zze();
                                                        j9 = e5i.j(zze2, v, bArr, f14, i2, i101, js6Var);
                                                        i99 = i101;
                                                        js6Var9 = js6Var;
                                                        v.zzf(zze2);
                                                        js6Var9.d = zze2;
                                                        e5hVar3.add(zze2);
                                                        i98 = i100;
                                                    } else {
                                                        i98 = i100;
                                                    }
                                                }
                                            }
                                            i29 = i98;
                                            i23 = i45;
                                            i36 = j9;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i41 = i41;
                                            i29 = i44;
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                }
                            }
                            i39 = i6;
                            i40 = i7;
                        } else if (i48 == 2) {
                            e5h e5hVar4 = (e5h) unsafe.getObject(obj5, j2);
                            if (!((fug) e5hVar4).a) {
                                int size2 = e5hVar4.size();
                                e5hVar4 = e5hVar4.zzd(size2 == 0 ? 10 : size2 << 1);
                                unsafe.putObject(obj5, j2, e5hVar4);
                            }
                            bArr6 = bArr;
                            i35 = i2;
                            i36 = e5i.c(nbhVar.v(q), i41, bArr6, i44, i35, e5hVar4, js6Var);
                            js6Var7 = js6Var;
                            i38 = q;
                            i37 = i45;
                            i40 = i7;
                            i41 = i41;
                            obj5 = obj5;
                            i39 = i6;
                        } else {
                            obj2 = obj5;
                            iArr = iArr2;
                            i22 = i44;
                            i23 = i45;
                            i41 = i41;
                            bArr2 = bArr;
                            i4 = i3;
                            js6Var2 = js6Var;
                            i9 = i22;
                        }
                        i38 = q;
                        jghVar = jghVar2;
                        i10 = i41;
                        i8 = i23;
                    }
                }
                if (i10 != i4 || i4 == 0) {
                    g4h g4hVar4 = (g4h) obj2;
                    jgh jghVar8 = g4hVar4.zzc;
                    if (jghVar8 == jghVar) {
                        jghVar8 = jgh.b();
                        g4hVar4.zzc = jghVar8;
                    }
                    nbhVar = this;
                    js6Var7 = js6Var;
                    i41 = i10;
                    i36 = e5i.e(i10, bArr2, i9, i2, jghVar8, js6Var2);
                    i35 = i2;
                    obj5 = obj2;
                    i37 = i8;
                    i39 = i6;
                    i40 = i7;
                    bArr6 = bArr;
                } else {
                    i35 = i2;
                    i41 = i10;
                    i36 = i9;
                    i5 = i6;
                    i40 = i7;
                }
            } else {
                i4 = i3;
                int i102 = i39;
                unsafe = unsafe5;
                iArr = iArr2;
                obj2 = obj5;
                i5 = i102;
            }
        }
    }

    public final int q(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int s(int i) {
        return this.a[i + 1];
    }

    public final btg u(int i) {
        return (btg) this.b[((i / 3) << 1) + 1];
    }

    public final cdh v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        cdh cdhVar = (cdh) objArr[i2];
        if (cdhVar != null) {
            return cdhVar;
        }
        cdh a = kch.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        cdh v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        g4h zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        cdh v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        g4h zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override // cdh
    public final g4h zze() {
        return (g4h) ((g4h) this.e).d(4);
    }

    @Override // cdh
    public final void zzf(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof g4h) {
            g4h g4hVar = (g4h) obj;
            g4hVar.l();
            g4hVar.zza = 0;
            g4hVar.j();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                jgh jghVar = ((g4h) obj).zzc;
                if (jghVar.e) {
                    jghVar.e = false;
                    return;
                }
                return;
            }
            int s = s(i);
            int i2 = 1048575 & s;
            int r = r(s);
            long j2 = i2;
            Unsafe unsafe = k;
            if (r != 9) {
                if (r != 60 && r != 68) {
                    switch (r) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case yv7.S /* 30 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            fug fugVar = (fug) ((e5h) ohh.g(obj, j2));
                            if (!fugVar.a) {
                                break;
                            } else {
                                fugVar.a = false;
                                break;
                            }
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object == null) {
                                break;
                            } else {
                                ((t9h) object).a = false;
                                unsafe.putObject(obj, j2, object);
                                break;
                            }
                    }
                } else if (n(iArr[i], i, obj)) {
                    v(i).zzf(unsafe.getObject(obj, j2));
                }
                i += 3;
            }
            if (k(i, obj)) {
                v(i).zzf(unsafe.getObject(obj, j2));
            }
            i += 3;
        }
    }

    @Override // cdh
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!m(obj)) {
            ji6.l("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                qdh.o(obj, obj2);
                return;
            }
            int s = s(i);
            int i2 = s & 1048575;
            int r = r(s);
            int i3 = iArr[i];
            long j2 = i2;
            switch (r) {
                case 0:
                    obj3 = obj;
                    if (!k(i, obj2)) {
                        break;
                    } else {
                        i5f i5fVar = ohh.c;
                        i5fVar.v(obj3, j2, i5fVar.k(obj2, j2));
                        i(i, obj3);
                        continue;
                    }
                case 1:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        i5f i5fVar2 = ohh.c;
                        i5fVar2.w(obj3, j2, i5fVar2.p(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.h(obj3, j2, ohh.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.h(obj3, j2, ohh.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        i5f i5fVar3 = ohh.c;
                        i5fVar3.s(obj3, j2, i5fVar3.x(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.i(obj3, j2, ohh.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    obj3 = obj;
                    g(i, obj3, obj2);
                    continue;
                case 10:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.i(obj3, j2, ohh.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.h(obj3, j2, ohh.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.h(obj3, j2, ohh.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.h(obj3, j2, ohh.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ohh.h(obj3, j2, ohh.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (k(i, obj2)) {
                        obj3 = obj;
                        ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                        i(i, obj3);
                        break;
                    }
                    break;
                case 17:
                    g(i, obj, obj2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case yv7.S /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    e5h e5hVar = (e5h) ohh.g(obj, j2);
                    e5h e5hVar2 = (e5h) ohh.g(obj2, j2);
                    int size = e5hVar.size();
                    int size2 = e5hVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((fug) e5hVar).a) {
                            e5hVar = e5hVar.zzd(size2 + size);
                        }
                        e5hVar.addAll(e5hVar2);
                    }
                    if (size > 0) {
                        e5hVar2 = e5hVar;
                    }
                    ohh.i(obj, j2, e5hVar2);
                    break;
                case 50:
                    mhf mhfVar = qdh.a;
                    ohh.i(obj, j2, w9f.a(ohh.g(obj, j2), ohh.g(obj2, j2)));
                    break;
                case yv7.n0 /* 51 */:
                case yv7.o0 /* 52 */:
                case yv7.p0 /* 53 */:
                case yv7.q0 /* 54 */:
                case yv7.r0 /* 55 */:
                case 56:
                case yv7.t0 /* 57 */:
                case yv7.u0 /* 58 */:
                case yv7.v0 /* 59 */:
                    if (n(i3, i, obj2)) {
                        ohh.i(obj, j2, ohh.g(obj2, j2));
                        ohh.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case yv7.w0 /* 60 */:
                    h(i, obj, obj2);
                    break;
                case yv7.x0 /* 61 */:
                case yv7.y0 /* 62 */:
                case yv7.z0 /* 63 */:
                case 64:
                case 65:
                case yv7.C0 /* 66 */:
                case yv7.D0 /* 67 */:
                    if (n(i3, i, obj2)) {
                        ohh.i(obj, j2, ohh.g(obj2, j2));
                        ohh.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case yv7.E0 /* 68 */:
                    h(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }
}

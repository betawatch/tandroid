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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gne implements woe {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final o5e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final wjd i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public gne(int[] iArr, Object[] objArr, int i, int i2, o5e o5eVar, int[] iArr2, int i3, int i4, wjd wjdVar, fqd fqdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = wjdVar;
        this.e = o5eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof yfe) {
            return ((yfe) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) ite.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & dv7.d4;
    }

    public static long t(long j2, Object obj) {
        return ((Long) ite.g(obj, j2)).longValue();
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
            StringBuilder l = kwb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override // woe
    public final void a(Object obj, byte[] bArr, int i, int i2, mr6 mr6Var) {
        o(obj, bArr, i, i2, 0, mr6Var);
    }

    @Override // woe
    public final void b(Object obj, ehd ehdVar) {
        int i;
        int i2;
        gne gneVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = gneVar.a;
            if (i4 >= iArr.length) {
                ((yfe) obj).zzc.d(ehdVar);
                return;
            }
            int s = gneVar.s(i4);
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
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).h(i7, Double.doubleToRawLongBits(ite.c.k(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).f(i7, Float.floatToRawIntBits(ite.c.p(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        byte x = ite.c.x(obj, j2);
                        y9e y9eVar = (y9e) ehdVar.b;
                        y9eVar.o(i7 << 3);
                        int i10 = y9eVar.d;
                        try {
                            int i11 = i10 + 1;
                            try {
                                y9eVar.b[i10] = x;
                                y9eVar.d = i11;
                                break;
                            } catch (IndexOutOfBoundsException e) {
                                e = e;
                                i10 = i11;
                                throw new wm2(i10, y9eVar.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                        }
                    } else {
                        continue;
                    }
                case 8:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((y9e) ehdVar.b).l(i7, (String) object);
                            break;
                        } else {
                            ((y9e) ehdVar.b).e(i7, (v8e) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ehdVar.h(i7, unsafe.getObject(obj, j2), gneVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).e(i7, (v8e) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).n(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ((y9e) ehdVar.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        int i12 = unsafe.getInt(obj, j2);
                        ((y9e) ehdVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((y9e) ehdVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (gneVar.l(obj, i4, i6, i5, i)) {
                        ehdVar.e(i7, unsafe.getObject(obj, j2), gneVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    kpe.q(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 19:
                    kpe.u(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 20:
                    kpe.w(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 21:
                    kpe.d(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 22:
                    kpe.v(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 23:
                    kpe.t(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 24:
                    kpe.s(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 25:
                    kpe.p(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 26:
                    int i13 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j2);
                    wjd wjdVar = kpe.a;
                    if (list != null && !list.isEmpty()) {
                        y9e y9eVar2 = (y9e) ehdVar.b;
                        if (list instanceof cje) {
                            cje cjeVar = (cje) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object zza = cjeVar.zza();
                                if (zza instanceof String) {
                                    y9eVar2.l(i13, (String) zza);
                                } else {
                                    y9eVar2.e(i13, (v8e) zza);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                y9eVar2.l(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    }
                    break;
                case 27:
                    int i16 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    woe v = gneVar.v(i4);
                    wjd wjdVar2 = kpe.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            ehdVar.h(i16, list2.get(i17), v);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    wjd wjdVar3 = kpe.a;
                    if (list3 != null && !list3.isEmpty()) {
                        ehdVar.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((y9e) ehdVar.b).e(i18, (v8e) list3.get(i19));
                        }
                        break;
                    }
                    break;
                case 29:
                    kpe.c(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case dv7.S /* 30 */:
                    kpe.r(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 31:
                    kpe.x(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 32:
                    kpe.y(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 33:
                    kpe.a(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 34:
                    kpe.b(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                    break;
                case 35:
                    kpe.q(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 36:
                    kpe.u(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 37:
                    kpe.w(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 38:
                    kpe.d(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 39:
                    kpe.v(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 40:
                    kpe.t(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 41:
                    kpe.s(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 42:
                    kpe.p(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 43:
                    kpe.c(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 44:
                    kpe.r(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 45:
                    kpe.x(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 46:
                    kpe.y(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 47:
                    kpe.a(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 48:
                    kpe.b(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                    break;
                case 49:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    woe v2 = gneVar.v(i4);
                    wjd wjdVar4 = kpe.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            ehdVar.e(i20, list4.get(i21), v2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        gneVar.w(i4).getClass();
                        ffc.d();
                        return;
                    }
                    break;
                case dv7.n0 /* 51 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).h(i7, Double.doubleToRawLongBits(((Double) ite.g(obj, j2)).doubleValue()));
                        break;
                    } else {
                        break;
                    }
                case dv7.o0 /* 52 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).f(i7, Float.floatToRawIntBits(((Float) ite.g(obj, j2)).floatValue()));
                        break;
                    } else {
                        break;
                    }
                case dv7.p0 /* 53 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case dv7.q0 /* 54 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case dv7.r0 /* 55 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case dv7.t0 /* 57 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case dv7.u0 /* 58 */:
                    if (gneVar.n(i7, i4, obj)) {
                        byte booleanValue = ((Boolean) ite.g(obj, j2)).booleanValue();
                        y9e y9eVar3 = (y9e) ehdVar.b;
                        y9eVar3.o(i7 << 3);
                        int i22 = y9eVar3.d;
                        try {
                            i2 = i22 + 1;
                        } catch (IndexOutOfBoundsException e3) {
                            e = e3;
                        }
                        try {
                            y9eVar3.b[i22] = booleanValue;
                            y9eVar3.d = i2;
                            break;
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                            i22 = i2;
                            throw new wm2(i22, y9eVar3.c, 1, e);
                        }
                    } else {
                        continue;
                    }
                case dv7.v0 /* 59 */:
                    if (gneVar.n(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            ((y9e) ehdVar.b).l(i7, (String) object2);
                            break;
                        } else {
                            ((y9e) ehdVar.b).e(i7, (v8e) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case dv7.w0 /* 60 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ehdVar.h(i7, unsafe.getObject(obj, j2), gneVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case dv7.x0 /* 61 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).e(i7, (v8e) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case dv7.y0 /* 62 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).n(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case dv7.z0 /* 63 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (gneVar.n(i7, i4, obj)) {
                        ((y9e) ehdVar.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case dv7.C0 /* 66 */:
                    if (gneVar.n(i7, i4, obj)) {
                        int p = p(j2, obj);
                        ((y9e) ehdVar.b).n(i7, (p << 1) ^ (p >> 31));
                        break;
                    } else {
                        break;
                    }
                case dv7.D0 /* 67 */:
                    if (gneVar.n(i7, i4, obj)) {
                        long t = t(j2, obj);
                        ((y9e) ehdVar.b).p(i7, (t << 1) ^ (t >> 63));
                        break;
                    } else {
                        break;
                    }
                case dv7.E0 /* 68 */:
                    if (gneVar.n(i7, i4, obj)) {
                        ehdVar.e(i7, unsafe.getObject(obj, j2), gneVar.v(i4));
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            i3 = 1048575;
            gneVar = this;
        }
    }

    @Override // woe
    public final boolean c(yfe yfeVar, yfe yfeVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(yfeVar, yfeVar2, i)) {
                            break;
                        } else {
                            sic sicVar = ite.c;
                            if (Double.doubleToLongBits(sicVar.k(yfeVar, j2)) != Double.doubleToLongBits(sicVar.k(yfeVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(yfeVar, yfeVar2, i)) {
                            break;
                        } else {
                            sic sicVar2 = ite.c;
                            if (Float.floatToIntBits(sicVar2.p(yfeVar, j2)) != Float.floatToIntBits(sicVar2.p(yfeVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(yfeVar, yfeVar2, i)) {
                            break;
                        } else {
                            sic sicVar3 = ite.c;
                            if (sicVar3.x(yfeVar, j2) != sicVar3.x(yfeVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(yfeVar, yfeVar2, i) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(yfeVar, yfeVar2, i) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(yfeVar, yfeVar2, i) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(yfeVar, yfeVar2, i) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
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
                    case dv7.S /* 30 */:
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
                        e = kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2));
                        break;
                    case 50:
                        e = kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2));
                        break;
                    case dv7.n0 /* 51 */:
                    case dv7.o0 /* 52 */:
                    case dv7.p0 /* 53 */:
                    case dv7.q0 /* 54 */:
                    case dv7.r0 /* 55 */:
                    case 56:
                    case dv7.t0 /* 57 */:
                    case dv7.u0 /* 58 */:
                    case dv7.v0 /* 59 */:
                    case dv7.w0 /* 60 */:
                    case dv7.x0 /* 61 */:
                    case dv7.y0 /* 62 */:
                    case dv7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case dv7.C0 /* 66 */:
                    case dv7.D0 /* 67 */:
                    case dv7.E0 /* 68 */:
                        long j3 = iArr[i + 2] & 1048575;
                        if (ite.e(yfeVar, j3) == ite.e(yfeVar2, j3) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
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
            } else if (yfeVar.zzc.equals(yfeVar2.zzc)) {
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
    @Override // woe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(yfe yfeVar) {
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
                return yfeVar.zzc.hashCode() + (i6 * 53);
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
                    doubleToLongBits = Double.doubleToLongBits(ite.c.k(yfeVar, j2));
                    Charset charset = dhe.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(ite.c.p(yfeVar, j2));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = ite.f(yfeVar, j2);
                    Charset charset2 = dhe.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = ite.f(yfeVar, j2);
                    Charset charset3 = dhe.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = ite.e(yfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = ite.f(yfeVar, j2);
                    Charset charset4 = dhe.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = ite.e(yfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean x = ite.c.x(yfeVar, j2);
                    Charset charset5 = dhe.a;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) ite.g(yfeVar, j2)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object g = ite.g(yfeVar, j2);
                    if (g != null) {
                        i10 = g.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = ite.g(yfeVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = ite.e(yfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = ite.e(yfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    floatToIntBits = ite.e(yfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    doubleToLongBits = ite.f(yfeVar, j2);
                    Charset charset6 = dhe.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    floatToIntBits = ite.e(yfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = ite.f(yfeVar, j2);
                    Charset charset7 = dhe.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object g2 = ite.g(yfeVar, j2);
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
                case dv7.S /* 30 */:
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
                    floatToIntBits = ite.g(yfeVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    floatToIntBits = ite.g(yfeVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case dv7.n0 /* 51 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) ite.g(yfeVar, j2)).doubleValue());
                        Charset charset8 = dhe.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case dv7.o0 /* 52 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) ite.g(yfeVar, j2)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case dv7.p0 /* 53 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, yfeVar);
                        Charset charset9 = dhe.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case dv7.q0 /* 54 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, yfeVar);
                        Charset charset10 = dhe.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case dv7.r0 /* 55 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, yfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 56:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, yfeVar);
                        Charset charset11 = dhe.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case dv7.t0 /* 57 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, yfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case dv7.u0 /* 58 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) ite.g(yfeVar, j2)).booleanValue();
                        Charset charset12 = dhe.a;
                        break;
                    }
                case dv7.v0 /* 59 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) ite.g(yfeVar, j2)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case dv7.w0 /* 60 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ite.g(yfeVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case dv7.x0 /* 61 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ite.g(yfeVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case dv7.y0 /* 62 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, yfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case dv7.z0 /* 63 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, yfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 64:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, yfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 65:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, yfeVar);
                        Charset charset13 = dhe.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case dv7.C0 /* 66 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, yfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case dv7.D0 /* 67 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, yfeVar);
                        Charset charset14 = dhe.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case dv7.E0 /* 68 */:
                    if (!n(i8, i5, yfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ite.g(yfeVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    @Override // woe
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(ite.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (r != 27) {
                        if (r == 60 || r == 68) {
                            if (n(i8, i2, obj) && !v(i2).e(ite.g(obj, s & 1048575))) {
                            }
                        } else if (r != 49) {
                            if (r == 50 && !((mle) ite.g(obj, s & 1048575)).isEmpty()) {
                                w(i2).getClass();
                                ffc.d();
                                return false;
                            }
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) ite.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        woe v = v(i2);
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
    
        r8 = kwb.g(r11 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x057d, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x067d, code lost:
    
        r8 = kwb.g(r11 << 3, 4, r8);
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
    @Override // woe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(yfe yfeVar) {
        int i;
        int b;
        int c;
        int b2;
        int j2;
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
        int j3;
        gne gneVar = this;
        yfe yfeVar2 = yfeVar;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = gneVar.a;
            if (i7 >= iArr.length) {
                return yfeVar2.zzc.a() + i9;
            }
            int s = gneVar.s(i7);
            int r = r(s);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i5;
            Unsafe unsafe = k;
            if (r <= 17) {
                if (i12 != i6) {
                    i8 = i12 == i5 ? 0 : unsafe.getInt(yfeVar2, i12);
                    i6 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = s & i5;
            if (r >= zce.b.a) {
                byte b12 = zce.c.a;
            }
            long j4 = i13;
            switch (r) {
                case 0:
                    if (!gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    i9 = kwb.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 1:
                    break;
                case 2:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        long j5 = unsafe.getLong(yfeVar2, j4);
                        b = y9e.b(i10 << 3);
                        c = y9e.c(j5);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 3:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        long j6 = unsafe.getLong(yfeVar2, j4);
                        b = y9e.b(i10 << 3);
                        c = y9e.c(j6);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 4:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        long j7 = unsafe.getInt(yfeVar2, j4);
                        b = y9e.b(i10 << 3);
                        c = y9e.c(j7);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        i9 = kwb.g(i10 << 3, 1, i9);
                    }
                    yfeVar2 = yfeVar;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 8:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(yfeVar2, j4);
                        if (object instanceof v8e) {
                            b2 = y9e.b(i14);
                            j2 = ((v8e) object).j();
                            i9 = kwb.h(j2, j2, b2, i9);
                        } else {
                            i9 += y9e.a((String) object) + y9e.b(i14);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 9:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        Object object2 = unsafe.getObject(yfeVar2, j4);
                        woe v = gneVar.v(i7);
                        wjd wjdVar = kpe.a;
                        b3 = y9e.b(i10 << 3);
                        b4 = ((o5e) object2).b(v);
                        i9 = kwb.h(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 10:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        v8e v8eVar = (v8e) unsafe.getObject(yfeVar2, j4);
                        b2 = y9e.b(i10 << 3);
                        j2 = v8eVar.j();
                        i9 = kwb.h(j2, j2, b2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 11:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        i9 = kwb.g(unsafe.getInt(yfeVar2, j4), y9e.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 12:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        long j8 = unsafe.getInt(yfeVar2, j4);
                        b = y9e.b(i10 << 3);
                        c = y9e.c(j8);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        int i15 = unsafe.getInt(yfeVar2, j4);
                        b5 = y9e.b(i10 << 3);
                        i2 = (i15 << 1) ^ (i15 >> 31);
                        i9 = kwb.g(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 16:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        long j9 = unsafe.getLong(yfeVar2, j4);
                        b = y9e.b(i10 << 3);
                        c = y9e.c((j9 << 1) ^ (j9 >> 63));
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 17:
                    if (gneVar.l(yfeVar2, i7, i6, i8, i)) {
                        i3 = y9e.r(i10, (o5e) unsafe.getObject(yfeVar2, j4), gneVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 18:
                    i3 = kpe.h(i10, (List) unsafe.getObject(yfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 19:
                    i3 = kpe.g(i10, (List) unsafe.getObject(yfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 20:
                    List list = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar2 = kpe.a;
                    if (list.size() != 0) {
                        b6 = (y9e.b(i10 << 3) * list.size()) + kpe.j(list);
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 21:
                    List list2 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar3 = kpe.a;
                    size = list2.size();
                    if (size != 0) {
                        n = kpe.n(list2);
                        b7 = y9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 22:
                    List list3 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar4 = kpe.a;
                    size = list3.size();
                    if (size != 0) {
                        n = kpe.i(list3);
                        b7 = y9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 23:
                    i3 = kpe.h(i10, (List) unsafe.getObject(yfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 24:
                    i3 = kpe.g(i10, (List) unsafe.getObject(yfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 25:
                    List list4 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar5 = kpe.a;
                    int size3 = list4.size();
                    i9 += size3 == 0 ? 0 : (y9e.b(i10 << 3) + 1) * size3;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 26:
                    List list5 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar6 = kpe.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        b6 = y9e.b(i10 << 3) * size4;
                        if (list5 instanceof cje) {
                            cje cjeVar = (cje) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object zza = cjeVar.zza();
                                if (zza instanceof v8e) {
                                    int j10 = ((v8e) zza).j();
                                    b6 = kwb.g(j10, j10, b6);
                                } else {
                                    b6 = y9e.a((String) zza) + b6;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof v8e) {
                                    int j11 = ((v8e) obj).j();
                                    b6 = kwb.g(j11, j11, b6);
                                } else {
                                    b6 = y9e.a((String) obj) + b6;
                                }
                            }
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 27:
                    List list6 = (List) unsafe.getObject(yfeVar2, j4);
                    woe v2 = gneVar.v(i7);
                    wjd wjdVar7 = kpe.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        b8 = 0;
                    } else {
                        b8 = y9e.b(i10 << 3) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int b13 = ((o5e) list6.get(i18)).b(v2);
                            b8 = kwb.g(b13, b13, b8);
                        }
                    }
                    i9 += b8;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 28:
                    List list7 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar8 = kpe.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        b6 = y9e.b(i10 << 3) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int j12 = ((v8e) list7.get(i19)).j();
                            b6 = kwb.g(j12, j12, b6);
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 29:
                    List list8 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar9 = kpe.a;
                    size = list8.size();
                    if (size != 0) {
                        n = kpe.m(list8);
                        b7 = y9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.S /* 30 */:
                    List list9 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar10 = kpe.a;
                    size = list9.size();
                    if (size != 0) {
                        n = kpe.f(list9);
                        b7 = y9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 31:
                    i3 = kpe.g(i10, (List) unsafe.getObject(yfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 32:
                    i3 = kpe.h(i10, (List) unsafe.getObject(yfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 33:
                    List list10 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar11 = kpe.a;
                    size = list10.size();
                    if (size != 0) {
                        n = kpe.k(list10);
                        b7 = y9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 34:
                    List list11 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar12 = kpe.a;
                    size = list11.size();
                    if (size != 0) {
                        n = kpe.l(list11);
                        b7 = y9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 35:
                    List list12 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar13 = kpe.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar14 = kpe.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 37:
                    size2 = kpe.j((List) unsafe.getObject(yfeVar2, j4));
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 38:
                    size2 = kpe.n((List) unsafe.getObject(yfeVar2, j4));
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 39:
                    size2 = kpe.i((List) unsafe.getObject(yfeVar2, j4));
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar15 = kpe.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar16 = kpe.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar17 = kpe.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 43:
                    size2 = kpe.m((List) unsafe.getObject(yfeVar2, j4));
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 44:
                    size2 = kpe.f((List) unsafe.getObject(yfeVar2, j4));
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar18 = kpe.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(yfeVar2, j4);
                    wjd wjdVar19 = kpe.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 47:
                    size2 = kpe.k((List) unsafe.getObject(yfeVar2, j4));
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 48:
                    size2 = kpe.l((List) unsafe.getObject(yfeVar2, j4));
                    if (size2 > 0) {
                        b9 = y9e.b(i10 << 3);
                        i9 = kwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(yfeVar2, j4);
                    woe v3 = gneVar.v(i7);
                    wjd wjdVar20 = kpe.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            i4 += y9e.r(i10, (o5e) list19.get(i20), v3);
                        }
                    }
                    i9 += i4;
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 50:
                    mle mleVar = (mle) unsafe.getObject(yfeVar2, j4);
                    if (gneVar.w(i7) != null) {
                        ffc.d();
                        return 0;
                    }
                    if (mleVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = mleVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.n0 /* 51 */:
                    if (!gneVar.n(i10, i7, yfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    i9 = kwb.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.o0 /* 52 */:
                    if (!gneVar.n(i10, i7, yfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    i9 = kwb.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.p0 /* 53 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        long t = t(j4, yfeVar2);
                        b10 = y9e.b(i10 << 3);
                        c2 = y9e.c(t);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case dv7.q0 /* 54 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        long t2 = t(j4, yfeVar2);
                        b10 = y9e.b(i10 << 3);
                        c2 = y9e.c(t2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case dv7.r0 /* 55 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        long p = p(j4, yfeVar2);
                        b10 = y9e.b(i10 << 3);
                        c2 = y9e.c(p);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 56:
                    if (!gneVar.n(i10, i7, yfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    i9 = kwb.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.t0 /* 57 */:
                    if (!gneVar.n(i10, i7, yfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    i9 = kwb.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.u0 /* 58 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        i9 = kwb.g(i10 << 3, 1, i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.v0 /* 59 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        int i21 = i10 << 3;
                        Object object3 = unsafe.getObject(yfeVar2, j4);
                        if (object3 instanceof v8e) {
                            b11 = y9e.b(i21);
                            j3 = ((v8e) object3).j();
                            i9 = kwb.h(j3, j3, b11, i9);
                            i7 += 3;
                            i5 = 1048575;
                            gneVar = this;
                        } else {
                            i3 = y9e.a((String) object3) + y9e.b(i21);
                            i9 += i3;
                            i7 += 3;
                            i5 = 1048575;
                            gneVar = this;
                        }
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case dv7.w0 /* 60 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        Object object4 = unsafe.getObject(yfeVar2, j4);
                        woe v4 = gneVar.v(i7);
                        wjd wjdVar21 = kpe.a;
                        b3 = y9e.b(i10 << 3);
                        b4 = ((o5e) object4).b(v4);
                        i9 = kwb.h(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case dv7.x0 /* 61 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        v8e v8eVar2 = (v8e) unsafe.getObject(yfeVar2, j4);
                        b11 = y9e.b(i10 << 3);
                        j3 = v8eVar2.j();
                        i9 = kwb.h(j3, j3, b11, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case dv7.y0 /* 62 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        i2 = p(j4, yfeVar2);
                        b5 = y9e.b(i10 << 3);
                        i9 = kwb.g(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case dv7.z0 /* 63 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        long p2 = p(j4, yfeVar2);
                        b10 = y9e.b(i10 << 3);
                        c2 = y9e.c(p2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case 64:
                    if (!gneVar.n(i10, i7, yfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    i9 = kwb.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case 65:
                    if (!gneVar.n(i10, i7, yfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                    i9 = kwb.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.C0 /* 66 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        int p3 = p(j4, yfeVar2);
                        i9 = kwb.g((p3 << 1) ^ (p3 >> 31), y9e.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
                case dv7.D0 /* 67 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        long t3 = t(j4, yfeVar2);
                        b10 = y9e.b(i10 << 3);
                        c2 = y9e.c((t3 << 1) ^ (t3 >> 63));
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                case dv7.E0 /* 68 */:
                    if (gneVar.n(i10, i7, yfeVar2)) {
                        i3 = y9e.r(i10, (o5e) unsafe.getObject(yfeVar2, j4), gneVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        gneVar = this;
                    }
                default:
                    i7 += 3;
                    i5 = 1048575;
                    gneVar = this;
            }
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (k(i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                c9d.f(this.a[i], obj2);
                return;
            }
            woe v = v(i);
            if (!k(i, obj)) {
                if (m(object)) {
                    yfe zze = v.zze();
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
                yfe zze2 = v.zze();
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
                c9d.f(iArr[i], obj2);
                return;
            }
            woe v = v(i);
            if (!n(i2, i, obj)) {
                if (m(object)) {
                    yfe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                ite.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                yfe zze2 = v.zze();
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
        ite.h(obj, j2, ite.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(yfe yfeVar, yfe yfeVar2, int i) {
        return k(i, yfeVar) == k(i, yfeVar2);
    }

    public final boolean k(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return (ite.e(obj, j2) & (1 << (i2 >>> 20))) != 0;
        }
        int s = s(i);
        long j3 = 1048575 & s;
        switch (r(s)) {
            case 0:
                if (Double.doubleToRawLongBits(ite.c.k(obj, j3)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(ite.c.p(obj, j3)) != 0) {
                }
                break;
            case 2:
                if (ite.f(obj, j3) != 0) {
                }
                break;
            case 3:
                if (ite.f(obj, j3) != 0) {
                }
                break;
            case 4:
                if (ite.e(obj, j3) != 0) {
                }
                break;
            case 5:
                if (ite.f(obj, j3) != 0) {
                }
                break;
            case 6:
                if (ite.e(obj, j3) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = ite.g(obj, j3);
                if (!(g instanceof String)) {
                    if (!(g instanceof v8e)) {
                        mc8.i();
                        break;
                    } else if (!v8e.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (ite.g(obj, j3) != null) {
                }
                break;
            case 10:
                if (!v8e.c.equals(ite.g(obj, j3))) {
                }
                break;
            case 11:
                if (ite.e(obj, j3) != 0) {
                }
                break;
            case 12:
                if (ite.e(obj, j3) != 0) {
                }
                break;
            case 13:
                if (ite.e(obj, j3) != 0) {
                }
                break;
            case 14:
                if (ite.f(obj, j3) != 0) {
                }
                break;
            case 15:
                if (ite.e(obj, j3) != 0) {
                }
                break;
            case 16:
                if (ite.f(obj, j3) != 0) {
                }
                break;
            case 17:
                if (ite.g(obj, j3) != null) {
                }
                break;
            default:
                mc8.i();
                break;
        }
        return false;
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? k(i, obj) : (i3 & i4) != 0;
    }

    public final boolean n(int i, int i2, Object obj) {
        return ite.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:529:0x030f, code lost:
    
        c9d.m("Protocol message had invalid UTF-8.");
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
    
        c9d.m("Protocol message had invalid UTF-8.");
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
        r6 = ite.g(r8, s(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d8d, code lost:
    
        if (r6 == null) goto L684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d93, code lost:
    
        if (u(r4) != null) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d98, code lost:
    
        r6 = (mle) r6;
        w(r4).getClass();
        ffc.d();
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
    
        c9d.m("Failed to parse the message.");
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
    
        c9d.m("Failed to parse the message.");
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
    public final int o(Object obj, byte[] bArr, int i, int i2, int i3, mr6 mr6Var) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        Object obj2;
        int i5;
        int q;
        int i6;
        int i7;
        dse dseVar;
        mr6 mr6Var2;
        int i8;
        byte[] bArr2;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr3;
        mr6 mr6Var3;
        int i13;
        int i14;
        int i15;
        int i16;
        Unsafe unsafe2;
        mr6 mr6Var4;
        Object obj3;
        Unsafe unsafe3;
        int i17;
        byte[] bArr4;
        mr6 mr6Var5;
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
        mle mleVar;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr5;
        mr6 mr6Var6;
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
        wge wgeVar;
        int i32;
        int i33;
        u4e u4eVar;
        int i34;
        gne gneVar = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i35 = i2;
        mr6 mr6Var7 = mr6Var;
        if (!m(obj5)) {
            jh6.j("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        int i36 = i;
        int i37 = -1;
        int i38 = 0;
        int i39 = 1048575;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int[] iArr2 = gneVar.a;
            Unsafe unsafe5 = k;
            if (i36 < i35) {
                int i42 = i36 + 1;
                int i43 = bArr6[i36];
                if (i43 < 0) {
                    i42 = off.g(i43, bArr6, i42, mr6Var7);
                    i43 = mr6Var7.b;
                }
                int i44 = i42;
                i41 = i43;
                int i45 = i41 >>> 3;
                int i46 = gneVar.d;
                int i47 = gneVar.c;
                if (i45 > i37) {
                    q = (i45 < i47 || i45 > i46) ? -1 : gneVar.q(i45, i38 / 3);
                } else {
                    q = (i45 < i47 || i45 > i46) ? -1 : gneVar.q(i45, 0);
                }
                dse dseVar2 = dse.f;
                if (q == -1) {
                    i4 = i3;
                    i6 = i39;
                    i7 = i40;
                    unsafe = unsafe5;
                    dseVar = dseVar2;
                    iArr = iArr2;
                    i38 = 0;
                    mr6Var2 = mr6Var;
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
                                mr6Var3 = mr6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    ite.c.v(obj5, j2, Double.longBitsToDouble(off.l(i13, bArr3)));
                                    i35 = i2;
                                    mr6Var7 = mr6Var3;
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
                                mr6Var3 = mr6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    ite.c.w(obj5, j2, Float.intBitsToFloat(off.b(bArr3, i13)));
                                    i35 = i2;
                                    mr6Var7 = mr6Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                mr6Var3 = mr6Var;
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
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int i54 = off.i(bArr3, i13, mr6Var3);
                                    unsafe2.putLong(obj5, j2, mr6Var3.a);
                                    i35 = i2;
                                    mr6Var7 = mr6Var3;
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
                                mr6Var3 = mr6Var;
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
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int f5 = off.f(bArr3, i13, mr6Var3);
                                    unsafe2.putInt(obj5, j2, mr6Var3.b);
                                    i36 = f5;
                                    mr6Var7 = mr6Var3;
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
                                    mr6Var3 = mr6Var;
                                    unsafe2 = unsafe5;
                                    obj5 = obj6;
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    obj5 = obj6;
                                    unsafe5.putLong(obj5, j2, off.l(i13, bArr3));
                                    i35 = i2;
                                    mr6Var7 = mr6Var;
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
                                mr6Var4 = mr6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    mr6Var3 = mr6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    unsafe3.putInt(obj3, j2, off.b(bArr3, i13));
                                    i35 = i2;
                                    mr6Var7 = mr6Var4;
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
                                mr6Var4 = mr6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    mr6Var3 = mr6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    int i55 = i16 | i51;
                                    int i56 = off.i(bArr3, i13, mr6Var4);
                                    ite.c.s(obj3, j2, mr6Var4.a != 0);
                                    i35 = i2;
                                    mr6Var7 = mr6Var4;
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
                                mr6Var4 = mr6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 2) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    mr6Var3 = mr6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    if ((i49 & TLObject.FLAG_29) != 0) {
                                        int i57 = i16 | i51;
                                        int f6 = off.f(bArr3, i13, mr6Var4);
                                        int i58 = mr6Var4.b;
                                        if (i58 < 0) {
                                            c9d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        if (i58 == 0) {
                                            mr6Var4.d = "";
                                            i21 = i57;
                                        } else {
                                            int i59 = xte.a;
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
                                                                        c9d.m("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    int i65 = i61 + 1;
                                                                    int i66 = f6 + 2;
                                                                    byte b4 = bArr3[i62];
                                                                    f6 += 3;
                                                                    byte b5 = bArr3[i66];
                                                                    if (!ogf.a(b4)) {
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
                                                                        if (ogf.a(b5)) {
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
                                                                        c9d.m("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    byte b6 = bArr3[i62];
                                                                    int i67 = f6 + 3;
                                                                    byte b7 = bArr3[f6 + 2];
                                                                    f6 += 4;
                                                                    byte b8 = bArr3[i67];
                                                                    if (!ogf.a(b6) && (((b6 + 112) + (b2 << 28)) >> 30) == 0 && !ogf.a(b7) && !ogf.a(b8)) {
                                                                        int i68 = ((b2 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                                                                        cArr[i61] = (char) ((i68 >>> 10) + 55232);
                                                                        cArr[i61 + 1] = (char) ((i68 & 1023) + 56320);
                                                                        i61 += 2;
                                                                        i60 = i64;
                                                                    }
                                                                }
                                                            } else {
                                                                if (i62 >= i60) {
                                                                    c9d.m("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                int i69 = i61 + 1;
                                                                f6 += 2;
                                                                byte b9 = bArr3[i62];
                                                                int i70 = i60;
                                                                if (b2 >= -62 && !ogf.a(b9)) {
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
                                                    mr6Var4.d = str;
                                                    f6 = i71;
                                                }
                                            }
                                            while (f6 < i60) {
                                            }
                                            int i712 = i60;
                                            i21 = i57;
                                            str = new String(cArr, 0, i61);
                                            mr6Var4.d = str;
                                            f6 = i712;
                                        }
                                        f = f6;
                                        i20 = i21;
                                    } else {
                                        f = off.f(bArr3, i13, mr6Var4);
                                        int i72 = mr6Var4.b;
                                        if (i72 < 0) {
                                            c9d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        i20 = i16 | i51;
                                        if (i72 == 0) {
                                            mr6Var4.d = "";
                                        } else {
                                            str = new String(bArr3, f, i72, dhe.a);
                                            mr6Var4.d = str;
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
                                    mr6Var7 = mr6Var4;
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
                                    mr6Var3 = mr6Var;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i17 | i51;
                                    Object x = gneVar.x(q, obj7);
                                    mr6Var7 = mr6Var;
                                    int k2 = off.k(x, gneVar.v(q), bArr, i44, i2, mr6Var7);
                                    unsafe6.putObject(obj, gneVar.s(q) & 1048575, x);
                                    gneVar.i(q, obj);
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
                                mr6Var5 = mr6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 2) {
                                    mr6 mr6Var8 = mr6Var5;
                                    bArr3 = bArr4;
                                    mr6Var3 = mr6Var8;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = off.a(bArr4, i18, mr6Var5);
                                    unsafe4.putObject(obj4, j2, mr6Var5.d);
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    mr6Var7 = mr6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 12:
                                bArr4 = bArr;
                                mr6Var5 = mr6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    mr6 mr6Var82 = mr6Var5;
                                    bArr3 = bArr4;
                                    mr6Var3 = mr6Var82;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    a = off.f(bArr4, i18, mr6Var5);
                                    int i73 = mr6Var5.b;
                                    u4e u = gneVar.u(q);
                                    if ((i49 & TLObject.FLAG_31) == 0 || u == null || u.a(i73)) {
                                        i19 = i17 | i51;
                                        unsafe4.putInt(obj4, j2, i73);
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i19;
                                        bArr6 = bArr4;
                                        mr6Var7 = mr6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    } else {
                                        yfe yfeVar = (yfe) obj4;
                                        dse dseVar3 = yfeVar.zzc;
                                        if (dseVar3 == dseVar2) {
                                            dseVar3 = dse.b();
                                            yfeVar.zzc = dseVar3;
                                        }
                                        dseVar3.c(i41, Long.valueOf(i73));
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i17;
                                        bArr6 = bArr4;
                                        mr6Var7 = mr6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    }
                                }
                            case 15:
                                bArr4 = bArr;
                                mr6Var5 = mr6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    mr6 mr6Var822 = mr6Var5;
                                    bArr3 = bArr4;
                                    mr6Var3 = mr6Var822;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = off.f(bArr4, i18, mr6Var5);
                                    int i74 = mr6Var5.b;
                                    unsafe4.putInt(obj4, j2, (i74 >>> 1) ^ (-(i74 & 1)));
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    mr6Var7 = mr6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 16:
                                if (i11 != 0) {
                                    bArr3 = bArr;
                                    mr6Var3 = mr6Var;
                                    obj5 = obj5;
                                    unsafe = unsafe5;
                                    i14 = i41;
                                    i15 = i45;
                                    i13 = i44;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 |= i51;
                                    int i75 = off.i(bArr, i44, mr6Var);
                                    long j3 = mr6Var.a;
                                    unsafe5.putLong(obj5, j2, (-(j3 & 1)) ^ (j3 >>> 1));
                                    i35 = i2;
                                    bArr6 = bArr;
                                    mr6Var7 = mr6Var;
                                    i38 = q;
                                    i36 = i75;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            default:
                                if (i11 != 3) {
                                    bArr3 = bArr;
                                    mr6Var3 = mr6Var;
                                    unsafe = unsafe5;
                                    i13 = i44;
                                    i14 = i41;
                                    i15 = i45;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    dseVar = dseVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    mr6Var2 = mr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    Object x2 = gneVar.x(q, obj5);
                                    int j4 = off.j(x2, gneVar.v(q), bArr, i44, i2, (i45 << 3) | 4, mr6Var);
                                    bArr4 = bArr;
                                    mr6Var5 = mr6Var;
                                    unsafe6.putObject(obj5, gneVar.s(q) & 1048575, x2);
                                    gneVar.i(q, obj5);
                                    i35 = i2;
                                    i40 |= i51;
                                    i36 = j4;
                                    bArr6 = bArr4;
                                    mr6Var7 = mr6Var5;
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
                                        case dv7.n0 /* 51 */:
                                            bArr2 = bArr;
                                            mr6Var2 = mr6Var;
                                            dseVar = dseVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(off.l(i24, bArr2))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                    i4 = i3;
                                                    i9 = i36;
                                                    i38 = i25;
                                                    i10 = i26;
                                                    break;
                                                } else {
                                                    gneVar = this;
                                                    i35 = i2;
                                                    obj5 = obj2;
                                                    bArr6 = bArr2;
                                                    mr6Var7 = mr6Var2;
                                                    i37 = i8;
                                                    i38 = i25;
                                                    i41 = i26;
                                                    break;
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                        case dv7.o0 /* 52 */:
                                            bArr2 = bArr;
                                            mr6Var2 = mr6Var;
                                            dseVar = dseVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(off.b(bArr2, i24))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.p0 /* 53 */:
                                        case dv7.q0 /* 54 */:
                                            bArr2 = bArr;
                                            mr6Var2 = mr6Var;
                                            dseVar = dseVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = off.i(bArr2, i24, mr6Var2);
                                                unsafe.putObject(obj2, j2, Long.valueOf(mr6Var2.a));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.r0 /* 55 */:
                                        case dv7.y0 /* 62 */:
                                            bArr2 = bArr;
                                            mr6Var2 = mr6Var;
                                            dseVar = dseVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = off.f(bArr2, i24, mr6Var2);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(mr6Var2.b));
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
                                            mr6Var2 = mr6Var;
                                            dseVar = dseVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Long.valueOf(off.l(i24, bArr2)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.t0 /* 57 */:
                                        case 64:
                                            bArr2 = bArr;
                                            mr6Var2 = mr6Var;
                                            dseVar = dseVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Integer.valueOf(off.b(bArr2, i24)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.u0 /* 58 */:
                                            bArr2 = bArr;
                                            mr6Var2 = mr6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 0) {
                                                i27 = off.i(bArr2, i24, mr6Var2);
                                                dseVar = dseVar2;
                                                i26 = i41;
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(mr6Var2.a != 0));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            dseVar = dseVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.v0 /* 59 */:
                                            bArr2 = bArr;
                                            mr6Var2 = mr6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 2) {
                                                int f7 = off.f(bArr2, i24, mr6Var2);
                                                int i76 = mr6Var2.b;
                                                if (i76 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    int i77 = f7 + i76;
                                                    if ((i49 & TLObject.FLAG_29) != 0 && !xte.d(f7, i77, bArr2)) {
                                                        c9d.m("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr2, f7, i76, dhe.a));
                                                    f7 = i77;
                                                }
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = f7;
                                                dseVar = dseVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            }
                                            dseVar = dseVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.w0 /* 60 */:
                                            i8 = i23;
                                            if (i48 == 2) {
                                                Object y = gneVar.y(i8, q, obj2);
                                                i24 = i22;
                                                int k3 = off.k(y, gneVar.v(q), bArr, i24, i2, mr6Var);
                                                unsafe6.putObject(obj2, gneVar.s(q) & 1048575, y);
                                                ite.h(obj2, iArr[r9] & 1048575, i8);
                                                bArr2 = bArr;
                                                mr6Var2 = mr6Var;
                                                i36 = k3;
                                                i25 = q;
                                                dseVar = dseVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                mr6Var2 = mr6Var;
                                                dseVar = dseVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        case dv7.x0 /* 61 */:
                                            bArr5 = bArr;
                                            mr6Var6 = mr6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 2) {
                                                a2 = off.a(bArr5, i28, mr6Var6);
                                                unsafe.putObject(obj2, j2, mr6Var6.d);
                                                unsafe.putInt(obj2, j5, i8);
                                                mr6Var2 = mr6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                dseVar = dseVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            mr6Var2 = mr6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            dseVar = dseVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.z0 /* 63 */:
                                            bArr5 = bArr;
                                            mr6Var6 = mr6Var;
                                            dseVar = dseVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                a2 = off.f(bArr5, i28, mr6Var6);
                                                int i78 = mr6Var6.b;
                                                u4e u2 = gneVar.u(q);
                                                if (u2 == null || u2.a(i78)) {
                                                    dseVar2 = dseVar;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(i78));
                                                    unsafe.putInt(obj2, j5, i8);
                                                } else {
                                                    yfe yfeVar2 = (yfe) obj2;
                                                    dse dseVar4 = yfeVar2.zzc;
                                                    dseVar2 = dseVar;
                                                    if (dseVar4 == dseVar2) {
                                                        dseVar4 = dse.b();
                                                        yfeVar2.zzc = dseVar4;
                                                    }
                                                    dseVar4.c(i41, Long.valueOf(i78));
                                                }
                                                mr6Var2 = mr6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                dseVar = dseVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            mr6Var2 = mr6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.C0 /* 66 */:
                                            bArr5 = bArr;
                                            mr6Var6 = mr6Var;
                                            dseVar = dseVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = off.f(bArr5, i28, mr6Var6);
                                                int i79 = mr6Var6.b;
                                                unsafe.putObject(obj2, j2, Integer.valueOf((i79 >>> 1) ^ (-(i79 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                mr6Var2 = mr6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            mr6Var2 = mr6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.D0 /* 67 */:
                                            bArr5 = bArr;
                                            mr6Var6 = mr6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = off.i(bArr5, i28, mr6Var6);
                                                dseVar = dseVar2;
                                                long j6 = mr6Var6.a;
                                                unsafe.putObject(obj2, j2, Long.valueOf((j6 >>> 1) ^ (-(j6 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                mr6Var2 = mr6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            mr6Var2 = mr6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            dseVar = dseVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case dv7.E0 /* 68 */:
                                            if (i48 == 3) {
                                                i8 = i23;
                                                Object y2 = gneVar.y(i8, q, obj2);
                                                int j7 = off.j(y2, gneVar.v(q), bArr, i22, i2, (i41 & (-8)) | 4, mr6Var);
                                                unsafe6.putObject(obj2, gneVar.s(q) & 1048575, y2);
                                                ite.h(obj2, iArr[r9] & 1048575, i8);
                                                i36 = j7;
                                                bArr2 = bArr;
                                                mr6Var2 = mr6Var;
                                                dseVar = dseVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                i8 = i23;
                                                bArr2 = bArr;
                                                mr6Var2 = mr6Var;
                                                i25 = q;
                                                dseVar = dseVar2;
                                                i24 = i22;
                                                i26 = i41;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        default:
                                            bArr2 = bArr;
                                            mr6Var2 = mr6Var;
                                            dseVar = dseVar2;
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
                                        Object w = gneVar.w(q);
                                        Object object = unsafe.getObject(obj, j2);
                                        if (!((mle) object).a) {
                                            mle mleVar2 = mle.b;
                                            if (mleVar2.isEmpty()) {
                                                mleVar = new mle();
                                            } else {
                                                mle mleVar3 = new mle(mleVar2);
                                                mleVar3.a = true;
                                                mleVar = mleVar3;
                                            }
                                            fqd.a(mleVar, object);
                                            unsafe.putObject(obj, j2, mleVar);
                                        }
                                        w.getClass();
                                        ffc.d();
                                        return 0;
                                    }
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i4 = i3;
                                    mr6Var2 = mr6Var;
                                    i9 = i22;
                                }
                            } else {
                                iArr = iArr2;
                                long j8 = i49;
                                wge wgeVar2 = (wge) unsafe.getObject(obj8, j2);
                                if (!((y5e) wgeVar2).a) {
                                    wgeVar2 = wgeVar2.zzd(wgeVar2.size() << 1);
                                    unsafe.putObject(obj8, j2, wgeVar2);
                                }
                                wge wgeVar3 = wgeVar2;
                                switch (r) {
                                    case 18:
                                    case 35:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            ffc.d();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            ffc.d();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                            obj2 = obj;
                                            bArr2 = bArr;
                                            i4 = i3;
                                            mr6Var2 = mr6Var;
                                            i9 = i36;
                                            break;
                                        } else {
                                            obj5 = obj;
                                            bArr6 = bArr;
                                            i35 = i2;
                                            mr6Var7 = mr6Var;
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
                                            ffc.d();
                                            return 0;
                                        }
                                        if (i48 == 5) {
                                            ffc.d();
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
                                            ffc.d();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            ffc.d();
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
                                            d = off.d(bArr, i30, wgeVar3, mr6Var);
                                            i41 = i31;
                                            i36 = d;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                i41 = i31;
                                                i29 = i30;
                                                i36 = off.h(i31, bArr, i30, i2, wgeVar3, mr6Var);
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
                                            ffc.d();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            ffc.d();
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
                                            dge dgeVar = (dge) wgeVar3;
                                            f3 = off.f(bArr, i30, mr6Var);
                                            int i80 = mr6Var.b;
                                            int i81 = f3 + i80;
                                            if (i81 > bArr.length) {
                                                c9d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            int i82 = (i80 / 4) + dgeVar.c;
                                            int length2 = dgeVar.b.length;
                                            if (i82 > length2) {
                                                if (length2 != 0) {
                                                    while (length2 < i82) {
                                                        length2 = Math.max(((length2 * 3) / 2) + 1, 10);
                                                    }
                                                    dgeVar.b = Arrays.copyOf(dgeVar.b, length2);
                                                } else {
                                                    dgeVar.b = new int[Math.max(i82, 10)];
                                                }
                                            }
                                            while (f3 < i81) {
                                                dgeVar.j(off.b(bArr, f3));
                                                f3 += 4;
                                            }
                                            if (f3 != i81) {
                                                c9d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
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
                                                dge dgeVar2 = (dge) wgeVar3;
                                                dgeVar2.j(off.b(bArr, i30));
                                                while (d < i2) {
                                                    int f8 = off.f(bArr, d, mr6Var);
                                                    if (i31 == mr6Var.b) {
                                                        dgeVar2.j(off.b(bArr, f8));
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
                                            ffc.d();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            ffc.d();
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
                                                f4 = off.f(bArr, i30, mr6Var);
                                                int i83 = mr6Var.b;
                                                if (i83 < 0) {
                                                    c9d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i83 == 0) {
                                                    wgeVar3.add("");
                                                } else {
                                                    wgeVar3.add(new String(bArr, f4, i83, dhe.a));
                                                    f4 += i83;
                                                }
                                                while (f4 < i2) {
                                                    int f9 = off.f(bArr, f4, mr6Var);
                                                    if (i31 == mr6Var.b) {
                                                        f4 = off.f(bArr, f9, mr6Var);
                                                        int i84 = mr6Var.b;
                                                        if (i84 < 0) {
                                                            c9d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i84 == 0) {
                                                            wgeVar3.add("");
                                                        } else {
                                                            wgeVar3.add(new String(bArr, f4, i84, dhe.a));
                                                            f4 += i84;
                                                        }
                                                    }
                                                }
                                            } else {
                                                f4 = off.f(bArr, i30, mr6Var);
                                                int i85 = mr6Var.b;
                                                if (i85 < 0) {
                                                    c9d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i85 == 0) {
                                                    wgeVar3.add("");
                                                } else {
                                                    int i86 = f4 + i85;
                                                    if (!xte.d(f4, i86, bArr)) {
                                                        c9d.m("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    wgeVar3.add(new String(bArr, f4, i85, dhe.a));
                                                    f4 = i86;
                                                }
                                                while (f4 < i2) {
                                                    int f10 = off.f(bArr, f4, mr6Var);
                                                    if (i31 == mr6Var.b) {
                                                        f4 = off.f(bArr, f10, mr6Var);
                                                        int i87 = mr6Var.b;
                                                        if (i87 < 0) {
                                                            c9d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i87 == 0) {
                                                            wgeVar3.add("");
                                                        } else {
                                                            int i88 = f4 + i87;
                                                            if (!xte.d(f4, i88, bArr)) {
                                                                c9d.m("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            wgeVar3.add(new String(bArr, f4, i87, dhe.a));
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
                                            int c = off.c(gneVar.v(q), i41, bArr, i30, i2, wgeVar3, mr6Var);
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
                                            f3 = off.f(bArr, i30, mr6Var);
                                            int i89 = mr6Var.b;
                                            if (i89 < 0) {
                                                c9d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i89 > bArr.length - f3) {
                                                c9d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            if (i89 == 0) {
                                                wgeVar3.add(v8e.c);
                                            } else {
                                                wgeVar3.add(v8e.l(f3, i89, bArr));
                                                f3 += i89;
                                            }
                                            while (f3 < i2) {
                                                int f11 = off.f(bArr, f3, mr6Var);
                                                if (i41 == mr6Var.b) {
                                                    f3 = off.f(bArr, f11, mr6Var);
                                                    int i90 = mr6Var.b;
                                                    if (i90 < 0) {
                                                        c9d.m("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i90 > bArr.length - f3) {
                                                        c9d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        return 0;
                                                    }
                                                    if (i90 == 0) {
                                                        wgeVar3.add(v8e.c);
                                                    } else {
                                                        wgeVar3.add(v8e.l(f3, i90, bArr));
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
                                    case dv7.S /* 30 */:
                                    case 44:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            h = off.d(bArr, i29, wgeVar3, mr6Var);
                                            i30 = i29;
                                            i32 = i41;
                                            wgeVar = wgeVar3;
                                        } else {
                                            if (i48 == 0) {
                                                h = off.h(i41, bArr, i29, i2, wgeVar3, mr6Var);
                                                i30 = i29;
                                                wgeVar = wgeVar3;
                                                i32 = i41;
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        u4e u3 = gneVar.u(q);
                                        wjd wjdVar = kpe.a;
                                        if (u3 != null) {
                                            int size = wgeVar.size();
                                            dse dseVar5 = null;
                                            i33 = h;
                                            i23 = i45;
                                            int i91 = 0;
                                            int i92 = 0;
                                            while (i91 < size) {
                                                dse dseVar6 = dseVar5;
                                                Integer num = (Integer) wgeVar.get(i91);
                                                int intValue = num.intValue();
                                                if (u3.a(intValue)) {
                                                    if (i91 != i92) {
                                                        wgeVar.set(i92, num);
                                                    }
                                                    i92++;
                                                    u4eVar = u3;
                                                    dseVar5 = dseVar6;
                                                    i34 = i91;
                                                } else {
                                                    if (dseVar6 == null) {
                                                        gneVar.i.getClass();
                                                        yfe yfeVar3 = (yfe) obj;
                                                        u4eVar = u3;
                                                        dse dseVar7 = yfeVar3.zzc;
                                                        if (dseVar7 == dseVar2) {
                                                            dseVar7 = dse.b();
                                                            yfeVar3.zzc = dseVar7;
                                                        }
                                                        dseVar5 = dseVar7;
                                                    } else {
                                                        u4eVar = u3;
                                                        dseVar5 = dseVar6;
                                                    }
                                                    i34 = i91;
                                                    dseVar5.c(i23 << 3, Long.valueOf(intValue));
                                                }
                                                i91 = i34 + 1;
                                                u3 = u4eVar;
                                            }
                                            if (i92 != size) {
                                                wgeVar.subList(i92, size).clear();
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
                                            dge dgeVar3 = (dge) wgeVar3;
                                            i36 = off.f(bArr, i29, mr6Var);
                                            int i93 = mr6Var.b + i36;
                                            while (i36 < i93) {
                                                int f12 = off.f(bArr, i36, mr6Var);
                                                int i94 = mr6Var.b;
                                                dgeVar3.j((i94 >>> 1) ^ (-(i94 & 1)));
                                                i36 = f12;
                                            }
                                            if (i36 != i93) {
                                                c9d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                dge dgeVar4 = (dge) wgeVar3;
                                                i36 = off.f(bArr, i29, mr6Var);
                                                int i95 = mr6Var.b;
                                                dgeVar4.j((i95 >>> 1) ^ (-(i95 & 1)));
                                                while (i36 < i2) {
                                                    int f13 = off.f(bArr, i36, mr6Var);
                                                    if (i41 == mr6Var.b) {
                                                        i36 = off.f(bArr, f13, mr6Var);
                                                        int i96 = mr6Var.b;
                                                        dgeVar4.j((i96 >>> 1) ^ (-(i96 & 1)));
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
                                            ffc.d();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            ffc.d();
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
                                            woe v = gneVar.v(q);
                                            yfe zze = v.zze();
                                            int i98 = i44;
                                            i41 = i41;
                                            int j9 = off.j(zze, v, bArr, i98, i2, i97, mr6Var);
                                            int i99 = i97;
                                            mr6 mr6Var9 = mr6Var;
                                            v.zzf(zze);
                                            mr6Var9.d = zze;
                                            wgeVar3.add(zze);
                                            while (true) {
                                                if (j9 < i2) {
                                                    int i100 = i98;
                                                    int f14 = off.f(bArr, j9, mr6Var9);
                                                    if (i41 == mr6Var9.b) {
                                                        int i101 = i99;
                                                        yfe zze2 = v.zze();
                                                        j9 = off.j(zze2, v, bArr, f14, i2, i101, mr6Var);
                                                        i99 = i101;
                                                        mr6Var9 = mr6Var;
                                                        v.zzf(zze2);
                                                        mr6Var9.d = zze2;
                                                        wgeVar3.add(zze2);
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
                            wge wgeVar4 = (wge) unsafe.getObject(obj5, j2);
                            if (!((y5e) wgeVar4).a) {
                                int size2 = wgeVar4.size();
                                wgeVar4 = wgeVar4.zzd(size2 == 0 ? 10 : size2 << 1);
                                unsafe.putObject(obj5, j2, wgeVar4);
                            }
                            bArr6 = bArr;
                            i35 = i2;
                            i36 = off.c(gneVar.v(q), i41, bArr6, i44, i35, wgeVar4, mr6Var);
                            mr6Var7 = mr6Var;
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
                            mr6Var2 = mr6Var;
                            i9 = i22;
                        }
                        i38 = q;
                        dseVar = dseVar2;
                        i10 = i41;
                        i8 = i23;
                    }
                }
                if (i10 != i4 || i4 == 0) {
                    yfe yfeVar4 = (yfe) obj2;
                    dse dseVar8 = yfeVar4.zzc;
                    if (dseVar8 == dseVar) {
                        dseVar8 = dse.b();
                        yfeVar4.zzc = dseVar8;
                    }
                    gneVar = this;
                    mr6Var7 = mr6Var;
                    i41 = i10;
                    i36 = off.e(i10, bArr2, i9, i2, dseVar8, mr6Var2);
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

    public final u4e u(int i) {
        return (u4e) this.b[((i / 3) << 1) + 1];
    }

    public final woe v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        woe woeVar = (woe) objArr[i2];
        if (woeVar != null) {
            return woeVar;
        }
        woe a = eoe.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        woe v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        yfe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        woe v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        yfe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override // woe
    public final yfe zze() {
        return (yfe) ((yfe) this.e).d(4);
    }

    @Override // woe
    public final void zzf(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof yfe) {
            yfe yfeVar = (yfe) obj;
            yfeVar.l();
            yfeVar.zza = 0;
            yfeVar.j();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                dse dseVar = ((yfe) obj).zzc;
                if (dseVar.e) {
                    dseVar.e = false;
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
                        case dv7.S /* 30 */:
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
                            y5e y5eVar = (y5e) ((wge) ite.g(obj, j2));
                            if (!y5eVar.a) {
                                break;
                            } else {
                                y5eVar.a = false;
                                break;
                            }
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object == null) {
                                break;
                            } else {
                                ((mle) object).a = false;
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

    @Override // woe
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!m(obj)) {
            jh6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                kpe.o(obj, obj2);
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
                        sic sicVar = ite.c;
                        sicVar.v(obj3, j2, sicVar.k(obj2, j2));
                        i(i, obj3);
                        continue;
                    }
                case 1:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        sic sicVar2 = ite.c;
                        sicVar2.w(obj3, j2, sicVar2.p(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.h(obj3, j2, ite.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.h(obj3, j2, ite.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        sic sicVar3 = ite.c;
                        sicVar3.s(obj3, j2, sicVar3.x(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.i(obj3, j2, ite.g(obj2, j2));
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
                        ite.i(obj3, j2, ite.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.h(obj3, j2, ite.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.h(obj3, j2, ite.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.h(obj3, j2, ite.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ite.h(obj3, j2, ite.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (k(i, obj2)) {
                        obj3 = obj;
                        ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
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
                case dv7.S /* 30 */:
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
                    wge wgeVar = (wge) ite.g(obj, j2);
                    wge wgeVar2 = (wge) ite.g(obj2, j2);
                    int size = wgeVar.size();
                    int size2 = wgeVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((y5e) wgeVar).a) {
                            wgeVar = wgeVar.zzd(size2 + size);
                        }
                        wgeVar.addAll(wgeVar2);
                    }
                    if (size > 0) {
                        wgeVar2 = wgeVar;
                    }
                    ite.i(obj, j2, wgeVar2);
                    break;
                case 50:
                    wjd wjdVar = kpe.a;
                    ite.i(obj, j2, fqd.a(ite.g(obj, j2), ite.g(obj2, j2)));
                    break;
                case dv7.n0 /* 51 */:
                case dv7.o0 /* 52 */:
                case dv7.p0 /* 53 */:
                case dv7.q0 /* 54 */:
                case dv7.r0 /* 55 */:
                case 56:
                case dv7.t0 /* 57 */:
                case dv7.u0 /* 58 */:
                case dv7.v0 /* 59 */:
                    if (n(i3, i, obj2)) {
                        ite.i(obj, j2, ite.g(obj2, j2));
                        ite.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case dv7.w0 /* 60 */:
                    h(i, obj, obj2);
                    break;
                case dv7.x0 /* 61 */:
                case dv7.y0 /* 62 */:
                case dv7.z0 /* 63 */:
                case 64:
                case 65:
                case dv7.C0 /* 66 */:
                case dv7.D0 /* 67 */:
                    if (n(i3, i, obj2)) {
                        ite.i(obj, j2, ite.g(obj2, j2));
                        ite.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case dv7.E0 /* 68 */:
                    h(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }
}

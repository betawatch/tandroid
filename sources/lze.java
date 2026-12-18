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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lze implements b1f {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final she e;
    public final int[] f;
    public final int g;
    public final int h;
    public final j5d i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public lze(int[] iArr, Object[] objArr, int i, int i2, she sheVar, int[] iArr2, int i3, int i4, j5d j5dVar, qtd qtdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = j5dVar;
        this.e = sheVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof dse) {
            return ((dse) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) o5f.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & v18.d4;
    }

    public static long t(long j2, Object obj) {
        return ((Long) o5f.g(obj, j2)).longValue();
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
            StringBuilder j2 = cyb.j("Field ", str, " for ", name, " not found. Known fields are ");
            j2.append(arrays);
            throw new RuntimeException(j2.toString(), e);
        }
    }

    @Override // b1f
    public final void a(Object obj, byte[] bArr, int i, int i2, ey6 ey6Var) {
        o(obj, bArr, i, i2, 0, ey6Var);
    }

    @Override // b1f
    public final boolean b(dse dseVar, dse dseVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(dseVar, dseVar2, i)) {
                            break;
                        } else {
                            etc etcVar = o5f.c;
                            if (Double.doubleToLongBits(etcVar.k(dseVar, j2)) != Double.doubleToLongBits(etcVar.k(dseVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(dseVar, dseVar2, i)) {
                            break;
                        } else {
                            etc etcVar2 = o5f.c;
                            if (Float.floatToIntBits(etcVar2.p(dseVar, j2)) != Float.floatToIntBits(etcVar2.p(dseVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(dseVar, dseVar2, i) && o5f.f(dseVar, j2) == o5f.f(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(dseVar, dseVar2, i) && o5f.f(dseVar, j2) == o5f.f(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(dseVar, dseVar2, i) && o5f.e(dseVar, j2) == o5f.e(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(dseVar, dseVar2, i) && o5f.f(dseVar, j2) == o5f.f(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(dseVar, dseVar2, i) && o5f.e(dseVar, j2) == o5f.e(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(dseVar, dseVar2, i)) {
                            break;
                        } else {
                            etc etcVar3 = o5f.c;
                            if (etcVar3.x(dseVar, j2) != etcVar3.x(dseVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(dseVar, dseVar2, i) && p1f.e(o5f.g(dseVar, j2), o5f.g(dseVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(dseVar, dseVar2, i) && p1f.e(o5f.g(dseVar, j2), o5f.g(dseVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(dseVar, dseVar2, i) && p1f.e(o5f.g(dseVar, j2), o5f.g(dseVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(dseVar, dseVar2, i) && o5f.e(dseVar, j2) == o5f.e(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(dseVar, dseVar2, i) && o5f.e(dseVar, j2) == o5f.e(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(dseVar, dseVar2, i) && o5f.e(dseVar, j2) == o5f.e(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(dseVar, dseVar2, i) && o5f.f(dseVar, j2) == o5f.f(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(dseVar, dseVar2, i) && o5f.e(dseVar, j2) == o5f.e(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(dseVar, dseVar2, i) && o5f.f(dseVar, j2) == o5f.f(dseVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(dseVar, dseVar2, i) && p1f.e(o5f.g(dseVar, j2), o5f.g(dseVar2, j2))) {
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
                    case v18.S /* 30 */:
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
                        e = p1f.e(o5f.g(dseVar, j2), o5f.g(dseVar2, j2));
                        break;
                    case 50:
                        e = p1f.e(o5f.g(dseVar, j2), o5f.g(dseVar2, j2));
                        break;
                    case v18.n0 /* 51 */:
                    case v18.o0 /* 52 */:
                    case v18.p0 /* 53 */:
                    case v18.q0 /* 54 */:
                    case v18.r0 /* 55 */:
                    case 56:
                    case v18.t0 /* 57 */:
                    case v18.u0 /* 58 */:
                    case v18.v0 /* 59 */:
                    case v18.w0 /* 60 */:
                    case v18.x0 /* 61 */:
                    case v18.y0 /* 62 */:
                    case v18.z0 /* 63 */:
                    case 64:
                    case 65:
                    case v18.C0 /* 66 */:
                    case v18.D0 /* 67 */:
                    case v18.E0 /* 68 */:
                        long j3 = iArr[i + 2] & 1048575;
                        if (o5f.e(dseVar, j3) == o5f.e(dseVar2, j3) && p1f.e(o5f.g(dseVar, j2), o5f.g(dseVar2, j2))) {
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
            } else if (dseVar.zzc.equals(dseVar2.zzc)) {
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
    @Override // b1f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(dse dseVar) {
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
                return dseVar.zzc.hashCode() + (i6 * 53);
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
                    doubleToLongBits = Double.doubleToLongBits(o5f.c.k(dseVar, j2));
                    Charset charset = ite.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(o5f.c.p(dseVar, j2));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = o5f.f(dseVar, j2);
                    Charset charset2 = ite.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = o5f.f(dseVar, j2);
                    Charset charset3 = ite.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = o5f.e(dseVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = o5f.f(dseVar, j2);
                    Charset charset4 = ite.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = o5f.e(dseVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean x = o5f.c.x(dseVar, j2);
                    Charset charset5 = ite.a;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) o5f.g(dseVar, j2)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object g = o5f.g(dseVar, j2);
                    if (g != null) {
                        i10 = g.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = o5f.g(dseVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = o5f.e(dseVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = o5f.e(dseVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    floatToIntBits = o5f.e(dseVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    doubleToLongBits = o5f.f(dseVar, j2);
                    Charset charset6 = ite.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    floatToIntBits = o5f.e(dseVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = o5f.f(dseVar, j2);
                    Charset charset7 = ite.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object g2 = o5f.g(dseVar, j2);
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
                case v18.S /* 30 */:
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
                    floatToIntBits = o5f.g(dseVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    floatToIntBits = o5f.g(dseVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case v18.n0 /* 51 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) o5f.g(dseVar, j2)).doubleValue());
                        Charset charset8 = ite.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v18.o0 /* 52 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) o5f.g(dseVar, j2)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case v18.p0 /* 53 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, dseVar);
                        Charset charset9 = ite.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v18.q0 /* 54 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, dseVar);
                        Charset charset10 = ite.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v18.r0 /* 55 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, dseVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 56:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, dseVar);
                        Charset charset11 = ite.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v18.t0 /* 57 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, dseVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case v18.u0 /* 58 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) o5f.g(dseVar, j2)).booleanValue();
                        Charset charset12 = ite.a;
                        break;
                    }
                case v18.v0 /* 59 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) o5f.g(dseVar, j2)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case v18.w0 /* 60 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = o5f.g(dseVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case v18.x0 /* 61 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = o5f.g(dseVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case v18.y0 /* 62 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, dseVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case v18.z0 /* 63 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, dseVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 64:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, dseVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 65:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, dseVar);
                        Charset charset13 = ite.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v18.C0 /* 66 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, dseVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case v18.D0 /* 67 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, dseVar);
                        Charset charset14 = ite.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v18.E0 /* 68 */:
                    if (!n(i8, i5, dseVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = o5f.g(dseVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    @Override // b1f
    public final boolean d(Object obj) {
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).d(o5f.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (r != 27) {
                        if (r == 60 || r == 68) {
                            if (n(i8, i2, obj) && !v(i2).d(o5f.g(obj, s & 1048575))) {
                            }
                        } else if (r != 49) {
                            if (r == 50 && !((rxe) o5f.g(obj, s & 1048575)).isEmpty()) {
                                w(i2).getClass();
                                nhc.g();
                                return false;
                            }
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) o5f.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        b1f v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.d(list.get(i13))) {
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
    
        r8 = mke.d(r11 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x057d, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x067d, code lost:
    
        r8 = mke.d(r11 << 3, 4, r8);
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
    @Override // b1f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(dse dseVar) {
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
        lze lzeVar = this;
        dse dseVar2 = dseVar;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = lzeVar.a;
            if (i7 >= iArr.length) {
                return dseVar2.zzc.a() + i9;
            }
            int s = lzeVar.s(i7);
            int r = r(s);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i5;
            Unsafe unsafe = k;
            if (r <= 17) {
                if (i12 != i6) {
                    i8 = i12 == i5 ? 0 : unsafe.getInt(dseVar2, i12);
                    i6 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = s & i5;
            if (r >= epe.b.a) {
                byte b12 = epe.c.a;
            }
            long j4 = i13;
            switch (r) {
                case 0:
                    if (!lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    i9 = mke.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 1:
                    break;
                case 2:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        long j5 = unsafe.getLong(dseVar2, j4);
                        b = dme.b(i10 << 3);
                        c = dme.c(j5);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 3:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        long j6 = unsafe.getLong(dseVar2, j4);
                        b = dme.b(i10 << 3);
                        c = dme.c(j6);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 4:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        long j7 = unsafe.getInt(dseVar2, j4);
                        b = dme.b(i10 << 3);
                        c = dme.c(j7);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        i9 = mke.d(i10 << 3, 1, i9);
                    }
                    dseVar2 = dseVar;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 8:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(dseVar2, j4);
                        if (object instanceof ale) {
                            b2 = dme.b(i14);
                            j2 = ((ale) object).j();
                            i9 = mke.e(j2, j2, b2, i9);
                        } else {
                            i9 += dme.a((String) object) + dme.b(i14);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 9:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        Object object2 = unsafe.getObject(dseVar2, j4);
                        b1f v = lzeVar.v(i7);
                        j5d j5dVar = p1f.a;
                        b3 = dme.b(i10 << 3);
                        b4 = ((she) object2).b(v);
                        i9 = mke.e(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 10:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        ale aleVar = (ale) unsafe.getObject(dseVar2, j4);
                        b2 = dme.b(i10 << 3);
                        j2 = aleVar.j();
                        i9 = mke.e(j2, j2, b2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 11:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        i9 = mke.d(unsafe.getInt(dseVar2, j4), dme.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 12:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        long j8 = unsafe.getInt(dseVar2, j4);
                        b = dme.b(i10 << 3);
                        c = dme.c(j8);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        int i15 = unsafe.getInt(dseVar2, j4);
                        b5 = dme.b(i10 << 3);
                        i2 = (i15 << 1) ^ (i15 >> 31);
                        i9 = mke.d(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 16:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        long j9 = unsafe.getLong(dseVar2, j4);
                        b = dme.b(i10 << 3);
                        c = dme.c((j9 << 1) ^ (j9 >> 63));
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 17:
                    if (lzeVar.l(dseVar2, i7, i6, i8, i)) {
                        i3 = dme.r(i10, (she) unsafe.getObject(dseVar2, j4), lzeVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 18:
                    i3 = p1f.h(i10, (List) unsafe.getObject(dseVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 19:
                    i3 = p1f.g(i10, (List) unsafe.getObject(dseVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 20:
                    List list = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar2 = p1f.a;
                    if (list.size() != 0) {
                        b6 = (dme.b(i10 << 3) * list.size()) + p1f.j(list);
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 21:
                    List list2 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar3 = p1f.a;
                    size = list2.size();
                    if (size != 0) {
                        n = p1f.n(list2);
                        b7 = dme.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 22:
                    List list3 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar4 = p1f.a;
                    size = list3.size();
                    if (size != 0) {
                        n = p1f.i(list3);
                        b7 = dme.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 23:
                    i3 = p1f.h(i10, (List) unsafe.getObject(dseVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 24:
                    i3 = p1f.g(i10, (List) unsafe.getObject(dseVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 25:
                    List list4 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar5 = p1f.a;
                    int size3 = list4.size();
                    i9 += size3 == 0 ? 0 : (dme.b(i10 << 3) + 1) * size3;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 26:
                    List list5 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar6 = p1f.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        b6 = dme.b(i10 << 3) * size4;
                        if (list5 instanceof ive) {
                            ive iveVar = (ive) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object zza = iveVar.zza();
                                if (zza instanceof ale) {
                                    int j10 = ((ale) zza).j();
                                    b6 = mke.d(j10, j10, b6);
                                } else {
                                    b6 = dme.a((String) zza) + b6;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof ale) {
                                    int j11 = ((ale) obj).j();
                                    b6 = mke.d(j11, j11, b6);
                                } else {
                                    b6 = dme.a((String) obj) + b6;
                                }
                            }
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 27:
                    List list6 = (List) unsafe.getObject(dseVar2, j4);
                    b1f v2 = lzeVar.v(i7);
                    j5d j5dVar7 = p1f.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        b8 = 0;
                    } else {
                        b8 = dme.b(i10 << 3) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int b13 = ((she) list6.get(i18)).b(v2);
                            b8 = mke.d(b13, b13, b8);
                        }
                    }
                    i9 += b8;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 28:
                    List list7 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar8 = p1f.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        b6 = dme.b(i10 << 3) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int j12 = ((ale) list7.get(i19)).j();
                            b6 = mke.d(j12, j12, b6);
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 29:
                    List list8 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar9 = p1f.a;
                    size = list8.size();
                    if (size != 0) {
                        n = p1f.m(list8);
                        b7 = dme.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.S /* 30 */:
                    List list9 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar10 = p1f.a;
                    size = list9.size();
                    if (size != 0) {
                        n = p1f.f(list9);
                        b7 = dme.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 31:
                    i3 = p1f.g(i10, (List) unsafe.getObject(dseVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 32:
                    i3 = p1f.h(i10, (List) unsafe.getObject(dseVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 33:
                    List list10 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar11 = p1f.a;
                    size = list10.size();
                    if (size != 0) {
                        n = p1f.k(list10);
                        b7 = dme.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 34:
                    List list11 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar12 = p1f.a;
                    size = list11.size();
                    if (size != 0) {
                        n = p1f.l(list11);
                        b7 = dme.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 35:
                    List list12 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar13 = p1f.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar14 = p1f.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 37:
                    size2 = p1f.j((List) unsafe.getObject(dseVar2, j4));
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 38:
                    size2 = p1f.n((List) unsafe.getObject(dseVar2, j4));
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 39:
                    size2 = p1f.i((List) unsafe.getObject(dseVar2, j4));
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar15 = p1f.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar16 = p1f.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar17 = p1f.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 43:
                    size2 = p1f.m((List) unsafe.getObject(dseVar2, j4));
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 44:
                    size2 = p1f.f((List) unsafe.getObject(dseVar2, j4));
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar18 = p1f.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(dseVar2, j4);
                    j5d j5dVar19 = p1f.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 47:
                    size2 = p1f.k((List) unsafe.getObject(dseVar2, j4));
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 48:
                    size2 = p1f.l((List) unsafe.getObject(dseVar2, j4));
                    if (size2 > 0) {
                        b9 = dme.b(i10 << 3);
                        i9 = mke.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(dseVar2, j4);
                    b1f v3 = lzeVar.v(i7);
                    j5d j5dVar20 = p1f.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            i4 += dme.r(i10, (she) list19.get(i20), v3);
                        }
                    }
                    i9 += i4;
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 50:
                    rxe rxeVar = (rxe) unsafe.getObject(dseVar2, j4);
                    if (lzeVar.w(i7) != null) {
                        nhc.g();
                        return 0;
                    }
                    if (rxeVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = rxeVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.n0 /* 51 */:
                    if (!lzeVar.n(i10, i7, dseVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    i9 = mke.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.o0 /* 52 */:
                    if (!lzeVar.n(i10, i7, dseVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    i9 = mke.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.p0 /* 53 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        long t = t(j4, dseVar2);
                        b10 = dme.b(i10 << 3);
                        c2 = dme.c(t);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case v18.q0 /* 54 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        long t2 = t(j4, dseVar2);
                        b10 = dme.b(i10 << 3);
                        c2 = dme.c(t2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case v18.r0 /* 55 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        long p = p(j4, dseVar2);
                        b10 = dme.b(i10 << 3);
                        c2 = dme.c(p);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 56:
                    if (!lzeVar.n(i10, i7, dseVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    i9 = mke.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.t0 /* 57 */:
                    if (!lzeVar.n(i10, i7, dseVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    i9 = mke.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.u0 /* 58 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        i9 = mke.d(i10 << 3, 1, i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.v0 /* 59 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        int i21 = i10 << 3;
                        Object object3 = unsafe.getObject(dseVar2, j4);
                        if (object3 instanceof ale) {
                            b11 = dme.b(i21);
                            j3 = ((ale) object3).j();
                            i9 = mke.e(j3, j3, b11, i9);
                            i7 += 3;
                            i5 = 1048575;
                            lzeVar = this;
                        } else {
                            i3 = dme.a((String) object3) + dme.b(i21);
                            i9 += i3;
                            i7 += 3;
                            i5 = 1048575;
                            lzeVar = this;
                        }
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case v18.w0 /* 60 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        Object object4 = unsafe.getObject(dseVar2, j4);
                        b1f v4 = lzeVar.v(i7);
                        j5d j5dVar21 = p1f.a;
                        b3 = dme.b(i10 << 3);
                        b4 = ((she) object4).b(v4);
                        i9 = mke.e(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case v18.x0 /* 61 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        ale aleVar2 = (ale) unsafe.getObject(dseVar2, j4);
                        b11 = dme.b(i10 << 3);
                        j3 = aleVar2.j();
                        i9 = mke.e(j3, j3, b11, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case v18.y0 /* 62 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        i2 = p(j4, dseVar2);
                        b5 = dme.b(i10 << 3);
                        i9 = mke.d(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case v18.z0 /* 63 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        long p2 = p(j4, dseVar2);
                        b10 = dme.b(i10 << 3);
                        c2 = dme.c(p2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case 64:
                    if (!lzeVar.n(i10, i7, dseVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    i9 = mke.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case 65:
                    if (!lzeVar.n(i10, i7, dseVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                    i9 = mke.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.C0 /* 66 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        int p3 = p(j4, dseVar2);
                        i9 = mke.d((p3 << 1) ^ (p3 >> 31), dme.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
                case v18.D0 /* 67 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        long t3 = t(j4, dseVar2);
                        b10 = dme.b(i10 << 3);
                        c2 = dme.c((t3 << 1) ^ (t3 >> 63));
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                case v18.E0 /* 68 */:
                    if (lzeVar.n(i10, i7, dseVar2)) {
                        i3 = dme.r(i10, (she) unsafe.getObject(dseVar2, j4), lzeVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        lzeVar = this;
                    }
                default:
                    i7 += 3;
                    i5 = 1048575;
                    lzeVar = this;
            }
        }
    }

    @Override // b1f
    public final void f(Object obj, grd grdVar) {
        int i;
        int i2;
        lze lzeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = lzeVar.a;
            if (i4 >= iArr.length) {
                ((dse) obj).zzc.d(grdVar);
                return;
            }
            int s = lzeVar.s(i4);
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
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).h(i7, Double.doubleToRawLongBits(o5f.c.k(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).f(i7, Float.floatToRawIntBits(o5f.c.p(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        byte x = o5f.c.x(obj, j2);
                        dme dmeVar = (dme) grdVar.b;
                        dmeVar.o(i7 << 3);
                        int i10 = dmeVar.d;
                        try {
                            int i11 = i10 + 1;
                            try {
                                dmeVar.b[i10] = x;
                                dmeVar.d = i11;
                                break;
                            } catch (IndexOutOfBoundsException e) {
                                e = e;
                                i10 = i11;
                                throw new lo2(i10, dmeVar.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                        }
                    } else {
                        continue;
                    }
                case 8:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((dme) grdVar.b).l(i7, (String) object);
                            break;
                        } else {
                            ((dme) grdVar.b).e(i7, (ale) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        grdVar.j(i7, unsafe.getObject(obj, j2), lzeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).e(i7, (ale) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).n(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        ((dme) grdVar.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        int i12 = unsafe.getInt(obj, j2);
                        ((dme) grdVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((dme) grdVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (lzeVar.l(obj, i4, i6, i5, i)) {
                        grdVar.g(i7, unsafe.getObject(obj, j2), lzeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    p1f.q(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 19:
                    p1f.u(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 20:
                    p1f.w(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 21:
                    p1f.d(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 22:
                    p1f.v(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 23:
                    p1f.t(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 24:
                    p1f.s(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 25:
                    p1f.p(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 26:
                    int i13 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j2);
                    j5d j5dVar = p1f.a;
                    if (list != null && !list.isEmpty()) {
                        dme dmeVar2 = (dme) grdVar.b;
                        if (list instanceof ive) {
                            ive iveVar = (ive) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object zza = iveVar.zza();
                                if (zza instanceof String) {
                                    dmeVar2.l(i13, (String) zza);
                                } else {
                                    dmeVar2.e(i13, (ale) zza);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                dmeVar2.l(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    }
                    break;
                case 27:
                    int i16 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    b1f v = lzeVar.v(i4);
                    j5d j5dVar2 = p1f.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            grdVar.j(i16, list2.get(i17), v);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    j5d j5dVar3 = p1f.a;
                    if (list3 != null && !list3.isEmpty()) {
                        grdVar.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((dme) grdVar.b).e(i18, (ale) list3.get(i19));
                        }
                        break;
                    }
                    break;
                case 29:
                    p1f.c(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case v18.S /* 30 */:
                    p1f.r(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 31:
                    p1f.x(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 32:
                    p1f.y(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 33:
                    p1f.a(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 34:
                    p1f.b(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, false);
                    break;
                case 35:
                    p1f.q(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 36:
                    p1f.u(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 37:
                    p1f.w(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 38:
                    p1f.d(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 39:
                    p1f.v(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 40:
                    p1f.t(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 41:
                    p1f.s(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 42:
                    p1f.p(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 43:
                    p1f.c(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 44:
                    p1f.r(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 45:
                    p1f.x(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 46:
                    p1f.y(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 47:
                    p1f.a(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 48:
                    p1f.b(iArr[i4], (List) unsafe.getObject(obj, j2), grdVar, true);
                    break;
                case 49:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    b1f v2 = lzeVar.v(i4);
                    j5d j5dVar4 = p1f.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            grdVar.g(i20, list4.get(i21), v2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        lzeVar.w(i4).getClass();
                        nhc.g();
                        return;
                    }
                    break;
                case v18.n0 /* 51 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).h(i7, Double.doubleToRawLongBits(((Double) o5f.g(obj, j2)).doubleValue()));
                        break;
                    } else {
                        break;
                    }
                case v18.o0 /* 52 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).f(i7, Float.floatToRawIntBits(((Float) o5f.g(obj, j2)).floatValue()));
                        break;
                    } else {
                        break;
                    }
                case v18.p0 /* 53 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case v18.q0 /* 54 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case v18.r0 /* 55 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case v18.t0 /* 57 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case v18.u0 /* 58 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        byte booleanValue = ((Boolean) o5f.g(obj, j2)).booleanValue();
                        dme dmeVar3 = (dme) grdVar.b;
                        dmeVar3.o(i7 << 3);
                        int i22 = dmeVar3.d;
                        try {
                            i2 = i22 + 1;
                        } catch (IndexOutOfBoundsException e3) {
                            e = e3;
                        }
                        try {
                            dmeVar3.b[i22] = booleanValue;
                            dmeVar3.d = i2;
                            break;
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                            i22 = i2;
                            throw new lo2(i22, dmeVar3.c, 1, e);
                        }
                    } else {
                        continue;
                    }
                case v18.v0 /* 59 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            ((dme) grdVar.b).l(i7, (String) object2);
                            break;
                        } else {
                            ((dme) grdVar.b).e(i7, (ale) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case v18.w0 /* 60 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        grdVar.j(i7, unsafe.getObject(obj, j2), lzeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case v18.x0 /* 61 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).e(i7, (ale) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case v18.y0 /* 62 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).n(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case v18.z0 /* 63 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (lzeVar.n(i7, i4, obj)) {
                        ((dme) grdVar.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case v18.C0 /* 66 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        int p = p(j2, obj);
                        ((dme) grdVar.b).n(i7, (p << 1) ^ (p >> 31));
                        break;
                    } else {
                        break;
                    }
                case v18.D0 /* 67 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        long t = t(j2, obj);
                        ((dme) grdVar.b).p(i7, (t << 1) ^ (t >> 63));
                        break;
                    } else {
                        break;
                    }
                case v18.E0 /* 68 */:
                    if (lzeVar.n(i7, i4, obj)) {
                        grdVar.g(i7, unsafe.getObject(obj, j2), lzeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            i3 = 1048575;
            lzeVar = this;
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (k(i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                hpd.e(this.a[i], obj2);
                return;
            }
            b1f v = v(i);
            if (!k(i, obj)) {
                if (m(object)) {
                    dse zze = v.zze();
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
                dse zze2 = v.zze();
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
                hpd.e(iArr[i], obj2);
                return;
            }
            b1f v = v(i);
            if (!n(i2, i, obj)) {
                if (m(object)) {
                    dse zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                o5f.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                dse zze2 = v.zze();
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
        o5f.h(obj, j2, o5f.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(dse dseVar, dse dseVar2, int i) {
        return k(i, dseVar) == k(i, dseVar2);
    }

    public final boolean k(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return (o5f.e(obj, j2) & (1 << (i2 >>> 20))) != 0;
        }
        int s = s(i);
        long j3 = 1048575 & s;
        switch (r(s)) {
            case 0:
                if (Double.doubleToRawLongBits(o5f.c.k(obj, j3)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(o5f.c.p(obj, j3)) != 0) {
                }
                break;
            case 2:
                if (o5f.f(obj, j3) != 0) {
                }
                break;
            case 3:
                if (o5f.f(obj, j3) != 0) {
                }
                break;
            case 4:
                if (o5f.e(obj, j3) != 0) {
                }
                break;
            case 5:
                if (o5f.f(obj, j3) != 0) {
                }
                break;
            case 6:
                if (o5f.e(obj, j3) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = o5f.g(obj, j3);
                if (!(g instanceof String)) {
                    if (!(g instanceof ale)) {
                        ce8.d();
                        break;
                    } else if (!ale.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (o5f.g(obj, j3) != null) {
                }
                break;
            case 10:
                if (!ale.c.equals(o5f.g(obj, j3))) {
                }
                break;
            case 11:
                if (o5f.e(obj, j3) != 0) {
                }
                break;
            case 12:
                if (o5f.e(obj, j3) != 0) {
                }
                break;
            case 13:
                if (o5f.e(obj, j3) != 0) {
                }
                break;
            case 14:
                if (o5f.f(obj, j3) != 0) {
                }
                break;
            case 15:
                if (o5f.e(obj, j3) != 0) {
                }
                break;
            case 16:
                if (o5f.f(obj, j3) != 0) {
                }
                break;
            case 17:
                if (o5f.g(obj, j3) != null) {
                }
                break;
            default:
                ce8.d();
                break;
        }
        return false;
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? k(i, obj) : (i3 & i4) != 0;
    }

    public final boolean n(int i, int i2, Object obj) {
        return o5f.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:529:0x030f, code lost:
    
        hpd.h("Protocol message had invalid UTF-8.");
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
    
        hpd.h("Protocol message had invalid UTF-8.");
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
        r6 = o5f.g(r8, s(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d8d, code lost:
    
        if (r6 == null) goto L684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d93, code lost:
    
        if (u(r4) != null) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d98, code lost:
    
        r6 = (rxe) r6;
        w(r4).getClass();
        nhc.g();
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
    
        hpd.h("Failed to parse the message.");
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
    
        hpd.h("Failed to parse the message.");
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
    public final int o(Object obj, byte[] bArr, int i, int i2, int i3, ey6 ey6Var) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        Object obj2;
        int i5;
        int q;
        int i6;
        int i7;
        j4f j4fVar;
        ey6 ey6Var2;
        int i8;
        byte[] bArr2;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr3;
        ey6 ey6Var3;
        int i13;
        int i14;
        int i15;
        int i16;
        Unsafe unsafe2;
        ey6 ey6Var4;
        Object obj3;
        Unsafe unsafe3;
        int i17;
        byte[] bArr4;
        ey6 ey6Var5;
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
        rxe rxeVar;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr5;
        ey6 ey6Var6;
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
        bte bteVar;
        int i32;
        int i33;
        yge ygeVar;
        int i34;
        lze lzeVar = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i35 = i2;
        ey6 ey6Var7 = ey6Var;
        if (!m(obj5)) {
            nn6.k("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        int i36 = i;
        int i37 = -1;
        int i38 = 0;
        int i39 = 1048575;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int[] iArr2 = lzeVar.a;
            Unsafe unsafe5 = k;
            if (i36 < i35) {
                int i42 = i36 + 1;
                int i43 = bArr6[i36];
                if (i43 < 0) {
                    i42 = dsf.g(i43, bArr6, i42, ey6Var7);
                    i43 = ey6Var7.b;
                }
                int i44 = i42;
                i41 = i43;
                int i45 = i41 >>> 3;
                int i46 = lzeVar.d;
                int i47 = lzeVar.c;
                if (i45 > i37) {
                    q = (i45 < i47 || i45 > i46) ? -1 : lzeVar.q(i45, i38 / 3);
                } else {
                    q = (i45 < i47 || i45 > i46) ? -1 : lzeVar.q(i45, 0);
                }
                j4f j4fVar2 = j4f.f;
                if (q == -1) {
                    i4 = i3;
                    i6 = i39;
                    i7 = i40;
                    unsafe = unsafe5;
                    j4fVar = j4fVar2;
                    iArr = iArr2;
                    i38 = 0;
                    ey6Var2 = ey6Var;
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
                                ey6Var3 = ey6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    o5f.c.v(obj5, j2, Double.longBitsToDouble(dsf.l(i13, bArr3)));
                                    i35 = i2;
                                    ey6Var7 = ey6Var3;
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
                                ey6Var3 = ey6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    o5f.c.w(obj5, j2, Float.intBitsToFloat(dsf.b(bArr3, i13)));
                                    i35 = i2;
                                    ey6Var7 = ey6Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                ey6Var3 = ey6Var;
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
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int i54 = dsf.i(bArr3, i13, ey6Var3);
                                    unsafe2.putLong(obj5, j2, ey6Var3.a);
                                    i35 = i2;
                                    ey6Var7 = ey6Var3;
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
                                ey6Var3 = ey6Var;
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
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int f5 = dsf.f(bArr3, i13, ey6Var3);
                                    unsafe2.putInt(obj5, j2, ey6Var3.b);
                                    i36 = f5;
                                    ey6Var7 = ey6Var3;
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
                                    ey6Var3 = ey6Var;
                                    unsafe2 = unsafe5;
                                    obj5 = obj6;
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    obj5 = obj6;
                                    unsafe5.putLong(obj5, j2, dsf.l(i13, bArr3));
                                    i35 = i2;
                                    ey6Var7 = ey6Var;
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
                                ey6Var4 = ey6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    ey6Var3 = ey6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    unsafe3.putInt(obj3, j2, dsf.b(bArr3, i13));
                                    i35 = i2;
                                    ey6Var7 = ey6Var4;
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
                                ey6Var4 = ey6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    ey6Var3 = ey6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    int i55 = i16 | i51;
                                    int i56 = dsf.i(bArr3, i13, ey6Var4);
                                    o5f.c.s(obj3, j2, ey6Var4.a != 0);
                                    i35 = i2;
                                    ey6Var7 = ey6Var4;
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
                                ey6Var4 = ey6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 2) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    ey6Var3 = ey6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    if ((i49 & TLObject.FLAG_29) != 0) {
                                        int i57 = i16 | i51;
                                        int f6 = dsf.f(bArr3, i13, ey6Var4);
                                        int i58 = ey6Var4.b;
                                        if (i58 < 0) {
                                            hpd.h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        if (i58 == 0) {
                                            ey6Var4.d = "";
                                            i21 = i57;
                                        } else {
                                            int i59 = d6f.a;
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
                                                                        hpd.h("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    int i65 = i61 + 1;
                                                                    int i66 = f6 + 2;
                                                                    byte b4 = bArr3[i62];
                                                                    f6 += 3;
                                                                    byte b5 = bArr3[i66];
                                                                    if (!fuf.a(b4)) {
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
                                                                        if (fuf.a(b5)) {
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
                                                                        hpd.h("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    byte b6 = bArr3[i62];
                                                                    int i67 = f6 + 3;
                                                                    byte b7 = bArr3[f6 + 2];
                                                                    f6 += 4;
                                                                    byte b8 = bArr3[i67];
                                                                    if (!fuf.a(b6) && (((b6 + 112) + (b2 << 28)) >> 30) == 0 && !fuf.a(b7) && !fuf.a(b8)) {
                                                                        int i68 = ((b2 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                                                                        cArr[i61] = (char) ((i68 >>> 10) + 55232);
                                                                        cArr[i61 + 1] = (char) ((i68 & 1023) + 56320);
                                                                        i61 += 2;
                                                                        i60 = i64;
                                                                    }
                                                                }
                                                            } else {
                                                                if (i62 >= i60) {
                                                                    hpd.h("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                int i69 = i61 + 1;
                                                                f6 += 2;
                                                                byte b9 = bArr3[i62];
                                                                int i70 = i60;
                                                                if (b2 >= -62 && !fuf.a(b9)) {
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
                                                    ey6Var4.d = str;
                                                    f6 = i71;
                                                }
                                            }
                                            while (f6 < i60) {
                                            }
                                            int i712 = i60;
                                            i21 = i57;
                                            str = new String(cArr, 0, i61);
                                            ey6Var4.d = str;
                                            f6 = i712;
                                        }
                                        f = f6;
                                        i20 = i21;
                                    } else {
                                        f = dsf.f(bArr3, i13, ey6Var4);
                                        int i72 = ey6Var4.b;
                                        if (i72 < 0) {
                                            hpd.h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        i20 = i16 | i51;
                                        if (i72 == 0) {
                                            ey6Var4.d = "";
                                        } else {
                                            str = new String(bArr3, f, i72, ite.a);
                                            ey6Var4.d = str;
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
                                    ey6Var7 = ey6Var4;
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
                                    ey6Var3 = ey6Var;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i17 | i51;
                                    Object x = lzeVar.x(q, obj7);
                                    ey6Var7 = ey6Var;
                                    int k2 = dsf.k(x, lzeVar.v(q), bArr, i44, i2, ey6Var7);
                                    unsafe6.putObject(obj, lzeVar.s(q) & 1048575, x);
                                    lzeVar.i(q, obj);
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
                                ey6Var5 = ey6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 2) {
                                    ey6 ey6Var8 = ey6Var5;
                                    bArr3 = bArr4;
                                    ey6Var3 = ey6Var8;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = dsf.a(bArr4, i18, ey6Var5);
                                    unsafe4.putObject(obj4, j2, ey6Var5.d);
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    ey6Var7 = ey6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 12:
                                bArr4 = bArr;
                                ey6Var5 = ey6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    ey6 ey6Var82 = ey6Var5;
                                    bArr3 = bArr4;
                                    ey6Var3 = ey6Var82;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    a = dsf.f(bArr4, i18, ey6Var5);
                                    int i73 = ey6Var5.b;
                                    yge u = lzeVar.u(q);
                                    if ((i49 & TLObject.FLAG_31) == 0 || u == null || u.a(i73)) {
                                        i19 = i17 | i51;
                                        unsafe4.putInt(obj4, j2, i73);
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i19;
                                        bArr6 = bArr4;
                                        ey6Var7 = ey6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    } else {
                                        dse dseVar = (dse) obj4;
                                        j4f j4fVar3 = dseVar.zzc;
                                        if (j4fVar3 == j4fVar2) {
                                            j4fVar3 = j4f.b();
                                            dseVar.zzc = j4fVar3;
                                        }
                                        j4fVar3.c(i41, Long.valueOf(i73));
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i17;
                                        bArr6 = bArr4;
                                        ey6Var7 = ey6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    }
                                }
                            case 15:
                                bArr4 = bArr;
                                ey6Var5 = ey6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    ey6 ey6Var822 = ey6Var5;
                                    bArr3 = bArr4;
                                    ey6Var3 = ey6Var822;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = dsf.f(bArr4, i18, ey6Var5);
                                    int i74 = ey6Var5.b;
                                    unsafe4.putInt(obj4, j2, (i74 >>> 1) ^ (-(i74 & 1)));
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    ey6Var7 = ey6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 16:
                                if (i11 != 0) {
                                    bArr3 = bArr;
                                    ey6Var3 = ey6Var;
                                    obj5 = obj5;
                                    unsafe = unsafe5;
                                    i14 = i41;
                                    i15 = i45;
                                    i13 = i44;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 |= i51;
                                    int i75 = dsf.i(bArr, i44, ey6Var);
                                    long j3 = ey6Var.a;
                                    unsafe5.putLong(obj5, j2, (-(j3 & 1)) ^ (j3 >>> 1));
                                    i35 = i2;
                                    bArr6 = bArr;
                                    ey6Var7 = ey6Var;
                                    i38 = q;
                                    i36 = i75;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            default:
                                if (i11 != 3) {
                                    bArr3 = bArr;
                                    ey6Var3 = ey6Var;
                                    unsafe = unsafe5;
                                    i13 = i44;
                                    i14 = i41;
                                    i15 = i45;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    j4fVar = j4fVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ey6Var2 = ey6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    Object x2 = lzeVar.x(q, obj5);
                                    int j4 = dsf.j(x2, lzeVar.v(q), bArr, i44, i2, (i45 << 3) | 4, ey6Var);
                                    bArr4 = bArr;
                                    ey6Var5 = ey6Var;
                                    unsafe6.putObject(obj5, lzeVar.s(q) & 1048575, x2);
                                    lzeVar.i(q, obj5);
                                    i35 = i2;
                                    i40 |= i51;
                                    i36 = j4;
                                    bArr6 = bArr4;
                                    ey6Var7 = ey6Var5;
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
                                        case v18.n0 /* 51 */:
                                            bArr2 = bArr;
                                            ey6Var2 = ey6Var;
                                            j4fVar = j4fVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(dsf.l(i24, bArr2))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                    i4 = i3;
                                                    i9 = i36;
                                                    i38 = i25;
                                                    i10 = i26;
                                                    break;
                                                } else {
                                                    lzeVar = this;
                                                    i35 = i2;
                                                    obj5 = obj2;
                                                    bArr6 = bArr2;
                                                    ey6Var7 = ey6Var2;
                                                    i37 = i8;
                                                    i38 = i25;
                                                    i41 = i26;
                                                    break;
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                        case v18.o0 /* 52 */:
                                            bArr2 = bArr;
                                            ey6Var2 = ey6Var;
                                            j4fVar = j4fVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(dsf.b(bArr2, i24))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.p0 /* 53 */:
                                        case v18.q0 /* 54 */:
                                            bArr2 = bArr;
                                            ey6Var2 = ey6Var;
                                            j4fVar = j4fVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = dsf.i(bArr2, i24, ey6Var2);
                                                unsafe.putObject(obj2, j2, Long.valueOf(ey6Var2.a));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.r0 /* 55 */:
                                        case v18.y0 /* 62 */:
                                            bArr2 = bArr;
                                            ey6Var2 = ey6Var;
                                            j4fVar = j4fVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = dsf.f(bArr2, i24, ey6Var2);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(ey6Var2.b));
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
                                            ey6Var2 = ey6Var;
                                            j4fVar = j4fVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Long.valueOf(dsf.l(i24, bArr2)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.t0 /* 57 */:
                                        case 64:
                                            bArr2 = bArr;
                                            ey6Var2 = ey6Var;
                                            j4fVar = j4fVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Integer.valueOf(dsf.b(bArr2, i24)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.u0 /* 58 */:
                                            bArr2 = bArr;
                                            ey6Var2 = ey6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 0) {
                                                i27 = dsf.i(bArr2, i24, ey6Var2);
                                                j4fVar = j4fVar2;
                                                i26 = i41;
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(ey6Var2.a != 0));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            j4fVar = j4fVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.v0 /* 59 */:
                                            bArr2 = bArr;
                                            ey6Var2 = ey6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 2) {
                                                int f7 = dsf.f(bArr2, i24, ey6Var2);
                                                int i76 = ey6Var2.b;
                                                if (i76 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    int i77 = f7 + i76;
                                                    if ((i49 & TLObject.FLAG_29) != 0 && !d6f.d(f7, i77, bArr2)) {
                                                        hpd.h("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr2, f7, i76, ite.a));
                                                    f7 = i77;
                                                }
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = f7;
                                                j4fVar = j4fVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            }
                                            j4fVar = j4fVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.w0 /* 60 */:
                                            i8 = i23;
                                            if (i48 == 2) {
                                                Object y = lzeVar.y(i8, q, obj2);
                                                i24 = i22;
                                                int k3 = dsf.k(y, lzeVar.v(q), bArr, i24, i2, ey6Var);
                                                unsafe6.putObject(obj2, lzeVar.s(q) & 1048575, y);
                                                o5f.h(obj2, iArr[r9] & 1048575, i8);
                                                bArr2 = bArr;
                                                ey6Var2 = ey6Var;
                                                i36 = k3;
                                                i25 = q;
                                                j4fVar = j4fVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                ey6Var2 = ey6Var;
                                                j4fVar = j4fVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        case v18.x0 /* 61 */:
                                            bArr5 = bArr;
                                            ey6Var6 = ey6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 2) {
                                                a2 = dsf.a(bArr5, i28, ey6Var6);
                                                unsafe.putObject(obj2, j2, ey6Var6.d);
                                                unsafe.putInt(obj2, j5, i8);
                                                ey6Var2 = ey6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                j4fVar = j4fVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            ey6Var2 = ey6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            j4fVar = j4fVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.z0 /* 63 */:
                                            bArr5 = bArr;
                                            ey6Var6 = ey6Var;
                                            j4fVar = j4fVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                a2 = dsf.f(bArr5, i28, ey6Var6);
                                                int i78 = ey6Var6.b;
                                                yge u2 = lzeVar.u(q);
                                                if (u2 == null || u2.a(i78)) {
                                                    j4fVar2 = j4fVar;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(i78));
                                                    unsafe.putInt(obj2, j5, i8);
                                                } else {
                                                    dse dseVar2 = (dse) obj2;
                                                    j4f j4fVar4 = dseVar2.zzc;
                                                    j4fVar2 = j4fVar;
                                                    if (j4fVar4 == j4fVar2) {
                                                        j4fVar4 = j4f.b();
                                                        dseVar2.zzc = j4fVar4;
                                                    }
                                                    j4fVar4.c(i41, Long.valueOf(i78));
                                                }
                                                ey6Var2 = ey6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                j4fVar = j4fVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            ey6Var2 = ey6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.C0 /* 66 */:
                                            bArr5 = bArr;
                                            ey6Var6 = ey6Var;
                                            j4fVar = j4fVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = dsf.f(bArr5, i28, ey6Var6);
                                                int i79 = ey6Var6.b;
                                                unsafe.putObject(obj2, j2, Integer.valueOf((i79 >>> 1) ^ (-(i79 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                ey6Var2 = ey6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            ey6Var2 = ey6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.D0 /* 67 */:
                                            bArr5 = bArr;
                                            ey6Var6 = ey6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = dsf.i(bArr5, i28, ey6Var6);
                                                j4fVar = j4fVar2;
                                                long j6 = ey6Var6.a;
                                                unsafe.putObject(obj2, j2, Long.valueOf((j6 >>> 1) ^ (-(j6 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                ey6Var2 = ey6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            ey6Var2 = ey6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            j4fVar = j4fVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case v18.E0 /* 68 */:
                                            if (i48 == 3) {
                                                i8 = i23;
                                                Object y2 = lzeVar.y(i8, q, obj2);
                                                int j7 = dsf.j(y2, lzeVar.v(q), bArr, i22, i2, (i41 & (-8)) | 4, ey6Var);
                                                unsafe6.putObject(obj2, lzeVar.s(q) & 1048575, y2);
                                                o5f.h(obj2, iArr[r9] & 1048575, i8);
                                                i36 = j7;
                                                bArr2 = bArr;
                                                ey6Var2 = ey6Var;
                                                j4fVar = j4fVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                i8 = i23;
                                                bArr2 = bArr;
                                                ey6Var2 = ey6Var;
                                                i25 = q;
                                                j4fVar = j4fVar2;
                                                i24 = i22;
                                                i26 = i41;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        default:
                                            bArr2 = bArr;
                                            ey6Var2 = ey6Var;
                                            j4fVar = j4fVar2;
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
                                        Object w = lzeVar.w(q);
                                        Object object = unsafe.getObject(obj, j2);
                                        if (!((rxe) object).a) {
                                            rxe rxeVar2 = rxe.b;
                                            if (rxeVar2.isEmpty()) {
                                                rxeVar = new rxe();
                                            } else {
                                                rxe rxeVar3 = new rxe(rxeVar2);
                                                rxeVar3.a = true;
                                                rxeVar = rxeVar3;
                                            }
                                            qtd.a(rxeVar, object);
                                            unsafe.putObject(obj, j2, rxeVar);
                                        }
                                        w.getClass();
                                        nhc.g();
                                        return 0;
                                    }
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i4 = i3;
                                    ey6Var2 = ey6Var;
                                    i9 = i22;
                                }
                            } else {
                                iArr = iArr2;
                                long j8 = i49;
                                bte bteVar2 = (bte) unsafe.getObject(obj8, j2);
                                if (!((cie) bteVar2).a) {
                                    bteVar2 = bteVar2.zzd(bteVar2.size() << 1);
                                    unsafe.putObject(obj8, j2, bteVar2);
                                }
                                bte bteVar3 = bteVar2;
                                switch (r) {
                                    case 18:
                                    case 35:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            nhc.g();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            nhc.g();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                            obj2 = obj;
                                            bArr2 = bArr;
                                            i4 = i3;
                                            ey6Var2 = ey6Var;
                                            i9 = i36;
                                            break;
                                        } else {
                                            obj5 = obj;
                                            bArr6 = bArr;
                                            i35 = i2;
                                            ey6Var7 = ey6Var;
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
                                            nhc.g();
                                            return 0;
                                        }
                                        if (i48 == 5) {
                                            nhc.g();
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
                                            nhc.g();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            nhc.g();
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
                                            d = dsf.d(bArr, i30, bteVar3, ey6Var);
                                            i41 = i31;
                                            i36 = d;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                i41 = i31;
                                                i29 = i30;
                                                i36 = dsf.h(i31, bArr, i30, i2, bteVar3, ey6Var);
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
                                            nhc.g();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            nhc.g();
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
                                            ise iseVar = (ise) bteVar3;
                                            f3 = dsf.f(bArr, i30, ey6Var);
                                            int i80 = ey6Var.b;
                                            int i81 = f3 + i80;
                                            if (i81 > bArr.length) {
                                                hpd.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            int i82 = (i80 / 4) + iseVar.c;
                                            int length2 = iseVar.b.length;
                                            if (i82 > length2) {
                                                if (length2 != 0) {
                                                    while (length2 < i82) {
                                                        length2 = Math.max(((length2 * 3) / 2) + 1, 10);
                                                    }
                                                    iseVar.b = Arrays.copyOf(iseVar.b, length2);
                                                } else {
                                                    iseVar.b = new int[Math.max(i82, 10)];
                                                }
                                            }
                                            while (f3 < i81) {
                                                iseVar.j(dsf.b(bArr, f3));
                                                f3 += 4;
                                            }
                                            if (f3 != i81) {
                                                hpd.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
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
                                                ise iseVar2 = (ise) bteVar3;
                                                iseVar2.j(dsf.b(bArr, i30));
                                                while (d < i2) {
                                                    int f8 = dsf.f(bArr, d, ey6Var);
                                                    if (i31 == ey6Var.b) {
                                                        iseVar2.j(dsf.b(bArr, f8));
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
                                            nhc.g();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            nhc.g();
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
                                                f4 = dsf.f(bArr, i30, ey6Var);
                                                int i83 = ey6Var.b;
                                                if (i83 < 0) {
                                                    hpd.h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i83 == 0) {
                                                    bteVar3.add("");
                                                } else {
                                                    bteVar3.add(new String(bArr, f4, i83, ite.a));
                                                    f4 += i83;
                                                }
                                                while (f4 < i2) {
                                                    int f9 = dsf.f(bArr, f4, ey6Var);
                                                    if (i31 == ey6Var.b) {
                                                        f4 = dsf.f(bArr, f9, ey6Var);
                                                        int i84 = ey6Var.b;
                                                        if (i84 < 0) {
                                                            hpd.h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i84 == 0) {
                                                            bteVar3.add("");
                                                        } else {
                                                            bteVar3.add(new String(bArr, f4, i84, ite.a));
                                                            f4 += i84;
                                                        }
                                                    }
                                                }
                                            } else {
                                                f4 = dsf.f(bArr, i30, ey6Var);
                                                int i85 = ey6Var.b;
                                                if (i85 < 0) {
                                                    hpd.h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i85 == 0) {
                                                    bteVar3.add("");
                                                } else {
                                                    int i86 = f4 + i85;
                                                    if (!d6f.d(f4, i86, bArr)) {
                                                        hpd.h("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    bteVar3.add(new String(bArr, f4, i85, ite.a));
                                                    f4 = i86;
                                                }
                                                while (f4 < i2) {
                                                    int f10 = dsf.f(bArr, f4, ey6Var);
                                                    if (i31 == ey6Var.b) {
                                                        f4 = dsf.f(bArr, f10, ey6Var);
                                                        int i87 = ey6Var.b;
                                                        if (i87 < 0) {
                                                            hpd.h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i87 == 0) {
                                                            bteVar3.add("");
                                                        } else {
                                                            int i88 = f4 + i87;
                                                            if (!d6f.d(f4, i88, bArr)) {
                                                                hpd.h("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            bteVar3.add(new String(bArr, f4, i87, ite.a));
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
                                            int c = dsf.c(lzeVar.v(q), i41, bArr, i30, i2, bteVar3, ey6Var);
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
                                            f3 = dsf.f(bArr, i30, ey6Var);
                                            int i89 = ey6Var.b;
                                            if (i89 < 0) {
                                                hpd.h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i89 > bArr.length - f3) {
                                                hpd.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            if (i89 == 0) {
                                                bteVar3.add(ale.c);
                                            } else {
                                                bteVar3.add(ale.l(f3, i89, bArr));
                                                f3 += i89;
                                            }
                                            while (f3 < i2) {
                                                int f11 = dsf.f(bArr, f3, ey6Var);
                                                if (i41 == ey6Var.b) {
                                                    f3 = dsf.f(bArr, f11, ey6Var);
                                                    int i90 = ey6Var.b;
                                                    if (i90 < 0) {
                                                        hpd.h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i90 > bArr.length - f3) {
                                                        hpd.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        return 0;
                                                    }
                                                    if (i90 == 0) {
                                                        bteVar3.add(ale.c);
                                                    } else {
                                                        bteVar3.add(ale.l(f3, i90, bArr));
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
                                    case v18.S /* 30 */:
                                    case 44:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            h = dsf.d(bArr, i29, bteVar3, ey6Var);
                                            i30 = i29;
                                            i32 = i41;
                                            bteVar = bteVar3;
                                        } else {
                                            if (i48 == 0) {
                                                h = dsf.h(i41, bArr, i29, i2, bteVar3, ey6Var);
                                                i30 = i29;
                                                bteVar = bteVar3;
                                                i32 = i41;
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        yge u3 = lzeVar.u(q);
                                        j5d j5dVar = p1f.a;
                                        if (u3 != null) {
                                            int size = bteVar.size();
                                            j4f j4fVar5 = null;
                                            i33 = h;
                                            i23 = i45;
                                            int i91 = 0;
                                            int i92 = 0;
                                            while (i91 < size) {
                                                j4f j4fVar6 = j4fVar5;
                                                Integer num = (Integer) bteVar.get(i91);
                                                int intValue = num.intValue();
                                                if (u3.a(intValue)) {
                                                    if (i91 != i92) {
                                                        bteVar.set(i92, num);
                                                    }
                                                    i92++;
                                                    ygeVar = u3;
                                                    j4fVar5 = j4fVar6;
                                                    i34 = i91;
                                                } else {
                                                    if (j4fVar6 == null) {
                                                        lzeVar.i.getClass();
                                                        dse dseVar3 = (dse) obj;
                                                        ygeVar = u3;
                                                        j4f j4fVar7 = dseVar3.zzc;
                                                        if (j4fVar7 == j4fVar2) {
                                                            j4fVar7 = j4f.b();
                                                            dseVar3.zzc = j4fVar7;
                                                        }
                                                        j4fVar5 = j4fVar7;
                                                    } else {
                                                        ygeVar = u3;
                                                        j4fVar5 = j4fVar6;
                                                    }
                                                    i34 = i91;
                                                    j4fVar5.c(i23 << 3, Long.valueOf(intValue));
                                                }
                                                i91 = i34 + 1;
                                                u3 = ygeVar;
                                            }
                                            if (i92 != size) {
                                                bteVar.subList(i92, size).clear();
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
                                            ise iseVar3 = (ise) bteVar3;
                                            i36 = dsf.f(bArr, i29, ey6Var);
                                            int i93 = ey6Var.b + i36;
                                            while (i36 < i93) {
                                                int f12 = dsf.f(bArr, i36, ey6Var);
                                                int i94 = ey6Var.b;
                                                iseVar3.j((i94 >>> 1) ^ (-(i94 & 1)));
                                                i36 = f12;
                                            }
                                            if (i36 != i93) {
                                                hpd.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                ise iseVar4 = (ise) bteVar3;
                                                i36 = dsf.f(bArr, i29, ey6Var);
                                                int i95 = ey6Var.b;
                                                iseVar4.j((i95 >>> 1) ^ (-(i95 & 1)));
                                                while (i36 < i2) {
                                                    int f13 = dsf.f(bArr, i36, ey6Var);
                                                    if (i41 == ey6Var.b) {
                                                        i36 = dsf.f(bArr, f13, ey6Var);
                                                        int i96 = ey6Var.b;
                                                        iseVar4.j((i96 >>> 1) ^ (-(i96 & 1)));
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
                                            nhc.g();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            nhc.g();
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
                                            b1f v = lzeVar.v(q);
                                            dse zze = v.zze();
                                            int i98 = i44;
                                            i41 = i41;
                                            int j9 = dsf.j(zze, v, bArr, i98, i2, i97, ey6Var);
                                            int i99 = i97;
                                            ey6 ey6Var9 = ey6Var;
                                            v.zzf(zze);
                                            ey6Var9.d = zze;
                                            bteVar3.add(zze);
                                            while (true) {
                                                if (j9 < i2) {
                                                    int i100 = i98;
                                                    int f14 = dsf.f(bArr, j9, ey6Var9);
                                                    if (i41 == ey6Var9.b) {
                                                        int i101 = i99;
                                                        dse zze2 = v.zze();
                                                        j9 = dsf.j(zze2, v, bArr, f14, i2, i101, ey6Var);
                                                        i99 = i101;
                                                        ey6Var9 = ey6Var;
                                                        v.zzf(zze2);
                                                        ey6Var9.d = zze2;
                                                        bteVar3.add(zze2);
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
                            bte bteVar4 = (bte) unsafe.getObject(obj5, j2);
                            if (!((cie) bteVar4).a) {
                                int size2 = bteVar4.size();
                                bteVar4 = bteVar4.zzd(size2 == 0 ? 10 : size2 << 1);
                                unsafe.putObject(obj5, j2, bteVar4);
                            }
                            bArr6 = bArr;
                            i35 = i2;
                            i36 = dsf.c(lzeVar.v(q), i41, bArr6, i44, i35, bteVar4, ey6Var);
                            ey6Var7 = ey6Var;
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
                            ey6Var2 = ey6Var;
                            i9 = i22;
                        }
                        i38 = q;
                        j4fVar = j4fVar2;
                        i10 = i41;
                        i8 = i23;
                    }
                }
                if (i10 != i4 || i4 == 0) {
                    dse dseVar4 = (dse) obj2;
                    j4f j4fVar8 = dseVar4.zzc;
                    if (j4fVar8 == j4fVar) {
                        j4fVar8 = j4f.b();
                        dseVar4.zzc = j4fVar8;
                    }
                    lzeVar = this;
                    ey6Var7 = ey6Var;
                    i41 = i10;
                    i36 = dsf.e(i10, bArr2, i9, i2, j4fVar8, ey6Var2);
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

    public final yge u(int i) {
        return (yge) this.b[((i / 3) << 1) + 1];
    }

    public final b1f v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        b1f b1fVar = (b1f) objArr[i2];
        if (b1fVar != null) {
            return b1fVar;
        }
        b1f a = j0f.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        b1f v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        dse zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        b1f v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        dse zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override // b1f
    public final dse zze() {
        return (dse) ((dse) this.e).d(4);
    }

    @Override // b1f
    public final void zzf(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof dse) {
            dse dseVar = (dse) obj;
            dseVar.l();
            dseVar.zza = 0;
            dseVar.j();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                j4f j4fVar = ((dse) obj).zzc;
                if (j4fVar.e) {
                    j4fVar.e = false;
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
                        case v18.S /* 30 */:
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
                            cie cieVar = (cie) ((bte) o5f.g(obj, j2));
                            if (!cieVar.a) {
                                break;
                            } else {
                                cieVar.a = false;
                                break;
                            }
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object == null) {
                                break;
                            } else {
                                ((rxe) object).a = false;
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

    @Override // b1f
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!m(obj)) {
            nn6.k("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                p1f.o(obj, obj2);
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
                        etc etcVar = o5f.c;
                        etcVar.v(obj3, j2, etcVar.k(obj2, j2));
                        i(i, obj3);
                        continue;
                    }
                case 1:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        etc etcVar2 = o5f.c;
                        etcVar2.w(obj3, j2, etcVar2.p(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.c.a.putLong(obj3, j2, o5f.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.c.a.putLong(obj3, j2, o5f.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.h(obj3, j2, o5f.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.c.a.putLong(obj3, j2, o5f.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.h(obj3, j2, o5f.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        etc etcVar3 = o5f.c;
                        etcVar3.s(obj3, j2, etcVar3.x(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.i(obj3, j2, o5f.g(obj2, j2));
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
                        o5f.i(obj3, j2, o5f.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.h(obj3, j2, o5f.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.h(obj3, j2, o5f.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.h(obj3, j2, o5f.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.c.a.putLong(obj3, j2, o5f.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        o5f.h(obj3, j2, o5f.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (k(i, obj2)) {
                        obj3 = obj;
                        o5f.c.a.putLong(obj3, j2, o5f.f(obj2, j2));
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
                case v18.S /* 30 */:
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
                    bte bteVar = (bte) o5f.g(obj, j2);
                    bte bteVar2 = (bte) o5f.g(obj2, j2);
                    int size = bteVar.size();
                    int size2 = bteVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((cie) bteVar).a) {
                            bteVar = bteVar.zzd(size2 + size);
                        }
                        bteVar.addAll(bteVar2);
                    }
                    if (size > 0) {
                        bteVar2 = bteVar;
                    }
                    o5f.i(obj, j2, bteVar2);
                    break;
                case 50:
                    j5d j5dVar = p1f.a;
                    o5f.i(obj, j2, qtd.a(o5f.g(obj, j2), o5f.g(obj2, j2)));
                    break;
                case v18.n0 /* 51 */:
                case v18.o0 /* 52 */:
                case v18.p0 /* 53 */:
                case v18.q0 /* 54 */:
                case v18.r0 /* 55 */:
                case 56:
                case v18.t0 /* 57 */:
                case v18.u0 /* 58 */:
                case v18.v0 /* 59 */:
                    if (n(i3, i, obj2)) {
                        o5f.i(obj, j2, o5f.g(obj2, j2));
                        o5f.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case v18.w0 /* 60 */:
                    h(i, obj, obj2);
                    break;
                case v18.x0 /* 61 */:
                case v18.y0 /* 62 */:
                case v18.z0 /* 63 */:
                case 64:
                case 65:
                case v18.C0 /* 66 */:
                case v18.D0 /* 67 */:
                    if (n(i3, i, obj2)) {
                        o5f.i(obj, j2, o5f.g(obj2, j2));
                        o5f.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case v18.E0 /* 68 */:
                    h(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }
}

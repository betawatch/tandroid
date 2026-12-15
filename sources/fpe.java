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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fpe implements vqe {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final n7e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final vld i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public fpe(int[] iArr, Object[] objArr, int i, int i2, n7e n7eVar, int[] iArr2, int i3, int i4, vld vldVar, esd esdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = vldVar;
        this.e = n7eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof xhe) {
            return ((xhe) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) hve.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & uv7.d4;
    }

    public static long t(long j2, Object obj) {
        return ((Long) hve.g(obj, j2)).longValue();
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
            StringBuilder l = n4c.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override // vqe
    public final void a(Object obj, byte[] bArr, int i, int i2, ks6 ks6Var) {
        o(obj, bArr, i, i2, 0, ks6Var);
    }

    @Override // vqe
    public final boolean b(xhe xheVar, xhe xheVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(xheVar, xheVar2, i)) {
                            break;
                        } else {
                            mkc mkcVar = hve.c;
                            if (Double.doubleToLongBits(mkcVar.k(xheVar, j2)) != Double.doubleToLongBits(mkcVar.k(xheVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(xheVar, xheVar2, i)) {
                            break;
                        } else {
                            mkc mkcVar2 = hve.c;
                            if (Float.floatToIntBits(mkcVar2.p(xheVar, j2)) != Float.floatToIntBits(mkcVar2.p(xheVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(xheVar, xheVar2, i) && hve.f(xheVar, j2) == hve.f(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(xheVar, xheVar2, i) && hve.f(xheVar, j2) == hve.f(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(xheVar, xheVar2, i) && hve.e(xheVar, j2) == hve.e(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(xheVar, xheVar2, i) && hve.f(xheVar, j2) == hve.f(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(xheVar, xheVar2, i) && hve.e(xheVar, j2) == hve.e(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(xheVar, xheVar2, i)) {
                            break;
                        } else {
                            mkc mkcVar3 = hve.c;
                            if (mkcVar3.x(xheVar, j2) != mkcVar3.x(xheVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(xheVar, xheVar2, i) && jre.e(hve.g(xheVar, j2), hve.g(xheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(xheVar, xheVar2, i) && jre.e(hve.g(xheVar, j2), hve.g(xheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(xheVar, xheVar2, i) && jre.e(hve.g(xheVar, j2), hve.g(xheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(xheVar, xheVar2, i) && hve.e(xheVar, j2) == hve.e(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(xheVar, xheVar2, i) && hve.e(xheVar, j2) == hve.e(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(xheVar, xheVar2, i) && hve.e(xheVar, j2) == hve.e(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(xheVar, xheVar2, i) && hve.f(xheVar, j2) == hve.f(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(xheVar, xheVar2, i) && hve.e(xheVar, j2) == hve.e(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(xheVar, xheVar2, i) && hve.f(xheVar, j2) == hve.f(xheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(xheVar, xheVar2, i) && jre.e(hve.g(xheVar, j2), hve.g(xheVar2, j2))) {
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
                    case uv7.S /* 30 */:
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
                        e = jre.e(hve.g(xheVar, j2), hve.g(xheVar2, j2));
                        break;
                    case 50:
                        e = jre.e(hve.g(xheVar, j2), hve.g(xheVar2, j2));
                        break;
                    case uv7.n0 /* 51 */:
                    case uv7.o0 /* 52 */:
                    case uv7.p0 /* 53 */:
                    case uv7.q0 /* 54 */:
                    case uv7.r0 /* 55 */:
                    case 56:
                    case uv7.t0 /* 57 */:
                    case uv7.u0 /* 58 */:
                    case uv7.v0 /* 59 */:
                    case uv7.w0 /* 60 */:
                    case uv7.x0 /* 61 */:
                    case uv7.y0 /* 62 */:
                    case uv7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case uv7.C0 /* 66 */:
                    case uv7.D0 /* 67 */:
                    case uv7.E0 /* 68 */:
                        long j3 = iArr[i + 2] & 1048575;
                        if (hve.e(xheVar, j3) == hve.e(xheVar2, j3) && jre.e(hve.g(xheVar, j2), hve.g(xheVar2, j2))) {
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
            } else if (xheVar.zzc.equals(xheVar2.zzc)) {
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
    @Override // vqe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(xhe xheVar) {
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
                return xheVar.zzc.hashCode() + (i6 * 53);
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
                    doubleToLongBits = Double.doubleToLongBits(hve.c.k(xheVar, j2));
                    Charset charset = cje.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(hve.c.p(xheVar, j2));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = hve.f(xheVar, j2);
                    Charset charset2 = cje.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = hve.f(xheVar, j2);
                    Charset charset3 = cje.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = hve.e(xheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = hve.f(xheVar, j2);
                    Charset charset4 = cje.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = hve.e(xheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean x = hve.c.x(xheVar, j2);
                    Charset charset5 = cje.a;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) hve.g(xheVar, j2)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object g = hve.g(xheVar, j2);
                    if (g != null) {
                        i10 = g.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = hve.g(xheVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = hve.e(xheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = hve.e(xheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    floatToIntBits = hve.e(xheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    doubleToLongBits = hve.f(xheVar, j2);
                    Charset charset6 = cje.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    floatToIntBits = hve.e(xheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = hve.f(xheVar, j2);
                    Charset charset7 = cje.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object g2 = hve.g(xheVar, j2);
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
                case uv7.S /* 30 */:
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
                    floatToIntBits = hve.g(xheVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    floatToIntBits = hve.g(xheVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case uv7.n0 /* 51 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) hve.g(xheVar, j2)).doubleValue());
                        Charset charset8 = cje.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case uv7.o0 /* 52 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) hve.g(xheVar, j2)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case uv7.p0 /* 53 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, xheVar);
                        Charset charset9 = cje.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case uv7.q0 /* 54 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, xheVar);
                        Charset charset10 = cje.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case uv7.r0 /* 55 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, xheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 56:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, xheVar);
                        Charset charset11 = cje.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case uv7.t0 /* 57 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, xheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case uv7.u0 /* 58 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) hve.g(xheVar, j2)).booleanValue();
                        Charset charset12 = cje.a;
                        break;
                    }
                case uv7.v0 /* 59 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) hve.g(xheVar, j2)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case uv7.w0 /* 60 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = hve.g(xheVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case uv7.x0 /* 61 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = hve.g(xheVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case uv7.y0 /* 62 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, xheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case uv7.z0 /* 63 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, xheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 64:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, xheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 65:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, xheVar);
                        Charset charset13 = cje.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case uv7.C0 /* 66 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, xheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case uv7.D0 /* 67 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, xheVar);
                        Charset charset14 = cje.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case uv7.E0 /* 68 */:
                    if (!n(i8, i5, xheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = hve.g(xheVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    @Override // vqe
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).d(hve.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (r != 27) {
                        if (r == 60 || r == 68) {
                            if (n(i8, i2, obj) && !v(i2).d(hve.g(obj, s & 1048575))) {
                            }
                        } else if (r != 49) {
                            if (r == 50 && !((lne) hve.g(obj, s & 1048575)).isEmpty()) {
                                w(i2).getClass();
                                rfc.e();
                                return false;
                            }
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) hve.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        vqe v = v(i2);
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
    
        r8 = n4c.g(r11 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x057d, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x067d, code lost:
    
        r8 = n4c.g(r11 << 3, 4, r8);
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
    @Override // vqe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(xhe xheVar) {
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
        fpe fpeVar = this;
        xhe xheVar2 = xheVar;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = fpeVar.a;
            if (i7 >= iArr.length) {
                return xheVar2.zzc.a() + i9;
            }
            int s = fpeVar.s(i7);
            int r = r(s);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i5;
            Unsafe unsafe = k;
            if (r <= 17) {
                if (i12 != i6) {
                    i8 = i12 == i5 ? 0 : unsafe.getInt(xheVar2, i12);
                    i6 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = s & i5;
            if (r >= yee.b.a) {
                byte b12 = yee.c.a;
            }
            long j4 = i13;
            switch (r) {
                case 0:
                    if (!fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    i9 = n4c.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 1:
                    break;
                case 2:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        long j5 = unsafe.getLong(xheVar2, j4);
                        b = xbe.b(i10 << 3);
                        c = xbe.c(j5);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 3:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        long j6 = unsafe.getLong(xheVar2, j4);
                        b = xbe.b(i10 << 3);
                        c = xbe.c(j6);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 4:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        long j7 = unsafe.getInt(xheVar2, j4);
                        b = xbe.b(i10 << 3);
                        c = xbe.c(j7);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        i9 = n4c.g(i10 << 3, 1, i9);
                    }
                    xheVar2 = xheVar;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 8:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(xheVar2, j4);
                        if (object instanceof uae) {
                            b2 = xbe.b(i14);
                            j2 = ((uae) object).j();
                            i9 = n4c.h(j2, j2, b2, i9);
                        } else {
                            i9 += xbe.a((String) object) + xbe.b(i14);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 9:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        Object object2 = unsafe.getObject(xheVar2, j4);
                        vqe v = fpeVar.v(i7);
                        vld vldVar = jre.a;
                        b3 = xbe.b(i10 << 3);
                        b4 = ((n7e) object2).b(v);
                        i9 = n4c.h(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 10:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        uae uaeVar = (uae) unsafe.getObject(xheVar2, j4);
                        b2 = xbe.b(i10 << 3);
                        j2 = uaeVar.j();
                        i9 = n4c.h(j2, j2, b2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 11:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        i9 = n4c.g(unsafe.getInt(xheVar2, j4), xbe.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 12:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        long j8 = unsafe.getInt(xheVar2, j4);
                        b = xbe.b(i10 << 3);
                        c = xbe.c(j8);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        int i15 = unsafe.getInt(xheVar2, j4);
                        b5 = xbe.b(i10 << 3);
                        i2 = (i15 << 1) ^ (i15 >> 31);
                        i9 = n4c.g(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 16:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        long j9 = unsafe.getLong(xheVar2, j4);
                        b = xbe.b(i10 << 3);
                        c = xbe.c((j9 << 1) ^ (j9 >> 63));
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 17:
                    if (fpeVar.l(xheVar2, i7, i6, i8, i)) {
                        i3 = xbe.r(i10, (n7e) unsafe.getObject(xheVar2, j4), fpeVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 18:
                    i3 = jre.h(i10, (List) unsafe.getObject(xheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 19:
                    i3 = jre.g(i10, (List) unsafe.getObject(xheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 20:
                    List list = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar2 = jre.a;
                    if (list.size() != 0) {
                        b6 = (xbe.b(i10 << 3) * list.size()) + jre.j(list);
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 21:
                    List list2 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar3 = jre.a;
                    size = list2.size();
                    if (size != 0) {
                        n = jre.n(list2);
                        b7 = xbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 22:
                    List list3 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar4 = jre.a;
                    size = list3.size();
                    if (size != 0) {
                        n = jre.i(list3);
                        b7 = xbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 23:
                    i3 = jre.h(i10, (List) unsafe.getObject(xheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 24:
                    i3 = jre.g(i10, (List) unsafe.getObject(xheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 25:
                    List list4 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar5 = jre.a;
                    int size3 = list4.size();
                    i9 += size3 == 0 ? 0 : (xbe.b(i10 << 3) + 1) * size3;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 26:
                    List list5 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar6 = jre.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        b6 = xbe.b(i10 << 3) * size4;
                        if (list5 instanceof ble) {
                            ble bleVar = (ble) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object zza = bleVar.zza();
                                if (zza instanceof uae) {
                                    int j10 = ((uae) zza).j();
                                    b6 = n4c.g(j10, j10, b6);
                                } else {
                                    b6 = xbe.a((String) zza) + b6;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof uae) {
                                    int j11 = ((uae) obj).j();
                                    b6 = n4c.g(j11, j11, b6);
                                } else {
                                    b6 = xbe.a((String) obj) + b6;
                                }
                            }
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 27:
                    List list6 = (List) unsafe.getObject(xheVar2, j4);
                    vqe v2 = fpeVar.v(i7);
                    vld vldVar7 = jre.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        b8 = 0;
                    } else {
                        b8 = xbe.b(i10 << 3) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int b13 = ((n7e) list6.get(i18)).b(v2);
                            b8 = n4c.g(b13, b13, b8);
                        }
                    }
                    i9 += b8;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 28:
                    List list7 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar8 = jre.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        b6 = xbe.b(i10 << 3) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int j12 = ((uae) list7.get(i19)).j();
                            b6 = n4c.g(j12, j12, b6);
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 29:
                    List list8 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar9 = jre.a;
                    size = list8.size();
                    if (size != 0) {
                        n = jre.m(list8);
                        b7 = xbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.S /* 30 */:
                    List list9 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar10 = jre.a;
                    size = list9.size();
                    if (size != 0) {
                        n = jre.f(list9);
                        b7 = xbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 31:
                    i3 = jre.g(i10, (List) unsafe.getObject(xheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 32:
                    i3 = jre.h(i10, (List) unsafe.getObject(xheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 33:
                    List list10 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar11 = jre.a;
                    size = list10.size();
                    if (size != 0) {
                        n = jre.k(list10);
                        b7 = xbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 34:
                    List list11 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar12 = jre.a;
                    size = list11.size();
                    if (size != 0) {
                        n = jre.l(list11);
                        b7 = xbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 35:
                    List list12 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar13 = jre.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar14 = jre.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 37:
                    size2 = jre.j((List) unsafe.getObject(xheVar2, j4));
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 38:
                    size2 = jre.n((List) unsafe.getObject(xheVar2, j4));
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 39:
                    size2 = jre.i((List) unsafe.getObject(xheVar2, j4));
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar15 = jre.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar16 = jre.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar17 = jre.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 43:
                    size2 = jre.m((List) unsafe.getObject(xheVar2, j4));
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 44:
                    size2 = jre.f((List) unsafe.getObject(xheVar2, j4));
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar18 = jre.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(xheVar2, j4);
                    vld vldVar19 = jre.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 47:
                    size2 = jre.k((List) unsafe.getObject(xheVar2, j4));
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 48:
                    size2 = jre.l((List) unsafe.getObject(xheVar2, j4));
                    if (size2 > 0) {
                        b9 = xbe.b(i10 << 3);
                        i9 = n4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(xheVar2, j4);
                    vqe v3 = fpeVar.v(i7);
                    vld vldVar20 = jre.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            i4 += xbe.r(i10, (n7e) list19.get(i20), v3);
                        }
                    }
                    i9 += i4;
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 50:
                    lne lneVar = (lne) unsafe.getObject(xheVar2, j4);
                    if (fpeVar.w(i7) != null) {
                        rfc.e();
                        return 0;
                    }
                    if (lneVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = lneVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.n0 /* 51 */:
                    if (!fpeVar.n(i10, i7, xheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    i9 = n4c.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.o0 /* 52 */:
                    if (!fpeVar.n(i10, i7, xheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    i9 = n4c.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.p0 /* 53 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        long t = t(j4, xheVar2);
                        b10 = xbe.b(i10 << 3);
                        c2 = xbe.c(t);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case uv7.q0 /* 54 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        long t2 = t(j4, xheVar2);
                        b10 = xbe.b(i10 << 3);
                        c2 = xbe.c(t2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case uv7.r0 /* 55 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        long p = p(j4, xheVar2);
                        b10 = xbe.b(i10 << 3);
                        c2 = xbe.c(p);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 56:
                    if (!fpeVar.n(i10, i7, xheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    i9 = n4c.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.t0 /* 57 */:
                    if (!fpeVar.n(i10, i7, xheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    i9 = n4c.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.u0 /* 58 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        i9 = n4c.g(i10 << 3, 1, i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.v0 /* 59 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        int i21 = i10 << 3;
                        Object object3 = unsafe.getObject(xheVar2, j4);
                        if (object3 instanceof uae) {
                            b11 = xbe.b(i21);
                            j3 = ((uae) object3).j();
                            i9 = n4c.h(j3, j3, b11, i9);
                            i7 += 3;
                            i5 = 1048575;
                            fpeVar = this;
                        } else {
                            i3 = xbe.a((String) object3) + xbe.b(i21);
                            i9 += i3;
                            i7 += 3;
                            i5 = 1048575;
                            fpeVar = this;
                        }
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case uv7.w0 /* 60 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        Object object4 = unsafe.getObject(xheVar2, j4);
                        vqe v4 = fpeVar.v(i7);
                        vld vldVar21 = jre.a;
                        b3 = xbe.b(i10 << 3);
                        b4 = ((n7e) object4).b(v4);
                        i9 = n4c.h(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case uv7.x0 /* 61 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        uae uaeVar2 = (uae) unsafe.getObject(xheVar2, j4);
                        b11 = xbe.b(i10 << 3);
                        j3 = uaeVar2.j();
                        i9 = n4c.h(j3, j3, b11, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case uv7.y0 /* 62 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        i2 = p(j4, xheVar2);
                        b5 = xbe.b(i10 << 3);
                        i9 = n4c.g(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case uv7.z0 /* 63 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        long p2 = p(j4, xheVar2);
                        b10 = xbe.b(i10 << 3);
                        c2 = xbe.c(p2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case 64:
                    if (!fpeVar.n(i10, i7, xheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    i9 = n4c.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case 65:
                    if (!fpeVar.n(i10, i7, xheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                    i9 = n4c.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.C0 /* 66 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        int p3 = p(j4, xheVar2);
                        i9 = n4c.g((p3 << 1) ^ (p3 >> 31), xbe.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
                case uv7.D0 /* 67 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        long t3 = t(j4, xheVar2);
                        b10 = xbe.b(i10 << 3);
                        c2 = xbe.c((t3 << 1) ^ (t3 >> 63));
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                case uv7.E0 /* 68 */:
                    if (fpeVar.n(i10, i7, xheVar2)) {
                        i3 = xbe.r(i10, (n7e) unsafe.getObject(xheVar2, j4), fpeVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        fpeVar = this;
                    }
                default:
                    i7 += 3;
                    i5 = 1048575;
                    fpeVar = this;
            }
        }
    }

    @Override // vqe
    public final void f(Object obj, u89 u89Var) {
        int i;
        int i2;
        fpe fpeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = fpeVar.a;
            if (i4 >= iArr.length) {
                ((xhe) obj).zzc.d(u89Var);
                return;
            }
            int s = fpeVar.s(i4);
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
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).h(i7, Double.doubleToRawLongBits(hve.c.k(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).f(i7, Float.floatToRawIntBits(hve.c.p(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        byte x = hve.c.x(obj, j2);
                        xbe xbeVar = (xbe) u89Var.b;
                        xbeVar.o(i7 << 3);
                        int i10 = xbeVar.d;
                        try {
                            int i11 = i10 + 1;
                            try {
                                xbeVar.b[i10] = x;
                                xbeVar.d = i11;
                                break;
                            } catch (IndexOutOfBoundsException e) {
                                e = e;
                                i10 = i11;
                                throw new in2(i10, xbeVar.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                        }
                    } else {
                        continue;
                    }
                case 8:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((xbe) u89Var.b).l(i7, (String) object);
                            break;
                        } else {
                            ((xbe) u89Var.b).e(i7, (uae) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        u89Var.D(i7, unsafe.getObject(obj, j2), fpeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).e(i7, (uae) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).n(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        ((xbe) u89Var.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        int i12 = unsafe.getInt(obj, j2);
                        ((xbe) u89Var.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((xbe) u89Var.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (fpeVar.l(obj, i4, i6, i5, i)) {
                        u89Var.C(i7, unsafe.getObject(obj, j2), fpeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    jre.q(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 19:
                    jre.u(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 20:
                    jre.w(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 21:
                    jre.d(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 22:
                    jre.v(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 23:
                    jre.t(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 24:
                    jre.s(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 25:
                    jre.p(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 26:
                    int i13 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j2);
                    vld vldVar = jre.a;
                    if (list != null && !list.isEmpty()) {
                        xbe xbeVar2 = (xbe) u89Var.b;
                        if (list instanceof ble) {
                            ble bleVar = (ble) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object zza = bleVar.zza();
                                if (zza instanceof String) {
                                    xbeVar2.l(i13, (String) zza);
                                } else {
                                    xbeVar2.e(i13, (uae) zza);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                xbeVar2.l(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    }
                    break;
                case 27:
                    int i16 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    vqe v = fpeVar.v(i4);
                    vld vldVar2 = jre.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            u89Var.D(i16, list2.get(i17), v);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    vld vldVar3 = jre.a;
                    if (list3 != null && !list3.isEmpty()) {
                        u89Var.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((xbe) u89Var.b).e(i18, (uae) list3.get(i19));
                        }
                        break;
                    }
                    break;
                case 29:
                    jre.c(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case uv7.S /* 30 */:
                    jre.r(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 31:
                    jre.x(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 32:
                    jre.y(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 33:
                    jre.a(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 34:
                    jre.b(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, false);
                    break;
                case 35:
                    jre.q(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 36:
                    jre.u(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 37:
                    jre.w(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 38:
                    jre.d(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 39:
                    jre.v(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 40:
                    jre.t(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 41:
                    jre.s(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 42:
                    jre.p(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 43:
                    jre.c(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 44:
                    jre.r(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 45:
                    jre.x(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 46:
                    jre.y(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 47:
                    jre.a(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 48:
                    jre.b(iArr[i4], (List) unsafe.getObject(obj, j2), u89Var, true);
                    break;
                case 49:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    vqe v2 = fpeVar.v(i4);
                    vld vldVar4 = jre.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            u89Var.C(i20, list4.get(i21), v2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        fpeVar.w(i4).getClass();
                        rfc.e();
                        return;
                    }
                    break;
                case uv7.n0 /* 51 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).h(i7, Double.doubleToRawLongBits(((Double) hve.g(obj, j2)).doubleValue()));
                        break;
                    } else {
                        break;
                    }
                case uv7.o0 /* 52 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).f(i7, Float.floatToRawIntBits(((Float) hve.g(obj, j2)).floatValue()));
                        break;
                    } else {
                        break;
                    }
                case uv7.p0 /* 53 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case uv7.q0 /* 54 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case uv7.r0 /* 55 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case uv7.t0 /* 57 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case uv7.u0 /* 58 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        byte booleanValue = ((Boolean) hve.g(obj, j2)).booleanValue();
                        xbe xbeVar3 = (xbe) u89Var.b;
                        xbeVar3.o(i7 << 3);
                        int i22 = xbeVar3.d;
                        try {
                            i2 = i22 + 1;
                        } catch (IndexOutOfBoundsException e3) {
                            e = e3;
                        }
                        try {
                            xbeVar3.b[i22] = booleanValue;
                            xbeVar3.d = i2;
                            break;
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                            i22 = i2;
                            throw new in2(i22, xbeVar3.c, 1, e);
                        }
                    } else {
                        continue;
                    }
                case uv7.v0 /* 59 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            ((xbe) u89Var.b).l(i7, (String) object2);
                            break;
                        } else {
                            ((xbe) u89Var.b).e(i7, (uae) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case uv7.w0 /* 60 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        u89Var.D(i7, unsafe.getObject(obj, j2), fpeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case uv7.x0 /* 61 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).e(i7, (uae) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case uv7.y0 /* 62 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).n(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case uv7.z0 /* 63 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (fpeVar.n(i7, i4, obj)) {
                        ((xbe) u89Var.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case uv7.C0 /* 66 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        int p = p(j2, obj);
                        ((xbe) u89Var.b).n(i7, (p << 1) ^ (p >> 31));
                        break;
                    } else {
                        break;
                    }
                case uv7.D0 /* 67 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        long t = t(j2, obj);
                        ((xbe) u89Var.b).p(i7, (t << 1) ^ (t >> 63));
                        break;
                    } else {
                        break;
                    }
                case uv7.E0 /* 68 */:
                    if (fpeVar.n(i7, i4, obj)) {
                        u89Var.C(i7, unsafe.getObject(obj, j2), fpeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            i3 = 1048575;
            fpeVar = this;
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (k(i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                sqf.c(this.a[i], obj2);
                return;
            }
            vqe v = v(i);
            if (!k(i, obj)) {
                if (m(object)) {
                    xhe zze = v.zze();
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
                xhe zze2 = v.zze();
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
                sqf.c(iArr[i], obj2);
                return;
            }
            vqe v = v(i);
            if (!n(i2, i, obj)) {
                if (m(object)) {
                    xhe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                hve.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                xhe zze2 = v.zze();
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
        hve.h(obj, j2, hve.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(xhe xheVar, xhe xheVar2, int i) {
        return k(i, xheVar) == k(i, xheVar2);
    }

    public final boolean k(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return (hve.e(obj, j2) & (1 << (i2 >>> 20))) != 0;
        }
        int s = s(i);
        long j3 = 1048575 & s;
        switch (r(s)) {
            case 0:
                if (Double.doubleToRawLongBits(hve.c.k(obj, j3)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(hve.c.p(obj, j3)) != 0) {
                }
                break;
            case 2:
                if (hve.f(obj, j3) != 0) {
                }
                break;
            case 3:
                if (hve.f(obj, j3) != 0) {
                }
                break;
            case 4:
                if (hve.e(obj, j3) != 0) {
                }
                break;
            case 5:
                if (hve.f(obj, j3) != 0) {
                }
                break;
            case 6:
                if (hve.e(obj, j3) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = hve.g(obj, j3);
                if (!(g instanceof String)) {
                    if (!(g instanceof uae)) {
                        ld8.h();
                        break;
                    } else if (!uae.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (hve.g(obj, j3) != null) {
                }
                break;
            case 10:
                if (!uae.c.equals(hve.g(obj, j3))) {
                }
                break;
            case 11:
                if (hve.e(obj, j3) != 0) {
                }
                break;
            case 12:
                if (hve.e(obj, j3) != 0) {
                }
                break;
            case 13:
                if (hve.e(obj, j3) != 0) {
                }
                break;
            case 14:
                if (hve.f(obj, j3) != 0) {
                }
                break;
            case 15:
                if (hve.e(obj, j3) != 0) {
                }
                break;
            case 16:
                if (hve.f(obj, j3) != 0) {
                }
                break;
            case 17:
                if (hve.g(obj, j3) != null) {
                }
                break;
            default:
                ld8.h();
                break;
        }
        return false;
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? k(i, obj) : (i3 & i4) != 0;
    }

    public final boolean n(int i, int i2, Object obj) {
        return hve.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:529:0x030f, code lost:
    
        bbd.i("Protocol message had invalid UTF-8.");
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
    
        bbd.i("Protocol message had invalid UTF-8.");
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
        r6 = hve.g(r8, s(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d8d, code lost:
    
        if (r6 == null) goto L684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d93, code lost:
    
        if (u(r4) != null) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d98, code lost:
    
        r6 = (lne) r6;
        w(r4).getClass();
        rfc.e();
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
    
        bbd.i("Failed to parse the message.");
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
    
        bbd.i("Failed to parse the message.");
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
    public final int o(Object obj, byte[] bArr, int i, int i2, int i3, ks6 ks6Var) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        Object obj2;
        int i5;
        int q;
        int i6;
        int i7;
        cue cueVar;
        ks6 ks6Var2;
        int i8;
        byte[] bArr2;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr3;
        ks6 ks6Var3;
        int i13;
        int i14;
        int i15;
        int i16;
        Unsafe unsafe2;
        ks6 ks6Var4;
        Object obj3;
        Unsafe unsafe3;
        int i17;
        byte[] bArr4;
        ks6 ks6Var5;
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
        lne lneVar;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr5;
        ks6 ks6Var6;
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
        vie vieVar;
        int i32;
        int i33;
        t6e t6eVar;
        int i34;
        fpe fpeVar = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i35 = i2;
        ks6 ks6Var7 = ks6Var;
        if (!m(obj5)) {
            ji6.j("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        int i36 = i;
        int i37 = -1;
        int i38 = 0;
        int i39 = 1048575;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int[] iArr2 = fpeVar.a;
            Unsafe unsafe5 = k;
            if (i36 < i35) {
                int i42 = i36 + 1;
                int i43 = bArr6[i36];
                if (i43 < 0) {
                    i42 = ohf.g(i43, bArr6, i42, ks6Var7);
                    i43 = ks6Var7.b;
                }
                int i44 = i42;
                i41 = i43;
                int i45 = i41 >>> 3;
                int i46 = fpeVar.d;
                int i47 = fpeVar.c;
                if (i45 > i37) {
                    q = (i45 < i47 || i45 > i46) ? -1 : fpeVar.q(i45, i38 / 3);
                } else {
                    q = (i45 < i47 || i45 > i46) ? -1 : fpeVar.q(i45, 0);
                }
                cue cueVar2 = cue.f;
                if (q == -1) {
                    i4 = i3;
                    i6 = i39;
                    i7 = i40;
                    unsafe = unsafe5;
                    cueVar = cueVar2;
                    iArr = iArr2;
                    i38 = 0;
                    ks6Var2 = ks6Var;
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
                                ks6Var3 = ks6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    hve.c.v(obj5, j2, Double.longBitsToDouble(ohf.l(i13, bArr3)));
                                    i35 = i2;
                                    ks6Var7 = ks6Var3;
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
                                ks6Var3 = ks6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    hve.c.w(obj5, j2, Float.intBitsToFloat(ohf.b(bArr3, i13)));
                                    i35 = i2;
                                    ks6Var7 = ks6Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                ks6Var3 = ks6Var;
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
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int i54 = ohf.i(bArr3, i13, ks6Var3);
                                    unsafe2.putLong(obj5, j2, ks6Var3.a);
                                    i35 = i2;
                                    ks6Var7 = ks6Var3;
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
                                ks6Var3 = ks6Var;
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
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int f5 = ohf.f(bArr3, i13, ks6Var3);
                                    unsafe2.putInt(obj5, j2, ks6Var3.b);
                                    i36 = f5;
                                    ks6Var7 = ks6Var3;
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
                                    ks6Var3 = ks6Var;
                                    unsafe2 = unsafe5;
                                    obj5 = obj6;
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    obj5 = obj6;
                                    unsafe5.putLong(obj5, j2, ohf.l(i13, bArr3));
                                    i35 = i2;
                                    ks6Var7 = ks6Var;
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
                                ks6Var4 = ks6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    ks6Var3 = ks6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    unsafe3.putInt(obj3, j2, ohf.b(bArr3, i13));
                                    i35 = i2;
                                    ks6Var7 = ks6Var4;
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
                                ks6Var4 = ks6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    ks6Var3 = ks6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    int i55 = i16 | i51;
                                    int i56 = ohf.i(bArr3, i13, ks6Var4);
                                    hve.c.s(obj3, j2, ks6Var4.a != 0);
                                    i35 = i2;
                                    ks6Var7 = ks6Var4;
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
                                ks6Var4 = ks6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 2) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    ks6Var3 = ks6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    if ((i49 & TLObject.FLAG_29) != 0) {
                                        int i57 = i16 | i51;
                                        int f6 = ohf.f(bArr3, i13, ks6Var4);
                                        int i58 = ks6Var4.b;
                                        if (i58 < 0) {
                                            bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        if (i58 == 0) {
                                            ks6Var4.d = "";
                                            i21 = i57;
                                        } else {
                                            int i59 = wve.a;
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
                                                                        bbd.i("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    int i65 = i61 + 1;
                                                                    int i66 = f6 + 2;
                                                                    byte b4 = bArr3[i62];
                                                                    f6 += 3;
                                                                    byte b5 = bArr3[i66];
                                                                    if (!uif.a(b4)) {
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
                                                                        if (uif.a(b5)) {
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
                                                                        bbd.i("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    byte b6 = bArr3[i62];
                                                                    int i67 = f6 + 3;
                                                                    byte b7 = bArr3[f6 + 2];
                                                                    f6 += 4;
                                                                    byte b8 = bArr3[i67];
                                                                    if (!uif.a(b6) && (((b6 + 112) + (b2 << 28)) >> 30) == 0 && !uif.a(b7) && !uif.a(b8)) {
                                                                        int i68 = ((b2 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                                                                        cArr[i61] = (char) ((i68 >>> 10) + 55232);
                                                                        cArr[i61 + 1] = (char) ((i68 & 1023) + 56320);
                                                                        i61 += 2;
                                                                        i60 = i64;
                                                                    }
                                                                }
                                                            } else {
                                                                if (i62 >= i60) {
                                                                    bbd.i("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                int i69 = i61 + 1;
                                                                f6 += 2;
                                                                byte b9 = bArr3[i62];
                                                                int i70 = i60;
                                                                if (b2 >= -62 && !uif.a(b9)) {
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
                                                    ks6Var4.d = str;
                                                    f6 = i71;
                                                }
                                            }
                                            while (f6 < i60) {
                                            }
                                            int i712 = i60;
                                            i21 = i57;
                                            str = new String(cArr, 0, i61);
                                            ks6Var4.d = str;
                                            f6 = i712;
                                        }
                                        f = f6;
                                        i20 = i21;
                                    } else {
                                        f = ohf.f(bArr3, i13, ks6Var4);
                                        int i72 = ks6Var4.b;
                                        if (i72 < 0) {
                                            bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        i20 = i16 | i51;
                                        if (i72 == 0) {
                                            ks6Var4.d = "";
                                        } else {
                                            str = new String(bArr3, f, i72, cje.a);
                                            ks6Var4.d = str;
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
                                    ks6Var7 = ks6Var4;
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
                                    ks6Var3 = ks6Var;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i17 | i51;
                                    Object x = fpeVar.x(q, obj7);
                                    ks6Var7 = ks6Var;
                                    int k2 = ohf.k(x, fpeVar.v(q), bArr, i44, i2, ks6Var7);
                                    unsafe6.putObject(obj, fpeVar.s(q) & 1048575, x);
                                    fpeVar.i(q, obj);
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
                                ks6Var5 = ks6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 2) {
                                    ks6 ks6Var8 = ks6Var5;
                                    bArr3 = bArr4;
                                    ks6Var3 = ks6Var8;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = ohf.a(bArr4, i18, ks6Var5);
                                    unsafe4.putObject(obj4, j2, ks6Var5.d);
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    ks6Var7 = ks6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 12:
                                bArr4 = bArr;
                                ks6Var5 = ks6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    ks6 ks6Var82 = ks6Var5;
                                    bArr3 = bArr4;
                                    ks6Var3 = ks6Var82;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    a = ohf.f(bArr4, i18, ks6Var5);
                                    int i73 = ks6Var5.b;
                                    t6e u = fpeVar.u(q);
                                    if ((i49 & TLObject.FLAG_31) == 0 || u == null || u.a(i73)) {
                                        i19 = i17 | i51;
                                        unsafe4.putInt(obj4, j2, i73);
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i19;
                                        bArr6 = bArr4;
                                        ks6Var7 = ks6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    } else {
                                        xhe xheVar = (xhe) obj4;
                                        cue cueVar3 = xheVar.zzc;
                                        if (cueVar3 == cueVar2) {
                                            cueVar3 = cue.b();
                                            xheVar.zzc = cueVar3;
                                        }
                                        cueVar3.c(i41, Long.valueOf(i73));
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i17;
                                        bArr6 = bArr4;
                                        ks6Var7 = ks6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    }
                                }
                            case 15:
                                bArr4 = bArr;
                                ks6Var5 = ks6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    ks6 ks6Var822 = ks6Var5;
                                    bArr3 = bArr4;
                                    ks6Var3 = ks6Var822;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = ohf.f(bArr4, i18, ks6Var5);
                                    int i74 = ks6Var5.b;
                                    unsafe4.putInt(obj4, j2, (i74 >>> 1) ^ (-(i74 & 1)));
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    ks6Var7 = ks6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 16:
                                if (i11 != 0) {
                                    bArr3 = bArr;
                                    ks6Var3 = ks6Var;
                                    obj5 = obj5;
                                    unsafe = unsafe5;
                                    i14 = i41;
                                    i15 = i45;
                                    i13 = i44;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 |= i51;
                                    int i75 = ohf.i(bArr, i44, ks6Var);
                                    long j3 = ks6Var.a;
                                    unsafe5.putLong(obj5, j2, (-(j3 & 1)) ^ (j3 >>> 1));
                                    i35 = i2;
                                    bArr6 = bArr;
                                    ks6Var7 = ks6Var;
                                    i38 = q;
                                    i36 = i75;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            default:
                                if (i11 != 3) {
                                    bArr3 = bArr;
                                    ks6Var3 = ks6Var;
                                    unsafe = unsafe5;
                                    i13 = i44;
                                    i14 = i41;
                                    i15 = i45;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    cueVar = cueVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    ks6Var2 = ks6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    Object x2 = fpeVar.x(q, obj5);
                                    int j4 = ohf.j(x2, fpeVar.v(q), bArr, i44, i2, (i45 << 3) | 4, ks6Var);
                                    bArr4 = bArr;
                                    ks6Var5 = ks6Var;
                                    unsafe6.putObject(obj5, fpeVar.s(q) & 1048575, x2);
                                    fpeVar.i(q, obj5);
                                    i35 = i2;
                                    i40 |= i51;
                                    i36 = j4;
                                    bArr6 = bArr4;
                                    ks6Var7 = ks6Var5;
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
                                        case uv7.n0 /* 51 */:
                                            bArr2 = bArr;
                                            ks6Var2 = ks6Var;
                                            cueVar = cueVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(ohf.l(i24, bArr2))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                    i4 = i3;
                                                    i9 = i36;
                                                    i38 = i25;
                                                    i10 = i26;
                                                    break;
                                                } else {
                                                    fpeVar = this;
                                                    i35 = i2;
                                                    obj5 = obj2;
                                                    bArr6 = bArr2;
                                                    ks6Var7 = ks6Var2;
                                                    i37 = i8;
                                                    i38 = i25;
                                                    i41 = i26;
                                                    break;
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                        case uv7.o0 /* 52 */:
                                            bArr2 = bArr;
                                            ks6Var2 = ks6Var;
                                            cueVar = cueVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(ohf.b(bArr2, i24))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.p0 /* 53 */:
                                        case uv7.q0 /* 54 */:
                                            bArr2 = bArr;
                                            ks6Var2 = ks6Var;
                                            cueVar = cueVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = ohf.i(bArr2, i24, ks6Var2);
                                                unsafe.putObject(obj2, j2, Long.valueOf(ks6Var2.a));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.r0 /* 55 */:
                                        case uv7.y0 /* 62 */:
                                            bArr2 = bArr;
                                            ks6Var2 = ks6Var;
                                            cueVar = cueVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = ohf.f(bArr2, i24, ks6Var2);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(ks6Var2.b));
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
                                            ks6Var2 = ks6Var;
                                            cueVar = cueVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Long.valueOf(ohf.l(i24, bArr2)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.t0 /* 57 */:
                                        case 64:
                                            bArr2 = bArr;
                                            ks6Var2 = ks6Var;
                                            cueVar = cueVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Integer.valueOf(ohf.b(bArr2, i24)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.u0 /* 58 */:
                                            bArr2 = bArr;
                                            ks6Var2 = ks6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 0) {
                                                i27 = ohf.i(bArr2, i24, ks6Var2);
                                                cueVar = cueVar2;
                                                i26 = i41;
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(ks6Var2.a != 0));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            cueVar = cueVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.v0 /* 59 */:
                                            bArr2 = bArr;
                                            ks6Var2 = ks6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 2) {
                                                int f7 = ohf.f(bArr2, i24, ks6Var2);
                                                int i76 = ks6Var2.b;
                                                if (i76 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    int i77 = f7 + i76;
                                                    if ((i49 & TLObject.FLAG_29) != 0 && !wve.d(f7, i77, bArr2)) {
                                                        bbd.i("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr2, f7, i76, cje.a));
                                                    f7 = i77;
                                                }
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = f7;
                                                cueVar = cueVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            }
                                            cueVar = cueVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.w0 /* 60 */:
                                            i8 = i23;
                                            if (i48 == 2) {
                                                Object y = fpeVar.y(i8, q, obj2);
                                                i24 = i22;
                                                int k3 = ohf.k(y, fpeVar.v(q), bArr, i24, i2, ks6Var);
                                                unsafe6.putObject(obj2, fpeVar.s(q) & 1048575, y);
                                                hve.h(obj2, iArr[r9] & 1048575, i8);
                                                bArr2 = bArr;
                                                ks6Var2 = ks6Var;
                                                i36 = k3;
                                                i25 = q;
                                                cueVar = cueVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                ks6Var2 = ks6Var;
                                                cueVar = cueVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        case uv7.x0 /* 61 */:
                                            bArr5 = bArr;
                                            ks6Var6 = ks6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 2) {
                                                a2 = ohf.a(bArr5, i28, ks6Var6);
                                                unsafe.putObject(obj2, j2, ks6Var6.d);
                                                unsafe.putInt(obj2, j5, i8);
                                                ks6Var2 = ks6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                cueVar = cueVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            ks6Var2 = ks6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            cueVar = cueVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.z0 /* 63 */:
                                            bArr5 = bArr;
                                            ks6Var6 = ks6Var;
                                            cueVar = cueVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                a2 = ohf.f(bArr5, i28, ks6Var6);
                                                int i78 = ks6Var6.b;
                                                t6e u2 = fpeVar.u(q);
                                                if (u2 == null || u2.a(i78)) {
                                                    cueVar2 = cueVar;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(i78));
                                                    unsafe.putInt(obj2, j5, i8);
                                                } else {
                                                    xhe xheVar2 = (xhe) obj2;
                                                    cue cueVar4 = xheVar2.zzc;
                                                    cueVar2 = cueVar;
                                                    if (cueVar4 == cueVar2) {
                                                        cueVar4 = cue.b();
                                                        xheVar2.zzc = cueVar4;
                                                    }
                                                    cueVar4.c(i41, Long.valueOf(i78));
                                                }
                                                ks6Var2 = ks6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                cueVar = cueVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            ks6Var2 = ks6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.C0 /* 66 */:
                                            bArr5 = bArr;
                                            ks6Var6 = ks6Var;
                                            cueVar = cueVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = ohf.f(bArr5, i28, ks6Var6);
                                                int i79 = ks6Var6.b;
                                                unsafe.putObject(obj2, j2, Integer.valueOf((i79 >>> 1) ^ (-(i79 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                ks6Var2 = ks6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            ks6Var2 = ks6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.D0 /* 67 */:
                                            bArr5 = bArr;
                                            ks6Var6 = ks6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = ohf.i(bArr5, i28, ks6Var6);
                                                cueVar = cueVar2;
                                                long j6 = ks6Var6.a;
                                                unsafe.putObject(obj2, j2, Long.valueOf((j6 >>> 1) ^ (-(j6 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                ks6Var2 = ks6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            ks6Var2 = ks6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            cueVar = cueVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case uv7.E0 /* 68 */:
                                            if (i48 == 3) {
                                                i8 = i23;
                                                Object y2 = fpeVar.y(i8, q, obj2);
                                                int j7 = ohf.j(y2, fpeVar.v(q), bArr, i22, i2, (i41 & (-8)) | 4, ks6Var);
                                                unsafe6.putObject(obj2, fpeVar.s(q) & 1048575, y2);
                                                hve.h(obj2, iArr[r9] & 1048575, i8);
                                                i36 = j7;
                                                bArr2 = bArr;
                                                ks6Var2 = ks6Var;
                                                cueVar = cueVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                i8 = i23;
                                                bArr2 = bArr;
                                                ks6Var2 = ks6Var;
                                                i25 = q;
                                                cueVar = cueVar2;
                                                i24 = i22;
                                                i26 = i41;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        default:
                                            bArr2 = bArr;
                                            ks6Var2 = ks6Var;
                                            cueVar = cueVar2;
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
                                        Object w = fpeVar.w(q);
                                        Object object = unsafe.getObject(obj, j2);
                                        if (!((lne) object).a) {
                                            lne lneVar2 = lne.b;
                                            if (lneVar2.isEmpty()) {
                                                lneVar = new lne();
                                            } else {
                                                lne lneVar3 = new lne(lneVar2);
                                                lneVar3.a = true;
                                                lneVar = lneVar3;
                                            }
                                            esd.a(lneVar, object);
                                            unsafe.putObject(obj, j2, lneVar);
                                        }
                                        w.getClass();
                                        rfc.e();
                                        return 0;
                                    }
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i4 = i3;
                                    ks6Var2 = ks6Var;
                                    i9 = i22;
                                }
                            } else {
                                iArr = iArr2;
                                long j8 = i49;
                                vie vieVar2 = (vie) unsafe.getObject(obj8, j2);
                                if (!((x7e) vieVar2).a) {
                                    vieVar2 = vieVar2.zzd(vieVar2.size() << 1);
                                    unsafe.putObject(obj8, j2, vieVar2);
                                }
                                vie vieVar3 = vieVar2;
                                switch (r) {
                                    case 18:
                                    case 35:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            rfc.e();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            rfc.e();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                            obj2 = obj;
                                            bArr2 = bArr;
                                            i4 = i3;
                                            ks6Var2 = ks6Var;
                                            i9 = i36;
                                            break;
                                        } else {
                                            obj5 = obj;
                                            bArr6 = bArr;
                                            i35 = i2;
                                            ks6Var7 = ks6Var;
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
                                            rfc.e();
                                            return 0;
                                        }
                                        if (i48 == 5) {
                                            rfc.e();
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
                                            rfc.e();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            rfc.e();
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
                                            d = ohf.d(bArr, i30, vieVar3, ks6Var);
                                            i41 = i31;
                                            i36 = d;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                i41 = i31;
                                                i29 = i30;
                                                i36 = ohf.h(i31, bArr, i30, i2, vieVar3, ks6Var);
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
                                            rfc.e();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            rfc.e();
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
                                            cie cieVar = (cie) vieVar3;
                                            f3 = ohf.f(bArr, i30, ks6Var);
                                            int i80 = ks6Var.b;
                                            int i81 = f3 + i80;
                                            if (i81 > bArr.length) {
                                                bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            int i82 = (i80 / 4) + cieVar.c;
                                            int length2 = cieVar.b.length;
                                            if (i82 > length2) {
                                                if (length2 != 0) {
                                                    while (length2 < i82) {
                                                        length2 = Math.max(((length2 * 3) / 2) + 1, 10);
                                                    }
                                                    cieVar.b = Arrays.copyOf(cieVar.b, length2);
                                                } else {
                                                    cieVar.b = new int[Math.max(i82, 10)];
                                                }
                                            }
                                            while (f3 < i81) {
                                                cieVar.j(ohf.b(bArr, f3));
                                                f3 += 4;
                                            }
                                            if (f3 != i81) {
                                                bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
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
                                                cie cieVar2 = (cie) vieVar3;
                                                cieVar2.j(ohf.b(bArr, i30));
                                                while (d < i2) {
                                                    int f8 = ohf.f(bArr, d, ks6Var);
                                                    if (i31 == ks6Var.b) {
                                                        cieVar2.j(ohf.b(bArr, f8));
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
                                            rfc.e();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            rfc.e();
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
                                                f4 = ohf.f(bArr, i30, ks6Var);
                                                int i83 = ks6Var.b;
                                                if (i83 < 0) {
                                                    bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i83 == 0) {
                                                    vieVar3.add("");
                                                } else {
                                                    vieVar3.add(new String(bArr, f4, i83, cje.a));
                                                    f4 += i83;
                                                }
                                                while (f4 < i2) {
                                                    int f9 = ohf.f(bArr, f4, ks6Var);
                                                    if (i31 == ks6Var.b) {
                                                        f4 = ohf.f(bArr, f9, ks6Var);
                                                        int i84 = ks6Var.b;
                                                        if (i84 < 0) {
                                                            bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i84 == 0) {
                                                            vieVar3.add("");
                                                        } else {
                                                            vieVar3.add(new String(bArr, f4, i84, cje.a));
                                                            f4 += i84;
                                                        }
                                                    }
                                                }
                                            } else {
                                                f4 = ohf.f(bArr, i30, ks6Var);
                                                int i85 = ks6Var.b;
                                                if (i85 < 0) {
                                                    bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i85 == 0) {
                                                    vieVar3.add("");
                                                } else {
                                                    int i86 = f4 + i85;
                                                    if (!wve.d(f4, i86, bArr)) {
                                                        bbd.i("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    vieVar3.add(new String(bArr, f4, i85, cje.a));
                                                    f4 = i86;
                                                }
                                                while (f4 < i2) {
                                                    int f10 = ohf.f(bArr, f4, ks6Var);
                                                    if (i31 == ks6Var.b) {
                                                        f4 = ohf.f(bArr, f10, ks6Var);
                                                        int i87 = ks6Var.b;
                                                        if (i87 < 0) {
                                                            bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i87 == 0) {
                                                            vieVar3.add("");
                                                        } else {
                                                            int i88 = f4 + i87;
                                                            if (!wve.d(f4, i88, bArr)) {
                                                                bbd.i("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            vieVar3.add(new String(bArr, f4, i87, cje.a));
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
                                            int c = ohf.c(fpeVar.v(q), i41, bArr, i30, i2, vieVar3, ks6Var);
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
                                            f3 = ohf.f(bArr, i30, ks6Var);
                                            int i89 = ks6Var.b;
                                            if (i89 < 0) {
                                                bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i89 > bArr.length - f3) {
                                                bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            if (i89 == 0) {
                                                vieVar3.add(uae.c);
                                            } else {
                                                vieVar3.add(uae.l(f3, i89, bArr));
                                                f3 += i89;
                                            }
                                            while (f3 < i2) {
                                                int f11 = ohf.f(bArr, f3, ks6Var);
                                                if (i41 == ks6Var.b) {
                                                    f3 = ohf.f(bArr, f11, ks6Var);
                                                    int i90 = ks6Var.b;
                                                    if (i90 < 0) {
                                                        bbd.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i90 > bArr.length - f3) {
                                                        bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        return 0;
                                                    }
                                                    if (i90 == 0) {
                                                        vieVar3.add(uae.c);
                                                    } else {
                                                        vieVar3.add(uae.l(f3, i90, bArr));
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
                                    case uv7.S /* 30 */:
                                    case 44:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            h = ohf.d(bArr, i29, vieVar3, ks6Var);
                                            i30 = i29;
                                            i32 = i41;
                                            vieVar = vieVar3;
                                        } else {
                                            if (i48 == 0) {
                                                h = ohf.h(i41, bArr, i29, i2, vieVar3, ks6Var);
                                                i30 = i29;
                                                vieVar = vieVar3;
                                                i32 = i41;
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        t6e u3 = fpeVar.u(q);
                                        vld vldVar = jre.a;
                                        if (u3 != null) {
                                            int size = vieVar.size();
                                            cue cueVar5 = null;
                                            i33 = h;
                                            i23 = i45;
                                            int i91 = 0;
                                            int i92 = 0;
                                            while (i91 < size) {
                                                cue cueVar6 = cueVar5;
                                                Integer num = (Integer) vieVar.get(i91);
                                                int intValue = num.intValue();
                                                if (u3.a(intValue)) {
                                                    if (i91 != i92) {
                                                        vieVar.set(i92, num);
                                                    }
                                                    i92++;
                                                    t6eVar = u3;
                                                    cueVar5 = cueVar6;
                                                    i34 = i91;
                                                } else {
                                                    if (cueVar6 == null) {
                                                        fpeVar.i.getClass();
                                                        xhe xheVar3 = (xhe) obj;
                                                        t6eVar = u3;
                                                        cue cueVar7 = xheVar3.zzc;
                                                        if (cueVar7 == cueVar2) {
                                                            cueVar7 = cue.b();
                                                            xheVar3.zzc = cueVar7;
                                                        }
                                                        cueVar5 = cueVar7;
                                                    } else {
                                                        t6eVar = u3;
                                                        cueVar5 = cueVar6;
                                                    }
                                                    i34 = i91;
                                                    cueVar5.c(i23 << 3, Long.valueOf(intValue));
                                                }
                                                i91 = i34 + 1;
                                                u3 = t6eVar;
                                            }
                                            if (i92 != size) {
                                                vieVar.subList(i92, size).clear();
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
                                            cie cieVar3 = (cie) vieVar3;
                                            i36 = ohf.f(bArr, i29, ks6Var);
                                            int i93 = ks6Var.b + i36;
                                            while (i36 < i93) {
                                                int f12 = ohf.f(bArr, i36, ks6Var);
                                                int i94 = ks6Var.b;
                                                cieVar3.j((i94 >>> 1) ^ (-(i94 & 1)));
                                                i36 = f12;
                                            }
                                            if (i36 != i93) {
                                                bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                cie cieVar4 = (cie) vieVar3;
                                                i36 = ohf.f(bArr, i29, ks6Var);
                                                int i95 = ks6Var.b;
                                                cieVar4.j((i95 >>> 1) ^ (-(i95 & 1)));
                                                while (i36 < i2) {
                                                    int f13 = ohf.f(bArr, i36, ks6Var);
                                                    if (i41 == ks6Var.b) {
                                                        i36 = ohf.f(bArr, f13, ks6Var);
                                                        int i96 = ks6Var.b;
                                                        cieVar4.j((i96 >>> 1) ^ (-(i96 & 1)));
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
                                            rfc.e();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            rfc.e();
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
                                            vqe v = fpeVar.v(q);
                                            xhe zze = v.zze();
                                            int i98 = i44;
                                            i41 = i41;
                                            int j9 = ohf.j(zze, v, bArr, i98, i2, i97, ks6Var);
                                            int i99 = i97;
                                            ks6 ks6Var9 = ks6Var;
                                            v.zzf(zze);
                                            ks6Var9.d = zze;
                                            vieVar3.add(zze);
                                            while (true) {
                                                if (j9 < i2) {
                                                    int i100 = i98;
                                                    int f14 = ohf.f(bArr, j9, ks6Var9);
                                                    if (i41 == ks6Var9.b) {
                                                        int i101 = i99;
                                                        xhe zze2 = v.zze();
                                                        j9 = ohf.j(zze2, v, bArr, f14, i2, i101, ks6Var);
                                                        i99 = i101;
                                                        ks6Var9 = ks6Var;
                                                        v.zzf(zze2);
                                                        ks6Var9.d = zze2;
                                                        vieVar3.add(zze2);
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
                            vie vieVar4 = (vie) unsafe.getObject(obj5, j2);
                            if (!((x7e) vieVar4).a) {
                                int size2 = vieVar4.size();
                                vieVar4 = vieVar4.zzd(size2 == 0 ? 10 : size2 << 1);
                                unsafe.putObject(obj5, j2, vieVar4);
                            }
                            bArr6 = bArr;
                            i35 = i2;
                            i36 = ohf.c(fpeVar.v(q), i41, bArr6, i44, i35, vieVar4, ks6Var);
                            ks6Var7 = ks6Var;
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
                            ks6Var2 = ks6Var;
                            i9 = i22;
                        }
                        i38 = q;
                        cueVar = cueVar2;
                        i10 = i41;
                        i8 = i23;
                    }
                }
                if (i10 != i4 || i4 == 0) {
                    xhe xheVar4 = (xhe) obj2;
                    cue cueVar8 = xheVar4.zzc;
                    if (cueVar8 == cueVar) {
                        cueVar8 = cue.b();
                        xheVar4.zzc = cueVar8;
                    }
                    fpeVar = this;
                    ks6Var7 = ks6Var;
                    i41 = i10;
                    i36 = ohf.e(i10, bArr2, i9, i2, cueVar8, ks6Var2);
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

    public final t6e u(int i) {
        return (t6e) this.b[((i / 3) << 1) + 1];
    }

    public final vqe v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        vqe vqeVar = (vqe) objArr[i2];
        if (vqeVar != null) {
            return vqeVar;
        }
        vqe a = dqe.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        vqe v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        xhe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        vqe v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        xhe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override // vqe
    public final xhe zze() {
        return (xhe) ((xhe) this.e).d(4);
    }

    @Override // vqe
    public final void zzf(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof xhe) {
            xhe xheVar = (xhe) obj;
            xheVar.l();
            xheVar.zza = 0;
            xheVar.j();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                cue cueVar = ((xhe) obj).zzc;
                if (cueVar.e) {
                    cueVar.e = false;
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
                        case uv7.S /* 30 */:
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
                            x7e x7eVar = (x7e) ((vie) hve.g(obj, j2));
                            if (!x7eVar.a) {
                                break;
                            } else {
                                x7eVar.a = false;
                                break;
                            }
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object == null) {
                                break;
                            } else {
                                ((lne) object).a = false;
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

    @Override // vqe
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!m(obj)) {
            ji6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                jre.o(obj, obj2);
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
                        mkc mkcVar = hve.c;
                        mkcVar.v(obj3, j2, mkcVar.k(obj2, j2));
                        i(i, obj3);
                        continue;
                    }
                case 1:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        mkc mkcVar2 = hve.c;
                        mkcVar2.w(obj3, j2, mkcVar2.p(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.c.a.putLong(obj3, j2, hve.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.c.a.putLong(obj3, j2, hve.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.h(obj3, j2, hve.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.c.a.putLong(obj3, j2, hve.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.h(obj3, j2, hve.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        mkc mkcVar3 = hve.c;
                        mkcVar3.s(obj3, j2, mkcVar3.x(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.i(obj3, j2, hve.g(obj2, j2));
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
                        hve.i(obj3, j2, hve.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.h(obj3, j2, hve.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.h(obj3, j2, hve.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.h(obj3, j2, hve.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.c.a.putLong(obj3, j2, hve.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hve.h(obj3, j2, hve.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (k(i, obj2)) {
                        obj3 = obj;
                        hve.c.a.putLong(obj3, j2, hve.f(obj2, j2));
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
                case uv7.S /* 30 */:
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
                    vie vieVar = (vie) hve.g(obj, j2);
                    vie vieVar2 = (vie) hve.g(obj2, j2);
                    int size = vieVar.size();
                    int size2 = vieVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((x7e) vieVar).a) {
                            vieVar = vieVar.zzd(size2 + size);
                        }
                        vieVar.addAll(vieVar2);
                    }
                    if (size > 0) {
                        vieVar2 = vieVar;
                    }
                    hve.i(obj, j2, vieVar2);
                    break;
                case 50:
                    vld vldVar = jre.a;
                    hve.i(obj, j2, esd.a(hve.g(obj, j2), hve.g(obj2, j2)));
                    break;
                case uv7.n0 /* 51 */:
                case uv7.o0 /* 52 */:
                case uv7.p0 /* 53 */:
                case uv7.q0 /* 54 */:
                case uv7.r0 /* 55 */:
                case 56:
                case uv7.t0 /* 57 */:
                case uv7.u0 /* 58 */:
                case uv7.v0 /* 59 */:
                    if (n(i3, i, obj2)) {
                        hve.i(obj, j2, hve.g(obj2, j2));
                        hve.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case uv7.w0 /* 60 */:
                    h(i, obj, obj2);
                    break;
                case uv7.x0 /* 61 */:
                case uv7.y0 /* 62 */:
                case uv7.z0 /* 63 */:
                case 64:
                case 65:
                case uv7.C0 /* 66 */:
                case uv7.D0 /* 67 */:
                    if (n(i3, i, obj2)) {
                        hve.i(obj, j2, hve.g(obj2, j2));
                        hve.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case uv7.E0 /* 68 */:
                    h(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }
}

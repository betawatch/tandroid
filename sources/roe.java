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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class roe implements hqe {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final z6e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final ild i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public roe(int[] iArr, Object[] objArr, int i, int i2, z6e z6eVar, int[] iArr2, int i3, int i4, ild ildVar, qrd qrdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = ildVar;
        this.e = z6eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof jhe) {
            return ((jhe) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) tue.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & ov7.d4;
    }

    public static long t(long j2, Object obj) {
        return ((Long) tue.g(obj, j2)).longValue();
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
            StringBuilder l = c4c.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override // hqe
    public final void a(Object obj, byte[] bArr, int i, int i2, fs6 fs6Var) {
        o(obj, bArr, i, i2, 0, fs6Var);
    }

    @Override // hqe
    public final boolean b(jhe jheVar, jhe jheVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(jheVar, jheVar2, i)) {
                            break;
                        } else {
                            bkc bkcVar = tue.c;
                            if (Double.doubleToLongBits(bkcVar.k(jheVar, j2)) != Double.doubleToLongBits(bkcVar.k(jheVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(jheVar, jheVar2, i)) {
                            break;
                        } else {
                            bkc bkcVar2 = tue.c;
                            if (Float.floatToIntBits(bkcVar2.p(jheVar, j2)) != Float.floatToIntBits(bkcVar2.p(jheVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(jheVar, jheVar2, i)) {
                            break;
                        } else {
                            bkc bkcVar3 = tue.c;
                            if (bkcVar3.x(jheVar, j2) != bkcVar3.x(jheVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(jheVar, jheVar2, i) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(jheVar, jheVar2, i) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(jheVar, jheVar2, i) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(jheVar, jheVar2, i) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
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
                    case ov7.S /* 30 */:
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
                        e = vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2));
                        break;
                    case 50:
                        e = vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2));
                        break;
                    case ov7.n0 /* 51 */:
                    case ov7.o0 /* 52 */:
                    case ov7.p0 /* 53 */:
                    case ov7.q0 /* 54 */:
                    case ov7.r0 /* 55 */:
                    case 56:
                    case ov7.t0 /* 57 */:
                    case ov7.u0 /* 58 */:
                    case ov7.v0 /* 59 */:
                    case ov7.w0 /* 60 */:
                    case ov7.x0 /* 61 */:
                    case ov7.y0 /* 62 */:
                    case ov7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case ov7.C0 /* 66 */:
                    case ov7.D0 /* 67 */:
                    case ov7.E0 /* 68 */:
                        long j3 = iArr[i + 2] & 1048575;
                        if (tue.e(jheVar, j3) == tue.e(jheVar2, j3) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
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
            } else if (jheVar.zzc.equals(jheVar2.zzc)) {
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
    @Override // hqe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(jhe jheVar) {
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
                return jheVar.zzc.hashCode() + (i6 * 53);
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
                    doubleToLongBits = Double.doubleToLongBits(tue.c.k(jheVar, j2));
                    Charset charset = oie.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(tue.c.p(jheVar, j2));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = tue.f(jheVar, j2);
                    Charset charset2 = oie.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = tue.f(jheVar, j2);
                    Charset charset3 = oie.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = tue.e(jheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = tue.f(jheVar, j2);
                    Charset charset4 = oie.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = tue.e(jheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean x = tue.c.x(jheVar, j2);
                    Charset charset5 = oie.a;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) tue.g(jheVar, j2)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object g = tue.g(jheVar, j2);
                    if (g != null) {
                        i10 = g.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = tue.g(jheVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = tue.e(jheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = tue.e(jheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    floatToIntBits = tue.e(jheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    doubleToLongBits = tue.f(jheVar, j2);
                    Charset charset6 = oie.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    floatToIntBits = tue.e(jheVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = tue.f(jheVar, j2);
                    Charset charset7 = oie.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object g2 = tue.g(jheVar, j2);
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
                case ov7.S /* 30 */:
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
                    floatToIntBits = tue.g(jheVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    floatToIntBits = tue.g(jheVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case ov7.n0 /* 51 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) tue.g(jheVar, j2)).doubleValue());
                        Charset charset8 = oie.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ov7.o0 /* 52 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) tue.g(jheVar, j2)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ov7.p0 /* 53 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, jheVar);
                        Charset charset9 = oie.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ov7.q0 /* 54 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, jheVar);
                        Charset charset10 = oie.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ov7.r0 /* 55 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, jheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 56:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, jheVar);
                        Charset charset11 = oie.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ov7.t0 /* 57 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, jheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ov7.u0 /* 58 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) tue.g(jheVar, j2)).booleanValue();
                        Charset charset12 = oie.a;
                        break;
                    }
                case ov7.v0 /* 59 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) tue.g(jheVar, j2)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ov7.w0 /* 60 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = tue.g(jheVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ov7.x0 /* 61 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = tue.g(jheVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ov7.y0 /* 62 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, jheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ov7.z0 /* 63 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, jheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 64:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, jheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 65:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, jheVar);
                        Charset charset13 = oie.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ov7.C0 /* 66 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, jheVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ov7.D0 /* 67 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, jheVar);
                        Charset charset14 = oie.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ov7.E0 /* 68 */:
                    if (!n(i8, i5, jheVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = tue.g(jheVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    @Override // hqe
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).d(tue.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (r != 27) {
                        if (r == 60 || r == 68) {
                            if (n(i8, i2, obj) && !v(i2).d(tue.g(obj, s & 1048575))) {
                            }
                        } else if (r != 49) {
                            if (r == 50 && !((xme) tue.g(obj, s & 1048575)).isEmpty()) {
                                w(i2).getClass();
                                gfc.e();
                                return false;
                            }
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) tue.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        hqe v = v(i2);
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
    
        r8 = c4c.g(r11 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x057d, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x067d, code lost:
    
        r8 = c4c.g(r11 << 3, 4, r8);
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
    @Override // hqe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(jhe jheVar) {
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
        roe roeVar = this;
        jhe jheVar2 = jheVar;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = roeVar.a;
            if (i7 >= iArr.length) {
                return jheVar2.zzc.a() + i9;
            }
            int s = roeVar.s(i7);
            int r = r(s);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i5;
            Unsafe unsafe = k;
            if (r <= 17) {
                if (i12 != i6) {
                    i8 = i12 == i5 ? 0 : unsafe.getInt(jheVar2, i12);
                    i6 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = s & i5;
            if (r >= kee.b.a) {
                byte b12 = kee.c.a;
            }
            long j4 = i13;
            switch (r) {
                case 0:
                    if (!roeVar.l(jheVar2, i7, i6, i8, i)) {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    i9 = c4c.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 1:
                    break;
                case 2:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        long j5 = unsafe.getLong(jheVar2, j4);
                        b = jbe.b(i10 << 3);
                        c = jbe.c(j5);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 3:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        long j6 = unsafe.getLong(jheVar2, j4);
                        b = jbe.b(i10 << 3);
                        c = jbe.c(j6);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 4:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        long j7 = unsafe.getInt(jheVar2, j4);
                        b = jbe.b(i10 << 3);
                        c = jbe.c(j7);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        i9 = c4c.g(i10 << 3, 1, i9);
                    }
                    jheVar2 = jheVar;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 8:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(jheVar2, j4);
                        if (object instanceof gae) {
                            b2 = jbe.b(i14);
                            j2 = ((gae) object).j();
                            i9 = c4c.h(j2, j2, b2, i9);
                        } else {
                            i9 += jbe.a((String) object) + jbe.b(i14);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 9:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        Object object2 = unsafe.getObject(jheVar2, j4);
                        hqe v = roeVar.v(i7);
                        ild ildVar = vqe.a;
                        b3 = jbe.b(i10 << 3);
                        b4 = ((z6e) object2).b(v);
                        i9 = c4c.h(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 10:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        gae gaeVar = (gae) unsafe.getObject(jheVar2, j4);
                        b2 = jbe.b(i10 << 3);
                        j2 = gaeVar.j();
                        i9 = c4c.h(j2, j2, b2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 11:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        i9 = c4c.g(unsafe.getInt(jheVar2, j4), jbe.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 12:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        long j8 = unsafe.getInt(jheVar2, j4);
                        b = jbe.b(i10 << 3);
                        c = jbe.c(j8);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        int i15 = unsafe.getInt(jheVar2, j4);
                        b5 = jbe.b(i10 << 3);
                        i2 = (i15 << 1) ^ (i15 >> 31);
                        i9 = c4c.g(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 16:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        long j9 = unsafe.getLong(jheVar2, j4);
                        b = jbe.b(i10 << 3);
                        c = jbe.c((j9 << 1) ^ (j9 >> 63));
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 17:
                    if (roeVar.l(jheVar2, i7, i6, i8, i)) {
                        i3 = jbe.r(i10, (z6e) unsafe.getObject(jheVar2, j4), roeVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 18:
                    i3 = vqe.h(i10, (List) unsafe.getObject(jheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 19:
                    i3 = vqe.g(i10, (List) unsafe.getObject(jheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 20:
                    List list = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar2 = vqe.a;
                    if (list.size() != 0) {
                        b6 = (jbe.b(i10 << 3) * list.size()) + vqe.j(list);
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 21:
                    List list2 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar3 = vqe.a;
                    size = list2.size();
                    if (size != 0) {
                        n = vqe.n(list2);
                        b7 = jbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 22:
                    List list3 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar4 = vqe.a;
                    size = list3.size();
                    if (size != 0) {
                        n = vqe.i(list3);
                        b7 = jbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 23:
                    i3 = vqe.h(i10, (List) unsafe.getObject(jheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 24:
                    i3 = vqe.g(i10, (List) unsafe.getObject(jheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 25:
                    List list4 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar5 = vqe.a;
                    int size3 = list4.size();
                    i9 += size3 == 0 ? 0 : (jbe.b(i10 << 3) + 1) * size3;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 26:
                    List list5 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar6 = vqe.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        b6 = jbe.b(i10 << 3) * size4;
                        if (list5 instanceof nke) {
                            nke nkeVar = (nke) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object zza = nkeVar.zza();
                                if (zza instanceof gae) {
                                    int j10 = ((gae) zza).j();
                                    b6 = c4c.g(j10, j10, b6);
                                } else {
                                    b6 = jbe.a((String) zza) + b6;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof gae) {
                                    int j11 = ((gae) obj).j();
                                    b6 = c4c.g(j11, j11, b6);
                                } else {
                                    b6 = jbe.a((String) obj) + b6;
                                }
                            }
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 27:
                    List list6 = (List) unsafe.getObject(jheVar2, j4);
                    hqe v2 = roeVar.v(i7);
                    ild ildVar7 = vqe.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        b8 = 0;
                    } else {
                        b8 = jbe.b(i10 << 3) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int b13 = ((z6e) list6.get(i18)).b(v2);
                            b8 = c4c.g(b13, b13, b8);
                        }
                    }
                    i9 += b8;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 28:
                    List list7 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar8 = vqe.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        b6 = jbe.b(i10 << 3) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int j12 = ((gae) list7.get(i19)).j();
                            b6 = c4c.g(j12, j12, b6);
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 29:
                    List list8 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar9 = vqe.a;
                    size = list8.size();
                    if (size != 0) {
                        n = vqe.m(list8);
                        b7 = jbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.S /* 30 */:
                    List list9 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar10 = vqe.a;
                    size = list9.size();
                    if (size != 0) {
                        n = vqe.f(list9);
                        b7 = jbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 31:
                    i3 = vqe.g(i10, (List) unsafe.getObject(jheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 32:
                    i3 = vqe.h(i10, (List) unsafe.getObject(jheVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 33:
                    List list10 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar11 = vqe.a;
                    size = list10.size();
                    if (size != 0) {
                        n = vqe.k(list10);
                        b7 = jbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 34:
                    List list11 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar12 = vqe.a;
                    size = list11.size();
                    if (size != 0) {
                        n = vqe.l(list11);
                        b7 = jbe.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 35:
                    List list12 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar13 = vqe.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar14 = vqe.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 37:
                    size2 = vqe.j((List) unsafe.getObject(jheVar2, j4));
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 38:
                    size2 = vqe.n((List) unsafe.getObject(jheVar2, j4));
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 39:
                    size2 = vqe.i((List) unsafe.getObject(jheVar2, j4));
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar15 = vqe.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar16 = vqe.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar17 = vqe.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 43:
                    size2 = vqe.m((List) unsafe.getObject(jheVar2, j4));
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 44:
                    size2 = vqe.f((List) unsafe.getObject(jheVar2, j4));
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar18 = vqe.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(jheVar2, j4);
                    ild ildVar19 = vqe.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 47:
                    size2 = vqe.k((List) unsafe.getObject(jheVar2, j4));
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 48:
                    size2 = vqe.l((List) unsafe.getObject(jheVar2, j4));
                    if (size2 > 0) {
                        b9 = jbe.b(i10 << 3);
                        i9 = c4c.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(jheVar2, j4);
                    hqe v3 = roeVar.v(i7);
                    ild ildVar20 = vqe.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            i4 += jbe.r(i10, (z6e) list19.get(i20), v3);
                        }
                    }
                    i9 += i4;
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 50:
                    xme xmeVar = (xme) unsafe.getObject(jheVar2, j4);
                    if (roeVar.w(i7) != null) {
                        gfc.e();
                        return 0;
                    }
                    if (xmeVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = xmeVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.n0 /* 51 */:
                    if (!roeVar.n(i10, i7, jheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    i9 = c4c.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.o0 /* 52 */:
                    if (!roeVar.n(i10, i7, jheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    i9 = c4c.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.p0 /* 53 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        long t = t(j4, jheVar2);
                        b10 = jbe.b(i10 << 3);
                        c2 = jbe.c(t);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case ov7.q0 /* 54 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        long t2 = t(j4, jheVar2);
                        b10 = jbe.b(i10 << 3);
                        c2 = jbe.c(t2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case ov7.r0 /* 55 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        long p = p(j4, jheVar2);
                        b10 = jbe.b(i10 << 3);
                        c2 = jbe.c(p);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 56:
                    if (!roeVar.n(i10, i7, jheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    i9 = c4c.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.t0 /* 57 */:
                    if (!roeVar.n(i10, i7, jheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    i9 = c4c.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.u0 /* 58 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        i9 = c4c.g(i10 << 3, 1, i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.v0 /* 59 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        int i21 = i10 << 3;
                        Object object3 = unsafe.getObject(jheVar2, j4);
                        if (object3 instanceof gae) {
                            b11 = jbe.b(i21);
                            j3 = ((gae) object3).j();
                            i9 = c4c.h(j3, j3, b11, i9);
                            i7 += 3;
                            i5 = 1048575;
                            roeVar = this;
                        } else {
                            i3 = jbe.a((String) object3) + jbe.b(i21);
                            i9 += i3;
                            i7 += 3;
                            i5 = 1048575;
                            roeVar = this;
                        }
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case ov7.w0 /* 60 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        Object object4 = unsafe.getObject(jheVar2, j4);
                        hqe v4 = roeVar.v(i7);
                        ild ildVar21 = vqe.a;
                        b3 = jbe.b(i10 << 3);
                        b4 = ((z6e) object4).b(v4);
                        i9 = c4c.h(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case ov7.x0 /* 61 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        gae gaeVar2 = (gae) unsafe.getObject(jheVar2, j4);
                        b11 = jbe.b(i10 << 3);
                        j3 = gaeVar2.j();
                        i9 = c4c.h(j3, j3, b11, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case ov7.y0 /* 62 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        i2 = p(j4, jheVar2);
                        b5 = jbe.b(i10 << 3);
                        i9 = c4c.g(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case ov7.z0 /* 63 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        long p2 = p(j4, jheVar2);
                        b10 = jbe.b(i10 << 3);
                        c2 = jbe.c(p2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case 64:
                    if (!roeVar.n(i10, i7, jheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    i9 = c4c.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case 65:
                    if (!roeVar.n(i10, i7, jheVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                    i9 = c4c.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.C0 /* 66 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        int p3 = p(j4, jheVar2);
                        i9 = c4c.g((p3 << 1) ^ (p3 >> 31), jbe.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
                case ov7.D0 /* 67 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        long t3 = t(j4, jheVar2);
                        b10 = jbe.b(i10 << 3);
                        c2 = jbe.c((t3 << 1) ^ (t3 >> 63));
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                case ov7.E0 /* 68 */:
                    if (roeVar.n(i10, i7, jheVar2)) {
                        i3 = jbe.r(i10, (z6e) unsafe.getObject(jheVar2, j4), roeVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        roeVar = this;
                    }
                default:
                    i7 += 3;
                    i5 = 1048575;
                    roeVar = this;
            }
        }
    }

    @Override // hqe
    public final void f(Object obj, o89 o89Var) {
        int i;
        int i2;
        roe roeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = roeVar.a;
            if (i4 >= iArr.length) {
                ((jhe) obj).zzc.d(o89Var);
                return;
            }
            int s = roeVar.s(i4);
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
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).h(i7, Double.doubleToRawLongBits(tue.c.k(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).f(i7, Float.floatToRawIntBits(tue.c.p(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        byte x = tue.c.x(obj, j2);
                        jbe jbeVar = (jbe) o89Var.b;
                        jbeVar.o(i7 << 3);
                        int i10 = jbeVar.d;
                        try {
                            int i11 = i10 + 1;
                            try {
                                jbeVar.b[i10] = x;
                                jbeVar.d = i11;
                                break;
                            } catch (IndexOutOfBoundsException e) {
                                e = e;
                                i10 = i11;
                                throw new in2(i10, jbeVar.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                        }
                    } else {
                        continue;
                    }
                case 8:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((jbe) o89Var.b).l(i7, (String) object);
                            break;
                        } else {
                            ((jbe) o89Var.b).e(i7, (gae) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        o89Var.D(i7, unsafe.getObject(obj, j2), roeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).e(i7, (gae) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).n(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        ((jbe) o89Var.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        int i12 = unsafe.getInt(obj, j2);
                        ((jbe) o89Var.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((jbe) o89Var.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (roeVar.l(obj, i4, i6, i5, i)) {
                        o89Var.C(i7, unsafe.getObject(obj, j2), roeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    vqe.q(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 19:
                    vqe.u(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 20:
                    vqe.w(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 21:
                    vqe.d(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 22:
                    vqe.v(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 23:
                    vqe.t(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 24:
                    vqe.s(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 25:
                    vqe.p(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 26:
                    int i13 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j2);
                    ild ildVar = vqe.a;
                    if (list != null && !list.isEmpty()) {
                        jbe jbeVar2 = (jbe) o89Var.b;
                        if (list instanceof nke) {
                            nke nkeVar = (nke) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object zza = nkeVar.zza();
                                if (zza instanceof String) {
                                    jbeVar2.l(i13, (String) zza);
                                } else {
                                    jbeVar2.e(i13, (gae) zza);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                jbeVar2.l(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    }
                    break;
                case 27:
                    int i16 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    hqe v = roeVar.v(i4);
                    ild ildVar2 = vqe.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            o89Var.D(i16, list2.get(i17), v);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    ild ildVar3 = vqe.a;
                    if (list3 != null && !list3.isEmpty()) {
                        o89Var.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((jbe) o89Var.b).e(i18, (gae) list3.get(i19));
                        }
                        break;
                    }
                    break;
                case 29:
                    vqe.c(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case ov7.S /* 30 */:
                    vqe.r(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 31:
                    vqe.x(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 32:
                    vqe.y(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 33:
                    vqe.a(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 34:
                    vqe.b(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                    break;
                case 35:
                    vqe.q(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 36:
                    vqe.u(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 37:
                    vqe.w(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 38:
                    vqe.d(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 39:
                    vqe.v(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 40:
                    vqe.t(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 41:
                    vqe.s(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 42:
                    vqe.p(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 43:
                    vqe.c(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 44:
                    vqe.r(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 45:
                    vqe.x(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 46:
                    vqe.y(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 47:
                    vqe.a(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 48:
                    vqe.b(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                    break;
                case 49:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    hqe v2 = roeVar.v(i4);
                    ild ildVar4 = vqe.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            o89Var.C(i20, list4.get(i21), v2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        roeVar.w(i4).getClass();
                        gfc.e();
                        return;
                    }
                    break;
                case ov7.n0 /* 51 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).h(i7, Double.doubleToRawLongBits(((Double) tue.g(obj, j2)).doubleValue()));
                        break;
                    } else {
                        break;
                    }
                case ov7.o0 /* 52 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).f(i7, Float.floatToRawIntBits(((Float) tue.g(obj, j2)).floatValue()));
                        break;
                    } else {
                        break;
                    }
                case ov7.p0 /* 53 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ov7.q0 /* 54 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ov7.r0 /* 55 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ov7.t0 /* 57 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ov7.u0 /* 58 */:
                    if (roeVar.n(i7, i4, obj)) {
                        byte booleanValue = ((Boolean) tue.g(obj, j2)).booleanValue();
                        jbe jbeVar3 = (jbe) o89Var.b;
                        jbeVar3.o(i7 << 3);
                        int i22 = jbeVar3.d;
                        try {
                            i2 = i22 + 1;
                        } catch (IndexOutOfBoundsException e3) {
                            e = e3;
                        }
                        try {
                            jbeVar3.b[i22] = booleanValue;
                            jbeVar3.d = i2;
                            break;
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                            i22 = i2;
                            throw new in2(i22, jbeVar3.c, 1, e);
                        }
                    } else {
                        continue;
                    }
                case ov7.v0 /* 59 */:
                    if (roeVar.n(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            ((jbe) o89Var.b).l(i7, (String) object2);
                            break;
                        } else {
                            ((jbe) o89Var.b).e(i7, (gae) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case ov7.w0 /* 60 */:
                    if (roeVar.n(i7, i4, obj)) {
                        o89Var.D(i7, unsafe.getObject(obj, j2), roeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case ov7.x0 /* 61 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).e(i7, (gae) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case ov7.y0 /* 62 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).n(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ov7.z0 /* 63 */:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (roeVar.n(i7, i4, obj)) {
                        ((jbe) o89Var.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ov7.C0 /* 66 */:
                    if (roeVar.n(i7, i4, obj)) {
                        int p = p(j2, obj);
                        ((jbe) o89Var.b).n(i7, (p << 1) ^ (p >> 31));
                        break;
                    } else {
                        break;
                    }
                case ov7.D0 /* 67 */:
                    if (roeVar.n(i7, i4, obj)) {
                        long t = t(j2, obj);
                        ((jbe) o89Var.b).p(i7, (t << 1) ^ (t >> 63));
                        break;
                    } else {
                        break;
                    }
                case ov7.E0 /* 68 */:
                    if (roeVar.n(i7, i4, obj)) {
                        o89Var.C(i7, unsafe.getObject(obj, j2), roeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            i3 = 1048575;
            roeVar = this;
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (k(i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                eqf.c(this.a[i], obj2);
                return;
            }
            hqe v = v(i);
            if (!k(i, obj)) {
                if (m(object)) {
                    jhe zze = v.zze();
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
                jhe zze2 = v.zze();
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
                eqf.c(iArr[i], obj2);
                return;
            }
            hqe v = v(i);
            if (!n(i2, i, obj)) {
                if (m(object)) {
                    jhe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                tue.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                jhe zze2 = v.zze();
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
        tue.h(obj, j2, tue.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(jhe jheVar, jhe jheVar2, int i) {
        return k(i, jheVar) == k(i, jheVar2);
    }

    public final boolean k(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return (tue.e(obj, j2) & (1 << (i2 >>> 20))) != 0;
        }
        int s = s(i);
        long j3 = 1048575 & s;
        switch (r(s)) {
            case 0:
                if (Double.doubleToRawLongBits(tue.c.k(obj, j3)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(tue.c.p(obj, j3)) != 0) {
                }
                break;
            case 2:
                if (tue.f(obj, j3) != 0) {
                }
                break;
            case 3:
                if (tue.f(obj, j3) != 0) {
                }
                break;
            case 4:
                if (tue.e(obj, j3) != 0) {
                }
                break;
            case 5:
                if (tue.f(obj, j3) != 0) {
                }
                break;
            case 6:
                if (tue.e(obj, j3) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = tue.g(obj, j3);
                if (!(g instanceof String)) {
                    if (!(g instanceof gae)) {
                        fd8.h();
                        break;
                    } else if (!gae.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (tue.g(obj, j3) != null) {
                }
                break;
            case 10:
                if (!gae.c.equals(tue.g(obj, j3))) {
                }
                break;
            case 11:
                if (tue.e(obj, j3) != 0) {
                }
                break;
            case 12:
                if (tue.e(obj, j3) != 0) {
                }
                break;
            case 13:
                if (tue.e(obj, j3) != 0) {
                }
                break;
            case 14:
                if (tue.f(obj, j3) != 0) {
                }
                break;
            case 15:
                if (tue.e(obj, j3) != 0) {
                }
                break;
            case 16:
                if (tue.f(obj, j3) != 0) {
                }
                break;
            case 17:
                if (tue.g(obj, j3) != null) {
                }
                break;
            default:
                fd8.h();
                break;
        }
        return false;
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? k(i, obj) : (i3 & i4) != 0;
    }

    public final boolean n(int i, int i2, Object obj) {
        return tue.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:529:0x030f, code lost:
    
        oad.i("Protocol message had invalid UTF-8.");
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
    
        oad.i("Protocol message had invalid UTF-8.");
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
        r6 = tue.g(r8, s(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d8d, code lost:
    
        if (r6 == null) goto L684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d93, code lost:
    
        if (u(r4) != null) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d98, code lost:
    
        r6 = (xme) r6;
        w(r4).getClass();
        gfc.e();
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
    
        oad.i("Failed to parse the message.");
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
    
        oad.i("Failed to parse the message.");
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
    public final int o(Object obj, byte[] bArr, int i, int i2, int i3, fs6 fs6Var) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        Object obj2;
        int i5;
        int q;
        int i6;
        int i7;
        ote oteVar;
        fs6 fs6Var2;
        int i8;
        byte[] bArr2;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr3;
        fs6 fs6Var3;
        int i13;
        int i14;
        int i15;
        int i16;
        Unsafe unsafe2;
        fs6 fs6Var4;
        Object obj3;
        Unsafe unsafe3;
        int i17;
        byte[] bArr4;
        fs6 fs6Var5;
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
        xme xmeVar;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr5;
        fs6 fs6Var6;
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
        hie hieVar;
        int i32;
        int i33;
        f6e f6eVar;
        int i34;
        roe roeVar = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i35 = i2;
        fs6 fs6Var7 = fs6Var;
        if (!m(obj5)) {
            ei6.j("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        int i36 = i;
        int i37 = -1;
        int i38 = 0;
        int i39 = 1048575;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int[] iArr2 = roeVar.a;
            Unsafe unsafe5 = k;
            if (i36 < i35) {
                int i42 = i36 + 1;
                int i43 = bArr6[i36];
                if (i43 < 0) {
                    i42 = ahf.g(i43, bArr6, i42, fs6Var7);
                    i43 = fs6Var7.b;
                }
                int i44 = i42;
                i41 = i43;
                int i45 = i41 >>> 3;
                int i46 = roeVar.d;
                int i47 = roeVar.c;
                if (i45 > i37) {
                    q = (i45 < i47 || i45 > i46) ? -1 : roeVar.q(i45, i38 / 3);
                } else {
                    q = (i45 < i47 || i45 > i46) ? -1 : roeVar.q(i45, 0);
                }
                ote oteVar2 = ote.f;
                if (q == -1) {
                    i4 = i3;
                    i6 = i39;
                    i7 = i40;
                    unsafe = unsafe5;
                    oteVar = oteVar2;
                    iArr = iArr2;
                    i38 = 0;
                    fs6Var2 = fs6Var;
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
                                fs6Var3 = fs6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    tue.c.v(obj5, j2, Double.longBitsToDouble(ahf.l(i13, bArr3)));
                                    i35 = i2;
                                    fs6Var7 = fs6Var3;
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
                                fs6Var3 = fs6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    tue.c.w(obj5, j2, Float.intBitsToFloat(ahf.b(bArr3, i13)));
                                    i35 = i2;
                                    fs6Var7 = fs6Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                fs6Var3 = fs6Var;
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
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int i54 = ahf.i(bArr3, i13, fs6Var3);
                                    unsafe2.putLong(obj5, j2, fs6Var3.a);
                                    i35 = i2;
                                    fs6Var7 = fs6Var3;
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
                                fs6Var3 = fs6Var;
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
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int f5 = ahf.f(bArr3, i13, fs6Var3);
                                    unsafe2.putInt(obj5, j2, fs6Var3.b);
                                    i36 = f5;
                                    fs6Var7 = fs6Var3;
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
                                    fs6Var3 = fs6Var;
                                    unsafe2 = unsafe5;
                                    obj5 = obj6;
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    obj5 = obj6;
                                    unsafe5.putLong(obj5, j2, ahf.l(i13, bArr3));
                                    i35 = i2;
                                    fs6Var7 = fs6Var;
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
                                fs6Var4 = fs6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    fs6Var3 = fs6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    unsafe3.putInt(obj3, j2, ahf.b(bArr3, i13));
                                    i35 = i2;
                                    fs6Var7 = fs6Var4;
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
                                fs6Var4 = fs6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    fs6Var3 = fs6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    int i55 = i16 | i51;
                                    int i56 = ahf.i(bArr3, i13, fs6Var4);
                                    tue.c.s(obj3, j2, fs6Var4.a != 0);
                                    i35 = i2;
                                    fs6Var7 = fs6Var4;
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
                                fs6Var4 = fs6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 2) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    fs6Var3 = fs6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    if ((i49 & TLObject.FLAG_29) != 0) {
                                        int i57 = i16 | i51;
                                        int f6 = ahf.f(bArr3, i13, fs6Var4);
                                        int i58 = fs6Var4.b;
                                        if (i58 < 0) {
                                            oad.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        if (i58 == 0) {
                                            fs6Var4.d = "";
                                            i21 = i57;
                                        } else {
                                            int i59 = ive.a;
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
                                                                        oad.i("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    int i65 = i61 + 1;
                                                                    int i66 = f6 + 2;
                                                                    byte b4 = bArr3[i62];
                                                                    f6 += 3;
                                                                    byte b5 = bArr3[i66];
                                                                    if (!gif.a(b4)) {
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
                                                                        if (gif.a(b5)) {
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
                                                                        oad.i("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    byte b6 = bArr3[i62];
                                                                    int i67 = f6 + 3;
                                                                    byte b7 = bArr3[f6 + 2];
                                                                    f6 += 4;
                                                                    byte b8 = bArr3[i67];
                                                                    if (!gif.a(b6) && (((b6 + 112) + (b2 << 28)) >> 30) == 0 && !gif.a(b7) && !gif.a(b8)) {
                                                                        int i68 = ((b2 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                                                                        cArr[i61] = (char) ((i68 >>> 10) + 55232);
                                                                        cArr[i61 + 1] = (char) ((i68 & 1023) + 56320);
                                                                        i61 += 2;
                                                                        i60 = i64;
                                                                    }
                                                                }
                                                            } else {
                                                                if (i62 >= i60) {
                                                                    oad.i("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                int i69 = i61 + 1;
                                                                f6 += 2;
                                                                byte b9 = bArr3[i62];
                                                                int i70 = i60;
                                                                if (b2 >= -62 && !gif.a(b9)) {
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
                                                    fs6Var4.d = str;
                                                    f6 = i71;
                                                }
                                            }
                                            while (f6 < i60) {
                                            }
                                            int i712 = i60;
                                            i21 = i57;
                                            str = new String(cArr, 0, i61);
                                            fs6Var4.d = str;
                                            f6 = i712;
                                        }
                                        f = f6;
                                        i20 = i21;
                                    } else {
                                        f = ahf.f(bArr3, i13, fs6Var4);
                                        int i72 = fs6Var4.b;
                                        if (i72 < 0) {
                                            oad.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        i20 = i16 | i51;
                                        if (i72 == 0) {
                                            fs6Var4.d = "";
                                        } else {
                                            str = new String(bArr3, f, i72, oie.a);
                                            fs6Var4.d = str;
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
                                    fs6Var7 = fs6Var4;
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
                                    fs6Var3 = fs6Var;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i17 | i51;
                                    Object x = roeVar.x(q, obj7);
                                    fs6Var7 = fs6Var;
                                    int k2 = ahf.k(x, roeVar.v(q), bArr, i44, i2, fs6Var7);
                                    unsafe6.putObject(obj, roeVar.s(q) & 1048575, x);
                                    roeVar.i(q, obj);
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
                                fs6Var5 = fs6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 2) {
                                    fs6 fs6Var8 = fs6Var5;
                                    bArr3 = bArr4;
                                    fs6Var3 = fs6Var8;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = ahf.a(bArr4, i18, fs6Var5);
                                    unsafe4.putObject(obj4, j2, fs6Var5.d);
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    fs6Var7 = fs6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 12:
                                bArr4 = bArr;
                                fs6Var5 = fs6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    fs6 fs6Var82 = fs6Var5;
                                    bArr3 = bArr4;
                                    fs6Var3 = fs6Var82;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    a = ahf.f(bArr4, i18, fs6Var5);
                                    int i73 = fs6Var5.b;
                                    f6e u = roeVar.u(q);
                                    if ((i49 & TLObject.FLAG_31) == 0 || u == null || u.a(i73)) {
                                        i19 = i17 | i51;
                                        unsafe4.putInt(obj4, j2, i73);
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i19;
                                        bArr6 = bArr4;
                                        fs6Var7 = fs6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    } else {
                                        jhe jheVar = (jhe) obj4;
                                        ote oteVar3 = jheVar.zzc;
                                        if (oteVar3 == oteVar2) {
                                            oteVar3 = ote.b();
                                            jheVar.zzc = oteVar3;
                                        }
                                        oteVar3.c(i41, Long.valueOf(i73));
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i17;
                                        bArr6 = bArr4;
                                        fs6Var7 = fs6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    }
                                }
                            case 15:
                                bArr4 = bArr;
                                fs6Var5 = fs6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    fs6 fs6Var822 = fs6Var5;
                                    bArr3 = bArr4;
                                    fs6Var3 = fs6Var822;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = ahf.f(bArr4, i18, fs6Var5);
                                    int i74 = fs6Var5.b;
                                    unsafe4.putInt(obj4, j2, (i74 >>> 1) ^ (-(i74 & 1)));
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    fs6Var7 = fs6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 16:
                                if (i11 != 0) {
                                    bArr3 = bArr;
                                    fs6Var3 = fs6Var;
                                    obj5 = obj5;
                                    unsafe = unsafe5;
                                    i14 = i41;
                                    i15 = i45;
                                    i13 = i44;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 |= i51;
                                    int i75 = ahf.i(bArr, i44, fs6Var);
                                    long j3 = fs6Var.a;
                                    unsafe5.putLong(obj5, j2, (-(j3 & 1)) ^ (j3 >>> 1));
                                    i35 = i2;
                                    bArr6 = bArr;
                                    fs6Var7 = fs6Var;
                                    i38 = q;
                                    i36 = i75;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            default:
                                if (i11 != 3) {
                                    bArr3 = bArr;
                                    fs6Var3 = fs6Var;
                                    unsafe = unsafe5;
                                    i13 = i44;
                                    i14 = i41;
                                    i15 = i45;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    oteVar = oteVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    fs6Var2 = fs6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    Object x2 = roeVar.x(q, obj5);
                                    int j4 = ahf.j(x2, roeVar.v(q), bArr, i44, i2, (i45 << 3) | 4, fs6Var);
                                    bArr4 = bArr;
                                    fs6Var5 = fs6Var;
                                    unsafe6.putObject(obj5, roeVar.s(q) & 1048575, x2);
                                    roeVar.i(q, obj5);
                                    i35 = i2;
                                    i40 |= i51;
                                    i36 = j4;
                                    bArr6 = bArr4;
                                    fs6Var7 = fs6Var5;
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
                                        case ov7.n0 /* 51 */:
                                            bArr2 = bArr;
                                            fs6Var2 = fs6Var;
                                            oteVar = oteVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(ahf.l(i24, bArr2))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                    i4 = i3;
                                                    i9 = i36;
                                                    i38 = i25;
                                                    i10 = i26;
                                                    break;
                                                } else {
                                                    roeVar = this;
                                                    i35 = i2;
                                                    obj5 = obj2;
                                                    bArr6 = bArr2;
                                                    fs6Var7 = fs6Var2;
                                                    i37 = i8;
                                                    i38 = i25;
                                                    i41 = i26;
                                                    break;
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                        case ov7.o0 /* 52 */:
                                            bArr2 = bArr;
                                            fs6Var2 = fs6Var;
                                            oteVar = oteVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(ahf.b(bArr2, i24))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.p0 /* 53 */:
                                        case ov7.q0 /* 54 */:
                                            bArr2 = bArr;
                                            fs6Var2 = fs6Var;
                                            oteVar = oteVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = ahf.i(bArr2, i24, fs6Var2);
                                                unsafe.putObject(obj2, j2, Long.valueOf(fs6Var2.a));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.r0 /* 55 */:
                                        case ov7.y0 /* 62 */:
                                            bArr2 = bArr;
                                            fs6Var2 = fs6Var;
                                            oteVar = oteVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = ahf.f(bArr2, i24, fs6Var2);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(fs6Var2.b));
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
                                            fs6Var2 = fs6Var;
                                            oteVar = oteVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Long.valueOf(ahf.l(i24, bArr2)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.t0 /* 57 */:
                                        case 64:
                                            bArr2 = bArr;
                                            fs6Var2 = fs6Var;
                                            oteVar = oteVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Integer.valueOf(ahf.b(bArr2, i24)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.u0 /* 58 */:
                                            bArr2 = bArr;
                                            fs6Var2 = fs6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 0) {
                                                i27 = ahf.i(bArr2, i24, fs6Var2);
                                                oteVar = oteVar2;
                                                i26 = i41;
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(fs6Var2.a != 0));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            oteVar = oteVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.v0 /* 59 */:
                                            bArr2 = bArr;
                                            fs6Var2 = fs6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 2) {
                                                int f7 = ahf.f(bArr2, i24, fs6Var2);
                                                int i76 = fs6Var2.b;
                                                if (i76 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    int i77 = f7 + i76;
                                                    if ((i49 & TLObject.FLAG_29) != 0 && !ive.d(f7, i77, bArr2)) {
                                                        oad.i("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr2, f7, i76, oie.a));
                                                    f7 = i77;
                                                }
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = f7;
                                                oteVar = oteVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            }
                                            oteVar = oteVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.w0 /* 60 */:
                                            i8 = i23;
                                            if (i48 == 2) {
                                                Object y = roeVar.y(i8, q, obj2);
                                                i24 = i22;
                                                int k3 = ahf.k(y, roeVar.v(q), bArr, i24, i2, fs6Var);
                                                unsafe6.putObject(obj2, roeVar.s(q) & 1048575, y);
                                                tue.h(obj2, iArr[r9] & 1048575, i8);
                                                bArr2 = bArr;
                                                fs6Var2 = fs6Var;
                                                i36 = k3;
                                                i25 = q;
                                                oteVar = oteVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                fs6Var2 = fs6Var;
                                                oteVar = oteVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        case ov7.x0 /* 61 */:
                                            bArr5 = bArr;
                                            fs6Var6 = fs6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 2) {
                                                a2 = ahf.a(bArr5, i28, fs6Var6);
                                                unsafe.putObject(obj2, j2, fs6Var6.d);
                                                unsafe.putInt(obj2, j5, i8);
                                                fs6Var2 = fs6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                oteVar = oteVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            fs6Var2 = fs6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            oteVar = oteVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.z0 /* 63 */:
                                            bArr5 = bArr;
                                            fs6Var6 = fs6Var;
                                            oteVar = oteVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                a2 = ahf.f(bArr5, i28, fs6Var6);
                                                int i78 = fs6Var6.b;
                                                f6e u2 = roeVar.u(q);
                                                if (u2 == null || u2.a(i78)) {
                                                    oteVar2 = oteVar;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(i78));
                                                    unsafe.putInt(obj2, j5, i8);
                                                } else {
                                                    jhe jheVar2 = (jhe) obj2;
                                                    ote oteVar4 = jheVar2.zzc;
                                                    oteVar2 = oteVar;
                                                    if (oteVar4 == oteVar2) {
                                                        oteVar4 = ote.b();
                                                        jheVar2.zzc = oteVar4;
                                                    }
                                                    oteVar4.c(i41, Long.valueOf(i78));
                                                }
                                                fs6Var2 = fs6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                oteVar = oteVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            fs6Var2 = fs6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.C0 /* 66 */:
                                            bArr5 = bArr;
                                            fs6Var6 = fs6Var;
                                            oteVar = oteVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = ahf.f(bArr5, i28, fs6Var6);
                                                int i79 = fs6Var6.b;
                                                unsafe.putObject(obj2, j2, Integer.valueOf((i79 >>> 1) ^ (-(i79 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                fs6Var2 = fs6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            fs6Var2 = fs6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.D0 /* 67 */:
                                            bArr5 = bArr;
                                            fs6Var6 = fs6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = ahf.i(bArr5, i28, fs6Var6);
                                                oteVar = oteVar2;
                                                long j6 = fs6Var6.a;
                                                unsafe.putObject(obj2, j2, Long.valueOf((j6 >>> 1) ^ (-(j6 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                fs6Var2 = fs6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            fs6Var2 = fs6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            oteVar = oteVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ov7.E0 /* 68 */:
                                            if (i48 == 3) {
                                                i8 = i23;
                                                Object y2 = roeVar.y(i8, q, obj2);
                                                int j7 = ahf.j(y2, roeVar.v(q), bArr, i22, i2, (i41 & (-8)) | 4, fs6Var);
                                                unsafe6.putObject(obj2, roeVar.s(q) & 1048575, y2);
                                                tue.h(obj2, iArr[r9] & 1048575, i8);
                                                i36 = j7;
                                                bArr2 = bArr;
                                                fs6Var2 = fs6Var;
                                                oteVar = oteVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                i8 = i23;
                                                bArr2 = bArr;
                                                fs6Var2 = fs6Var;
                                                i25 = q;
                                                oteVar = oteVar2;
                                                i24 = i22;
                                                i26 = i41;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        default:
                                            bArr2 = bArr;
                                            fs6Var2 = fs6Var;
                                            oteVar = oteVar2;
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
                                        Object w = roeVar.w(q);
                                        Object object = unsafe.getObject(obj, j2);
                                        if (!((xme) object).a) {
                                            xme xmeVar2 = xme.b;
                                            if (xmeVar2.isEmpty()) {
                                                xmeVar = new xme();
                                            } else {
                                                xme xmeVar3 = new xme(xmeVar2);
                                                xmeVar3.a = true;
                                                xmeVar = xmeVar3;
                                            }
                                            qrd.a(xmeVar, object);
                                            unsafe.putObject(obj, j2, xmeVar);
                                        }
                                        w.getClass();
                                        gfc.e();
                                        return 0;
                                    }
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i4 = i3;
                                    fs6Var2 = fs6Var;
                                    i9 = i22;
                                }
                            } else {
                                iArr = iArr2;
                                long j8 = i49;
                                hie hieVar2 = (hie) unsafe.getObject(obj8, j2);
                                if (!((j7e) hieVar2).a) {
                                    hieVar2 = hieVar2.zzd(hieVar2.size() << 1);
                                    unsafe.putObject(obj8, j2, hieVar2);
                                }
                                hie hieVar3 = hieVar2;
                                switch (r) {
                                    case 18:
                                    case 35:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            gfc.e();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            gfc.e();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                            obj2 = obj;
                                            bArr2 = bArr;
                                            i4 = i3;
                                            fs6Var2 = fs6Var;
                                            i9 = i36;
                                            break;
                                        } else {
                                            obj5 = obj;
                                            bArr6 = bArr;
                                            i35 = i2;
                                            fs6Var7 = fs6Var;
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
                                            gfc.e();
                                            return 0;
                                        }
                                        if (i48 == 5) {
                                            gfc.e();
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
                                            gfc.e();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            gfc.e();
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
                                            d = ahf.d(bArr, i30, hieVar3, fs6Var);
                                            i41 = i31;
                                            i36 = d;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                i41 = i31;
                                                i29 = i30;
                                                i36 = ahf.h(i31, bArr, i30, i2, hieVar3, fs6Var);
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
                                            gfc.e();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            gfc.e();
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
                                            ohe oheVar = (ohe) hieVar3;
                                            f3 = ahf.f(bArr, i30, fs6Var);
                                            int i80 = fs6Var.b;
                                            int i81 = f3 + i80;
                                            if (i81 > bArr.length) {
                                                oad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            int i82 = (i80 / 4) + oheVar.c;
                                            int length2 = oheVar.b.length;
                                            if (i82 > length2) {
                                                if (length2 != 0) {
                                                    while (length2 < i82) {
                                                        length2 = Math.max(((length2 * 3) / 2) + 1, 10);
                                                    }
                                                    oheVar.b = Arrays.copyOf(oheVar.b, length2);
                                                } else {
                                                    oheVar.b = new int[Math.max(i82, 10)];
                                                }
                                            }
                                            while (f3 < i81) {
                                                oheVar.j(ahf.b(bArr, f3));
                                                f3 += 4;
                                            }
                                            if (f3 != i81) {
                                                oad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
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
                                                ohe oheVar2 = (ohe) hieVar3;
                                                oheVar2.j(ahf.b(bArr, i30));
                                                while (d < i2) {
                                                    int f8 = ahf.f(bArr, d, fs6Var);
                                                    if (i31 == fs6Var.b) {
                                                        oheVar2.j(ahf.b(bArr, f8));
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
                                            gfc.e();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            gfc.e();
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
                                                f4 = ahf.f(bArr, i30, fs6Var);
                                                int i83 = fs6Var.b;
                                                if (i83 < 0) {
                                                    oad.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i83 == 0) {
                                                    hieVar3.add("");
                                                } else {
                                                    hieVar3.add(new String(bArr, f4, i83, oie.a));
                                                    f4 += i83;
                                                }
                                                while (f4 < i2) {
                                                    int f9 = ahf.f(bArr, f4, fs6Var);
                                                    if (i31 == fs6Var.b) {
                                                        f4 = ahf.f(bArr, f9, fs6Var);
                                                        int i84 = fs6Var.b;
                                                        if (i84 < 0) {
                                                            oad.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i84 == 0) {
                                                            hieVar3.add("");
                                                        } else {
                                                            hieVar3.add(new String(bArr, f4, i84, oie.a));
                                                            f4 += i84;
                                                        }
                                                    }
                                                }
                                            } else {
                                                f4 = ahf.f(bArr, i30, fs6Var);
                                                int i85 = fs6Var.b;
                                                if (i85 < 0) {
                                                    oad.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i85 == 0) {
                                                    hieVar3.add("");
                                                } else {
                                                    int i86 = f4 + i85;
                                                    if (!ive.d(f4, i86, bArr)) {
                                                        oad.i("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    hieVar3.add(new String(bArr, f4, i85, oie.a));
                                                    f4 = i86;
                                                }
                                                while (f4 < i2) {
                                                    int f10 = ahf.f(bArr, f4, fs6Var);
                                                    if (i31 == fs6Var.b) {
                                                        f4 = ahf.f(bArr, f10, fs6Var);
                                                        int i87 = fs6Var.b;
                                                        if (i87 < 0) {
                                                            oad.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i87 == 0) {
                                                            hieVar3.add("");
                                                        } else {
                                                            int i88 = f4 + i87;
                                                            if (!ive.d(f4, i88, bArr)) {
                                                                oad.i("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            hieVar3.add(new String(bArr, f4, i87, oie.a));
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
                                            int c = ahf.c(roeVar.v(q), i41, bArr, i30, i2, hieVar3, fs6Var);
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
                                            f3 = ahf.f(bArr, i30, fs6Var);
                                            int i89 = fs6Var.b;
                                            if (i89 < 0) {
                                                oad.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i89 > bArr.length - f3) {
                                                oad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            if (i89 == 0) {
                                                hieVar3.add(gae.c);
                                            } else {
                                                hieVar3.add(gae.l(f3, i89, bArr));
                                                f3 += i89;
                                            }
                                            while (f3 < i2) {
                                                int f11 = ahf.f(bArr, f3, fs6Var);
                                                if (i41 == fs6Var.b) {
                                                    f3 = ahf.f(bArr, f11, fs6Var);
                                                    int i90 = fs6Var.b;
                                                    if (i90 < 0) {
                                                        oad.i("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i90 > bArr.length - f3) {
                                                        oad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        return 0;
                                                    }
                                                    if (i90 == 0) {
                                                        hieVar3.add(gae.c);
                                                    } else {
                                                        hieVar3.add(gae.l(f3, i90, bArr));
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
                                    case ov7.S /* 30 */:
                                    case 44:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            h = ahf.d(bArr, i29, hieVar3, fs6Var);
                                            i30 = i29;
                                            i32 = i41;
                                            hieVar = hieVar3;
                                        } else {
                                            if (i48 == 0) {
                                                h = ahf.h(i41, bArr, i29, i2, hieVar3, fs6Var);
                                                i30 = i29;
                                                hieVar = hieVar3;
                                                i32 = i41;
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        f6e u3 = roeVar.u(q);
                                        ild ildVar = vqe.a;
                                        if (u3 != null) {
                                            int size = hieVar.size();
                                            ote oteVar5 = null;
                                            i33 = h;
                                            i23 = i45;
                                            int i91 = 0;
                                            int i92 = 0;
                                            while (i91 < size) {
                                                ote oteVar6 = oteVar5;
                                                Integer num = (Integer) hieVar.get(i91);
                                                int intValue = num.intValue();
                                                if (u3.a(intValue)) {
                                                    if (i91 != i92) {
                                                        hieVar.set(i92, num);
                                                    }
                                                    i92++;
                                                    f6eVar = u3;
                                                    oteVar5 = oteVar6;
                                                    i34 = i91;
                                                } else {
                                                    if (oteVar6 == null) {
                                                        roeVar.i.getClass();
                                                        jhe jheVar3 = (jhe) obj;
                                                        f6eVar = u3;
                                                        ote oteVar7 = jheVar3.zzc;
                                                        if (oteVar7 == oteVar2) {
                                                            oteVar7 = ote.b();
                                                            jheVar3.zzc = oteVar7;
                                                        }
                                                        oteVar5 = oteVar7;
                                                    } else {
                                                        f6eVar = u3;
                                                        oteVar5 = oteVar6;
                                                    }
                                                    i34 = i91;
                                                    oteVar5.c(i23 << 3, Long.valueOf(intValue));
                                                }
                                                i91 = i34 + 1;
                                                u3 = f6eVar;
                                            }
                                            if (i92 != size) {
                                                hieVar.subList(i92, size).clear();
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
                                            ohe oheVar3 = (ohe) hieVar3;
                                            i36 = ahf.f(bArr, i29, fs6Var);
                                            int i93 = fs6Var.b + i36;
                                            while (i36 < i93) {
                                                int f12 = ahf.f(bArr, i36, fs6Var);
                                                int i94 = fs6Var.b;
                                                oheVar3.j((i94 >>> 1) ^ (-(i94 & 1)));
                                                i36 = f12;
                                            }
                                            if (i36 != i93) {
                                                oad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                ohe oheVar4 = (ohe) hieVar3;
                                                i36 = ahf.f(bArr, i29, fs6Var);
                                                int i95 = fs6Var.b;
                                                oheVar4.j((i95 >>> 1) ^ (-(i95 & 1)));
                                                while (i36 < i2) {
                                                    int f13 = ahf.f(bArr, i36, fs6Var);
                                                    if (i41 == fs6Var.b) {
                                                        i36 = ahf.f(bArr, f13, fs6Var);
                                                        int i96 = fs6Var.b;
                                                        oheVar4.j((i96 >>> 1) ^ (-(i96 & 1)));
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
                                            gfc.e();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            gfc.e();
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
                                            hqe v = roeVar.v(q);
                                            jhe zze = v.zze();
                                            int i98 = i44;
                                            i41 = i41;
                                            int j9 = ahf.j(zze, v, bArr, i98, i2, i97, fs6Var);
                                            int i99 = i97;
                                            fs6 fs6Var9 = fs6Var;
                                            v.zzf(zze);
                                            fs6Var9.d = zze;
                                            hieVar3.add(zze);
                                            while (true) {
                                                if (j9 < i2) {
                                                    int i100 = i98;
                                                    int f14 = ahf.f(bArr, j9, fs6Var9);
                                                    if (i41 == fs6Var9.b) {
                                                        int i101 = i99;
                                                        jhe zze2 = v.zze();
                                                        j9 = ahf.j(zze2, v, bArr, f14, i2, i101, fs6Var);
                                                        i99 = i101;
                                                        fs6Var9 = fs6Var;
                                                        v.zzf(zze2);
                                                        fs6Var9.d = zze2;
                                                        hieVar3.add(zze2);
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
                            hie hieVar4 = (hie) unsafe.getObject(obj5, j2);
                            if (!((j7e) hieVar4).a) {
                                int size2 = hieVar4.size();
                                hieVar4 = hieVar4.zzd(size2 == 0 ? 10 : size2 << 1);
                                unsafe.putObject(obj5, j2, hieVar4);
                            }
                            bArr6 = bArr;
                            i35 = i2;
                            i36 = ahf.c(roeVar.v(q), i41, bArr6, i44, i35, hieVar4, fs6Var);
                            fs6Var7 = fs6Var;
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
                            fs6Var2 = fs6Var;
                            i9 = i22;
                        }
                        i38 = q;
                        oteVar = oteVar2;
                        i10 = i41;
                        i8 = i23;
                    }
                }
                if (i10 != i4 || i4 == 0) {
                    jhe jheVar4 = (jhe) obj2;
                    ote oteVar8 = jheVar4.zzc;
                    if (oteVar8 == oteVar) {
                        oteVar8 = ote.b();
                        jheVar4.zzc = oteVar8;
                    }
                    roeVar = this;
                    fs6Var7 = fs6Var;
                    i41 = i10;
                    i36 = ahf.e(i10, bArr2, i9, i2, oteVar8, fs6Var2);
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

    public final f6e u(int i) {
        return (f6e) this.b[((i / 3) << 1) + 1];
    }

    public final hqe v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        hqe hqeVar = (hqe) objArr[i2];
        if (hqeVar != null) {
            return hqeVar;
        }
        hqe a = ppe.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        hqe v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        jhe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        hqe v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        jhe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override // hqe
    public final jhe zze() {
        return (jhe) ((jhe) this.e).d(4);
    }

    @Override // hqe
    public final void zzf(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof jhe) {
            jhe jheVar = (jhe) obj;
            jheVar.l();
            jheVar.zza = 0;
            jheVar.j();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                ote oteVar = ((jhe) obj).zzc;
                if (oteVar.e) {
                    oteVar.e = false;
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
                        case ov7.S /* 30 */:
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
                            j7e j7eVar = (j7e) ((hie) tue.g(obj, j2));
                            if (!j7eVar.a) {
                                break;
                            } else {
                                j7eVar.a = false;
                                break;
                            }
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object == null) {
                                break;
                            } else {
                                ((xme) object).a = false;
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

    @Override // hqe
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!m(obj)) {
            ei6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                vqe.o(obj, obj2);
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
                        bkc bkcVar = tue.c;
                        bkcVar.v(obj3, j2, bkcVar.k(obj2, j2));
                        i(i, obj3);
                        continue;
                    }
                case 1:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        bkc bkcVar2 = tue.c;
                        bkcVar2.w(obj3, j2, bkcVar2.p(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.h(obj3, j2, tue.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.h(obj3, j2, tue.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        bkc bkcVar3 = tue.c;
                        bkcVar3.s(obj3, j2, bkcVar3.x(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.i(obj3, j2, tue.g(obj2, j2));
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
                        tue.i(obj3, j2, tue.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.h(obj3, j2, tue.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.h(obj3, j2, tue.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.h(obj3, j2, tue.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        tue.h(obj3, j2, tue.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (k(i, obj2)) {
                        obj3 = obj;
                        tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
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
                case ov7.S /* 30 */:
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
                    hie hieVar = (hie) tue.g(obj, j2);
                    hie hieVar2 = (hie) tue.g(obj2, j2);
                    int size = hieVar.size();
                    int size2 = hieVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((j7e) hieVar).a) {
                            hieVar = hieVar.zzd(size2 + size);
                        }
                        hieVar.addAll(hieVar2);
                    }
                    if (size > 0) {
                        hieVar2 = hieVar;
                    }
                    tue.i(obj, j2, hieVar2);
                    break;
                case 50:
                    ild ildVar = vqe.a;
                    tue.i(obj, j2, qrd.a(tue.g(obj, j2), tue.g(obj2, j2)));
                    break;
                case ov7.n0 /* 51 */:
                case ov7.o0 /* 52 */:
                case ov7.p0 /* 53 */:
                case ov7.q0 /* 54 */:
                case ov7.r0 /* 55 */:
                case 56:
                case ov7.t0 /* 57 */:
                case ov7.u0 /* 58 */:
                case ov7.v0 /* 59 */:
                    if (n(i3, i, obj2)) {
                        tue.i(obj, j2, tue.g(obj2, j2));
                        tue.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case ov7.w0 /* 60 */:
                    h(i, obj, obj2);
                    break;
                case ov7.x0 /* 61 */:
                case ov7.y0 /* 62 */:
                case ov7.z0 /* 63 */:
                case 64:
                case 65:
                case ov7.C0 /* 66 */:
                case ov7.D0 /* 67 */:
                    if (n(i3, i, obj2)) {
                        tue.i(obj, j2, tue.g(obj2, j2));
                        tue.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case ov7.E0 /* 68 */:
                    h(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }
}

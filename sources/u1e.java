// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class u1e implements e5e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final ftd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final w2e k;
    public final cxd l;
    public final s8e m;
    public final g0e n;

    static {
        Unsafe unsafe;
        Logger logger = dae.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public u1e(int[] iArr, Object[] objArr, int i, int i2, int i3, ftd ftdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, w2e w2eVar, cxd cxdVar, s8e s8eVar, tpd tpdVar, g0e g0eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = w2eVar;
        this.l = cxdVar;
        this.m = s8eVar;
        this.f = ftdVar;
        this.n = g0eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) dae.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) dae.l(j, obj)).longValue();
    }

    public static int k(e5e e5eVar, int i, byte[] bArr, int i2, int i3, wud wudVar, dld dldVar) {
        int m = m(e5eVar, bArr, i2, i3, dldVar);
        while (true) {
            wudVar.add(dldVar.c);
            if (m >= i3) {
                break;
            }
            int d = daf.d(bArr, m, dldVar);
            if (i != dldVar.a) {
                break;
            }
            m = m(e5eVar, bArr, d, i3, dldVar);
        }
        return m;
    }

    public static int l(e5e e5eVar, byte[] bArr, int i, int i2, int i3, dld dldVar) {
        u1e u1eVar = (u1e) e5eVar;
        Object a = u1eVar.a();
        int j = u1eVar.j(a, bArr, i, i2, i3, dldVar);
        u1eVar.b(a);
        dldVar.c = a;
        return j;
    }

    public static int m(e5e e5eVar, byte[] bArr, int i, int i2, dld dldVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = daf.c(i4, bArr, i3, dldVar);
            i4 = dldVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw fvd.a();
        }
        Object a = e5eVar.a();
        int i6 = i5 + i4;
        e5eVar.c(a, bArr, i5, i6, dldVar);
        e5eVar.b(a);
        dldVar.c = a;
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a7 A[EDGE_INSN: B:59:0x01a7->B:60:0x01a7 BREAK  A[LOOP:0: B:18:0x0049->B:29:0x019d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static u1e n(o4e o4eVar, w2e w2eVar, cxd cxdVar, s8e s8eVar, tpd tpdVar, g0e g0eVar) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        yrd yrdVar;
        int i4;
        int i5;
        Field b;
        int i6;
        int i7;
        Object obj;
        int i8;
        Field b2;
        Field b3;
        if (!(o4eVar instanceof o4e)) {
            kic.d();
            return null;
        }
        p4e p4eVar = o4eVar.b;
        int i9 = 1;
        boolean z = (p4eVar.d & 1) != 1;
        if (p4eVar.e == 0) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            int i10 = p4eVar.g;
            int i11 = p4eVar.h;
            i = p4eVar.k;
            i2 = i10;
            i3 = i11;
        }
        int[] iArr2 = new int[i << 2];
        Object[] objArr = new Object[i << 1];
        int i12 = p4eVar.i;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int i13 = p4eVar.l;
        int[] iArr4 = i13 > 0 ? new int[i13] : null;
        boolean a = p4eVar.a();
        Class cls = p4eVar.c;
        Object[] objArr2 = p4eVar.b;
        if (a) {
            int i14 = p4eVar.s;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= p4eVar.j || i15 >= ((i14 - i2) << 2)) {
                    int i18 = i9;
                    int i19 = p4eVar.u;
                    yrd yrdVar2 = yrd.s;
                    if (i19 <= yrdVar2.a) {
                        iArr = iArr2;
                        yrdVar = yrdVar2;
                        Field field = p4eVar.x;
                        ffc ffcVar = dae.d;
                        int objectFieldOffset = (int) ffcVar.a.objectFieldOffset(field);
                        if ((p4eVar.d & 1) == i18 && p4eVar.u <= yrd.d.a) {
                            int i20 = (p4eVar.w / 32) + (p4eVar.f << 1);
                            Object obj2 = objArr2[i20];
                            if (obj2 instanceof Field) {
                                b = (Field) obj2;
                            } else {
                                b = p4e.b(cls, (String) obj2);
                                objArr2[i20] = b;
                            }
                            i5 = (int) ffcVar.a.objectFieldOffset(b);
                            i6 = p4eVar.w % 32;
                            i4 = objectFieldOffset;
                            iArr[i15] = p4eVar.s;
                            int i21 = i15 + 1;
                            int i22 = i5;
                            int i23 = p4eVar.t;
                            int i24 = i4;
                            int i25 = ((i23 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i23 & 256) == 0 ? TLObject.FLAG_28 : 0);
                            i7 = p4eVar.u;
                            iArr[i21] = i25 | (i7 << 20) | i24;
                            iArr[i15 + 2] = (i6 << 20) | i22;
                            obj = p4eVar.A;
                            if (obj == null) {
                                int i26 = (i15 / 4) << 1;
                                objArr[i26] = obj;
                                Object obj3 = p4eVar.y;
                                if (obj3 != null) {
                                    objArr[i26 + 1] = obj3;
                                } else {
                                    Object obj4 = p4eVar.z;
                                    if (obj4 != null) {
                                        objArr[i26 + 1] = obj4;
                                    }
                                }
                                i8 = 1;
                            } else {
                                Object obj5 = p4eVar.y;
                                if (obj5 != null) {
                                    i8 = 1;
                                    objArr[((i15 / 4) << 1) + 1] = obj5;
                                } else {
                                    i8 = 1;
                                    Object obj6 = p4eVar.z;
                                    if (obj6 != null) {
                                        objArr[((i15 / 4) << 1) + 1] = obj6;
                                    }
                                }
                            }
                            if (i7 != yrdVar.ordinal()) {
                                iArr3[i16] = i15;
                                i16++;
                            } else if (i7 >= 18 && i7 <= 49) {
                                iArr4[i17] = iArr[i21] & 1048575;
                                i17++;
                            }
                            if (p4eVar.a()) {
                                break;
                            }
                            i14 = p4eVar.s;
                        } else {
                            i4 = objectFieldOffset;
                            i5 = 0;
                        }
                    } else {
                        int i27 = p4eVar.v << 1;
                        Object obj7 = objArr2[i27];
                        if (obj7 instanceof Field) {
                            b2 = (Field) obj7;
                        } else {
                            b2 = p4e.b(cls, (String) obj7);
                            objArr2[i27] = b2;
                        }
                        ffc ffcVar2 = dae.d;
                        iArr = iArr2;
                        yrdVar = yrdVar2;
                        int objectFieldOffset2 = (int) ffcVar2.a.objectFieldOffset(b2);
                        int i28 = (p4eVar.v << 1) + 1;
                        Object obj8 = objArr2[i28];
                        if (obj8 instanceof Field) {
                            b3 = (Field) obj8;
                        } else {
                            b3 = p4e.b(cls, (String) obj8);
                            objArr2[i28] = b3;
                        }
                        i5 = (int) ffcVar2.a.objectFieldOffset(b3);
                        i4 = objectFieldOffset2;
                    }
                    i6 = 0;
                    iArr[i15] = p4eVar.s;
                    int i212 = i15 + 1;
                    int i222 = i5;
                    int i232 = p4eVar.t;
                    int i242 = i4;
                    int i252 = ((i232 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i232 & 256) == 0 ? TLObject.FLAG_28 : 0);
                    i7 = p4eVar.u;
                    iArr[i212] = i252 | (i7 << 20) | i242;
                    iArr[i15 + 2] = (i6 << 20) | i222;
                    obj = p4eVar.A;
                    if (obj == null) {
                    }
                    if (i7 != yrdVar.ordinal()) {
                    }
                    if (p4eVar.a()) {
                    }
                } else {
                    i8 = i9;
                    for (int i29 = 0; i29 < 4; i29++) {
                        iArr2[i15 + i29] = -1;
                    }
                    iArr = iArr2;
                }
                i15 += 4;
                i9 = i8;
                iArr2 = iArr;
            }
        } else {
            iArr = iArr2;
        }
        return new u1e(iArr, objArr, i2, i3, p4eVar.j, o4eVar.a, z, p4eVar.m, iArr3, iArr4, w2eVar, cxdVar, s8eVar, tpdVar, g0eVar);
    }

    @Override // e5e
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override // e5e
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = dae.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((tzd) l).a = false;
                    dae.d(v, obj, l);
                }
            }
        }
        int[] iArr2 = this.j;
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                this.l.a(i2, obj);
            }
        }
        this.m.getClass();
        ((ftd) obj).zzjp.d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    @Override // e5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, dld dldVar) {
        int i3;
        int i4;
        m8e m8eVar;
        int e;
        long j;
        Object obj2;
        Unsafe unsafe;
        Object obj3;
        int i5;
        Unsafe unsafe2;
        Object obj4;
        Object a;
        int h;
        u1e u1eVar = this;
        byte[] bArr2 = bArr;
        int i6 = i2;
        dld dldVar2 = dldVar;
        if (!u1eVar.g) {
            j(obj, bArr, i, i6, 0, dldVar);
            return;
        }
        int i7 = i;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = bArr2[i7];
            if (i9 < 0) {
                i8 = daf.c(i9, bArr2, i8, dldVar2);
                i9 = dldVar2.a;
            }
            int i10 = i9;
            int i11 = i8;
            int i12 = i10 >>> 3;
            int i13 = i10 & 7;
            int w = u1eVar.w(i12);
            if (w >= 0) {
                int i14 = u1eVar.a[w + 1];
                int i15 = (267386880 & i14) >>> 20;
                long j2 = 1048575 & i14;
                Unsafe unsafe3 = o;
                if (i15 <= 17) {
                    switch (i15) {
                        case 0:
                            if (i13 != 1) {
                                break;
                            } else {
                                dae.d.m(obj, j2, Double.longBitsToDouble(daf.h(i11, bArr2)));
                                i7 = i11 + 8;
                                break;
                            }
                        case 1:
                            if (i13 != 5) {
                                break;
                            } else {
                                dae.d.n(obj, j2, Float.intBitsToFloat(daf.f(i11, bArr2)));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = daf.e(bArr2, i11, dldVar2);
                                j = dldVar2.b;
                                obj2 = obj;
                                unsafe3 = unsafe3;
                                unsafe3.putLong(obj2, j2, j);
                                i7 = e;
                                break;
                            }
                        case 4:
                        case 11:
                            unsafe = unsafe3;
                            obj3 = obj;
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = daf.d(bArr2, i11, dldVar2);
                                unsafe.putInt(obj3, j2, dldVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i13 != 1) {
                                break;
                            } else {
                                unsafe3.putLong(obj, j2, daf.h(i11, bArr2));
                                i5 = i11 + 8;
                                i7 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 != 5) {
                                break;
                            } else {
                                unsafe3.putInt(obj, j2, daf.f(i11, bArr2));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = daf.e(bArr2, i11, dldVar2);
                                dae.d.o(obj, j2, dldVar2.b != 0);
                                i7 = i5;
                                break;
                            }
                        case 8:
                            unsafe2 = unsafe3;
                            obj4 = obj;
                            if (i13 != 2) {
                                break;
                            } else {
                                if ((i14 & TLObject.FLAG_29) == 0) {
                                    i5 = daf.d(bArr2, i11, dldVar2);
                                    int i16 = dldVar2.a;
                                    if (i16 == 0) {
                                        dldVar2.c = "";
                                    } else {
                                        dldVar2.c = new String(bArr2, i5, i16, otd.a);
                                        i5 += i16;
                                    }
                                } else {
                                    i5 = daf.g(bArr2, i11, dldVar2);
                                }
                                a = dldVar2.c;
                                unsafe2.putObject(obj4, j2, a);
                                i7 = i5;
                                break;
                            }
                        case 9:
                            unsafe2 = unsafe3;
                            obj4 = obj;
                            if (i13 != 2) {
                                break;
                            } else {
                                i5 = m(u1eVar.s(w), bArr2, i11, i6, dldVar2);
                                Object object = unsafe2.getObject(obj4, j2);
                                Object obj5 = dldVar2.c;
                                if (object == null) {
                                    unsafe2.putObject(obj4, j2, obj5);
                                    i7 = i5;
                                    break;
                                } else {
                                    a = otd.a(object, obj5);
                                    unsafe2.putObject(obj4, j2, a);
                                    i7 = i5;
                                }
                            }
                        case 10:
                            unsafe2 = unsafe3;
                            obj4 = obj;
                            if (i13 != 2) {
                                break;
                            } else {
                                i5 = daf.i(bArr2, i11, dldVar2);
                                a = dldVar2.c;
                                unsafe2.putObject(obj4, j2, a);
                                i7 = i5;
                                break;
                            }
                        case 12:
                            unsafe = unsafe3;
                            obj3 = obj;
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = daf.d(bArr2, i11, dldVar2);
                                unsafe.putInt(obj3, j2, dldVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 15:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = daf.d(bArr2, i11, dldVar2);
                                int i17 = dldVar2.a;
                                unsafe3.putInt(obj, j2, (i17 >>> 1) ^ (-(i17 & 1)));
                                i7 = i5;
                                break;
                            }
                        case 16:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = daf.e(bArr2, i11, dldVar2);
                                long j3 = dldVar2.b;
                                j = (-(j3 & 1)) ^ (j3 >>> 1);
                                obj2 = obj;
                                unsafe3.putLong(obj2, j2, j);
                                i7 = e;
                                break;
                            }
                    }
                } else if (i15 != 27) {
                    i10 = i10;
                    if (i15 <= 49) {
                        h = u1eVar.i(obj, bArr, i11, i2, i10, i12, i13, w, i14, i15, j2, dldVar);
                        if (h != i11) {
                            bArr2 = bArr;
                            i6 = i2;
                            dldVar2 = dldVar;
                            i7 = h;
                        } else {
                            i4 = h;
                            ftd ftdVar = (ftd) obj;
                            m8eVar = ftdVar.zzjp;
                            if (m8eVar == m8e.e) {
                                m8eVar = m8e.b();
                                ftdVar.zzjp = m8eVar;
                            }
                            bArr2 = bArr;
                            dldVar2 = dldVar;
                            i7 = daf.b(i10, bArr, i4, i2, m8eVar, dldVar);
                            i6 = i2;
                            u1eVar = this;
                        }
                    } else {
                        i3 = i11;
                        if (i15 != 50) {
                            h = u1eVar.h(obj, bArr, i3, i2, i10, i12, i13, i14, i15, j2, w, dldVar);
                            if (h == i3) {
                                i4 = h;
                                ftd ftdVar2 = (ftd) obj;
                                m8eVar = ftdVar2.zzjp;
                                if (m8eVar == m8e.e) {
                                }
                                bArr2 = bArr;
                                dldVar2 = dldVar;
                                i7 = daf.b(i10, bArr, i4, i2, m8eVar, dldVar);
                                i6 = i2;
                                u1eVar = this;
                            } else {
                                u1eVar = this;
                                bArr2 = bArr;
                                i6 = i2;
                                dldVar2 = dldVar;
                                i7 = h;
                            }
                        } else if (i13 == 2) {
                            u1eVar.o(j2, obj, w);
                            throw null;
                        }
                    }
                } else if (i13 == 2) {
                    wud wudVar = (wud) unsafe3.getObject(obj, j2);
                    if (!((okd) wudVar).a) {
                        int size = wudVar.size();
                        wudVar = wudVar.f(size == 0 ? 10 : size << 1);
                        unsafe3.putObject(obj, j2, wudVar);
                    }
                    i7 = k(u1eVar.s(w), i10, bArr2, i11, i6, wudVar, dldVar2);
                    bArr2 = bArr;
                    i6 = i2;
                    dldVar2 = dldVar;
                } else {
                    i10 = i10;
                }
                i4 = i3;
                ftd ftdVar22 = (ftd) obj;
                m8eVar = ftdVar22.zzjp;
                if (m8eVar == m8e.e) {
                }
                bArr2 = bArr;
                dldVar2 = dldVar;
                i7 = daf.b(i10, bArr, i4, i2, m8eVar, dldVar);
                i6 = i2;
                u1eVar = this;
            }
            i3 = i11;
            i4 = i3;
            ftd ftdVar222 = (ftd) obj;
            m8eVar = ftdVar222.zzjp;
            if (m8eVar == m8e.e) {
            }
            bArr2 = bArr;
            dldVar2 = dldVar;
            i7 = daf.b(i10, bArr, i4, i2, m8eVar, dldVar);
            i6 = i2;
            u1eVar = this;
        }
        if (i7 != i6) {
            throw fvd.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // e5e
    public final void d(ftd ftdVar, ftd ftdVar2) {
        ftd ftdVar3;
        long k;
        Unsafe unsafe;
        int i;
        ftdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                ftd ftdVar4 = ftdVar;
                if (this.g) {
                    return;
                }
                p5e.a(this.m, ftdVar4, ftdVar2);
                return;
            }
            int v = v(i2);
            long j = v & 1048575;
            int i3 = iArr[i2];
            switch ((v & 267386880) >>> 20) {
                case 0:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    } else {
                        ffc ffcVar = dae.d;
                        ffcVar.m(ftdVar3, j, ffcVar.A(ftdVar2, j));
                        x(ftdVar3, i2);
                        break;
                    }
                case 1:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    } else {
                        ffc ffcVar2 = dae.d;
                        ffcVar2.n(ftdVar3, j, ffcVar2.z(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    }
                case 2:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    k = dae.k(j, ftdVar2);
                    unsafe = dae.d.a;
                    unsafe.putLong(ftdVar3, j, k);
                    x(ftdVar3, i2);
                    break;
                case 3:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    k = dae.k(j, ftdVar2);
                    unsafe = dae.d.a;
                    unsafe.putLong(ftdVar3, j, k);
                    x(ftdVar3, i2);
                    break;
                case 4:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                    x(ftdVar3, i2);
                    break;
                case 5:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    k = dae.k(j, ftdVar2);
                    unsafe = dae.d.a;
                    unsafe.putLong(ftdVar3, j, k);
                    x(ftdVar3, i2);
                    break;
                case 6:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                    x(ftdVar3, i2);
                    break;
                case 7:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    } else {
                        ffc ffcVar3 = dae.d;
                        ffcVar3.o(ftdVar3, j, ffcVar3.y(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    }
                case 8:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    dae.d(j, ftdVar3, dae.l(j, ftdVar2));
                    x(ftdVar3, i2);
                    break;
                case 9:
                    ftdVar3 = ftdVar;
                    p(ftdVar3, ftdVar2, i2);
                    break;
                case 10:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    dae.d(j, ftdVar3, dae.l(j, ftdVar2));
                    x(ftdVar3, i2);
                    break;
                case 11:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                    x(ftdVar3, i2);
                    break;
                case 12:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                    x(ftdVar3, i2);
                    break;
                case 13:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                    x(ftdVar3, i2);
                    break;
                case 14:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    k = dae.k(j, ftdVar2);
                    unsafe = dae.d.a;
                    unsafe.putLong(ftdVar3, j, k);
                    x(ftdVar3, i2);
                    break;
                case 15:
                    ftdVar3 = ftdVar;
                    if (!r(i2, ftdVar2)) {
                        break;
                    }
                    dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                    x(ftdVar3, i2);
                    break;
                case 16:
                    if (r(i2, ftdVar2)) {
                        k = dae.k(j, ftdVar2);
                        unsafe = dae.d.a;
                        ftdVar3 = ftdVar;
                        unsafe.putLong(ftdVar3, j, k);
                        x(ftdVar3, i2);
                        break;
                    }
                    ftdVar3 = ftdVar;
                    break;
                case 17:
                    p(ftdVar, ftdVar2, i2);
                    ftdVar3 = ftdVar;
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
                case nr7.S /* 30 */:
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
                    this.l.b(ftdVar, ftdVar2, j);
                    ftdVar3 = ftdVar;
                    break;
                case 50:
                    Class cls = p5e.a;
                    Object l = dae.l(j, ftdVar);
                    Object l2 = dae.l(j, ftdVar2);
                    this.n.getClass();
                    dae.d(j, ftdVar, g0e.a(l, l2));
                    ftdVar3 = ftdVar;
                    break;
                case nr7.n0 /* 51 */:
                case nr7.o0 /* 52 */:
                case nr7.p0 /* 53 */:
                case nr7.q0 /* 54 */:
                case nr7.r0 /* 55 */:
                case 56:
                case nr7.t0 /* 57 */:
                case nr7.u0 /* 58 */:
                case nr7.v0 /* 59 */:
                    if (q(i3, i2, ftdVar2)) {
                        dae.d(j, ftdVar, dae.l(j, ftdVar2));
                        i = iArr[i2 + 2];
                        dae.c(i & 1048575, ftdVar, i3);
                    }
                    ftdVar3 = ftdVar;
                    break;
                case nr7.w0 /* 60 */:
                case nr7.E0 /* 68 */:
                    y(ftdVar, ftdVar2, i2);
                    ftdVar3 = ftdVar;
                    break;
                case nr7.x0 /* 61 */:
                case nr7.y0 /* 62 */:
                case nr7.z0 /* 63 */:
                case 64:
                case 65:
                case nr7.C0 /* 66 */:
                case nr7.D0 /* 67 */:
                    if (q(i3, i2, ftdVar2)) {
                        dae.d(j, ftdVar, dae.l(j, ftdVar2));
                        i = iArr[i2 + 2];
                        dae.c(i & 1048575, ftdVar, i3);
                    }
                    ftdVar3 = ftdVar;
                    break;
                default:
                    ftdVar3 = ftdVar;
                    break;
            }
            i2 += 4;
            ftdVar = ftdVar3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        if (r4 != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x013a, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0139, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00f7, code lost:
    
        if (r4 != null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x011b, code lost:
    
        r3 = (r3 * 53) + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0117, code lost:
    
        r10 = r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0115, code lost:
    
        if (r4 != null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0137, code lost:
    
        if (r4 != false) goto L79;
     */
    @Override // e5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(ftd ftdVar) {
        int i;
        long doubleToLongBits;
        int floatToIntBits;
        int i2;
        Object l;
        Object l2;
        long k;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 4) {
            int v = v(i4);
            int i5 = iArr[i4];
            long j = 1048575 & v;
            int i6 = 1237;
            int i7 = 37;
            switch ((v & 267386880) >>> 20) {
                case 0:
                    i = i3 * 53;
                    doubleToLongBits = Double.doubleToLongBits(dae.d.A(ftdVar, j));
                    floatToIntBits = otd.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 1:
                    i = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(dae.d.z(j, ftdVar));
                    i3 = floatToIntBits + i;
                    break;
                case 2:
                case 3:
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = dae.k(j, ftdVar);
                    floatToIntBits = otd.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 4:
                case 6:
                    i = i3 * 53;
                    floatToIntBits = dae.j(j, ftdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean y = dae.d.y(j, ftdVar);
                    Charset charset = otd.a;
                    break;
                case 8:
                    i = i3 * 53;
                    floatToIntBits = ((String) dae.l(j, ftdVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 9:
                    l = dae.l(j, ftdVar);
                    break;
                case 10:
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
                case nr7.S /* 30 */:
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
                case 50:
                    i = i3 * 53;
                    l2 = dae.l(j, ftdVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i3 * 53;
                    floatToIntBits = dae.j(j, ftdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 14:
                case 16:
                    i = i3 * 53;
                    k = dae.k(j, ftdVar);
                    floatToIntBits = otd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case 17:
                    l = dae.l(j, ftdVar);
                    break;
                case nr7.n0 /* 51 */:
                    if (q(i5, i4, ftdVar)) {
                        i = i3 * 53;
                        k = Double.doubleToLongBits(((Double) dae.l(j, ftdVar)).doubleValue());
                        floatToIntBits = otd.b(k);
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case nr7.o0 /* 52 */:
                    if (q(i5, i4, ftdVar)) {
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) dae.l(j, ftdVar)).floatValue());
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case nr7.p0 /* 53 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, ftdVar);
                    floatToIntBits = otd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case nr7.q0 /* 54 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, ftdVar);
                    floatToIntBits = otd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case nr7.r0 /* 55 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, ftdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 56:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, ftdVar);
                    floatToIntBits = otd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case nr7.t0 /* 57 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, ftdVar);
                    i3 = floatToIntBits + i;
                    break;
                case nr7.u0 /* 58 */:
                    if (q(i5, i4, ftdVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) dae.l(j, ftdVar)).booleanValue();
                        Charset charset2 = otd.a;
                        break;
                    } else {
                        break;
                    }
                case nr7.v0 /* 59 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = ((String) dae.l(j, ftdVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case nr7.w0 /* 60 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    l2 = dae.l(j, ftdVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case nr7.x0 /* 61 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    l2 = dae.l(j, ftdVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case nr7.y0 /* 62 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, ftdVar);
                    i3 = floatToIntBits + i;
                    break;
                case nr7.z0 /* 63 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, ftdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 64:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, ftdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 65:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, ftdVar);
                    floatToIntBits = otd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case nr7.C0 /* 66 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, ftdVar);
                    i3 = floatToIntBits + i;
                    break;
                case nr7.D0 /* 67 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, ftdVar);
                    floatToIntBits = otd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case nr7.E0 /* 68 */:
                    if (!q(i5, i4, ftdVar)) {
                        break;
                    }
                    l2 = dae.l(j, ftdVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
            }
        }
        this.m.getClass();
        return ftdVar.zzjp.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (p5e.c(dae.l(r7, r11), dae.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (dae.k(r7, r11) == dae.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (dae.j(r7, r11) == dae.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (dae.k(r7, r11) == dae.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (dae.j(r7, r11) == dae.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (dae.j(r7, r11) == dae.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        if (dae.j(r7, r11) == dae.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (p5e.c(dae.l(r7, r11), dae.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        if (p5e.c(dae.l(r7, r11), dae.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (p5e.c(dae.l(r7, r11), dae.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        if (r5.y(r7, r11) != r5.y(r7, r12)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
    
        if (dae.j(r7, r11) == dae.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        if (dae.k(r7, r11) == dae.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (dae.j(r7, r11) == dae.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016c, code lost:
    
        if (dae.k(r7, r11) == dae.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017f, code lost:
    
        if (dae.k(r7, r11) == dae.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        if (dae.j(r7, r11) == dae.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (dae.k(r7, r11) == dae.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (p5e.c(dae.l(r7, r11), dae.l(r7, r12)) != false) goto L104;
     */
    @Override // e5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(ftd ftdVar, ftd ftdVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int v = v(i);
                long j = v & 1048575;
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (z(ftdVar, ftdVar2, i)) {
                            ffc ffcVar = dae.d;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (z(ftdVar, ftdVar2, i)) {
                            break;
                        }
                        z = false;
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
                    case nr7.S /* 30 */:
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
                    case 50:
                        z = p5e.c(dae.l(j, ftdVar), dae.l(j, ftdVar2));
                        break;
                    case nr7.n0 /* 51 */:
                    case nr7.o0 /* 52 */:
                    case nr7.p0 /* 53 */:
                    case nr7.q0 /* 54 */:
                    case nr7.r0 /* 55 */:
                    case 56:
                    case nr7.t0 /* 57 */:
                    case nr7.u0 /* 58 */:
                    case nr7.v0 /* 59 */:
                    case nr7.w0 /* 60 */:
                    case nr7.x0 /* 61 */:
                    case nr7.y0 /* 62 */:
                    case nr7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case nr7.C0 /* 66 */:
                    case nr7.D0 /* 67 */:
                    case nr7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (dae.j(j2, ftdVar) == dae.j(j2, ftdVar2)) {
                            break;
                        }
                        z = false;
                        break;
                }
                if (z) {
                    i += 4;
                }
            } else {
                this.m.getClass();
                if (ftdVar.zzjp.equals(ftdVar2.zzjp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // e5e
    public final boolean g(Object obj) {
        boolean z;
        int[] iArr;
        int i;
        boolean z2 = true;
        z2 = true;
        z2 = true;
        int[] iArr2 = this.h;
        if (iArr2 != null && iArr2.length != 0) {
            int length = iArr2.length;
            int i2 = -1;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = iArr2[i3];
                int w = w(i5);
                int v = v(w);
                boolean z3 = this.g;
                if (z3) {
                    z = z2 ? 1 : 0;
                    iArr = iArr2;
                    i = 0;
                } else {
                    int i6 = this.a[w + 2];
                    int i7 = i6 & 1048575;
                    i = (z2 ? 1 : 0) << (i6 >>> 20);
                    if (i7 != i2) {
                        Unsafe unsafe = o;
                        z = z2 ? 1 : 0;
                        iArr = iArr2;
                        i4 = unsafe.getInt(obj, i7);
                        i2 = i7;
                    } else {
                        z = z2 ? 1 : 0;
                        iArr = iArr2;
                    }
                }
                if ((268435456 & v) != 0) {
                    if (!(z3 ? r(w, obj) : (i4 & i) != 0 ? z : false)) {
                        return false;
                    }
                }
                int i8 = (267386880 & v) >>> 20;
                if (i8 == 9 || i8 == 17) {
                    if ((z3 ? r(w, obj) : (i & i4) != 0 ? z : false) && !s(w).g(dae.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                } else {
                    if (i8 != 27) {
                        if (i8 == 60 || i8 == 68) {
                            if (q(i5, w, obj) && !s(w).g(dae.l(v & 1048575, obj))) {
                                return false;
                            }
                        } else if (i8 != 49) {
                            if (i8 == 50) {
                                Object l = dae.l(v & 1048575, obj);
                                this.n.getClass();
                                if (!((tzd) l).isEmpty()) {
                                    t(w);
                                    throw new NoSuchMethodError();
                                }
                            } else {
                                continue;
                            }
                        }
                        i3++;
                        z2 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) dae.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        e5e s = s(w);
                        for (int i9 = 0; i9 < list.size(); i9++) {
                            if (!s.g(list.get(i9))) {
                                return false;
                            }
                        }
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                }
            }
        }
        return z2;
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, dld dldVar) {
        int i9;
        Object valueOf;
        int i10;
        Object valueOf2;
        int e;
        Object valueOf3;
        int i11;
        Object str;
        Object object;
        long j2 = this.a[i8 + 2] & 1048575;
        Unsafe unsafe = o;
        switch (i7) {
            case nr7.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Double.valueOf(Double.longBitsToDouble(daf.h(i9, bArr)));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Float.valueOf(Float.intBitsToFloat(daf.f(i10, bArr)));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.p0 /* 53 */:
            case nr7.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                e = daf.e(bArr, i, dldVar);
                valueOf3 = Long.valueOf(dldVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.r0 /* 55 */:
            case nr7.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                e = daf.d(bArr, i, dldVar);
                valueOf3 = Integer.valueOf(dldVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Long.valueOf(daf.h(i9, bArr));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Integer.valueOf(daf.f(i10, bArr));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                e = daf.e(bArr, i, dldVar);
                valueOf3 = Boolean.valueOf(dldVar.b != 0);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                e = daf.d(bArr, i, dldVar);
                i11 = dldVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & TLObject.FLAG_29) != 0) {
                    if (!uae.a.b(bArr, e, e + i11)) {
                        throw new fvd("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, otd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, dldVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                valueOf3 = dldVar.c;
                if (object != null) {
                    valueOf3 = otd.a(object, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                e = daf.d(bArr, i, dldVar);
                i11 = dldVar.a;
                if (i11 == 0) {
                    valueOf3 = ond.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = ond.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int d = daf.d(bArr, i, dldVar);
                int i12 = dldVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                e = daf.d(bArr, i, dldVar);
                int i13 = dldVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                e = daf.e(bArr, i, dldVar);
                long j3 = dldVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case nr7.E0 /* 68 */:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, dldVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj2 = dldVar.c;
                    if (object != null) {
                        obj2 = otd.a(object, obj2);
                    }
                    unsafe.putObject(obj, j, obj2);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
            default:
                return i;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x016d, code lost:
    
        if (r16 != 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0172, code lost:
    
        if (r16 != 5) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0177, code lost:
    
        if (r16 != 1) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x017c, code lost:
    
        if (r16 == 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0188, code lost:
    
        if (r16 != 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x018d, code lost:
    
        if (r16 != 5) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0192, code lost:
    
        if (r16 != 1) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        if (r16 != 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r16 != 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        if (r16 != 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x017e, code lost:
    
        kic.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0181, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        r5.add(ond.i(r9, r12, r11));
        r9 = r9 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9 >= r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r12 = daf.d(r11, r9, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 != r23.a) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r9 = daf.d(r11, r12, r23);
        r12 = r23.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        if (r12 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r5.add(ond.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r5.add(ond.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f8, code lost:
    
        r5.add("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0136, code lost:
    
        r5.add("");
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0138  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00a8 -> B:35:0x00b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x010e -> B:54:0x00f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0156 -> B:68:0x0132). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, dld dldVar) {
        Unsafe unsafe = o;
        wud wudVar = (wud) unsafe.getObject(obj, j2);
        if (!((okd) wudVar).a) {
            int size = wudVar.size();
            wudVar = wudVar.f(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, wudVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 19:
            case 36:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 25:
            case 42:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int d = daf.d(bArr, i, dldVar);
                        int i8 = dldVar.a;
                        if (i8 != 0) {
                            String str = new String(bArr, d, i8, otd.a);
                            wudVar.add(str);
                            d += i8;
                            while (d < i2) {
                                int d2 = daf.d(bArr, d, dldVar);
                                if (i3 != dldVar.a) {
                                    return d;
                                }
                                d = daf.d(bArr, d2, dldVar);
                                i8 = dldVar.a;
                                if (i8 != 0) {
                                    str = new String(bArr, d, i8, otd.a);
                                    wudVar.add(str);
                                    d += i8;
                                    while (d < i2) {
                                    }
                                }
                            }
                            return d;
                        }
                        wudVar.add("");
                    } else {
                        int d3 = daf.d(bArr, i, dldVar);
                        int i9 = dldVar.a;
                        if (i9 != 0) {
                            int i10 = d3 + i9;
                            if (!uae.a.b(bArr, d3, i10)) {
                                throw new fvd("Protocol message had invalid UTF-8.");
                            }
                            String str2 = new String(bArr, d3, i9, otd.a);
                            wudVar.add(str2);
                            d3 = i10;
                            while (d3 < i2) {
                                int d4 = daf.d(bArr, d3, dldVar);
                                if (i3 != dldVar.a) {
                                    return d3;
                                }
                                d3 = daf.d(bArr, d4, dldVar);
                                int i11 = dldVar.a;
                                if (i11 != 0) {
                                    i10 = d3 + i11;
                                    if (!uae.a.b(bArr, d3, i10)) {
                                        throw new fvd("Protocol message had invalid UTF-8.");
                                    }
                                    str2 = new String(bArr, d3, i11, otd.a);
                                    wudVar.add(str2);
                                    d3 = i10;
                                    while (d3 < i2) {
                                    }
                                }
                            }
                            return d3;
                        }
                        wudVar.add("");
                    }
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return k(s(i6), i3, bArr, i, i2, wudVar, dldVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int d5 = daf.d(bArr, i, dldVar);
                    int i12 = dldVar.a;
                    break;
                }
                return i;
            case nr7.S /* 30 */:
            case 44:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 33:
            case 47:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 34:
            case 48:
                if (i5 != 2) {
                }
                kic.d();
                return 0;
            case 49:
                if (i5 == 3) {
                    e5e s = s(i6);
                    int i13 = (i3 & (-8)) | 4;
                    int l = l(s, bArr, i, i2, i13, dldVar);
                    int i14 = i13;
                    dld dldVar2 = dldVar;
                    wudVar.add(dldVar2.c);
                    while (l < i2) {
                        int d6 = daf.d(bArr, l, dldVar2);
                        if (i3 != dldVar2.a) {
                            return l;
                        }
                        dld dldVar3 = dldVar2;
                        int i15 = i14;
                        l = l(s, bArr, d6, i2, i15, dldVar3);
                        wudVar.add(dldVar3.c);
                        i14 = i15;
                        dldVar2 = dldVar3;
                    }
                    return l;
                }
                return i;
            default:
                return i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0366 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0375  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, dld dldVar) {
        u1e u1eVar;
        Object obj2;
        int[] iArr;
        int i4;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        m8e m8eVar;
        int i10;
        int i11;
        int i12;
        byte[] bArr2;
        Unsafe unsafe2;
        int i13;
        dld dldVar2;
        Unsafe unsafe3;
        int i14;
        int g;
        byte[] bArr3;
        int i15;
        Object a;
        byte[] bArr4;
        int i16;
        dld dldVar3;
        int h;
        u1e u1eVar2 = this;
        Object obj3 = obj;
        byte[] bArr5 = bArr;
        int i17 = i2;
        dld dldVar4 = dldVar;
        int i18 = -1;
        int i19 = i;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            int[] iArr2 = u1eVar2.a;
            Unsafe unsafe4 = o;
            if (i19 < i17) {
                int i23 = i19 + 1;
                int i24 = bArr5[i19];
                if (i24 < 0) {
                    i23 = daf.c(i24, bArr5, i23, dldVar4);
                    i24 = dldVar4.a;
                }
                int i25 = i24;
                int i26 = i23;
                int i27 = i25 >>> 3;
                int i28 = i25 & 7;
                int w = u1eVar2.w(i27);
                if (w != i18) {
                    int i29 = iArr2[w + 1];
                    int i30 = (i29 & 267386880) >>> 20;
                    long j = i29 & 1048575;
                    if (i30 <= 17) {
                        int i31 = iArr2[w + 2];
                        int i32 = 1 << (i31 >>> 20);
                        int i33 = i31 & 1048575;
                        if (i33 != i20) {
                            i4 = -1;
                            i10 = 1;
                            iArr = iArr2;
                            if (i20 != -1) {
                                unsafe4.putInt(obj3, i20, i22);
                            }
                            i11 = unsafe4.getInt(obj3, i33);
                            i12 = i33;
                        } else {
                            i10 = 1;
                            iArr = iArr2;
                            i4 = -1;
                            i11 = i22;
                            i12 = i20;
                        }
                        switch (i30) {
                            case 0:
                                unsafe2 = unsafe4;
                                i13 = i26;
                                if (i28 == i10) {
                                    dae.d.m(obj3, j, Double.longBitsToDouble(daf.h(i13, bArr)));
                                    Object obj4 = obj3;
                                    i19 = i13 + 8;
                                    int i34 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i34;
                                    i17 = i2;
                                    obj3 = obj4;
                                    i18 = i4;
                                    i21 = i25;
                                    dldVar4 = dldVar;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5 && i5 != 0) {
                                        i17 = i2;
                                        i19 = i9;
                                        break;
                                    } else {
                                        ftd ftdVar = (ftd) obj2;
                                        m8eVar = ftdVar.zzjp;
                                        if (m8eVar == m8e.e) {
                                            m8eVar = m8e.b();
                                            ftdVar.zzjp = m8eVar;
                                        }
                                        int i35 = i21;
                                        int b = daf.b(i35, bArr, i9, i2, m8eVar, dldVar);
                                        i21 = i35;
                                        bArr5 = bArr;
                                        i17 = i2;
                                        u1eVar2 = u1eVar;
                                        i18 = i4;
                                        i19 = b;
                                        obj3 = obj2;
                                        dldVar4 = dldVar;
                                        break;
                                    }
                                }
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i13 = i26;
                                dldVar2 = dldVar;
                                if (i28 == 5) {
                                    dae.d.n(obj3, j, Float.intBitsToFloat(daf.f(i13, bArr2)));
                                    i19 = i13 + 4;
                                    int i36 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36;
                                    i17 = i2;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar2 = (ftd) obj2;
                                    m8eVar = ftdVar2.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i352 = i21;
                                    int b2 = daf.b(i352, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i352;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b2;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                dldVar2 = dldVar;
                                if (i28 == 0) {
                                    int e = daf.e(bArr, i13, dldVar2);
                                    unsafe3.putLong(obj3, j, dldVar2.b);
                                    int i37 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i37;
                                    i17 = i2;
                                    i19 = e;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar22 = (ftd) obj2;
                                    m8eVar = ftdVar22.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i3522 = i21;
                                    int b22 = daf.b(i3522, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i3522;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b22;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                dldVar2 = dldVar;
                                if (i28 == 0) {
                                    int d = daf.d(bArr, i13, dldVar2);
                                    unsafe3.putInt(obj3, j, dldVar2.a);
                                    int i38 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i38;
                                    i17 = i2;
                                    i19 = d;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar222 = (ftd) obj2;
                                    m8eVar = ftdVar222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i35222 = i21;
                                    int b222 = daf.b(i35222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i35222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                dldVar2 = dldVar;
                                if (i28 == i10) {
                                    unsafe2.putLong(obj3, j, daf.h(i14, bArr2));
                                    i19 = i14 + 8;
                                    int i362 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362;
                                    i17 = i2;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar2222 = (ftd) obj2;
                                    m8eVar = ftdVar2222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i352222 = i21;
                                    int b2222 = daf.b(i352222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i352222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b2222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                dldVar2 = dldVar;
                                if (i28 == 5) {
                                    unsafe2.putInt(obj3, j, daf.f(i14, bArr2));
                                    i19 = i14 + 4;
                                    int i3622 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i3622;
                                    i17 = i2;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar22222 = (ftd) obj2;
                                    m8eVar = ftdVar22222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i3522222 = i21;
                                    int b22222 = daf.b(i3522222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i3522222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b22222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                dldVar2 = dldVar;
                                if (i28 == 0) {
                                    i19 = daf.e(bArr2, i14, dldVar2);
                                    dae.d.o(obj3, j, dldVar2.b != 0 ? i10 : 0);
                                    int i36222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36222;
                                    i17 = i2;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar222222 = (ftd) obj2;
                                    m8eVar = ftdVar222222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i35222222 = i21;
                                    int b222222 = daf.b(i35222222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i35222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b222222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                dldVar2 = dldVar;
                                if (i28 == 2) {
                                    if ((i29 & TLObject.FLAG_29) == 0) {
                                        g = daf.d(bArr2, i14, dldVar2);
                                        int i39 = dldVar2.a;
                                        if (i39 == 0) {
                                            dldVar2.c = "";
                                        } else {
                                            dldVar2.c = new String(bArr2, g, i39, otd.a);
                                            g += i39;
                                        }
                                    } else {
                                        g = daf.g(bArr2, i14, dldVar2);
                                    }
                                    i19 = g;
                                    unsafe2.putObject(obj3, j, dldVar2.c);
                                    int i362222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362222;
                                    i17 = i2;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar2222222 = (ftd) obj2;
                                    m8eVar = ftdVar2222222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i352222222 = i21;
                                    int b2222222 = daf.b(i352222222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i352222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b2222222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                dldVar2 = dldVar;
                                if (i28 != 2) {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar22222222 = (ftd) obj2;
                                    m8eVar = ftdVar22222222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i3522222222 = i21;
                                    int b22222222 = daf.b(i3522222222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i3522222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b22222222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                } else {
                                    i19 = m(u1eVar2.s(w), bArr3, i14, i15, dldVar2);
                                    if ((i11 & i32) != 0) {
                                        a = otd.a(unsafe2.getObject(obj3, j), dldVar2.c);
                                        unsafe2.putObject(obj3, j, a);
                                        int i40 = i12;
                                        i22 = i11 | i32;
                                        bArr5 = bArr3;
                                        i20 = i40;
                                        i17 = i15;
                                        dldVar4 = dldVar2;
                                        i18 = i4;
                                        i21 = i25;
                                        break;
                                    }
                                    a = dldVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i402 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i402;
                                    i17 = i15;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                }
                                break;
                            case 10:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                dldVar2 = dldVar;
                                if (i28 == 2) {
                                    i19 = daf.i(bArr3, i14, dldVar2);
                                    a = dldVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i4022 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i4022;
                                    i17 = i15;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar222222222 = (ftd) obj2;
                                    m8eVar = ftdVar222222222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i35222222222 = i21;
                                    int b222222222 = daf.b(i35222222222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i35222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b222222222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 12:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                dldVar2 = dldVar;
                                if (i28 == 0) {
                                    i19 = daf.d(bArr3, i14, dldVar2);
                                    int i41 = dldVar2.a;
                                    u1eVar2.u(w);
                                    unsafe2.putInt(obj3, j, i41);
                                    int i40222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i40222;
                                    i17 = i15;
                                    dldVar4 = dldVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar2222222222 = (ftd) obj2;
                                    m8eVar = ftdVar2222222222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i352222222222 = i21;
                                    int b2222222222 = daf.b(i352222222222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i352222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b2222222222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i14 = i26;
                                i16 = i2;
                                dldVar3 = dldVar;
                                unsafe2 = unsafe4;
                                if (i28 == 0) {
                                    i19 = daf.d(bArr4, i14, dldVar3);
                                    int i42 = dldVar3.a;
                                    unsafe2.putInt(obj3, j, (i42 >>> 1) ^ (-(i42 & 1)));
                                    int i43 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i43;
                                    i17 = i16;
                                    dldVar4 = dldVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar22222222222 = (ftd) obj2;
                                    m8eVar = ftdVar22222222222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i3522222222222 = i21;
                                    int b22222222222 = daf.b(i3522222222222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i3522222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b22222222222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 16:
                                i16 = i2;
                                dldVar3 = dldVar;
                                if (i28 == 0) {
                                    int e2 = daf.e(bArr, i26, dldVar3);
                                    long j2 = dldVar3.b;
                                    unsafe4.putLong(obj3, j, (j2 >>> i10) ^ (-(j2 & 1)));
                                    int i44 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i44;
                                    i19 = e2;
                                    i17 = i16;
                                    dldVar4 = dldVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar222222222222 = (ftd) obj2;
                                    m8eVar = ftdVar222222222222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i35222222222222 = i21;
                                    int b222222222222 = daf.b(i35222222222222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i35222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b222222222222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    i19 = l(u1eVar2.s(w), bArr, i26, i2, (i27 << 3) | 4, dldVar);
                                    i16 = i2;
                                    dldVar3 = dldVar;
                                    bArr4 = bArr;
                                    unsafe4.putObject(obj3, j, (i11 & i32) == 0 ? dldVar3.c : otd.a(unsafe4.getObject(obj3, j), dldVar3.c));
                                    int i432 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i432;
                                    i17 = i16;
                                    dldVar4 = dldVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    u1eVar = u1eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    ftd ftdVar2222222222222 = (ftd) obj2;
                                    m8eVar = ftdVar2222222222222.zzjp;
                                    if (m8eVar == m8e.e) {
                                    }
                                    int i352222222222222 = i21;
                                    int b2222222222222 = daf.b(i352222222222222, bArr, i9, i2, m8eVar, dldVar);
                                    i21 = i352222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u1eVar2 = u1eVar;
                                    i18 = i4;
                                    i19 = b2222222222222;
                                    obj3 = obj2;
                                    dldVar4 = dldVar;
                                    break;
                                }
                                break;
                            default:
                                i13 = i26;
                                obj2 = obj3;
                                unsafe2 = unsafe4;
                                i5 = i3;
                                u1eVar = u1eVar2;
                                unsafe = unsafe2;
                                i20 = i12;
                                i9 = i13;
                                i21 = i25;
                                i22 = i11;
                                if (i21 != i5) {
                                }
                                ftd ftdVar22222222222222 = (ftd) obj2;
                                m8eVar = ftdVar22222222222222.zzjp;
                                if (m8eVar == m8e.e) {
                                }
                                int i3522222222222222 = i21;
                                int b22222222222222 = daf.b(i3522222222222222, bArr, i9, i2, m8eVar, dldVar);
                                i21 = i3522222222222222;
                                bArr5 = bArr;
                                i17 = i2;
                                u1eVar2 = u1eVar;
                                i18 = i4;
                                i19 = b22222222222222;
                                obj3 = obj2;
                                dldVar4 = dldVar;
                                break;
                        }
                    } else {
                        obj2 = obj3;
                        i8 = i26;
                        iArr = iArr2;
                        i4 = -1;
                        if (i30 != 27) {
                            i21 = i25;
                            if (i30 <= 49) {
                                unsafe = unsafe4;
                                int i45 = i20;
                                i7 = i22;
                                h = u1eVar2.i(obj2, bArr, i8, i2, i21, i27, i28, w, i29, i30, j, dldVar);
                                obj3 = obj2;
                                if (h == i8) {
                                    i20 = i45;
                                    u1eVar = u1eVar2;
                                    obj2 = obj3;
                                } else {
                                    bArr5 = bArr;
                                    i20 = i45;
                                    i17 = i2;
                                    dldVar4 = dldVar;
                                    i19 = h;
                                    i18 = -1;
                                    i22 = i7;
                                }
                            } else {
                                unsafe = unsafe4;
                                i6 = i20;
                                i7 = i22;
                                if (i30 != 50) {
                                    h = u1eVar2.h(obj2, bArr, i8, i2, i21, i27, i28, i29, i30, j, w, dldVar);
                                    u1eVar = u1eVar2;
                                    obj2 = obj2;
                                    if (h == i8) {
                                        i20 = i6;
                                    } else {
                                        bArr5 = bArr;
                                        i20 = i6;
                                        i17 = i2;
                                        i19 = h;
                                        u1eVar2 = u1eVar;
                                        obj3 = obj2;
                                        i18 = -1;
                                        i22 = i7;
                                        dldVar4 = dldVar;
                                    }
                                } else {
                                    if (i28 == 2) {
                                        u1eVar2.o(j, obj2, w);
                                        throw null;
                                    }
                                    u1eVar = u1eVar2;
                                    obj2 = obj2;
                                }
                            }
                            i9 = h;
                            i22 = i7;
                            i5 = i3;
                            if (i21 != i5) {
                            }
                            ftd ftdVar222222222222222 = (ftd) obj2;
                            m8eVar = ftdVar222222222222222.zzjp;
                            if (m8eVar == m8e.e) {
                            }
                            int i35222222222222222 = i21;
                            int b222222222222222 = daf.b(i35222222222222222, bArr, i9, i2, m8eVar, dldVar);
                            i21 = i35222222222222222;
                            bArr5 = bArr;
                            i17 = i2;
                            u1eVar2 = u1eVar;
                            i18 = i4;
                            i19 = b222222222222222;
                            obj3 = obj2;
                            dldVar4 = dldVar;
                        } else if (i28 == 2) {
                            wud wudVar = (wud) unsafe4.getObject(obj2, j);
                            if (!((okd) wudVar).a) {
                                int size = wudVar.size();
                                wudVar = wudVar.f(size == 0 ? 10 : size << 1);
                                unsafe4.putObject(obj2, j, wudVar);
                            }
                            i21 = i25;
                            i17 = i2;
                            i19 = k(u1eVar2.s(w), i25, bArr, i8, i2, wudVar, dldVar);
                            obj3 = obj2;
                            i18 = -1;
                            bArr5 = bArr;
                            dldVar4 = dldVar;
                        } else {
                            u1eVar = u1eVar2;
                            unsafe = unsafe4;
                            i6 = i20;
                            i21 = i25;
                            i7 = i22;
                        }
                    }
                } else {
                    u1eVar = u1eVar2;
                    obj2 = obj3;
                    iArr = iArr2;
                    i6 = i20;
                    i4 = i18;
                    i7 = i22;
                    unsafe = unsafe4;
                    i21 = i25;
                    i8 = i26;
                }
                i20 = i6;
                i5 = i3;
                i9 = i8;
                i22 = i7;
                if (i21 != i5) {
                }
                ftd ftdVar2222222222222222 = (ftd) obj2;
                m8eVar = ftdVar2222222222222222.zzjp;
                if (m8eVar == m8e.e) {
                }
                int i352222222222222222 = i21;
                int b2222222222222222 = daf.b(i352222222222222222, bArr, i9, i2, m8eVar, dldVar);
                i21 = i352222222222222222;
                bArr5 = bArr;
                i17 = i2;
                u1eVar2 = u1eVar;
                i18 = i4;
                i19 = b2222222222222222;
                obj3 = obj2;
                dldVar4 = dldVar;
            } else {
                u1eVar = u1eVar2;
                obj2 = obj3;
                iArr = iArr2;
                i4 = i18;
                unsafe = unsafe4;
                i5 = i3;
            }
        }
        if (i20 != i4) {
            unsafe.putInt(obj2, i20, i22);
        }
        int[] iArr3 = u1eVar.i;
        if (iArr3 != null) {
            for (int i46 : iArr3) {
                int i47 = iArr[i46];
                if (dae.l(u1eVar.v(i46) & 1048575, obj2) != null) {
                    u1eVar.u(i46);
                }
            }
        }
        if (i5 != 0 ? i19 > i17 || i21 != i5 : i19 != i17) {
            throw fvd.b();
        }
        return i19;
    }

    public final void o(long j, Object obj, int i) {
        tzd tzdVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((tzd) object).a) {
            tzd tzdVar2 = tzd.b;
            if (tzdVar2.isEmpty()) {
                tzdVar = new tzd();
            } else {
                tzd tzdVar3 = new tzd(tzdVar2);
                tzdVar3.a = true;
                tzdVar = tzdVar3;
            }
            g0e.a(tzdVar, object);
            unsafe.putObject(obj, j, tzdVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(ftd ftdVar, ftd ftdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, ftdVar2)) {
            Object l = dae.l(v, ftdVar);
            Object l2 = dae.l(v, ftdVar2);
            if (l != null && l2 != null) {
                l2 = otd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            dae.d(v, ftdVar, l2);
            x(ftdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return dae.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ec A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(int i, Object obj) {
        if (this.g) {
            int v = v(i);
            long j = 1048575 & v;
            switch ((v & 267386880) >>> 20) {
                case 0:
                    return dae.d.A(obj, j) != 0.0d;
                case 1:
                    if (dae.d.z(j, obj) != 0.0f) {
                    }
                    break;
                case 2:
                    if (dae.k(j, obj) != 0) {
                    }
                    break;
                case 3:
                    if (dae.k(j, obj) != 0) {
                    }
                    break;
                case 4:
                    if (dae.j(j, obj) != 0) {
                    }
                    break;
                case 5:
                    if (dae.k(j, obj) != 0) {
                    }
                    break;
                case 6:
                    if (dae.j(j, obj) != 0) {
                    }
                    break;
                case 7:
                    return dae.d.y(j, obj);
                case 8:
                    Object l = dae.l(j, obj);
                    if (!(l instanceof String)) {
                        if (l instanceof ond) {
                            if (!ond.c.equals(l)) {
                            }
                        }
                        ze8.d();
                        return false;
                    }
                    if (!((String) l).isEmpty()) {
                    }
                    break;
                case 9:
                    if (dae.l(j, obj) != null) {
                    }
                    break;
                case 10:
                    if (!ond.c.equals(dae.l(j, obj))) {
                    }
                    break;
                case 11:
                    if (dae.j(j, obj) != 0) {
                    }
                    break;
                case 12:
                    if (dae.j(j, obj) != 0) {
                    }
                    break;
                case 13:
                    if (dae.j(j, obj) != 0) {
                    }
                    break;
                case 14:
                    if (dae.k(j, obj) != 0) {
                    }
                    break;
                case 15:
                    if (dae.j(j, obj) != 0) {
                    }
                    break;
                case 16:
                    if (dae.k(j, obj) != 0) {
                    }
                    break;
                case 17:
                    if (dae.l(j, obj) != null) {
                    }
                    break;
                default:
                    ze8.d();
                    return false;
            }
        } else {
            if ((dae.j(r6 & 1048575, obj) & (1 << (this.a[i + 2] >>> 20))) != 0) {
            }
        }
    }

    public final e5e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        e5e e5eVar = (e5e) objArr[i2];
        if (e5eVar != null) {
            return e5eVar;
        }
        e5e a = c4e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final gke u(int i) {
        return (gke) this.b[((i / 4) << 1) + 1];
    }

    public final int v(int i) {
        return this.a[i + 1];
    }

    public final int w(int i) {
        int i2 = this.c;
        if (i < i2) {
            return -1;
        }
        int[] iArr = this.a;
        int i3 = this.e;
        if (i < i3) {
            int i4 = (i - i2) << 2;
            if (iArr[i4] == i) {
                return i4;
            }
            return -1;
        }
        if (i > this.d) {
            return -1;
        }
        int i5 = i3 - i2;
        int length = (iArr.length / 4) - 1;
        while (i5 <= length) {
            int i6 = (length + i5) >>> 1;
            int i7 = i6 << 2;
            int i8 = iArr[i7];
            if (i == i8) {
                return i7;
            }
            if (i < i8) {
                length = i6 - 1;
            } else {
                i5 = i6 + 1;
            }
        }
        return -1;
    }

    public final void x(ftd ftdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        dae.c(j, ftdVar, dae.j(j, ftdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(ftd ftdVar, ftd ftdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, ftdVar2)) {
            Object l = dae.l(j, ftdVar);
            Object l2 = dae.l(j, ftdVar2);
            if (l != null && l2 != null) {
                dae.d(j, ftdVar, otd.a(l, l2));
                i2 = iArr[i + 2];
            } else {
                if (l2 == null) {
                    return;
                }
                dae.d(j, ftdVar, l2);
                i2 = iArr[i + 2];
            }
            dae.c(i2 & 1048575, ftdVar, i3);
        }
    }

    public final boolean z(ftd ftdVar, ftd ftdVar2, int i) {
        return r(i, ftdVar) == r(i, ftdVar2);
    }
}

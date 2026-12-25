// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class tie implements cme {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final eae f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final wje k;
    public final cee l;
    public final qpe m;
    public final fhe n;

    static {
        Unsafe unsafe;
        Logger logger = bre.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public tie(int[] iArr, Object[] objArr, int i, int i2, int i3, eae eaeVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, wje wjeVar, cee ceeVar, qpe qpeVar, r6e r6eVar, fhe fheVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = wjeVar;
        this.l = ceeVar;
        this.m = qpeVar;
        this.f = eaeVar;
        this.n = fheVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) bre.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) bre.l(j, obj)).longValue();
    }

    public static int k(cme cmeVar, int i, byte[] bArr, int i2, int i3, vbe vbeVar, d2e d2eVar) {
        int m = m(cmeVar, bArr, i2, i3, d2eVar);
        while (true) {
            vbeVar.add(d2eVar.c);
            if (m >= i3) {
                break;
            }
            int d = dsf.d(bArr, m, d2eVar);
            if (i != d2eVar.a) {
                break;
            }
            m = m(cmeVar, bArr, d, i3, d2eVar);
        }
        return m;
    }

    public static int l(cme cmeVar, byte[] bArr, int i, int i2, int i3, d2e d2eVar) {
        tie tieVar = (tie) cmeVar;
        Object a = tieVar.a();
        int j = tieVar.j(a, bArr, i, i2, i3, d2eVar);
        tieVar.b(a);
        d2eVar.c = a;
        return j;
    }

    public static int m(cme cmeVar, byte[] bArr, int i, int i2, d2e d2eVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = dsf.c(i4, bArr, i3, d2eVar);
            i4 = d2eVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw ece.a();
        }
        Object a = cmeVar.a();
        int i6 = i5 + i4;
        cmeVar.c(a, bArr, i5, i6, d2eVar);
        cmeVar.b(a);
        d2eVar.c = a;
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
    public static tie n(nle nleVar, wje wjeVar, cee ceeVar, qpe qpeVar, r6e r6eVar, fhe fheVar) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        x8e x8eVar;
        int i4;
        int i5;
        Field b;
        int i6;
        int i7;
        Object obj;
        int i8;
        Field b2;
        Field b3;
        if (!(nleVar instanceof nle)) {
            qac.n();
            return null;
        }
        ole oleVar = nleVar.b;
        int i9 = 1;
        boolean z = (oleVar.d & 1) != 1;
        if (oleVar.e == 0) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            int i10 = oleVar.g;
            int i11 = oleVar.h;
            i = oleVar.k;
            i2 = i10;
            i3 = i11;
        }
        int[] iArr2 = new int[i << 2];
        Object[] objArr = new Object[i << 1];
        int i12 = oleVar.i;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int i13 = oleVar.l;
        int[] iArr4 = i13 > 0 ? new int[i13] : null;
        boolean a = oleVar.a();
        Class cls = oleVar.c;
        Object[] objArr2 = oleVar.b;
        if (a) {
            int i14 = oleVar.s;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= oleVar.j || i15 >= ((i14 - i2) << 2)) {
                    int i18 = i9;
                    int i19 = oleVar.u;
                    x8e x8eVar2 = x8e.s;
                    if (i19 <= x8eVar2.a) {
                        iArr = iArr2;
                        x8eVar = x8eVar2;
                        Field field = oleVar.x;
                        duc ducVar = bre.d;
                        int objectFieldOffset = (int) ducVar.a.objectFieldOffset(field);
                        if ((oleVar.d & 1) == i18 && oleVar.u <= x8e.d.a) {
                            int i20 = (oleVar.w / 32) + (oleVar.f << 1);
                            Object obj2 = objArr2[i20];
                            if (obj2 instanceof Field) {
                                b = (Field) obj2;
                            } else {
                                b = ole.b(cls, (String) obj2);
                                objArr2[i20] = b;
                            }
                            i5 = (int) ducVar.a.objectFieldOffset(b);
                            i6 = oleVar.w % 32;
                            i4 = objectFieldOffset;
                            iArr[i15] = oleVar.s;
                            int i21 = i15 + 1;
                            int i22 = i5;
                            int i23 = oleVar.t;
                            int i24 = i4;
                            int i25 = ((i23 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i23 & 256) == 0 ? TLObject.FLAG_28 : 0);
                            i7 = oleVar.u;
                            iArr[i21] = i25 | (i7 << 20) | i24;
                            iArr[i15 + 2] = (i6 << 20) | i22;
                            obj = oleVar.A;
                            if (obj == null) {
                                int i26 = (i15 / 4) << 1;
                                objArr[i26] = obj;
                                Object obj3 = oleVar.y;
                                if (obj3 != null) {
                                    objArr[i26 + 1] = obj3;
                                } else {
                                    Object obj4 = oleVar.z;
                                    if (obj4 != null) {
                                        objArr[i26 + 1] = obj4;
                                    }
                                }
                                i8 = 1;
                            } else {
                                Object obj5 = oleVar.y;
                                if (obj5 != null) {
                                    i8 = 1;
                                    objArr[((i15 / 4) << 1) + 1] = obj5;
                                } else {
                                    i8 = 1;
                                    Object obj6 = oleVar.z;
                                    if (obj6 != null) {
                                        objArr[((i15 / 4) << 1) + 1] = obj6;
                                    }
                                }
                            }
                            if (i7 != x8eVar.ordinal()) {
                                iArr3[i16] = i15;
                                i16++;
                            } else if (i7 >= 18 && i7 <= 49) {
                                iArr4[i17] = iArr[i21] & 1048575;
                                i17++;
                            }
                            if (oleVar.a()) {
                                break;
                            }
                            i14 = oleVar.s;
                        } else {
                            i4 = objectFieldOffset;
                            i5 = 0;
                        }
                    } else {
                        int i27 = oleVar.v << 1;
                        Object obj7 = objArr2[i27];
                        if (obj7 instanceof Field) {
                            b2 = (Field) obj7;
                        } else {
                            b2 = ole.b(cls, (String) obj7);
                            objArr2[i27] = b2;
                        }
                        duc ducVar2 = bre.d;
                        iArr = iArr2;
                        x8eVar = x8eVar2;
                        int objectFieldOffset2 = (int) ducVar2.a.objectFieldOffset(b2);
                        int i28 = (oleVar.v << 1) + 1;
                        Object obj8 = objArr2[i28];
                        if (obj8 instanceof Field) {
                            b3 = (Field) obj8;
                        } else {
                            b3 = ole.b(cls, (String) obj8);
                            objArr2[i28] = b3;
                        }
                        i5 = (int) ducVar2.a.objectFieldOffset(b3);
                        i4 = objectFieldOffset2;
                    }
                    i6 = 0;
                    iArr[i15] = oleVar.s;
                    int i212 = i15 + 1;
                    int i222 = i5;
                    int i232 = oleVar.t;
                    int i242 = i4;
                    int i252 = ((i232 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i232 & 256) == 0 ? TLObject.FLAG_28 : 0);
                    i7 = oleVar.u;
                    iArr[i212] = i252 | (i7 << 20) | i242;
                    iArr[i15 + 2] = (i6 << 20) | i222;
                    obj = oleVar.A;
                    if (obj == null) {
                    }
                    if (i7 != x8eVar.ordinal()) {
                    }
                    if (oleVar.a()) {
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
        return new tie(iArr, objArr, i2, i3, oleVar.j, nleVar.a, z, oleVar.m, iArr3, iArr4, wjeVar, ceeVar, qpeVar, r6eVar, fheVar);
    }

    @Override // cme
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override // cme
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = bre.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((sge) l).a = false;
                    bre.d(v, obj, l);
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
        ((eae) obj).zzjp.d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    @Override // cme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, d2e d2eVar) {
        int i3;
        int i4;
        kpe kpeVar;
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
        tie tieVar = this;
        byte[] bArr2 = bArr;
        int i6 = i2;
        d2e d2eVar2 = d2eVar;
        if (!tieVar.g) {
            j(obj, bArr, i, i6, 0, d2eVar);
            return;
        }
        int i7 = i;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = bArr2[i7];
            if (i9 < 0) {
                i8 = dsf.c(i9, bArr2, i8, d2eVar2);
                i9 = d2eVar2.a;
            }
            int i10 = i9;
            int i11 = i8;
            int i12 = i10 >>> 3;
            int i13 = i10 & 7;
            int w = tieVar.w(i12);
            if (w >= 0) {
                int i14 = tieVar.a[w + 1];
                int i15 = (267386880 & i14) >>> 20;
                long j2 = 1048575 & i14;
                Unsafe unsafe3 = o;
                if (i15 <= 17) {
                    switch (i15) {
                        case 0:
                            if (i13 != 1) {
                                break;
                            } else {
                                bre.d.m(obj, j2, Double.longBitsToDouble(dsf.h(i11, bArr2)));
                                i7 = i11 + 8;
                                break;
                            }
                        case 1:
                            if (i13 != 5) {
                                break;
                            } else {
                                bre.d.n(obj, j2, Float.intBitsToFloat(dsf.f(i11, bArr2)));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = dsf.e(bArr2, i11, d2eVar2);
                                j = d2eVar2.b;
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
                                i5 = dsf.d(bArr2, i11, d2eVar2);
                                unsafe.putInt(obj3, j2, d2eVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i13 != 1) {
                                break;
                            } else {
                                unsafe3.putLong(obj, j2, dsf.h(i11, bArr2));
                                i5 = i11 + 8;
                                i7 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 != 5) {
                                break;
                            } else {
                                unsafe3.putInt(obj, j2, dsf.f(i11, bArr2));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = dsf.e(bArr2, i11, d2eVar2);
                                bre.d.o(obj, j2, d2eVar2.b != 0);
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
                                    i5 = dsf.d(bArr2, i11, d2eVar2);
                                    int i16 = d2eVar2.a;
                                    if (i16 == 0) {
                                        d2eVar2.c = "";
                                    } else {
                                        d2eVar2.c = new String(bArr2, i5, i16, nae.a);
                                        i5 += i16;
                                    }
                                } else {
                                    i5 = dsf.g(bArr2, i11, d2eVar2);
                                }
                                a = d2eVar2.c;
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
                                i5 = m(tieVar.s(w), bArr2, i11, i6, d2eVar2);
                                Object object = unsafe2.getObject(obj4, j2);
                                Object obj5 = d2eVar2.c;
                                if (object == null) {
                                    unsafe2.putObject(obj4, j2, obj5);
                                    i7 = i5;
                                    break;
                                } else {
                                    a = nae.a(object, obj5);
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
                                i5 = dsf.i(bArr2, i11, d2eVar2);
                                a = d2eVar2.c;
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
                                i5 = dsf.d(bArr2, i11, d2eVar2);
                                unsafe.putInt(obj3, j2, d2eVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 15:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = dsf.d(bArr2, i11, d2eVar2);
                                int i17 = d2eVar2.a;
                                unsafe3.putInt(obj, j2, (i17 >>> 1) ^ (-(i17 & 1)));
                                i7 = i5;
                                break;
                            }
                        case 16:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = dsf.e(bArr2, i11, d2eVar2);
                                long j3 = d2eVar2.b;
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
                        h = tieVar.i(obj, bArr, i11, i2, i10, i12, i13, w, i14, i15, j2, d2eVar);
                        if (h != i11) {
                            bArr2 = bArr;
                            i6 = i2;
                            d2eVar2 = d2eVar;
                            i7 = h;
                        } else {
                            i4 = h;
                            eae eaeVar = (eae) obj;
                            kpeVar = eaeVar.zzjp;
                            if (kpeVar == kpe.e) {
                                kpeVar = kpe.b();
                                eaeVar.zzjp = kpeVar;
                            }
                            bArr2 = bArr;
                            d2eVar2 = d2eVar;
                            i7 = dsf.b(i10, bArr, i4, i2, kpeVar, d2eVar);
                            i6 = i2;
                            tieVar = this;
                        }
                    } else {
                        i3 = i11;
                        if (i15 != 50) {
                            h = tieVar.h(obj, bArr, i3, i2, i10, i12, i13, i14, i15, j2, w, d2eVar);
                            if (h == i3) {
                                i4 = h;
                                eae eaeVar2 = (eae) obj;
                                kpeVar = eaeVar2.zzjp;
                                if (kpeVar == kpe.e) {
                                }
                                bArr2 = bArr;
                                d2eVar2 = d2eVar;
                                i7 = dsf.b(i10, bArr, i4, i2, kpeVar, d2eVar);
                                i6 = i2;
                                tieVar = this;
                            } else {
                                tieVar = this;
                                bArr2 = bArr;
                                i6 = i2;
                                d2eVar2 = d2eVar;
                                i7 = h;
                            }
                        } else if (i13 == 2) {
                            tieVar.o(j2, obj, w);
                            throw null;
                        }
                    }
                } else if (i13 == 2) {
                    vbe vbeVar = (vbe) unsafe3.getObject(obj, j2);
                    if (!((o1e) vbeVar).a) {
                        int size = vbeVar.size();
                        vbeVar = vbeVar.i(size == 0 ? 10 : size << 1);
                        unsafe3.putObject(obj, j2, vbeVar);
                    }
                    i7 = k(tieVar.s(w), i10, bArr2, i11, i6, vbeVar, d2eVar2);
                    bArr2 = bArr;
                    i6 = i2;
                    d2eVar2 = d2eVar;
                } else {
                    i10 = i10;
                }
                i4 = i3;
                eae eaeVar22 = (eae) obj;
                kpeVar = eaeVar22.zzjp;
                if (kpeVar == kpe.e) {
                }
                bArr2 = bArr;
                d2eVar2 = d2eVar;
                i7 = dsf.b(i10, bArr, i4, i2, kpeVar, d2eVar);
                i6 = i2;
                tieVar = this;
            }
            i3 = i11;
            i4 = i3;
            eae eaeVar222 = (eae) obj;
            kpeVar = eaeVar222.zzjp;
            if (kpeVar == kpe.e) {
            }
            bArr2 = bArr;
            d2eVar2 = d2eVar;
            i7 = dsf.b(i10, bArr, i4, i2, kpeVar, d2eVar);
            i6 = i2;
            tieVar = this;
        }
        if (i7 != i6) {
            throw ece.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // cme
    public final void d(eae eaeVar, eae eaeVar2) {
        eae eaeVar3;
        long k;
        Unsafe unsafe;
        int i;
        eaeVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                eae eaeVar4 = eaeVar;
                if (this.g) {
                    return;
                }
                nme.a(this.m, eaeVar4, eaeVar2);
                return;
            }
            int v = v(i2);
            long j = v & 1048575;
            int i3 = iArr[i2];
            switch ((v & 267386880) >>> 20) {
                case 0:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    } else {
                        duc ducVar = bre.d;
                        ducVar.m(eaeVar3, j, ducVar.A(eaeVar2, j));
                        x(eaeVar3, i2);
                        break;
                    }
                case 1:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    } else {
                        duc ducVar2 = bre.d;
                        ducVar2.n(eaeVar3, j, ducVar2.z(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    }
                case 2:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    k = bre.k(j, eaeVar2);
                    unsafe = bre.d.a;
                    unsafe.putLong(eaeVar3, j, k);
                    x(eaeVar3, i2);
                    break;
                case 3:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    k = bre.k(j, eaeVar2);
                    unsafe = bre.d.a;
                    unsafe.putLong(eaeVar3, j, k);
                    x(eaeVar3, i2);
                    break;
                case 4:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                    x(eaeVar3, i2);
                    break;
                case 5:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    k = bre.k(j, eaeVar2);
                    unsafe = bre.d.a;
                    unsafe.putLong(eaeVar3, j, k);
                    x(eaeVar3, i2);
                    break;
                case 6:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                    x(eaeVar3, i2);
                    break;
                case 7:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    } else {
                        duc ducVar3 = bre.d;
                        ducVar3.o(eaeVar3, j, ducVar3.y(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    }
                case 8:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    bre.d(j, eaeVar3, bre.l(j, eaeVar2));
                    x(eaeVar3, i2);
                    break;
                case 9:
                    eaeVar3 = eaeVar;
                    p(eaeVar3, eaeVar2, i2);
                    break;
                case 10:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    bre.d(j, eaeVar3, bre.l(j, eaeVar2));
                    x(eaeVar3, i2);
                    break;
                case 11:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                    x(eaeVar3, i2);
                    break;
                case 12:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                    x(eaeVar3, i2);
                    break;
                case 13:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                    x(eaeVar3, i2);
                    break;
                case 14:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    k = bre.k(j, eaeVar2);
                    unsafe = bre.d.a;
                    unsafe.putLong(eaeVar3, j, k);
                    x(eaeVar3, i2);
                    break;
                case 15:
                    eaeVar3 = eaeVar;
                    if (!r(i2, eaeVar2)) {
                        break;
                    }
                    bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                    x(eaeVar3, i2);
                    break;
                case 16:
                    if (r(i2, eaeVar2)) {
                        k = bre.k(j, eaeVar2);
                        unsafe = bre.d.a;
                        eaeVar3 = eaeVar;
                        unsafe.putLong(eaeVar3, j, k);
                        x(eaeVar3, i2);
                        break;
                    }
                    eaeVar3 = eaeVar;
                    break;
                case 17:
                    p(eaeVar, eaeVar2, i2);
                    eaeVar3 = eaeVar;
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
                case v28.S /* 30 */:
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
                    this.l.b(eaeVar, eaeVar2, j);
                    eaeVar3 = eaeVar;
                    break;
                case 50:
                    Class cls = nme.a;
                    Object l = bre.l(j, eaeVar);
                    Object l2 = bre.l(j, eaeVar2);
                    this.n.getClass();
                    bre.d(j, eaeVar, fhe.a(l, l2));
                    eaeVar3 = eaeVar;
                    break;
                case v28.n0 /* 51 */:
                case v28.o0 /* 52 */:
                case v28.p0 /* 53 */:
                case v28.q0 /* 54 */:
                case v28.r0 /* 55 */:
                case 56:
                case v28.t0 /* 57 */:
                case v28.u0 /* 58 */:
                case v28.v0 /* 59 */:
                    if (q(i3, i2, eaeVar2)) {
                        bre.d(j, eaeVar, bre.l(j, eaeVar2));
                        i = iArr[i2 + 2];
                        bre.c(i & 1048575, eaeVar, i3);
                    }
                    eaeVar3 = eaeVar;
                    break;
                case v28.w0 /* 60 */:
                case v28.E0 /* 68 */:
                    y(eaeVar, eaeVar2, i2);
                    eaeVar3 = eaeVar;
                    break;
                case v28.x0 /* 61 */:
                case v28.y0 /* 62 */:
                case v28.z0 /* 63 */:
                case 64:
                case 65:
                case v28.C0 /* 66 */:
                case v28.D0 /* 67 */:
                    if (q(i3, i2, eaeVar2)) {
                        bre.d(j, eaeVar, bre.l(j, eaeVar2));
                        i = iArr[i2 + 2];
                        bre.c(i & 1048575, eaeVar, i3);
                    }
                    eaeVar3 = eaeVar;
                    break;
                default:
                    eaeVar3 = eaeVar;
                    break;
            }
            i2 += 4;
            eaeVar = eaeVar3;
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
    @Override // cme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(eae eaeVar) {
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
                    doubleToLongBits = Double.doubleToLongBits(bre.d.A(eaeVar, j));
                    floatToIntBits = nae.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 1:
                    i = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(bre.d.z(j, eaeVar));
                    i3 = floatToIntBits + i;
                    break;
                case 2:
                case 3:
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = bre.k(j, eaeVar);
                    floatToIntBits = nae.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 4:
                case 6:
                    i = i3 * 53;
                    floatToIntBits = bre.j(j, eaeVar);
                    i3 = floatToIntBits + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean y = bre.d.y(j, eaeVar);
                    Charset charset = nae.a;
                    break;
                case 8:
                    i = i3 * 53;
                    floatToIntBits = ((String) bre.l(j, eaeVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 9:
                    l = bre.l(j, eaeVar);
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
                case v28.S /* 30 */:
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
                    l2 = bre.l(j, eaeVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i3 * 53;
                    floatToIntBits = bre.j(j, eaeVar);
                    i3 = floatToIntBits + i;
                    break;
                case 14:
                case 16:
                    i = i3 * 53;
                    k = bre.k(j, eaeVar);
                    floatToIntBits = nae.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case 17:
                    l = bre.l(j, eaeVar);
                    break;
                case v28.n0 /* 51 */:
                    if (q(i5, i4, eaeVar)) {
                        i = i3 * 53;
                        k = Double.doubleToLongBits(((Double) bre.l(j, eaeVar)).doubleValue());
                        floatToIntBits = nae.b(k);
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case v28.o0 /* 52 */:
                    if (q(i5, i4, eaeVar)) {
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) bre.l(j, eaeVar)).floatValue());
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case v28.p0 /* 53 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eaeVar);
                    floatToIntBits = nae.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case v28.q0 /* 54 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eaeVar);
                    floatToIntBits = nae.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case v28.r0 /* 55 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eaeVar);
                    i3 = floatToIntBits + i;
                    break;
                case 56:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eaeVar);
                    floatToIntBits = nae.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case v28.t0 /* 57 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eaeVar);
                    i3 = floatToIntBits + i;
                    break;
                case v28.u0 /* 58 */:
                    if (q(i5, i4, eaeVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) bre.l(j, eaeVar)).booleanValue();
                        Charset charset2 = nae.a;
                        break;
                    } else {
                        break;
                    }
                case v28.v0 /* 59 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = ((String) bre.l(j, eaeVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case v28.w0 /* 60 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    l2 = bre.l(j, eaeVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case v28.x0 /* 61 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    l2 = bre.l(j, eaeVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case v28.y0 /* 62 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eaeVar);
                    i3 = floatToIntBits + i;
                    break;
                case v28.z0 /* 63 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eaeVar);
                    i3 = floatToIntBits + i;
                    break;
                case 64:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eaeVar);
                    i3 = floatToIntBits + i;
                    break;
                case 65:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eaeVar);
                    floatToIntBits = nae.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case v28.C0 /* 66 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eaeVar);
                    i3 = floatToIntBits + i;
                    break;
                case v28.D0 /* 67 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eaeVar);
                    floatToIntBits = nae.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case v28.E0 /* 68 */:
                    if (!q(i5, i4, eaeVar)) {
                        break;
                    }
                    l2 = bre.l(j, eaeVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
            }
        }
        this.m.getClass();
        return eaeVar.zzjp.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (nme.c(bre.l(r7, r11), bre.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (bre.k(r7, r11) == bre.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (bre.j(r7, r11) == bre.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (bre.k(r7, r11) == bre.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (bre.j(r7, r11) == bre.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (bre.j(r7, r11) == bre.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        if (bre.j(r7, r11) == bre.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (nme.c(bre.l(r7, r11), bre.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        if (nme.c(bre.l(r7, r11), bre.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (nme.c(bre.l(r7, r11), bre.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        if (r5.y(r7, r11) != r5.y(r7, r12)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
    
        if (bre.j(r7, r11) == bre.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        if (bre.k(r7, r11) == bre.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (bre.j(r7, r11) == bre.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016c, code lost:
    
        if (bre.k(r7, r11) == bre.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017f, code lost:
    
        if (bre.k(r7, r11) == bre.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        if (bre.j(r7, r11) == bre.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (bre.k(r7, r11) == bre.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (nme.c(bre.l(r7, r11), bre.l(r7, r12)) != false) goto L104;
     */
    @Override // cme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(eae eaeVar, eae eaeVar2) {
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
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (z(eaeVar, eaeVar2, i)) {
                            duc ducVar = bre.d;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (z(eaeVar, eaeVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (z(eaeVar, eaeVar2, i)) {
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
                    case v28.S /* 30 */:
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
                        z = nme.c(bre.l(j, eaeVar), bre.l(j, eaeVar2));
                        break;
                    case v28.n0 /* 51 */:
                    case v28.o0 /* 52 */:
                    case v28.p0 /* 53 */:
                    case v28.q0 /* 54 */:
                    case v28.r0 /* 55 */:
                    case 56:
                    case v28.t0 /* 57 */:
                    case v28.u0 /* 58 */:
                    case v28.v0 /* 59 */:
                    case v28.w0 /* 60 */:
                    case v28.x0 /* 61 */:
                    case v28.y0 /* 62 */:
                    case v28.z0 /* 63 */:
                    case 64:
                    case 65:
                    case v28.C0 /* 66 */:
                    case v28.D0 /* 67 */:
                    case v28.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (bre.j(j2, eaeVar) == bre.j(j2, eaeVar2)) {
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
                if (eaeVar.zzjp.equals(eaeVar2.zzjp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // cme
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
                    if ((z3 ? r(w, obj) : (i & i4) != 0 ? z : false) && !s(w).g(bre.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                } else {
                    if (i8 != 27) {
                        if (i8 == 60 || i8 == 68) {
                            if (q(i5, w, obj) && !s(w).g(bre.l(v & 1048575, obj))) {
                                return false;
                            }
                        } else if (i8 != 49) {
                            if (i8 == 50) {
                                Object l = bre.l(v & 1048575, obj);
                                this.n.getClass();
                                if (!((sge) l).isEmpty()) {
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
                    List list = (List) bre.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        cme s = s(w);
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, d2e d2eVar) {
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
            case v28.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Double.valueOf(Double.longBitsToDouble(dsf.h(i9, bArr)));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Float.valueOf(Float.intBitsToFloat(dsf.f(i10, bArr)));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.p0 /* 53 */:
            case v28.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                e = dsf.e(bArr, i, d2eVar);
                valueOf3 = Long.valueOf(d2eVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.r0 /* 55 */:
            case v28.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                e = dsf.d(bArr, i, d2eVar);
                valueOf3 = Integer.valueOf(d2eVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Long.valueOf(dsf.h(i9, bArr));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Integer.valueOf(dsf.f(i10, bArr));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                e = dsf.e(bArr, i, d2eVar);
                valueOf3 = Boolean.valueOf(d2eVar.b != 0);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                e = dsf.d(bArr, i, d2eVar);
                i11 = d2eVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & TLObject.FLAG_29) != 0) {
                    if (!sre.a.b(bArr, e, e + i11)) {
                        throw new ece("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, nae.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, d2eVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                valueOf3 = d2eVar.c;
                if (object != null) {
                    valueOf3 = nae.a(object, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                e = dsf.d(bArr, i, d2eVar);
                i11 = d2eVar.a;
                if (i11 == 0) {
                    valueOf3 = m4e.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = m4e.g(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int d = dsf.d(bArr, i, d2eVar);
                int i12 = d2eVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                e = dsf.d(bArr, i, d2eVar);
                int i13 = d2eVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                e = dsf.e(bArr, i, d2eVar);
                long j3 = d2eVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case v28.E0 /* 68 */:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, d2eVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj2 = d2eVar.c;
                    if (object != null) {
                        obj2 = nae.a(object, obj2);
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
    
        qac.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0181, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        r5.add(m4e.g(r9, r12, r11));
        r9 = r9 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9 >= r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r12 = dsf.d(r11, r9, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 != r23.a) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r9 = dsf.d(r11, r12, r23);
        r12 = r23.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        if (r12 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r5.add(m4e.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r5.add(m4e.c);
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
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, d2e d2eVar) {
        Unsafe unsafe = o;
        vbe vbeVar = (vbe) unsafe.getObject(obj, j2);
        if (!((o1e) vbeVar).a) {
            int size = vbeVar.size();
            vbeVar = vbeVar.i(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, vbeVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 19:
            case 36:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 25:
            case 42:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int d = dsf.d(bArr, i, d2eVar);
                        int i8 = d2eVar.a;
                        if (i8 != 0) {
                            String str = new String(bArr, d, i8, nae.a);
                            vbeVar.add(str);
                            d += i8;
                            while (d < i2) {
                                int d2 = dsf.d(bArr, d, d2eVar);
                                if (i3 != d2eVar.a) {
                                    return d;
                                }
                                d = dsf.d(bArr, d2, d2eVar);
                                i8 = d2eVar.a;
                                if (i8 != 0) {
                                    str = new String(bArr, d, i8, nae.a);
                                    vbeVar.add(str);
                                    d += i8;
                                    while (d < i2) {
                                    }
                                }
                            }
                            return d;
                        }
                        vbeVar.add("");
                    } else {
                        int d3 = dsf.d(bArr, i, d2eVar);
                        int i9 = d2eVar.a;
                        if (i9 != 0) {
                            int i10 = d3 + i9;
                            if (!sre.a.b(bArr, d3, i10)) {
                                throw new ece("Protocol message had invalid UTF-8.");
                            }
                            String str2 = new String(bArr, d3, i9, nae.a);
                            vbeVar.add(str2);
                            d3 = i10;
                            while (d3 < i2) {
                                int d4 = dsf.d(bArr, d3, d2eVar);
                                if (i3 != d2eVar.a) {
                                    return d3;
                                }
                                d3 = dsf.d(bArr, d4, d2eVar);
                                int i11 = d2eVar.a;
                                if (i11 != 0) {
                                    i10 = d3 + i11;
                                    if (!sre.a.b(bArr, d3, i10)) {
                                        throw new ece("Protocol message had invalid UTF-8.");
                                    }
                                    str2 = new String(bArr, d3, i11, nae.a);
                                    vbeVar.add(str2);
                                    d3 = i10;
                                    while (d3 < i2) {
                                    }
                                }
                            }
                            return d3;
                        }
                        vbeVar.add("");
                    }
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return k(s(i6), i3, bArr, i, i2, vbeVar, d2eVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int d5 = dsf.d(bArr, i, d2eVar);
                    int i12 = d2eVar.a;
                    break;
                }
                return i;
            case v28.S /* 30 */:
            case 44:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 33:
            case 47:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 34:
            case 48:
                if (i5 != 2) {
                }
                qac.n();
                return 0;
            case 49:
                if (i5 == 3) {
                    cme s = s(i6);
                    int i13 = (i3 & (-8)) | 4;
                    int l = l(s, bArr, i, i2, i13, d2eVar);
                    int i14 = i13;
                    d2e d2eVar2 = d2eVar;
                    vbeVar.add(d2eVar2.c);
                    while (l < i2) {
                        int d6 = dsf.d(bArr, l, d2eVar2);
                        if (i3 != d2eVar2.a) {
                            return l;
                        }
                        d2e d2eVar3 = d2eVar2;
                        int i15 = i14;
                        l = l(s, bArr, d6, i2, i15, d2eVar3);
                        vbeVar.add(d2eVar3.c);
                        i14 = i15;
                        d2eVar2 = d2eVar3;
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
    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, d2e d2eVar) {
        tie tieVar;
        Object obj2;
        int[] iArr;
        int i4;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        kpe kpeVar;
        int i10;
        int i11;
        int i12;
        byte[] bArr2;
        Unsafe unsafe2;
        int i13;
        d2e d2eVar2;
        Unsafe unsafe3;
        int i14;
        int g;
        byte[] bArr3;
        int i15;
        Object a;
        byte[] bArr4;
        int i16;
        d2e d2eVar3;
        int h;
        tie tieVar2 = this;
        Object obj3 = obj;
        byte[] bArr5 = bArr;
        int i17 = i2;
        d2e d2eVar4 = d2eVar;
        int i18 = -1;
        int i19 = i;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            int[] iArr2 = tieVar2.a;
            Unsafe unsafe4 = o;
            if (i19 < i17) {
                int i23 = i19 + 1;
                int i24 = bArr5[i19];
                if (i24 < 0) {
                    i23 = dsf.c(i24, bArr5, i23, d2eVar4);
                    i24 = d2eVar4.a;
                }
                int i25 = i24;
                int i26 = i23;
                int i27 = i25 >>> 3;
                int i28 = i25 & 7;
                int w = tieVar2.w(i27);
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
                                    bre.d.m(obj3, j, Double.longBitsToDouble(dsf.h(i13, bArr)));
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
                                    d2eVar4 = d2eVar;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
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
                                        eae eaeVar = (eae) obj2;
                                        kpeVar = eaeVar.zzjp;
                                        if (kpeVar == kpe.e) {
                                            kpeVar = kpe.b();
                                            eaeVar.zzjp = kpeVar;
                                        }
                                        int i35 = i21;
                                        int b = dsf.b(i35, bArr, i9, i2, kpeVar, d2eVar);
                                        i21 = i35;
                                        bArr5 = bArr;
                                        i17 = i2;
                                        tieVar2 = tieVar;
                                        i18 = i4;
                                        i19 = b;
                                        obj3 = obj2;
                                        d2eVar4 = d2eVar;
                                        break;
                                    }
                                }
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i13 = i26;
                                d2eVar2 = d2eVar;
                                if (i28 == 5) {
                                    bre.d.n(obj3, j, Float.intBitsToFloat(dsf.f(i13, bArr2)));
                                    i19 = i13 + 4;
                                    int i36 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36;
                                    i17 = i2;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar2 = (eae) obj2;
                                    kpeVar = eaeVar2.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i352 = i21;
                                    int b2 = dsf.b(i352, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i352;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b2;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                d2eVar2 = d2eVar;
                                if (i28 == 0) {
                                    int e = dsf.e(bArr, i13, d2eVar2);
                                    unsafe3.putLong(obj3, j, d2eVar2.b);
                                    int i37 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i37;
                                    i17 = i2;
                                    i19 = e;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar22 = (eae) obj2;
                                    kpeVar = eaeVar22.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i3522 = i21;
                                    int b22 = dsf.b(i3522, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i3522;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b22;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                d2eVar2 = d2eVar;
                                if (i28 == 0) {
                                    int d = dsf.d(bArr, i13, d2eVar2);
                                    unsafe3.putInt(obj3, j, d2eVar2.a);
                                    int i38 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i38;
                                    i17 = i2;
                                    i19 = d;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar222 = (eae) obj2;
                                    kpeVar = eaeVar222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i35222 = i21;
                                    int b222 = dsf.b(i35222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i35222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                d2eVar2 = d2eVar;
                                if (i28 == i10) {
                                    unsafe2.putLong(obj3, j, dsf.h(i14, bArr2));
                                    i19 = i14 + 8;
                                    int i362 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362;
                                    i17 = i2;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar2222 = (eae) obj2;
                                    kpeVar = eaeVar2222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i352222 = i21;
                                    int b2222 = dsf.b(i352222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i352222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b2222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                d2eVar2 = d2eVar;
                                if (i28 == 5) {
                                    unsafe2.putInt(obj3, j, dsf.f(i14, bArr2));
                                    i19 = i14 + 4;
                                    int i3622 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i3622;
                                    i17 = i2;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar22222 = (eae) obj2;
                                    kpeVar = eaeVar22222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i3522222 = i21;
                                    int b22222 = dsf.b(i3522222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i3522222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b22222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                d2eVar2 = d2eVar;
                                if (i28 == 0) {
                                    i19 = dsf.e(bArr2, i14, d2eVar2);
                                    bre.d.o(obj3, j, d2eVar2.b != 0 ? i10 : 0);
                                    int i36222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36222;
                                    i17 = i2;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar222222 = (eae) obj2;
                                    kpeVar = eaeVar222222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i35222222 = i21;
                                    int b222222 = dsf.b(i35222222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i35222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b222222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                d2eVar2 = d2eVar;
                                if (i28 == 2) {
                                    if ((i29 & TLObject.FLAG_29) == 0) {
                                        g = dsf.d(bArr2, i14, d2eVar2);
                                        int i39 = d2eVar2.a;
                                        if (i39 == 0) {
                                            d2eVar2.c = "";
                                        } else {
                                            d2eVar2.c = new String(bArr2, g, i39, nae.a);
                                            g += i39;
                                        }
                                    } else {
                                        g = dsf.g(bArr2, i14, d2eVar2);
                                    }
                                    i19 = g;
                                    unsafe2.putObject(obj3, j, d2eVar2.c);
                                    int i362222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362222;
                                    i17 = i2;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar2222222 = (eae) obj2;
                                    kpeVar = eaeVar2222222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i352222222 = i21;
                                    int b2222222 = dsf.b(i352222222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i352222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b2222222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                d2eVar2 = d2eVar;
                                if (i28 != 2) {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar22222222 = (eae) obj2;
                                    kpeVar = eaeVar22222222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i3522222222 = i21;
                                    int b22222222 = dsf.b(i3522222222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i3522222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b22222222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                } else {
                                    i19 = m(tieVar2.s(w), bArr3, i14, i15, d2eVar2);
                                    if ((i11 & i32) != 0) {
                                        a = nae.a(unsafe2.getObject(obj3, j), d2eVar2.c);
                                        unsafe2.putObject(obj3, j, a);
                                        int i40 = i12;
                                        i22 = i11 | i32;
                                        bArr5 = bArr3;
                                        i20 = i40;
                                        i17 = i15;
                                        d2eVar4 = d2eVar2;
                                        i18 = i4;
                                        i21 = i25;
                                        break;
                                    }
                                    a = d2eVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i402 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i402;
                                    i17 = i15;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                }
                                break;
                            case 10:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                d2eVar2 = d2eVar;
                                if (i28 == 2) {
                                    i19 = dsf.i(bArr3, i14, d2eVar2);
                                    a = d2eVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i4022 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i4022;
                                    i17 = i15;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar222222222 = (eae) obj2;
                                    kpeVar = eaeVar222222222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i35222222222 = i21;
                                    int b222222222 = dsf.b(i35222222222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i35222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b222222222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 12:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                d2eVar2 = d2eVar;
                                if (i28 == 0) {
                                    i19 = dsf.d(bArr3, i14, d2eVar2);
                                    int i41 = d2eVar2.a;
                                    tieVar2.u(w);
                                    unsafe2.putInt(obj3, j, i41);
                                    int i40222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i40222;
                                    i17 = i15;
                                    d2eVar4 = d2eVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar2222222222 = (eae) obj2;
                                    kpeVar = eaeVar2222222222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i352222222222 = i21;
                                    int b2222222222 = dsf.b(i352222222222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i352222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b2222222222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i14 = i26;
                                i16 = i2;
                                d2eVar3 = d2eVar;
                                unsafe2 = unsafe4;
                                if (i28 == 0) {
                                    i19 = dsf.d(bArr4, i14, d2eVar3);
                                    int i42 = d2eVar3.a;
                                    unsafe2.putInt(obj3, j, (i42 >>> 1) ^ (-(i42 & 1)));
                                    int i43 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i43;
                                    i17 = i16;
                                    d2eVar4 = d2eVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar22222222222 = (eae) obj2;
                                    kpeVar = eaeVar22222222222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i3522222222222 = i21;
                                    int b22222222222 = dsf.b(i3522222222222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i3522222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b22222222222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 16:
                                i16 = i2;
                                d2eVar3 = d2eVar;
                                if (i28 == 0) {
                                    int e2 = dsf.e(bArr, i26, d2eVar3);
                                    long j2 = d2eVar3.b;
                                    unsafe4.putLong(obj3, j, (j2 >>> i10) ^ (-(j2 & 1)));
                                    int i44 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i44;
                                    i19 = e2;
                                    i17 = i16;
                                    d2eVar4 = d2eVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar222222222222 = (eae) obj2;
                                    kpeVar = eaeVar222222222222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i35222222222222 = i21;
                                    int b222222222222 = dsf.b(i35222222222222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i35222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b222222222222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    i19 = l(tieVar2.s(w), bArr, i26, i2, (i27 << 3) | 4, d2eVar);
                                    i16 = i2;
                                    d2eVar3 = d2eVar;
                                    bArr4 = bArr;
                                    unsafe4.putObject(obj3, j, (i11 & i32) == 0 ? d2eVar3.c : nae.a(unsafe4.getObject(obj3, j), d2eVar3.c));
                                    int i432 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i432;
                                    i17 = i16;
                                    d2eVar4 = d2eVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    tieVar = tieVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eae eaeVar2222222222222 = (eae) obj2;
                                    kpeVar = eaeVar2222222222222.zzjp;
                                    if (kpeVar == kpe.e) {
                                    }
                                    int i352222222222222 = i21;
                                    int b2222222222222 = dsf.b(i352222222222222, bArr, i9, i2, kpeVar, d2eVar);
                                    i21 = i352222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    tieVar2 = tieVar;
                                    i18 = i4;
                                    i19 = b2222222222222;
                                    obj3 = obj2;
                                    d2eVar4 = d2eVar;
                                    break;
                                }
                                break;
                            default:
                                i13 = i26;
                                obj2 = obj3;
                                unsafe2 = unsafe4;
                                i5 = i3;
                                tieVar = tieVar2;
                                unsafe = unsafe2;
                                i20 = i12;
                                i9 = i13;
                                i21 = i25;
                                i22 = i11;
                                if (i21 != i5) {
                                }
                                eae eaeVar22222222222222 = (eae) obj2;
                                kpeVar = eaeVar22222222222222.zzjp;
                                if (kpeVar == kpe.e) {
                                }
                                int i3522222222222222 = i21;
                                int b22222222222222 = dsf.b(i3522222222222222, bArr, i9, i2, kpeVar, d2eVar);
                                i21 = i3522222222222222;
                                bArr5 = bArr;
                                i17 = i2;
                                tieVar2 = tieVar;
                                i18 = i4;
                                i19 = b22222222222222;
                                obj3 = obj2;
                                d2eVar4 = d2eVar;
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
                                h = tieVar2.i(obj2, bArr, i8, i2, i21, i27, i28, w, i29, i30, j, d2eVar);
                                obj3 = obj2;
                                if (h == i8) {
                                    i20 = i45;
                                    tieVar = tieVar2;
                                    obj2 = obj3;
                                } else {
                                    bArr5 = bArr;
                                    i20 = i45;
                                    i17 = i2;
                                    d2eVar4 = d2eVar;
                                    i19 = h;
                                    i18 = -1;
                                    i22 = i7;
                                }
                            } else {
                                unsafe = unsafe4;
                                i6 = i20;
                                i7 = i22;
                                if (i30 != 50) {
                                    h = tieVar2.h(obj2, bArr, i8, i2, i21, i27, i28, i29, i30, j, w, d2eVar);
                                    tieVar = tieVar2;
                                    obj2 = obj2;
                                    if (h == i8) {
                                        i20 = i6;
                                    } else {
                                        bArr5 = bArr;
                                        i20 = i6;
                                        i17 = i2;
                                        i19 = h;
                                        tieVar2 = tieVar;
                                        obj3 = obj2;
                                        i18 = -1;
                                        i22 = i7;
                                        d2eVar4 = d2eVar;
                                    }
                                } else {
                                    if (i28 == 2) {
                                        tieVar2.o(j, obj2, w);
                                        throw null;
                                    }
                                    tieVar = tieVar2;
                                    obj2 = obj2;
                                }
                            }
                            i9 = h;
                            i22 = i7;
                            i5 = i3;
                            if (i21 != i5) {
                            }
                            eae eaeVar222222222222222 = (eae) obj2;
                            kpeVar = eaeVar222222222222222.zzjp;
                            if (kpeVar == kpe.e) {
                            }
                            int i35222222222222222 = i21;
                            int b222222222222222 = dsf.b(i35222222222222222, bArr, i9, i2, kpeVar, d2eVar);
                            i21 = i35222222222222222;
                            bArr5 = bArr;
                            i17 = i2;
                            tieVar2 = tieVar;
                            i18 = i4;
                            i19 = b222222222222222;
                            obj3 = obj2;
                            d2eVar4 = d2eVar;
                        } else if (i28 == 2) {
                            vbe vbeVar = (vbe) unsafe4.getObject(obj2, j);
                            if (!((o1e) vbeVar).a) {
                                int size = vbeVar.size();
                                vbeVar = vbeVar.i(size == 0 ? 10 : size << 1);
                                unsafe4.putObject(obj2, j, vbeVar);
                            }
                            i21 = i25;
                            i17 = i2;
                            i19 = k(tieVar2.s(w), i25, bArr, i8, i2, vbeVar, d2eVar);
                            obj3 = obj2;
                            i18 = -1;
                            bArr5 = bArr;
                            d2eVar4 = d2eVar;
                        } else {
                            tieVar = tieVar2;
                            unsafe = unsafe4;
                            i6 = i20;
                            i21 = i25;
                            i7 = i22;
                        }
                    }
                } else {
                    tieVar = tieVar2;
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
                eae eaeVar2222222222222222 = (eae) obj2;
                kpeVar = eaeVar2222222222222222.zzjp;
                if (kpeVar == kpe.e) {
                }
                int i352222222222222222 = i21;
                int b2222222222222222 = dsf.b(i352222222222222222, bArr, i9, i2, kpeVar, d2eVar);
                i21 = i352222222222222222;
                bArr5 = bArr;
                i17 = i2;
                tieVar2 = tieVar;
                i18 = i4;
                i19 = b2222222222222222;
                obj3 = obj2;
                d2eVar4 = d2eVar;
            } else {
                tieVar = tieVar2;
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
        int[] iArr3 = tieVar.i;
        if (iArr3 != null) {
            for (int i46 : iArr3) {
                int i47 = iArr[i46];
                if (bre.l(tieVar.v(i46) & 1048575, obj2) != null) {
                    tieVar.u(i46);
                }
            }
        }
        if (i5 != 0 ? i19 > i17 || i21 != i5 : i19 != i17) {
            throw ece.b();
        }
        return i19;
    }

    public final void o(long j, Object obj, int i) {
        sge sgeVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((sge) object).a) {
            sge sgeVar2 = sge.b;
            if (sgeVar2.isEmpty()) {
                sgeVar = new sge();
            } else {
                sge sgeVar3 = new sge(sgeVar2);
                sgeVar3.a = true;
                sgeVar = sgeVar3;
            }
            fhe.a(sgeVar, object);
            unsafe.putObject(obj, j, sgeVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(eae eaeVar, eae eaeVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, eaeVar2)) {
            Object l = bre.l(v, eaeVar);
            Object l2 = bre.l(v, eaeVar2);
            if (l != null && l2 != null) {
                l2 = nae.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            bre.d(v, eaeVar, l2);
            x(eaeVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return bre.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
                    return bre.d.A(obj, j) != 0.0d;
                case 1:
                    if (bre.d.z(j, obj) != 0.0f) {
                    }
                    break;
                case 2:
                    if (bre.k(j, obj) != 0) {
                    }
                    break;
                case 3:
                    if (bre.k(j, obj) != 0) {
                    }
                    break;
                case 4:
                    if (bre.j(j, obj) != 0) {
                    }
                    break;
                case 5:
                    if (bre.k(j, obj) != 0) {
                    }
                    break;
                case 6:
                    if (bre.j(j, obj) != 0) {
                    }
                    break;
                case 7:
                    return bre.d.y(j, obj);
                case 8:
                    Object l = bre.l(j, obj);
                    if (!(l instanceof String)) {
                        if (l instanceof m4e) {
                            if (!m4e.c.equals(l)) {
                            }
                        }
                        qe8.d();
                        return false;
                    }
                    if (!((String) l).isEmpty()) {
                    }
                    break;
                case 9:
                    if (bre.l(j, obj) != null) {
                    }
                    break;
                case 10:
                    if (!m4e.c.equals(bre.l(j, obj))) {
                    }
                    break;
                case 11:
                    if (bre.j(j, obj) != 0) {
                    }
                    break;
                case 12:
                    if (bre.j(j, obj) != 0) {
                    }
                    break;
                case 13:
                    if (bre.j(j, obj) != 0) {
                    }
                    break;
                case 14:
                    if (bre.k(j, obj) != 0) {
                    }
                    break;
                case 15:
                    if (bre.j(j, obj) != 0) {
                    }
                    break;
                case 16:
                    if (bre.k(j, obj) != 0) {
                    }
                    break;
                case 17:
                    if (bre.l(j, obj) != null) {
                    }
                    break;
                default:
                    qe8.d();
                    return false;
            }
        } else {
            if ((bre.j(r6 & 1048575, obj) & (1 << (this.a[i + 2] >>> 20))) != 0) {
            }
        }
    }

    public final cme s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        cme cmeVar = (cme) objArr[i2];
        if (cmeVar != null) {
            return cmeVar;
        }
        cme a = ble.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final d1f u(int i) {
        return (d1f) this.b[((i / 4) << 1) + 1];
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

    public final void x(eae eaeVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        bre.c(j, eaeVar, bre.j(j, eaeVar) | (1 << (i2 >>> 20)));
    }

    public final void y(eae eaeVar, eae eaeVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, eaeVar2)) {
            Object l = bre.l(j, eaeVar);
            Object l2 = bre.l(j, eaeVar2);
            if (l != null && l2 != null) {
                bre.d(j, eaeVar, nae.a(l, l2));
                i2 = iArr[i + 2];
            } else {
                if (l2 == null) {
                    return;
                }
                bre.d(j, eaeVar, l2);
                i2 = iArr[i + 2];
            }
            bre.c(i2 & 1048575, eaeVar, i3);
        }
    }

    public final boolean z(eae eaeVar, eae eaeVar2, int i) {
        return r(i, eaeVar) == r(i, eaeVar2);
    }
}

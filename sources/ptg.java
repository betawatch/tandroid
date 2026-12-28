// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class ptg implements zwg {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final blg f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final sug k;
    public final yog l;
    public final n0h m;
    public final bsg n;

    static {
        Unsafe unsafe;
        Logger logger = y1h.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public ptg(int[] iArr, Object[] objArr, int i, int i2, int i3, blg blgVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, sug sugVar, yog yogVar, n0h n0hVar, phg phgVar, bsg bsgVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = sugVar;
        this.l = yogVar;
        this.m = n0hVar;
        this.f = blgVar;
        this.n = bsgVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) y1h.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) y1h.l(j, obj)).longValue();
    }

    public static int k(zwg zwgVar, int i, byte[] bArr, int i2, int i3, smg smgVar, bdg bdgVar) {
        int m = m(zwgVar, bArr, i2, i3, bdgVar);
        while (true) {
            smgVar.add(bdgVar.c);
            if (m >= i3) {
                break;
            }
            int d = r3i.d(bArr, m, bdgVar);
            if (i != bdgVar.a) {
                break;
            }
            m = m(zwgVar, bArr, d, i3, bdgVar);
        }
        return m;
    }

    public static int l(zwg zwgVar, byte[] bArr, int i, int i2, int i3, bdg bdgVar) {
        ptg ptgVar = (ptg) zwgVar;
        Object a = ptgVar.a();
        int j = ptgVar.j(a, bArr, i, i2, i3, bdgVar);
        ptgVar.b(a);
        bdgVar.c = a;
        return j;
    }

    public static int m(zwg zwgVar, byte[] bArr, int i, int i2, bdg bdgVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = r3i.c(i4, bArr, i3, bdgVar);
            i4 = bdgVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw bng.a();
        }
        Object a = zwgVar.a();
        int i6 = i5 + i4;
        zwgVar.c(a, bArr, i5, i6, bdgVar);
        zwgVar.b(a);
        bdgVar.c = a;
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
    public static ptg n(jwg jwgVar, sug sugVar, yog yogVar, n0h n0hVar, phg phgVar, bsg bsgVar) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        vjg vjgVar;
        int i4;
        int i5;
        Field b;
        int i6;
        int i7;
        Object obj;
        int i8;
        Field b2;
        Field b3;
        if (!(jwgVar instanceof jwg)) {
            wte.g();
            return null;
        }
        kwg kwgVar = jwgVar.b;
        int i9 = 1;
        boolean z = (kwgVar.d & 1) != 1;
        if (kwgVar.e == 0) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            int i10 = kwgVar.g;
            int i11 = kwgVar.h;
            i = kwgVar.k;
            i2 = i10;
            i3 = i11;
        }
        int[] iArr2 = new int[i << 2];
        Object[] objArr = new Object[i << 1];
        int i12 = kwgVar.i;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int i13 = kwgVar.l;
        int[] iArr4 = i13 > 0 ? new int[i13] : null;
        boolean a = kwgVar.a();
        Class cls = kwgVar.c;
        Object[] objArr2 = kwgVar.b;
        if (a) {
            int i14 = kwgVar.s;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= kwgVar.j || i15 >= ((i14 - i2) << 2)) {
                    int i18 = i9;
                    int i19 = kwgVar.u;
                    vjg vjgVar2 = vjg.s;
                    if (i19 <= vjgVar2.a) {
                        iArr = iArr2;
                        vjgVar = vjgVar2;
                        Field field = kwgVar.x;
                        i5f i5fVar = y1h.d;
                        int objectFieldOffset = (int) i5fVar.a.objectFieldOffset(field);
                        if ((kwgVar.d & 1) == i18 && kwgVar.u <= vjg.d.a) {
                            int i20 = (kwgVar.w / 32) + (kwgVar.f << 1);
                            Object obj2 = objArr2[i20];
                            if (obj2 instanceof Field) {
                                b = (Field) obj2;
                            } else {
                                b = kwg.b(cls, (String) obj2);
                                objArr2[i20] = b;
                            }
                            i5 = (int) i5fVar.a.objectFieldOffset(b);
                            i6 = kwgVar.w % 32;
                            i4 = objectFieldOffset;
                            iArr[i15] = kwgVar.s;
                            int i21 = i15 + 1;
                            int i22 = i5;
                            int i23 = kwgVar.t;
                            int i24 = i4;
                            int i25 = ((i23 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i23 & 256) == 0 ? TLObject.FLAG_28 : 0);
                            i7 = kwgVar.u;
                            iArr[i21] = i25 | (i7 << 20) | i24;
                            iArr[i15 + 2] = (i6 << 20) | i22;
                            obj = kwgVar.A;
                            if (obj == null) {
                                int i26 = (i15 / 4) << 1;
                                objArr[i26] = obj;
                                Object obj3 = kwgVar.y;
                                if (obj3 != null) {
                                    objArr[i26 + 1] = obj3;
                                } else {
                                    Object obj4 = kwgVar.z;
                                    if (obj4 != null) {
                                        objArr[i26 + 1] = obj4;
                                    }
                                }
                                i8 = 1;
                            } else {
                                Object obj5 = kwgVar.y;
                                if (obj5 != null) {
                                    i8 = 1;
                                    objArr[((i15 / 4) << 1) + 1] = obj5;
                                } else {
                                    i8 = 1;
                                    Object obj6 = kwgVar.z;
                                    if (obj6 != null) {
                                        objArr[((i15 / 4) << 1) + 1] = obj6;
                                    }
                                }
                            }
                            if (i7 != vjgVar.ordinal()) {
                                iArr3[i16] = i15;
                                i16++;
                            } else if (i7 >= 18 && i7 <= 49) {
                                iArr4[i17] = iArr[i21] & 1048575;
                                i17++;
                            }
                            if (kwgVar.a()) {
                                break;
                            }
                            i14 = kwgVar.s;
                        } else {
                            i4 = objectFieldOffset;
                            i5 = 0;
                        }
                    } else {
                        int i27 = kwgVar.v << 1;
                        Object obj7 = objArr2[i27];
                        if (obj7 instanceof Field) {
                            b2 = (Field) obj7;
                        } else {
                            b2 = kwg.b(cls, (String) obj7);
                            objArr2[i27] = b2;
                        }
                        i5f i5fVar2 = y1h.d;
                        iArr = iArr2;
                        vjgVar = vjgVar2;
                        int objectFieldOffset2 = (int) i5fVar2.a.objectFieldOffset(b2);
                        int i28 = (kwgVar.v << 1) + 1;
                        Object obj8 = objArr2[i28];
                        if (obj8 instanceof Field) {
                            b3 = (Field) obj8;
                        } else {
                            b3 = kwg.b(cls, (String) obj8);
                            objArr2[i28] = b3;
                        }
                        i5 = (int) i5fVar2.a.objectFieldOffset(b3);
                        i4 = objectFieldOffset2;
                    }
                    i6 = 0;
                    iArr[i15] = kwgVar.s;
                    int i212 = i15 + 1;
                    int i222 = i5;
                    int i232 = kwgVar.t;
                    int i242 = i4;
                    int i252 = ((i232 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i232 & 256) == 0 ? TLObject.FLAG_28 : 0);
                    i7 = kwgVar.u;
                    iArr[i212] = i252 | (i7 << 20) | i242;
                    iArr[i15 + 2] = (i6 << 20) | i222;
                    obj = kwgVar.A;
                    if (obj == null) {
                    }
                    if (i7 != vjgVar.ordinal()) {
                    }
                    if (kwgVar.a()) {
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
        return new ptg(iArr, objArr, i2, i3, kwgVar.j, jwgVar.a, z, kwgVar.m, iArr3, iArr4, sugVar, yogVar, n0hVar, phgVar, bsgVar);
    }

    @Override // zwg
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override // zwg
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = y1h.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((org) l).a = false;
                    y1h.d(v, obj, l);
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
        ((blg) obj).zzjp.d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    @Override // zwg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, bdg bdgVar) {
        int i3;
        int i4;
        h0h h0hVar;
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
        ptg ptgVar = this;
        byte[] bArr2 = bArr;
        int i6 = i2;
        bdg bdgVar2 = bdgVar;
        if (!ptgVar.g) {
            j(obj, bArr, i, i6, 0, bdgVar);
            return;
        }
        int i7 = i;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = bArr2[i7];
            if (i9 < 0) {
                i8 = r3i.c(i9, bArr2, i8, bdgVar2);
                i9 = bdgVar2.a;
            }
            int i10 = i9;
            int i11 = i8;
            int i12 = i10 >>> 3;
            int i13 = i10 & 7;
            int w = ptgVar.w(i12);
            if (w >= 0) {
                int i14 = ptgVar.a[w + 1];
                int i15 = (267386880 & i14) >>> 20;
                long j2 = 1048575 & i14;
                Unsafe unsafe3 = o;
                if (i15 <= 17) {
                    switch (i15) {
                        case 0:
                            if (i13 != 1) {
                                break;
                            } else {
                                y1h.d.m(obj, j2, Double.longBitsToDouble(r3i.h(i11, bArr2)));
                                i7 = i11 + 8;
                                break;
                            }
                        case 1:
                            if (i13 != 5) {
                                break;
                            } else {
                                y1h.d.n(obj, j2, Float.intBitsToFloat(r3i.f(i11, bArr2)));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = r3i.e(bArr2, i11, bdgVar2);
                                j = bdgVar2.b;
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
                                i5 = r3i.d(bArr2, i11, bdgVar2);
                                unsafe.putInt(obj3, j2, bdgVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i13 != 1) {
                                break;
                            } else {
                                unsafe3.putLong(obj, j2, r3i.h(i11, bArr2));
                                i5 = i11 + 8;
                                i7 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 != 5) {
                                break;
                            } else {
                                unsafe3.putInt(obj, j2, r3i.f(i11, bArr2));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = r3i.e(bArr2, i11, bdgVar2);
                                y1h.d.o(obj, j2, bdgVar2.b != 0);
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
                                    i5 = r3i.d(bArr2, i11, bdgVar2);
                                    int i16 = bdgVar2.a;
                                    if (i16 == 0) {
                                        bdgVar2.c = "";
                                    } else {
                                        bdgVar2.c = new String(bArr2, i5, i16, klg.a);
                                        i5 += i16;
                                    }
                                } else {
                                    i5 = r3i.g(bArr2, i11, bdgVar2);
                                }
                                a = bdgVar2.c;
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
                                i5 = m(ptgVar.s(w), bArr2, i11, i6, bdgVar2);
                                Object object = unsafe2.getObject(obj4, j2);
                                Object obj5 = bdgVar2.c;
                                if (object == null) {
                                    unsafe2.putObject(obj4, j2, obj5);
                                    i7 = i5;
                                    break;
                                } else {
                                    a = klg.a(object, obj5);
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
                                i5 = r3i.i(bArr2, i11, bdgVar2);
                                a = bdgVar2.c;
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
                                i5 = r3i.d(bArr2, i11, bdgVar2);
                                unsafe.putInt(obj3, j2, bdgVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 15:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = r3i.d(bArr2, i11, bdgVar2);
                                int i17 = bdgVar2.a;
                                unsafe3.putInt(obj, j2, (i17 >>> 1) ^ (-(i17 & 1)));
                                i7 = i5;
                                break;
                            }
                        case 16:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = r3i.e(bArr2, i11, bdgVar2);
                                long j3 = bdgVar2.b;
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
                        h = ptgVar.i(obj, bArr, i11, i2, i10, i12, i13, w, i14, i15, j2, bdgVar);
                        if (h != i11) {
                            bArr2 = bArr;
                            i6 = i2;
                            bdgVar2 = bdgVar;
                            i7 = h;
                        } else {
                            i4 = h;
                            blg blgVar = (blg) obj;
                            h0hVar = blgVar.zzjp;
                            if (h0hVar == h0h.e) {
                                h0hVar = h0h.b();
                                blgVar.zzjp = h0hVar;
                            }
                            bArr2 = bArr;
                            bdgVar2 = bdgVar;
                            i7 = r3i.b(i10, bArr, i4, i2, h0hVar, bdgVar);
                            i6 = i2;
                            ptgVar = this;
                        }
                    } else {
                        i3 = i11;
                        if (i15 != 50) {
                            h = ptgVar.h(obj, bArr, i3, i2, i10, i12, i13, i14, i15, j2, w, bdgVar);
                            if (h == i3) {
                                i4 = h;
                                blg blgVar2 = (blg) obj;
                                h0hVar = blgVar2.zzjp;
                                if (h0hVar == h0h.e) {
                                }
                                bArr2 = bArr;
                                bdgVar2 = bdgVar;
                                i7 = r3i.b(i10, bArr, i4, i2, h0hVar, bdgVar);
                                i6 = i2;
                                ptgVar = this;
                            } else {
                                ptgVar = this;
                                bArr2 = bArr;
                                i6 = i2;
                                bdgVar2 = bdgVar;
                                i7 = h;
                            }
                        } else if (i13 == 2) {
                            ptgVar.o(j2, obj, w);
                            throw null;
                        }
                    }
                } else if (i13 == 2) {
                    smg smgVar = (smg) unsafe3.getObject(obj, j2);
                    if (!((mcg) smgVar).a) {
                        int size = smgVar.size();
                        smgVar = smgVar.i(size == 0 ? 10 : size << 1);
                        unsafe3.putObject(obj, j2, smgVar);
                    }
                    i7 = k(ptgVar.s(w), i10, bArr2, i11, i6, smgVar, bdgVar2);
                    bArr2 = bArr;
                    i6 = i2;
                    bdgVar2 = bdgVar;
                } else {
                    i10 = i10;
                }
                i4 = i3;
                blg blgVar22 = (blg) obj;
                h0hVar = blgVar22.zzjp;
                if (h0hVar == h0h.e) {
                }
                bArr2 = bArr;
                bdgVar2 = bdgVar;
                i7 = r3i.b(i10, bArr, i4, i2, h0hVar, bdgVar);
                i6 = i2;
                ptgVar = this;
            }
            i3 = i11;
            i4 = i3;
            blg blgVar222 = (blg) obj;
            h0hVar = blgVar222.zzjp;
            if (h0hVar == h0h.e) {
            }
            bArr2 = bArr;
            bdgVar2 = bdgVar;
            i7 = r3i.b(i10, bArr, i4, i2, h0hVar, bdgVar);
            i6 = i2;
            ptgVar = this;
        }
        if (i7 != i6) {
            throw bng.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // zwg
    public final void d(blg blgVar, blg blgVar2) {
        blg blgVar3;
        long k;
        Unsafe unsafe;
        int i;
        blgVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                blg blgVar4 = blgVar;
                if (this.g) {
                    return;
                }
                kxg.a(this.m, blgVar4, blgVar2);
                return;
            }
            int v = v(i2);
            long j = v & 1048575;
            int i3 = iArr[i2];
            switch ((v & 267386880) >>> 20) {
                case 0:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    } else {
                        i5f i5fVar = y1h.d;
                        i5fVar.m(blgVar3, j, i5fVar.A(blgVar2, j));
                        x(blgVar3, i2);
                        break;
                    }
                case 1:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    } else {
                        i5f i5fVar2 = y1h.d;
                        i5fVar2.n(blgVar3, j, i5fVar2.z(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    }
                case 2:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    k = y1h.k(j, blgVar2);
                    unsafe = y1h.d.a;
                    unsafe.putLong(blgVar3, j, k);
                    x(blgVar3, i2);
                    break;
                case 3:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    k = y1h.k(j, blgVar2);
                    unsafe = y1h.d.a;
                    unsafe.putLong(blgVar3, j, k);
                    x(blgVar3, i2);
                    break;
                case 4:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                    x(blgVar3, i2);
                    break;
                case 5:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    k = y1h.k(j, blgVar2);
                    unsafe = y1h.d.a;
                    unsafe.putLong(blgVar3, j, k);
                    x(blgVar3, i2);
                    break;
                case 6:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                    x(blgVar3, i2);
                    break;
                case 7:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    } else {
                        i5f i5fVar3 = y1h.d;
                        i5fVar3.o(blgVar3, j, i5fVar3.y(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    }
                case 8:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    y1h.d(j, blgVar3, y1h.l(j, blgVar2));
                    x(blgVar3, i2);
                    break;
                case 9:
                    blgVar3 = blgVar;
                    p(blgVar3, blgVar2, i2);
                    break;
                case 10:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    y1h.d(j, blgVar3, y1h.l(j, blgVar2));
                    x(blgVar3, i2);
                    break;
                case 11:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                    x(blgVar3, i2);
                    break;
                case 12:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                    x(blgVar3, i2);
                    break;
                case 13:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                    x(blgVar3, i2);
                    break;
                case 14:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    k = y1h.k(j, blgVar2);
                    unsafe = y1h.d.a;
                    unsafe.putLong(blgVar3, j, k);
                    x(blgVar3, i2);
                    break;
                case 15:
                    blgVar3 = blgVar;
                    if (!r(i2, blgVar2)) {
                        break;
                    }
                    y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                    x(blgVar3, i2);
                    break;
                case 16:
                    if (r(i2, blgVar2)) {
                        k = y1h.k(j, blgVar2);
                        unsafe = y1h.d.a;
                        blgVar3 = blgVar;
                        unsafe.putLong(blgVar3, j, k);
                        x(blgVar3, i2);
                        break;
                    }
                    blgVar3 = blgVar;
                    break;
                case 17:
                    p(blgVar, blgVar2, i2);
                    blgVar3 = blgVar;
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
                    this.l.b(blgVar, blgVar2, j);
                    blgVar3 = blgVar;
                    break;
                case 50:
                    Class cls = kxg.a;
                    Object l = y1h.l(j, blgVar);
                    Object l2 = y1h.l(j, blgVar2);
                    this.n.getClass();
                    y1h.d(j, blgVar, bsg.a(l, l2));
                    blgVar3 = blgVar;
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
                    if (q(i3, i2, blgVar2)) {
                        y1h.d(j, blgVar, y1h.l(j, blgVar2));
                        i = iArr[i2 + 2];
                        y1h.c(i & 1048575, blgVar, i3);
                    }
                    blgVar3 = blgVar;
                    break;
                case yv7.w0 /* 60 */:
                case yv7.E0 /* 68 */:
                    y(blgVar, blgVar2, i2);
                    blgVar3 = blgVar;
                    break;
                case yv7.x0 /* 61 */:
                case yv7.y0 /* 62 */:
                case yv7.z0 /* 63 */:
                case 64:
                case 65:
                case yv7.C0 /* 66 */:
                case yv7.D0 /* 67 */:
                    if (q(i3, i2, blgVar2)) {
                        y1h.d(j, blgVar, y1h.l(j, blgVar2));
                        i = iArr[i2 + 2];
                        y1h.c(i & 1048575, blgVar, i3);
                    }
                    blgVar3 = blgVar;
                    break;
                default:
                    blgVar3 = blgVar;
                    break;
            }
            i2 += 4;
            blgVar = blgVar3;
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
    @Override // zwg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(blg blgVar) {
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
                    doubleToLongBits = Double.doubleToLongBits(y1h.d.A(blgVar, j));
                    floatToIntBits = klg.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 1:
                    i = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(y1h.d.z(j, blgVar));
                    i3 = floatToIntBits + i;
                    break;
                case 2:
                case 3:
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = y1h.k(j, blgVar);
                    floatToIntBits = klg.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 4:
                case 6:
                    i = i3 * 53;
                    floatToIntBits = y1h.j(j, blgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean y = y1h.d.y(j, blgVar);
                    Charset charset = klg.a;
                    break;
                case 8:
                    i = i3 * 53;
                    floatToIntBits = ((String) y1h.l(j, blgVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 9:
                    l = y1h.l(j, blgVar);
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
                case 50:
                    i = i3 * 53;
                    l2 = y1h.l(j, blgVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i3 * 53;
                    floatToIntBits = y1h.j(j, blgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 14:
                case 16:
                    i = i3 * 53;
                    k = y1h.k(j, blgVar);
                    floatToIntBits = klg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case 17:
                    l = y1h.l(j, blgVar);
                    break;
                case yv7.n0 /* 51 */:
                    if (q(i5, i4, blgVar)) {
                        i = i3 * 53;
                        k = Double.doubleToLongBits(((Double) y1h.l(j, blgVar)).doubleValue());
                        floatToIntBits = klg.b(k);
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.o0 /* 52 */:
                    if (q(i5, i4, blgVar)) {
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) y1h.l(j, blgVar)).floatValue());
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.p0 /* 53 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, blgVar);
                    floatToIntBits = klg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case yv7.q0 /* 54 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, blgVar);
                    floatToIntBits = klg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case yv7.r0 /* 55 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, blgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 56:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, blgVar);
                    floatToIntBits = klg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case yv7.t0 /* 57 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, blgVar);
                    i3 = floatToIntBits + i;
                    break;
                case yv7.u0 /* 58 */:
                    if (q(i5, i4, blgVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) y1h.l(j, blgVar)).booleanValue();
                        Charset charset2 = klg.a;
                        break;
                    } else {
                        break;
                    }
                case yv7.v0 /* 59 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = ((String) y1h.l(j, blgVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case yv7.w0 /* 60 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    l2 = y1h.l(j, blgVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case yv7.x0 /* 61 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    l2 = y1h.l(j, blgVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case yv7.y0 /* 62 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, blgVar);
                    i3 = floatToIntBits + i;
                    break;
                case yv7.z0 /* 63 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, blgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 64:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, blgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 65:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, blgVar);
                    floatToIntBits = klg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case yv7.C0 /* 66 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, blgVar);
                    i3 = floatToIntBits + i;
                    break;
                case yv7.D0 /* 67 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, blgVar);
                    floatToIntBits = klg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case yv7.E0 /* 68 */:
                    if (!q(i5, i4, blgVar)) {
                        break;
                    }
                    l2 = y1h.l(j, blgVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
            }
        }
        this.m.getClass();
        return blgVar.zzjp.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (kxg.c(y1h.l(r7, r11), y1h.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (y1h.k(r7, r11) == y1h.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (y1h.j(r7, r11) == y1h.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (y1h.k(r7, r11) == y1h.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (y1h.j(r7, r11) == y1h.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (y1h.j(r7, r11) == y1h.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        if (y1h.j(r7, r11) == y1h.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (kxg.c(y1h.l(r7, r11), y1h.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        if (kxg.c(y1h.l(r7, r11), y1h.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (kxg.c(y1h.l(r7, r11), y1h.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        if (r5.y(r7, r11) != r5.y(r7, r12)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
    
        if (y1h.j(r7, r11) == y1h.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        if (y1h.k(r7, r11) == y1h.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (y1h.j(r7, r11) == y1h.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016c, code lost:
    
        if (y1h.k(r7, r11) == y1h.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017f, code lost:
    
        if (y1h.k(r7, r11) == y1h.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        if (y1h.j(r7, r11) == y1h.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (y1h.k(r7, r11) == y1h.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (kxg.c(y1h.l(r7, r11), y1h.l(r7, r12)) != false) goto L104;
     */
    @Override // zwg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(blg blgVar, blg blgVar2) {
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
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (z(blgVar, blgVar2, i)) {
                            i5f i5fVar = y1h.d;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (z(blgVar, blgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (z(blgVar, blgVar2, i)) {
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
                    case 50:
                        z = kxg.c(y1h.l(j, blgVar), y1h.l(j, blgVar2));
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
                        long j2 = iArr[i + 2] & 1048575;
                        if (y1h.j(j2, blgVar) == y1h.j(j2, blgVar2)) {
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
                if (blgVar.zzjp.equals(blgVar2.zzjp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // zwg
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
                    if ((z3 ? r(w, obj) : (i & i4) != 0 ? z : false) && !s(w).g(y1h.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                } else {
                    if (i8 != 27) {
                        if (i8 == 60 || i8 == 68) {
                            if (q(i5, w, obj) && !s(w).g(y1h.l(v & 1048575, obj))) {
                                return false;
                            }
                        } else if (i8 != 49) {
                            if (i8 == 50) {
                                Object l = y1h.l(v & 1048575, obj);
                                this.n.getClass();
                                if (!((org) l).isEmpty()) {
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
                    List list = (List) y1h.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        zwg s = s(w);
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, bdg bdgVar) {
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
            case yv7.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Double.valueOf(Double.longBitsToDouble(r3i.h(i9, bArr)));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Float.valueOf(Float.intBitsToFloat(r3i.f(i10, bArr)));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.p0 /* 53 */:
            case yv7.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                e = r3i.e(bArr, i, bdgVar);
                valueOf3 = Long.valueOf(bdgVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.r0 /* 55 */:
            case yv7.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                e = r3i.d(bArr, i, bdgVar);
                valueOf3 = Integer.valueOf(bdgVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Long.valueOf(r3i.h(i9, bArr));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Integer.valueOf(r3i.f(i10, bArr));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                e = r3i.e(bArr, i, bdgVar);
                valueOf3 = Boolean.valueOf(bdgVar.b != 0);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                e = r3i.d(bArr, i, bdgVar);
                i11 = bdgVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & TLObject.FLAG_29) != 0) {
                    if (!p2h.a.b(bArr, e, e + i11)) {
                        throw new bng("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, klg.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, bdgVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                valueOf3 = bdgVar.c;
                if (object != null) {
                    valueOf3 = klg.a(object, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                e = r3i.d(bArr, i, bdgVar);
                i11 = bdgVar.a;
                if (i11 == 0) {
                    valueOf3 = ifg.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = ifg.g(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int d = r3i.d(bArr, i, bdgVar);
                int i12 = bdgVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                e = r3i.d(bArr, i, bdgVar);
                int i13 = bdgVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                e = r3i.e(bArr, i, bdgVar);
                long j3 = bdgVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case yv7.E0 /* 68 */:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, bdgVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj2 = bdgVar.c;
                    if (object != null) {
                        obj2 = klg.a(object, obj2);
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
    
        wte.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0181, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        r5.add(ifg.g(r9, r12, r11));
        r9 = r9 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9 >= r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r12 = r3i.d(r11, r9, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 != r23.a) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r9 = r3i.d(r11, r12, r23);
        r12 = r23.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        if (r12 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r5.add(ifg.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r5.add(ifg.c);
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
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, bdg bdgVar) {
        Unsafe unsafe = o;
        smg smgVar = (smg) unsafe.getObject(obj, j2);
        if (!((mcg) smgVar).a) {
            int size = smgVar.size();
            smgVar = smgVar.i(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, smgVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 19:
            case 36:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 25:
            case 42:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int d = r3i.d(bArr, i, bdgVar);
                        int i8 = bdgVar.a;
                        if (i8 != 0) {
                            String str = new String(bArr, d, i8, klg.a);
                            smgVar.add(str);
                            d += i8;
                            while (d < i2) {
                                int d2 = r3i.d(bArr, d, bdgVar);
                                if (i3 != bdgVar.a) {
                                    return d;
                                }
                                d = r3i.d(bArr, d2, bdgVar);
                                i8 = bdgVar.a;
                                if (i8 != 0) {
                                    str = new String(bArr, d, i8, klg.a);
                                    smgVar.add(str);
                                    d += i8;
                                    while (d < i2) {
                                    }
                                }
                            }
                            return d;
                        }
                        smgVar.add("");
                    } else {
                        int d3 = r3i.d(bArr, i, bdgVar);
                        int i9 = bdgVar.a;
                        if (i9 != 0) {
                            int i10 = d3 + i9;
                            if (!p2h.a.b(bArr, d3, i10)) {
                                throw new bng("Protocol message had invalid UTF-8.");
                            }
                            String str2 = new String(bArr, d3, i9, klg.a);
                            smgVar.add(str2);
                            d3 = i10;
                            while (d3 < i2) {
                                int d4 = r3i.d(bArr, d3, bdgVar);
                                if (i3 != bdgVar.a) {
                                    return d3;
                                }
                                d3 = r3i.d(bArr, d4, bdgVar);
                                int i11 = bdgVar.a;
                                if (i11 != 0) {
                                    i10 = d3 + i11;
                                    if (!p2h.a.b(bArr, d3, i10)) {
                                        throw new bng("Protocol message had invalid UTF-8.");
                                    }
                                    str2 = new String(bArr, d3, i11, klg.a);
                                    smgVar.add(str2);
                                    d3 = i10;
                                    while (d3 < i2) {
                                    }
                                }
                            }
                            return d3;
                        }
                        smgVar.add("");
                    }
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return k(s(i6), i3, bArr, i, i2, smgVar, bdgVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int d5 = r3i.d(bArr, i, bdgVar);
                    int i12 = bdgVar.a;
                    break;
                }
                return i;
            case yv7.S /* 30 */:
            case 44:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 33:
            case 47:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 34:
            case 48:
                if (i5 != 2) {
                }
                wte.g();
                return 0;
            case 49:
                if (i5 == 3) {
                    zwg s = s(i6);
                    int i13 = (i3 & (-8)) | 4;
                    int l = l(s, bArr, i, i2, i13, bdgVar);
                    int i14 = i13;
                    bdg bdgVar2 = bdgVar;
                    smgVar.add(bdgVar2.c);
                    while (l < i2) {
                        int d6 = r3i.d(bArr, l, bdgVar2);
                        if (i3 != bdgVar2.a) {
                            return l;
                        }
                        bdg bdgVar3 = bdgVar2;
                        int i15 = i14;
                        l = l(s, bArr, d6, i2, i15, bdgVar3);
                        smgVar.add(bdgVar3.c);
                        i14 = i15;
                        bdgVar2 = bdgVar3;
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
    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, bdg bdgVar) {
        ptg ptgVar;
        Object obj2;
        int[] iArr;
        int i4;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        h0h h0hVar;
        int i10;
        int i11;
        int i12;
        byte[] bArr2;
        Unsafe unsafe2;
        int i13;
        bdg bdgVar2;
        Unsafe unsafe3;
        int i14;
        int g;
        byte[] bArr3;
        int i15;
        Object a;
        byte[] bArr4;
        int i16;
        bdg bdgVar3;
        int h;
        ptg ptgVar2 = this;
        Object obj3 = obj;
        byte[] bArr5 = bArr;
        int i17 = i2;
        bdg bdgVar4 = bdgVar;
        int i18 = -1;
        int i19 = i;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            int[] iArr2 = ptgVar2.a;
            Unsafe unsafe4 = o;
            if (i19 < i17) {
                int i23 = i19 + 1;
                int i24 = bArr5[i19];
                if (i24 < 0) {
                    i23 = r3i.c(i24, bArr5, i23, bdgVar4);
                    i24 = bdgVar4.a;
                }
                int i25 = i24;
                int i26 = i23;
                int i27 = i25 >>> 3;
                int i28 = i25 & 7;
                int w = ptgVar2.w(i27);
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
                                    y1h.d.m(obj3, j, Double.longBitsToDouble(r3i.h(i13, bArr)));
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
                                    bdgVar4 = bdgVar;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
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
                                        blg blgVar = (blg) obj2;
                                        h0hVar = blgVar.zzjp;
                                        if (h0hVar == h0h.e) {
                                            h0hVar = h0h.b();
                                            blgVar.zzjp = h0hVar;
                                        }
                                        int i35 = i21;
                                        int b = r3i.b(i35, bArr, i9, i2, h0hVar, bdgVar);
                                        i21 = i35;
                                        bArr5 = bArr;
                                        i17 = i2;
                                        ptgVar2 = ptgVar;
                                        i18 = i4;
                                        i19 = b;
                                        obj3 = obj2;
                                        bdgVar4 = bdgVar;
                                        break;
                                    }
                                }
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i13 = i26;
                                bdgVar2 = bdgVar;
                                if (i28 == 5) {
                                    y1h.d.n(obj3, j, Float.intBitsToFloat(r3i.f(i13, bArr2)));
                                    i19 = i13 + 4;
                                    int i36 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36;
                                    i17 = i2;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar2 = (blg) obj2;
                                    h0hVar = blgVar2.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i352 = i21;
                                    int b2 = r3i.b(i352, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i352;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b2;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                bdgVar2 = bdgVar;
                                if (i28 == 0) {
                                    int e = r3i.e(bArr, i13, bdgVar2);
                                    unsafe3.putLong(obj3, j, bdgVar2.b);
                                    int i37 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i37;
                                    i17 = i2;
                                    i19 = e;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar22 = (blg) obj2;
                                    h0hVar = blgVar22.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i3522 = i21;
                                    int b22 = r3i.b(i3522, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i3522;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b22;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                bdgVar2 = bdgVar;
                                if (i28 == 0) {
                                    int d = r3i.d(bArr, i13, bdgVar2);
                                    unsafe3.putInt(obj3, j, bdgVar2.a);
                                    int i38 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i38;
                                    i17 = i2;
                                    i19 = d;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar222 = (blg) obj2;
                                    h0hVar = blgVar222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i35222 = i21;
                                    int b222 = r3i.b(i35222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i35222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                bdgVar2 = bdgVar;
                                if (i28 == i10) {
                                    unsafe2.putLong(obj3, j, r3i.h(i14, bArr2));
                                    i19 = i14 + 8;
                                    int i362 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362;
                                    i17 = i2;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar2222 = (blg) obj2;
                                    h0hVar = blgVar2222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i352222 = i21;
                                    int b2222 = r3i.b(i352222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i352222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b2222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                bdgVar2 = bdgVar;
                                if (i28 == 5) {
                                    unsafe2.putInt(obj3, j, r3i.f(i14, bArr2));
                                    i19 = i14 + 4;
                                    int i3622 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i3622;
                                    i17 = i2;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar22222 = (blg) obj2;
                                    h0hVar = blgVar22222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i3522222 = i21;
                                    int b22222 = r3i.b(i3522222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i3522222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b22222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                bdgVar2 = bdgVar;
                                if (i28 == 0) {
                                    i19 = r3i.e(bArr2, i14, bdgVar2);
                                    y1h.d.o(obj3, j, bdgVar2.b != 0 ? i10 : 0);
                                    int i36222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36222;
                                    i17 = i2;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar222222 = (blg) obj2;
                                    h0hVar = blgVar222222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i35222222 = i21;
                                    int b222222 = r3i.b(i35222222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i35222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b222222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                bdgVar2 = bdgVar;
                                if (i28 == 2) {
                                    if ((i29 & TLObject.FLAG_29) == 0) {
                                        g = r3i.d(bArr2, i14, bdgVar2);
                                        int i39 = bdgVar2.a;
                                        if (i39 == 0) {
                                            bdgVar2.c = "";
                                        } else {
                                            bdgVar2.c = new String(bArr2, g, i39, klg.a);
                                            g += i39;
                                        }
                                    } else {
                                        g = r3i.g(bArr2, i14, bdgVar2);
                                    }
                                    i19 = g;
                                    unsafe2.putObject(obj3, j, bdgVar2.c);
                                    int i362222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362222;
                                    i17 = i2;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar2222222 = (blg) obj2;
                                    h0hVar = blgVar2222222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i352222222 = i21;
                                    int b2222222 = r3i.b(i352222222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i352222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b2222222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                bdgVar2 = bdgVar;
                                if (i28 != 2) {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar22222222 = (blg) obj2;
                                    h0hVar = blgVar22222222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i3522222222 = i21;
                                    int b22222222 = r3i.b(i3522222222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i3522222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b22222222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                } else {
                                    i19 = m(ptgVar2.s(w), bArr3, i14, i15, bdgVar2);
                                    if ((i11 & i32) != 0) {
                                        a = klg.a(unsafe2.getObject(obj3, j), bdgVar2.c);
                                        unsafe2.putObject(obj3, j, a);
                                        int i40 = i12;
                                        i22 = i11 | i32;
                                        bArr5 = bArr3;
                                        i20 = i40;
                                        i17 = i15;
                                        bdgVar4 = bdgVar2;
                                        i18 = i4;
                                        i21 = i25;
                                        break;
                                    }
                                    a = bdgVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i402 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i402;
                                    i17 = i15;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                }
                                break;
                            case 10:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                bdgVar2 = bdgVar;
                                if (i28 == 2) {
                                    i19 = r3i.i(bArr3, i14, bdgVar2);
                                    a = bdgVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i4022 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i4022;
                                    i17 = i15;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar222222222 = (blg) obj2;
                                    h0hVar = blgVar222222222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i35222222222 = i21;
                                    int b222222222 = r3i.b(i35222222222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i35222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b222222222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 12:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                bdgVar2 = bdgVar;
                                if (i28 == 0) {
                                    i19 = r3i.d(bArr3, i14, bdgVar2);
                                    int i41 = bdgVar2.a;
                                    ptgVar2.u(w);
                                    unsafe2.putInt(obj3, j, i41);
                                    int i40222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i40222;
                                    i17 = i15;
                                    bdgVar4 = bdgVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar2222222222 = (blg) obj2;
                                    h0hVar = blgVar2222222222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i352222222222 = i21;
                                    int b2222222222 = r3i.b(i352222222222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i352222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b2222222222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i14 = i26;
                                i16 = i2;
                                bdgVar3 = bdgVar;
                                unsafe2 = unsafe4;
                                if (i28 == 0) {
                                    i19 = r3i.d(bArr4, i14, bdgVar3);
                                    int i42 = bdgVar3.a;
                                    unsafe2.putInt(obj3, j, (i42 >>> 1) ^ (-(i42 & 1)));
                                    int i43 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i43;
                                    i17 = i16;
                                    bdgVar4 = bdgVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar22222222222 = (blg) obj2;
                                    h0hVar = blgVar22222222222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i3522222222222 = i21;
                                    int b22222222222 = r3i.b(i3522222222222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i3522222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b22222222222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 16:
                                i16 = i2;
                                bdgVar3 = bdgVar;
                                if (i28 == 0) {
                                    int e2 = r3i.e(bArr, i26, bdgVar3);
                                    long j2 = bdgVar3.b;
                                    unsafe4.putLong(obj3, j, (j2 >>> i10) ^ (-(j2 & 1)));
                                    int i44 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i44;
                                    i19 = e2;
                                    i17 = i16;
                                    bdgVar4 = bdgVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar222222222222 = (blg) obj2;
                                    h0hVar = blgVar222222222222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i35222222222222 = i21;
                                    int b222222222222 = r3i.b(i35222222222222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i35222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b222222222222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    i19 = l(ptgVar2.s(w), bArr, i26, i2, (i27 << 3) | 4, bdgVar);
                                    i16 = i2;
                                    bdgVar3 = bdgVar;
                                    bArr4 = bArr;
                                    unsafe4.putObject(obj3, j, (i11 & i32) == 0 ? bdgVar3.c : klg.a(unsafe4.getObject(obj3, j), bdgVar3.c));
                                    int i432 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i432;
                                    i17 = i16;
                                    bdgVar4 = bdgVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    ptgVar = ptgVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    blg blgVar2222222222222 = (blg) obj2;
                                    h0hVar = blgVar2222222222222.zzjp;
                                    if (h0hVar == h0h.e) {
                                    }
                                    int i352222222222222 = i21;
                                    int b2222222222222 = r3i.b(i352222222222222, bArr, i9, i2, h0hVar, bdgVar);
                                    i21 = i352222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    ptgVar2 = ptgVar;
                                    i18 = i4;
                                    i19 = b2222222222222;
                                    obj3 = obj2;
                                    bdgVar4 = bdgVar;
                                    break;
                                }
                                break;
                            default:
                                i13 = i26;
                                obj2 = obj3;
                                unsafe2 = unsafe4;
                                i5 = i3;
                                ptgVar = ptgVar2;
                                unsafe = unsafe2;
                                i20 = i12;
                                i9 = i13;
                                i21 = i25;
                                i22 = i11;
                                if (i21 != i5) {
                                }
                                blg blgVar22222222222222 = (blg) obj2;
                                h0hVar = blgVar22222222222222.zzjp;
                                if (h0hVar == h0h.e) {
                                }
                                int i3522222222222222 = i21;
                                int b22222222222222 = r3i.b(i3522222222222222, bArr, i9, i2, h0hVar, bdgVar);
                                i21 = i3522222222222222;
                                bArr5 = bArr;
                                i17 = i2;
                                ptgVar2 = ptgVar;
                                i18 = i4;
                                i19 = b22222222222222;
                                obj3 = obj2;
                                bdgVar4 = bdgVar;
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
                                h = ptgVar2.i(obj2, bArr, i8, i2, i21, i27, i28, w, i29, i30, j, bdgVar);
                                obj3 = obj2;
                                if (h == i8) {
                                    i20 = i45;
                                    ptgVar = ptgVar2;
                                    obj2 = obj3;
                                } else {
                                    bArr5 = bArr;
                                    i20 = i45;
                                    i17 = i2;
                                    bdgVar4 = bdgVar;
                                    i19 = h;
                                    i18 = -1;
                                    i22 = i7;
                                }
                            } else {
                                unsafe = unsafe4;
                                i6 = i20;
                                i7 = i22;
                                if (i30 != 50) {
                                    h = ptgVar2.h(obj2, bArr, i8, i2, i21, i27, i28, i29, i30, j, w, bdgVar);
                                    ptgVar = ptgVar2;
                                    obj2 = obj2;
                                    if (h == i8) {
                                        i20 = i6;
                                    } else {
                                        bArr5 = bArr;
                                        i20 = i6;
                                        i17 = i2;
                                        i19 = h;
                                        ptgVar2 = ptgVar;
                                        obj3 = obj2;
                                        i18 = -1;
                                        i22 = i7;
                                        bdgVar4 = bdgVar;
                                    }
                                } else {
                                    if (i28 == 2) {
                                        ptgVar2.o(j, obj2, w);
                                        throw null;
                                    }
                                    ptgVar = ptgVar2;
                                    obj2 = obj2;
                                }
                            }
                            i9 = h;
                            i22 = i7;
                            i5 = i3;
                            if (i21 != i5) {
                            }
                            blg blgVar222222222222222 = (blg) obj2;
                            h0hVar = blgVar222222222222222.zzjp;
                            if (h0hVar == h0h.e) {
                            }
                            int i35222222222222222 = i21;
                            int b222222222222222 = r3i.b(i35222222222222222, bArr, i9, i2, h0hVar, bdgVar);
                            i21 = i35222222222222222;
                            bArr5 = bArr;
                            i17 = i2;
                            ptgVar2 = ptgVar;
                            i18 = i4;
                            i19 = b222222222222222;
                            obj3 = obj2;
                            bdgVar4 = bdgVar;
                        } else if (i28 == 2) {
                            smg smgVar = (smg) unsafe4.getObject(obj2, j);
                            if (!((mcg) smgVar).a) {
                                int size = smgVar.size();
                                smgVar = smgVar.i(size == 0 ? 10 : size << 1);
                                unsafe4.putObject(obj2, j, smgVar);
                            }
                            i21 = i25;
                            i17 = i2;
                            i19 = k(ptgVar2.s(w), i25, bArr, i8, i2, smgVar, bdgVar);
                            obj3 = obj2;
                            i18 = -1;
                            bArr5 = bArr;
                            bdgVar4 = bdgVar;
                        } else {
                            ptgVar = ptgVar2;
                            unsafe = unsafe4;
                            i6 = i20;
                            i21 = i25;
                            i7 = i22;
                        }
                    }
                } else {
                    ptgVar = ptgVar2;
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
                blg blgVar2222222222222222 = (blg) obj2;
                h0hVar = blgVar2222222222222222.zzjp;
                if (h0hVar == h0h.e) {
                }
                int i352222222222222222 = i21;
                int b2222222222222222 = r3i.b(i352222222222222222, bArr, i9, i2, h0hVar, bdgVar);
                i21 = i352222222222222222;
                bArr5 = bArr;
                i17 = i2;
                ptgVar2 = ptgVar;
                i18 = i4;
                i19 = b2222222222222222;
                obj3 = obj2;
                bdgVar4 = bdgVar;
            } else {
                ptgVar = ptgVar2;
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
        int[] iArr3 = ptgVar.i;
        if (iArr3 != null) {
            for (int i46 : iArr3) {
                int i47 = iArr[i46];
                if (y1h.l(ptgVar.v(i46) & 1048575, obj2) != null) {
                    ptgVar.u(i46);
                }
            }
        }
        if (i5 != 0 ? i19 > i17 || i21 != i5 : i19 != i17) {
            throw bng.b();
        }
        return i19;
    }

    public final void o(long j, Object obj, int i) {
        org orgVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((org) object).a) {
            org orgVar2 = org.b;
            if (orgVar2.isEmpty()) {
                orgVar = new org();
            } else {
                org orgVar3 = new org(orgVar2);
                orgVar3.a = true;
                orgVar = orgVar3;
            }
            bsg.a(orgVar, object);
            unsafe.putObject(obj, j, orgVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(blg blgVar, blg blgVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, blgVar2)) {
            Object l = y1h.l(v, blgVar);
            Object l2 = y1h.l(v, blgVar2);
            if (l != null && l2 != null) {
                l2 = klg.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            y1h.d(v, blgVar, l2);
            x(blgVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return y1h.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
                    return y1h.d.A(obj, j) != 0.0d;
                case 1:
                    if (y1h.d.z(j, obj) != 0.0f) {
                    }
                    break;
                case 2:
                    if (y1h.k(j, obj) != 0) {
                    }
                    break;
                case 3:
                    if (y1h.k(j, obj) != 0) {
                    }
                    break;
                case 4:
                    if (y1h.j(j, obj) != 0) {
                    }
                    break;
                case 5:
                    if (y1h.k(j, obj) != 0) {
                    }
                    break;
                case 6:
                    if (y1h.j(j, obj) != 0) {
                    }
                    break;
                case 7:
                    return y1h.d.y(j, obj);
                case 8:
                    Object l = y1h.l(j, obj);
                    if (!(l instanceof String)) {
                        if (l instanceof ifg) {
                            if (!ifg.c.equals(l)) {
                            }
                        }
                        q78.d();
                        return false;
                    }
                    if (!((String) l).isEmpty()) {
                    }
                    break;
                case 9:
                    if (y1h.l(j, obj) != null) {
                    }
                    break;
                case 10:
                    if (!ifg.c.equals(y1h.l(j, obj))) {
                    }
                    break;
                case 11:
                    if (y1h.j(j, obj) != 0) {
                    }
                    break;
                case 12:
                    if (y1h.j(j, obj) != 0) {
                    }
                    break;
                case 13:
                    if (y1h.j(j, obj) != 0) {
                    }
                    break;
                case 14:
                    if (y1h.k(j, obj) != 0) {
                    }
                    break;
                case 15:
                    if (y1h.j(j, obj) != 0) {
                    }
                    break;
                case 16:
                    if (y1h.k(j, obj) != 0) {
                    }
                    break;
                case 17:
                    if (y1h.l(j, obj) != null) {
                    }
                    break;
                default:
                    q78.d();
                    return false;
            }
        } else {
            if ((y1h.j(r6 & 1048575, obj) & (1 << (this.a[i + 2] >>> 20))) != 0) {
            }
        }
    }

    public final zwg s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        zwg zwgVar = (zwg) objArr[i2];
        if (zwgVar != null) {
            return zwgVar;
        }
        zwg a = xvg.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final zbh u(int i) {
        return (zbh) this.b[((i / 4) << 1) + 1];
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

    public final void x(blg blgVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        y1h.c(j, blgVar, y1h.j(j, blgVar) | (1 << (i2 >>> 20)));
    }

    public final void y(blg blgVar, blg blgVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, blgVar2)) {
            Object l = y1h.l(j, blgVar);
            Object l2 = y1h.l(j, blgVar2);
            if (l != null && l2 != null) {
                y1h.d(j, blgVar, klg.a(l, l2));
                i2 = iArr[i + 2];
            } else {
                if (l2 == null) {
                    return;
                }
                y1h.d(j, blgVar, l2);
                i2 = iArr[i + 2];
            }
            y1h.c(i2 & 1048575, blgVar, i3);
        }
    }

    public final boolean z(blg blgVar, blg blgVar2, int i) {
        return r(i, blgVar) == r(i, blgVar2);
    }
}

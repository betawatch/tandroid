// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class u2e implements d6e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final eud f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final w3e k;
    public final cyd l;
    public final r9e m;
    public final g1e n;

    static {
        Unsafe unsafe;
        Logger logger = cbe.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public u2e(int[] iArr, Object[] objArr, int i, int i2, int i3, eud eudVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, w3e w3eVar, cyd cydVar, r9e r9eVar, tqd tqdVar, g1e g1eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = w3eVar;
        this.l = cydVar;
        this.m = r9eVar;
        this.f = eudVar;
        this.n = g1eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) cbe.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) cbe.l(j, obj)).longValue();
    }

    public static int k(d6e d6eVar, int i, byte[] bArr, int i2, int i3, vvd vvdVar, dmd dmdVar) {
        int m = m(d6eVar, bArr, i2, i3, dmdVar);
        while (true) {
            vvdVar.add(dmdVar.c);
            if (m >= i3) {
                break;
            }
            int d = dbf.d(bArr, m, dmdVar);
            if (i != dmdVar.a) {
                break;
            }
            m = m(d6eVar, bArr, d, i3, dmdVar);
        }
        return m;
    }

    public static int l(d6e d6eVar, byte[] bArr, int i, int i2, int i3, dmd dmdVar) {
        u2e u2eVar = (u2e) d6eVar;
        Object a = u2eVar.a();
        int j = u2eVar.j(a, bArr, i, i2, i3, dmdVar);
        u2eVar.b(a);
        dmdVar.c = a;
        return j;
    }

    public static int m(d6e d6eVar, byte[] bArr, int i, int i2, dmd dmdVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = dbf.c(i4, bArr, i3, dmdVar);
            i4 = dmdVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw ewd.a();
        }
        Object a = d6eVar.a();
        int i6 = i5 + i4;
        d6eVar.c(a, bArr, i5, i6, dmdVar);
        d6eVar.b(a);
        dmdVar.c = a;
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
    public static u2e n(n5e n5eVar, w3e w3eVar, cyd cydVar, r9e r9eVar, tqd tqdVar, g1e g1eVar) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        ysd ysdVar;
        int i4;
        int i5;
        Field b;
        int i6;
        int i7;
        Object obj;
        int i8;
        Field b2;
        Field b3;
        if (!(n5eVar instanceof n5e)) {
            rkc.c();
            return null;
        }
        o5e o5eVar = n5eVar.b;
        int i9 = 1;
        boolean z = (o5eVar.d & 1) != 1;
        if (o5eVar.e == 0) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            int i10 = o5eVar.g;
            int i11 = o5eVar.h;
            i = o5eVar.k;
            i2 = i10;
            i3 = i11;
        }
        int[] iArr2 = new int[i << 2];
        Object[] objArr = new Object[i << 1];
        int i12 = o5eVar.i;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int i13 = o5eVar.l;
        int[] iArr4 = i13 > 0 ? new int[i13] : null;
        boolean a = o5eVar.a();
        Class cls = o5eVar.c;
        Object[] objArr2 = o5eVar.b;
        if (a) {
            int i14 = o5eVar.s;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= o5eVar.j || i15 >= ((i14 - i2) << 2)) {
                    int i18 = i9;
                    int i19 = o5eVar.u;
                    ysd ysdVar2 = ysd.s;
                    if (i19 <= ysdVar2.a) {
                        iArr = iArr2;
                        ysdVar = ysdVar2;
                        Field field = o5eVar.x;
                        cgc cgcVar = cbe.d;
                        int objectFieldOffset = (int) cgcVar.a.objectFieldOffset(field);
                        if ((o5eVar.d & 1) == i18 && o5eVar.u <= ysd.d.a) {
                            int i20 = (o5eVar.w / 32) + (o5eVar.f << 1);
                            Object obj2 = objArr2[i20];
                            if (obj2 instanceof Field) {
                                b = (Field) obj2;
                            } else {
                                b = o5e.b(cls, (String) obj2);
                                objArr2[i20] = b;
                            }
                            i5 = (int) cgcVar.a.objectFieldOffset(b);
                            i6 = o5eVar.w % 32;
                            i4 = objectFieldOffset;
                            iArr[i15] = o5eVar.s;
                            int i21 = i15 + 1;
                            int i22 = i5;
                            int i23 = o5eVar.t;
                            int i24 = i4;
                            int i25 = ((i23 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i23 & 256) == 0 ? TLObject.FLAG_28 : 0);
                            i7 = o5eVar.u;
                            iArr[i21] = i25 | (i7 << 20) | i24;
                            iArr[i15 + 2] = (i6 << 20) | i22;
                            obj = o5eVar.A;
                            if (obj == null) {
                                int i26 = (i15 / 4) << 1;
                                objArr[i26] = obj;
                                Object obj3 = o5eVar.y;
                                if (obj3 != null) {
                                    objArr[i26 + 1] = obj3;
                                } else {
                                    Object obj4 = o5eVar.z;
                                    if (obj4 != null) {
                                        objArr[i26 + 1] = obj4;
                                    }
                                }
                                i8 = 1;
                            } else {
                                Object obj5 = o5eVar.y;
                                if (obj5 != null) {
                                    i8 = 1;
                                    objArr[((i15 / 4) << 1) + 1] = obj5;
                                } else {
                                    i8 = 1;
                                    Object obj6 = o5eVar.z;
                                    if (obj6 != null) {
                                        objArr[((i15 / 4) << 1) + 1] = obj6;
                                    }
                                }
                            }
                            if (i7 != ysdVar.ordinal()) {
                                iArr3[i16] = i15;
                                i16++;
                            } else if (i7 >= 18 && i7 <= 49) {
                                iArr4[i17] = iArr[i21] & 1048575;
                                i17++;
                            }
                            if (o5eVar.a()) {
                                break;
                            }
                            i14 = o5eVar.s;
                        } else {
                            i4 = objectFieldOffset;
                            i5 = 0;
                        }
                    } else {
                        int i27 = o5eVar.v << 1;
                        Object obj7 = objArr2[i27];
                        if (obj7 instanceof Field) {
                            b2 = (Field) obj7;
                        } else {
                            b2 = o5e.b(cls, (String) obj7);
                            objArr2[i27] = b2;
                        }
                        cgc cgcVar2 = cbe.d;
                        iArr = iArr2;
                        ysdVar = ysdVar2;
                        int objectFieldOffset2 = (int) cgcVar2.a.objectFieldOffset(b2);
                        int i28 = (o5eVar.v << 1) + 1;
                        Object obj8 = objArr2[i28];
                        if (obj8 instanceof Field) {
                            b3 = (Field) obj8;
                        } else {
                            b3 = o5e.b(cls, (String) obj8);
                            objArr2[i28] = b3;
                        }
                        i5 = (int) cgcVar2.a.objectFieldOffset(b3);
                        i4 = objectFieldOffset2;
                    }
                    i6 = 0;
                    iArr[i15] = o5eVar.s;
                    int i212 = i15 + 1;
                    int i222 = i5;
                    int i232 = o5eVar.t;
                    int i242 = i4;
                    int i252 = ((i232 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i232 & 256) == 0 ? TLObject.FLAG_28 : 0);
                    i7 = o5eVar.u;
                    iArr[i212] = i252 | (i7 << 20) | i242;
                    iArr[i15 + 2] = (i6 << 20) | i222;
                    obj = o5eVar.A;
                    if (obj == null) {
                    }
                    if (i7 != ysdVar.ordinal()) {
                    }
                    if (o5eVar.a()) {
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
        return new u2e(iArr, objArr, i2, i3, o5eVar.j, n5eVar.a, z, o5eVar.m, iArr3, iArr4, w3eVar, cydVar, r9eVar, tqdVar, g1eVar);
    }

    @Override // d6e
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override // d6e
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = cbe.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((t0e) l).a = false;
                    cbe.d(v, obj, l);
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
        ((eud) obj).zzjp.d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    @Override // d6e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, dmd dmdVar) {
        int i3;
        int i4;
        l9e l9eVar;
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
        u2e u2eVar = this;
        byte[] bArr2 = bArr;
        int i6 = i2;
        dmd dmdVar2 = dmdVar;
        if (!u2eVar.g) {
            j(obj, bArr, i, i6, 0, dmdVar);
            return;
        }
        int i7 = i;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = bArr2[i7];
            if (i9 < 0) {
                i8 = dbf.c(i9, bArr2, i8, dmdVar2);
                i9 = dmdVar2.a;
            }
            int i10 = i9;
            int i11 = i8;
            int i12 = i10 >>> 3;
            int i13 = i10 & 7;
            int w = u2eVar.w(i12);
            if (w >= 0) {
                int i14 = u2eVar.a[w + 1];
                int i15 = (267386880 & i14) >>> 20;
                long j2 = 1048575 & i14;
                Unsafe unsafe3 = o;
                if (i15 <= 17) {
                    switch (i15) {
                        case 0:
                            if (i13 != 1) {
                                break;
                            } else {
                                cbe.d.m(obj, j2, Double.longBitsToDouble(dbf.h(i11, bArr2)));
                                i7 = i11 + 8;
                                break;
                            }
                        case 1:
                            if (i13 != 5) {
                                break;
                            } else {
                                cbe.d.n(obj, j2, Float.intBitsToFloat(dbf.f(i11, bArr2)));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = dbf.e(bArr2, i11, dmdVar2);
                                j = dmdVar2.b;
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
                                i5 = dbf.d(bArr2, i11, dmdVar2);
                                unsafe.putInt(obj3, j2, dmdVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i13 != 1) {
                                break;
                            } else {
                                unsafe3.putLong(obj, j2, dbf.h(i11, bArr2));
                                i5 = i11 + 8;
                                i7 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 != 5) {
                                break;
                            } else {
                                unsafe3.putInt(obj, j2, dbf.f(i11, bArr2));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = dbf.e(bArr2, i11, dmdVar2);
                                cbe.d.o(obj, j2, dmdVar2.b != 0);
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
                                    i5 = dbf.d(bArr2, i11, dmdVar2);
                                    int i16 = dmdVar2.a;
                                    if (i16 == 0) {
                                        dmdVar2.c = "";
                                    } else {
                                        dmdVar2.c = new String(bArr2, i5, i16, nud.a);
                                        i5 += i16;
                                    }
                                } else {
                                    i5 = dbf.g(bArr2, i11, dmdVar2);
                                }
                                a = dmdVar2.c;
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
                                i5 = m(u2eVar.s(w), bArr2, i11, i6, dmdVar2);
                                Object object = unsafe2.getObject(obj4, j2);
                                Object obj5 = dmdVar2.c;
                                if (object == null) {
                                    unsafe2.putObject(obj4, j2, obj5);
                                    i7 = i5;
                                    break;
                                } else {
                                    a = nud.a(object, obj5);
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
                                i5 = dbf.i(bArr2, i11, dmdVar2);
                                a = dmdVar2.c;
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
                                i5 = dbf.d(bArr2, i11, dmdVar2);
                                unsafe.putInt(obj3, j2, dmdVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 15:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = dbf.d(bArr2, i11, dmdVar2);
                                int i17 = dmdVar2.a;
                                unsafe3.putInt(obj, j2, (i17 >>> 1) ^ (-(i17 & 1)));
                                i7 = i5;
                                break;
                            }
                        case 16:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = dbf.e(bArr2, i11, dmdVar2);
                                long j3 = dmdVar2.b;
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
                        h = u2eVar.i(obj, bArr, i11, i2, i10, i12, i13, w, i14, i15, j2, dmdVar);
                        if (h != i11) {
                            bArr2 = bArr;
                            i6 = i2;
                            dmdVar2 = dmdVar;
                            i7 = h;
                        } else {
                            i4 = h;
                            eud eudVar = (eud) obj;
                            l9eVar = eudVar.zzjp;
                            if (l9eVar == l9e.e) {
                                l9eVar = l9e.b();
                                eudVar.zzjp = l9eVar;
                            }
                            bArr2 = bArr;
                            dmdVar2 = dmdVar;
                            i7 = dbf.b(i10, bArr, i4, i2, l9eVar, dmdVar);
                            i6 = i2;
                            u2eVar = this;
                        }
                    } else {
                        i3 = i11;
                        if (i15 != 50) {
                            h = u2eVar.h(obj, bArr, i3, i2, i10, i12, i13, i14, i15, j2, w, dmdVar);
                            if (h == i3) {
                                i4 = h;
                                eud eudVar2 = (eud) obj;
                                l9eVar = eudVar2.zzjp;
                                if (l9eVar == l9e.e) {
                                }
                                bArr2 = bArr;
                                dmdVar2 = dmdVar;
                                i7 = dbf.b(i10, bArr, i4, i2, l9eVar, dmdVar);
                                i6 = i2;
                                u2eVar = this;
                            } else {
                                u2eVar = this;
                                bArr2 = bArr;
                                i6 = i2;
                                dmdVar2 = dmdVar;
                                i7 = h;
                            }
                        } else if (i13 == 2) {
                            u2eVar.o(j2, obj, w);
                            throw null;
                        }
                    }
                } else if (i13 == 2) {
                    vvd vvdVar = (vvd) unsafe3.getObject(obj, j2);
                    if (!((old) vvdVar).a) {
                        int size = vvdVar.size();
                        vvdVar = vvdVar.f(size == 0 ? 10 : size << 1);
                        unsafe3.putObject(obj, j2, vvdVar);
                    }
                    i7 = k(u2eVar.s(w), i10, bArr2, i11, i6, vvdVar, dmdVar2);
                    bArr2 = bArr;
                    i6 = i2;
                    dmdVar2 = dmdVar;
                } else {
                    i10 = i10;
                }
                i4 = i3;
                eud eudVar22 = (eud) obj;
                l9eVar = eudVar22.zzjp;
                if (l9eVar == l9e.e) {
                }
                bArr2 = bArr;
                dmdVar2 = dmdVar;
                i7 = dbf.b(i10, bArr, i4, i2, l9eVar, dmdVar);
                i6 = i2;
                u2eVar = this;
            }
            i3 = i11;
            i4 = i3;
            eud eudVar222 = (eud) obj;
            l9eVar = eudVar222.zzjp;
            if (l9eVar == l9e.e) {
            }
            bArr2 = bArr;
            dmdVar2 = dmdVar;
            i7 = dbf.b(i10, bArr, i4, i2, l9eVar, dmdVar);
            i6 = i2;
            u2eVar = this;
        }
        if (i7 != i6) {
            throw ewd.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // d6e
    public final void d(eud eudVar, eud eudVar2) {
        eud eudVar3;
        long k;
        Unsafe unsafe;
        int i;
        eudVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                eud eudVar4 = eudVar;
                if (this.g) {
                    return;
                }
                o6e.a(this.m, eudVar4, eudVar2);
                return;
            }
            int v = v(i2);
            long j = v & 1048575;
            int i3 = iArr[i2];
            switch ((v & 267386880) >>> 20) {
                case 0:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    } else {
                        cgc cgcVar = cbe.d;
                        cgcVar.m(eudVar3, j, cgcVar.A(eudVar2, j));
                        x(eudVar3, i2);
                        break;
                    }
                case 1:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    } else {
                        cgc cgcVar2 = cbe.d;
                        cgcVar2.n(eudVar3, j, cgcVar2.z(j, eudVar2));
                        x(eudVar3, i2);
                        break;
                    }
                case 2:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    k = cbe.k(j, eudVar2);
                    unsafe = cbe.d.a;
                    unsafe.putLong(eudVar3, j, k);
                    x(eudVar3, i2);
                    break;
                case 3:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    k = cbe.k(j, eudVar2);
                    unsafe = cbe.d.a;
                    unsafe.putLong(eudVar3, j, k);
                    x(eudVar3, i2);
                    break;
                case 4:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    cbe.c(j, eudVar3, cbe.j(j, eudVar2));
                    x(eudVar3, i2);
                    break;
                case 5:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    k = cbe.k(j, eudVar2);
                    unsafe = cbe.d.a;
                    unsafe.putLong(eudVar3, j, k);
                    x(eudVar3, i2);
                    break;
                case 6:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    cbe.c(j, eudVar3, cbe.j(j, eudVar2));
                    x(eudVar3, i2);
                    break;
                case 7:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    } else {
                        cgc cgcVar3 = cbe.d;
                        cgcVar3.o(eudVar3, j, cgcVar3.y(j, eudVar2));
                        x(eudVar3, i2);
                        break;
                    }
                case 8:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    cbe.d(j, eudVar3, cbe.l(j, eudVar2));
                    x(eudVar3, i2);
                    break;
                case 9:
                    eudVar3 = eudVar;
                    p(eudVar3, eudVar2, i2);
                    break;
                case 10:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    cbe.d(j, eudVar3, cbe.l(j, eudVar2));
                    x(eudVar3, i2);
                    break;
                case 11:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    cbe.c(j, eudVar3, cbe.j(j, eudVar2));
                    x(eudVar3, i2);
                    break;
                case 12:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    cbe.c(j, eudVar3, cbe.j(j, eudVar2));
                    x(eudVar3, i2);
                    break;
                case 13:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    cbe.c(j, eudVar3, cbe.j(j, eudVar2));
                    x(eudVar3, i2);
                    break;
                case 14:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    k = cbe.k(j, eudVar2);
                    unsafe = cbe.d.a;
                    unsafe.putLong(eudVar3, j, k);
                    x(eudVar3, i2);
                    break;
                case 15:
                    eudVar3 = eudVar;
                    if (!r(i2, eudVar2)) {
                        break;
                    }
                    cbe.c(j, eudVar3, cbe.j(j, eudVar2));
                    x(eudVar3, i2);
                    break;
                case 16:
                    if (r(i2, eudVar2)) {
                        k = cbe.k(j, eudVar2);
                        unsafe = cbe.d.a;
                        eudVar3 = eudVar;
                        unsafe.putLong(eudVar3, j, k);
                        x(eudVar3, i2);
                        break;
                    }
                    eudVar3 = eudVar;
                    break;
                case 17:
                    p(eudVar, eudVar2, i2);
                    eudVar3 = eudVar;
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
                case es7.S /* 30 */:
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
                    this.l.b(eudVar, eudVar2, j);
                    eudVar3 = eudVar;
                    break;
                case 50:
                    Class cls = o6e.a;
                    Object l = cbe.l(j, eudVar);
                    Object l2 = cbe.l(j, eudVar2);
                    this.n.getClass();
                    cbe.d(j, eudVar, g1e.a(l, l2));
                    eudVar3 = eudVar;
                    break;
                case es7.n0 /* 51 */:
                case es7.o0 /* 52 */:
                case es7.p0 /* 53 */:
                case es7.q0 /* 54 */:
                case es7.r0 /* 55 */:
                case 56:
                case es7.t0 /* 57 */:
                case es7.u0 /* 58 */:
                case es7.v0 /* 59 */:
                    if (q(i3, i2, eudVar2)) {
                        cbe.d(j, eudVar, cbe.l(j, eudVar2));
                        i = iArr[i2 + 2];
                        cbe.c(i & 1048575, eudVar, i3);
                    }
                    eudVar3 = eudVar;
                    break;
                case es7.w0 /* 60 */:
                case es7.E0 /* 68 */:
                    y(eudVar, eudVar2, i2);
                    eudVar3 = eudVar;
                    break;
                case es7.x0 /* 61 */:
                case es7.y0 /* 62 */:
                case es7.z0 /* 63 */:
                case 64:
                case 65:
                case es7.C0 /* 66 */:
                case es7.D0 /* 67 */:
                    if (q(i3, i2, eudVar2)) {
                        cbe.d(j, eudVar, cbe.l(j, eudVar2));
                        i = iArr[i2 + 2];
                        cbe.c(i & 1048575, eudVar, i3);
                    }
                    eudVar3 = eudVar;
                    break;
                default:
                    eudVar3 = eudVar;
                    break;
            }
            i2 += 4;
            eudVar = eudVar3;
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
    @Override // d6e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(eud eudVar) {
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
                    doubleToLongBits = Double.doubleToLongBits(cbe.d.A(eudVar, j));
                    floatToIntBits = nud.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 1:
                    i = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(cbe.d.z(j, eudVar));
                    i3 = floatToIntBits + i;
                    break;
                case 2:
                case 3:
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = cbe.k(j, eudVar);
                    floatToIntBits = nud.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 4:
                case 6:
                    i = i3 * 53;
                    floatToIntBits = cbe.j(j, eudVar);
                    i3 = floatToIntBits + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean y = cbe.d.y(j, eudVar);
                    Charset charset = nud.a;
                    break;
                case 8:
                    i = i3 * 53;
                    floatToIntBits = ((String) cbe.l(j, eudVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 9:
                    l = cbe.l(j, eudVar);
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
                case es7.S /* 30 */:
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
                    l2 = cbe.l(j, eudVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i3 * 53;
                    floatToIntBits = cbe.j(j, eudVar);
                    i3 = floatToIntBits + i;
                    break;
                case 14:
                case 16:
                    i = i3 * 53;
                    k = cbe.k(j, eudVar);
                    floatToIntBits = nud.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case 17:
                    l = cbe.l(j, eudVar);
                    break;
                case es7.n0 /* 51 */:
                    if (q(i5, i4, eudVar)) {
                        i = i3 * 53;
                        k = Double.doubleToLongBits(((Double) cbe.l(j, eudVar)).doubleValue());
                        floatToIntBits = nud.b(k);
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case es7.o0 /* 52 */:
                    if (q(i5, i4, eudVar)) {
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) cbe.l(j, eudVar)).floatValue());
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case es7.p0 /* 53 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eudVar);
                    floatToIntBits = nud.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case es7.q0 /* 54 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eudVar);
                    floatToIntBits = nud.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case es7.r0 /* 55 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eudVar);
                    i3 = floatToIntBits + i;
                    break;
                case 56:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eudVar);
                    floatToIntBits = nud.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case es7.t0 /* 57 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eudVar);
                    i3 = floatToIntBits + i;
                    break;
                case es7.u0 /* 58 */:
                    if (q(i5, i4, eudVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) cbe.l(j, eudVar)).booleanValue();
                        Charset charset2 = nud.a;
                        break;
                    } else {
                        break;
                    }
                case es7.v0 /* 59 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = ((String) cbe.l(j, eudVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case es7.w0 /* 60 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    l2 = cbe.l(j, eudVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case es7.x0 /* 61 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    l2 = cbe.l(j, eudVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case es7.y0 /* 62 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eudVar);
                    i3 = floatToIntBits + i;
                    break;
                case es7.z0 /* 63 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eudVar);
                    i3 = floatToIntBits + i;
                    break;
                case 64:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eudVar);
                    i3 = floatToIntBits + i;
                    break;
                case 65:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eudVar);
                    floatToIntBits = nud.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case es7.C0 /* 66 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, eudVar);
                    i3 = floatToIntBits + i;
                    break;
                case es7.D0 /* 67 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, eudVar);
                    floatToIntBits = nud.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case es7.E0 /* 68 */:
                    if (!q(i5, i4, eudVar)) {
                        break;
                    }
                    l2 = cbe.l(j, eudVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
            }
        }
        this.m.getClass();
        return eudVar.zzjp.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (o6e.c(cbe.l(r7, r11), cbe.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (cbe.k(r7, r11) == cbe.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (cbe.j(r7, r11) == cbe.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (cbe.k(r7, r11) == cbe.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (cbe.j(r7, r11) == cbe.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (cbe.j(r7, r11) == cbe.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        if (cbe.j(r7, r11) == cbe.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (o6e.c(cbe.l(r7, r11), cbe.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        if (o6e.c(cbe.l(r7, r11), cbe.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (o6e.c(cbe.l(r7, r11), cbe.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        if (r5.y(r7, r11) != r5.y(r7, r12)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
    
        if (cbe.j(r7, r11) == cbe.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        if (cbe.k(r7, r11) == cbe.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (cbe.j(r7, r11) == cbe.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016c, code lost:
    
        if (cbe.k(r7, r11) == cbe.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017f, code lost:
    
        if (cbe.k(r7, r11) == cbe.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        if (cbe.j(r7, r11) == cbe.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (cbe.k(r7, r11) == cbe.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (o6e.c(cbe.l(r7, r11), cbe.l(r7, r12)) != false) goto L104;
     */
    @Override // d6e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(eud eudVar, eud eudVar2) {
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
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (z(eudVar, eudVar2, i)) {
                            cgc cgcVar = cbe.d;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (z(eudVar, eudVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (z(eudVar, eudVar2, i)) {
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
                    case es7.S /* 30 */:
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
                        z = o6e.c(cbe.l(j, eudVar), cbe.l(j, eudVar2));
                        break;
                    case es7.n0 /* 51 */:
                    case es7.o0 /* 52 */:
                    case es7.p0 /* 53 */:
                    case es7.q0 /* 54 */:
                    case es7.r0 /* 55 */:
                    case 56:
                    case es7.t0 /* 57 */:
                    case es7.u0 /* 58 */:
                    case es7.v0 /* 59 */:
                    case es7.w0 /* 60 */:
                    case es7.x0 /* 61 */:
                    case es7.y0 /* 62 */:
                    case es7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case es7.C0 /* 66 */:
                    case es7.D0 /* 67 */:
                    case es7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (cbe.j(j2, eudVar) == cbe.j(j2, eudVar2)) {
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
                if (eudVar.zzjp.equals(eudVar2.zzjp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // d6e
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
                    if ((z3 ? r(w, obj) : (i & i4) != 0 ? z : false) && !s(w).g(cbe.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                } else {
                    if (i8 != 27) {
                        if (i8 == 60 || i8 == 68) {
                            if (q(i5, w, obj) && !s(w).g(cbe.l(v & 1048575, obj))) {
                                return false;
                            }
                        } else if (i8 != 49) {
                            if (i8 == 50) {
                                Object l = cbe.l(v & 1048575, obj);
                                this.n.getClass();
                                if (!((t0e) l).isEmpty()) {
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
                    List list = (List) cbe.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        d6e s = s(w);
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, dmd dmdVar) {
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
            case es7.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Double.valueOf(Double.longBitsToDouble(dbf.h(i9, bArr)));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Float.valueOf(Float.intBitsToFloat(dbf.f(i10, bArr)));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.p0 /* 53 */:
            case es7.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                e = dbf.e(bArr, i, dmdVar);
                valueOf3 = Long.valueOf(dmdVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.r0 /* 55 */:
            case es7.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                e = dbf.d(bArr, i, dmdVar);
                valueOf3 = Integer.valueOf(dmdVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Long.valueOf(dbf.h(i9, bArr));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Integer.valueOf(dbf.f(i10, bArr));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                e = dbf.e(bArr, i, dmdVar);
                valueOf3 = Boolean.valueOf(dmdVar.b != 0);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                e = dbf.d(bArr, i, dmdVar);
                i11 = dmdVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & TLObject.FLAG_29) != 0) {
                    if (!tbe.a.b(bArr, e, e + i11)) {
                        throw new ewd("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, nud.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, dmdVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                valueOf3 = dmdVar.c;
                if (object != null) {
                    valueOf3 = nud.a(object, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                e = dbf.d(bArr, i, dmdVar);
                i11 = dmdVar.a;
                if (i11 == 0) {
                    valueOf3 = ood.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = ood.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int d = dbf.d(bArr, i, dmdVar);
                int i12 = dmdVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                e = dbf.d(bArr, i, dmdVar);
                int i13 = dmdVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                e = dbf.e(bArr, i, dmdVar);
                long j3 = dmdVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case es7.E0 /* 68 */:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, dmdVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj2 = dmdVar.c;
                    if (object != null) {
                        obj2 = nud.a(object, obj2);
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
    
        rkc.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0181, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        r5.add(ood.i(r9, r12, r11));
        r9 = r9 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9 >= r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r12 = dbf.d(r11, r9, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 != r23.a) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r9 = dbf.d(r11, r12, r23);
        r12 = r23.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        if (r12 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r5.add(ood.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r5.add(ood.c);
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
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, dmd dmdVar) {
        Unsafe unsafe = o;
        vvd vvdVar = (vvd) unsafe.getObject(obj, j2);
        if (!((old) vvdVar).a) {
            int size = vvdVar.size();
            vvdVar = vvdVar.f(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, vvdVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 19:
            case 36:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 25:
            case 42:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int d = dbf.d(bArr, i, dmdVar);
                        int i8 = dmdVar.a;
                        if (i8 != 0) {
                            String str = new String(bArr, d, i8, nud.a);
                            vvdVar.add(str);
                            d += i8;
                            while (d < i2) {
                                int d2 = dbf.d(bArr, d, dmdVar);
                                if (i3 != dmdVar.a) {
                                    return d;
                                }
                                d = dbf.d(bArr, d2, dmdVar);
                                i8 = dmdVar.a;
                                if (i8 != 0) {
                                    str = new String(bArr, d, i8, nud.a);
                                    vvdVar.add(str);
                                    d += i8;
                                    while (d < i2) {
                                    }
                                }
                            }
                            return d;
                        }
                        vvdVar.add("");
                    } else {
                        int d3 = dbf.d(bArr, i, dmdVar);
                        int i9 = dmdVar.a;
                        if (i9 != 0) {
                            int i10 = d3 + i9;
                            if (!tbe.a.b(bArr, d3, i10)) {
                                throw new ewd("Protocol message had invalid UTF-8.");
                            }
                            String str2 = new String(bArr, d3, i9, nud.a);
                            vvdVar.add(str2);
                            d3 = i10;
                            while (d3 < i2) {
                                int d4 = dbf.d(bArr, d3, dmdVar);
                                if (i3 != dmdVar.a) {
                                    return d3;
                                }
                                d3 = dbf.d(bArr, d4, dmdVar);
                                int i11 = dmdVar.a;
                                if (i11 != 0) {
                                    i10 = d3 + i11;
                                    if (!tbe.a.b(bArr, d3, i10)) {
                                        throw new ewd("Protocol message had invalid UTF-8.");
                                    }
                                    str2 = new String(bArr, d3, i11, nud.a);
                                    vvdVar.add(str2);
                                    d3 = i10;
                                    while (d3 < i2) {
                                    }
                                }
                            }
                            return d3;
                        }
                        vvdVar.add("");
                    }
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return k(s(i6), i3, bArr, i, i2, vvdVar, dmdVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int d5 = dbf.d(bArr, i, dmdVar);
                    int i12 = dmdVar.a;
                    break;
                }
                return i;
            case es7.S /* 30 */:
            case 44:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 33:
            case 47:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 34:
            case 48:
                if (i5 != 2) {
                }
                rkc.c();
                return 0;
            case 49:
                if (i5 == 3) {
                    d6e s = s(i6);
                    int i13 = (i3 & (-8)) | 4;
                    int l = l(s, bArr, i, i2, i13, dmdVar);
                    int i14 = i13;
                    dmd dmdVar2 = dmdVar;
                    vvdVar.add(dmdVar2.c);
                    while (l < i2) {
                        int d6 = dbf.d(bArr, l, dmdVar2);
                        if (i3 != dmdVar2.a) {
                            return l;
                        }
                        dmd dmdVar3 = dmdVar2;
                        int i15 = i14;
                        l = l(s, bArr, d6, i2, i15, dmdVar3);
                        vvdVar.add(dmdVar3.c);
                        i14 = i15;
                        dmdVar2 = dmdVar3;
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
    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, dmd dmdVar) {
        u2e u2eVar;
        Object obj2;
        int[] iArr;
        int i4;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        l9e l9eVar;
        int i10;
        int i11;
        int i12;
        byte[] bArr2;
        Unsafe unsafe2;
        int i13;
        dmd dmdVar2;
        Unsafe unsafe3;
        int i14;
        int g;
        byte[] bArr3;
        int i15;
        Object a;
        byte[] bArr4;
        int i16;
        dmd dmdVar3;
        int h;
        u2e u2eVar2 = this;
        Object obj3 = obj;
        byte[] bArr5 = bArr;
        int i17 = i2;
        dmd dmdVar4 = dmdVar;
        int i18 = -1;
        int i19 = i;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            int[] iArr2 = u2eVar2.a;
            Unsafe unsafe4 = o;
            if (i19 < i17) {
                int i23 = i19 + 1;
                int i24 = bArr5[i19];
                if (i24 < 0) {
                    i23 = dbf.c(i24, bArr5, i23, dmdVar4);
                    i24 = dmdVar4.a;
                }
                int i25 = i24;
                int i26 = i23;
                int i27 = i25 >>> 3;
                int i28 = i25 & 7;
                int w = u2eVar2.w(i27);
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
                                    cbe.d.m(obj3, j, Double.longBitsToDouble(dbf.h(i13, bArr)));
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
                                    dmdVar4 = dmdVar;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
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
                                        eud eudVar = (eud) obj2;
                                        l9eVar = eudVar.zzjp;
                                        if (l9eVar == l9e.e) {
                                            l9eVar = l9e.b();
                                            eudVar.zzjp = l9eVar;
                                        }
                                        int i35 = i21;
                                        int b = dbf.b(i35, bArr, i9, i2, l9eVar, dmdVar);
                                        i21 = i35;
                                        bArr5 = bArr;
                                        i17 = i2;
                                        u2eVar2 = u2eVar;
                                        i18 = i4;
                                        i19 = b;
                                        obj3 = obj2;
                                        dmdVar4 = dmdVar;
                                        break;
                                    }
                                }
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i13 = i26;
                                dmdVar2 = dmdVar;
                                if (i28 == 5) {
                                    cbe.d.n(obj3, j, Float.intBitsToFloat(dbf.f(i13, bArr2)));
                                    i19 = i13 + 4;
                                    int i36 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36;
                                    i17 = i2;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar2 = (eud) obj2;
                                    l9eVar = eudVar2.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i352 = i21;
                                    int b2 = dbf.b(i352, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i352;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b2;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                dmdVar2 = dmdVar;
                                if (i28 == 0) {
                                    int e = dbf.e(bArr, i13, dmdVar2);
                                    unsafe3.putLong(obj3, j, dmdVar2.b);
                                    int i37 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i37;
                                    i17 = i2;
                                    i19 = e;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar22 = (eud) obj2;
                                    l9eVar = eudVar22.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i3522 = i21;
                                    int b22 = dbf.b(i3522, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i3522;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b22;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                dmdVar2 = dmdVar;
                                if (i28 == 0) {
                                    int d = dbf.d(bArr, i13, dmdVar2);
                                    unsafe3.putInt(obj3, j, dmdVar2.a);
                                    int i38 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i38;
                                    i17 = i2;
                                    i19 = d;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar222 = (eud) obj2;
                                    l9eVar = eudVar222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i35222 = i21;
                                    int b222 = dbf.b(i35222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i35222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                dmdVar2 = dmdVar;
                                if (i28 == i10) {
                                    unsafe2.putLong(obj3, j, dbf.h(i14, bArr2));
                                    i19 = i14 + 8;
                                    int i362 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362;
                                    i17 = i2;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar2222 = (eud) obj2;
                                    l9eVar = eudVar2222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i352222 = i21;
                                    int b2222 = dbf.b(i352222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i352222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b2222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                dmdVar2 = dmdVar;
                                if (i28 == 5) {
                                    unsafe2.putInt(obj3, j, dbf.f(i14, bArr2));
                                    i19 = i14 + 4;
                                    int i3622 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i3622;
                                    i17 = i2;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar22222 = (eud) obj2;
                                    l9eVar = eudVar22222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i3522222 = i21;
                                    int b22222 = dbf.b(i3522222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i3522222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b22222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                dmdVar2 = dmdVar;
                                if (i28 == 0) {
                                    i19 = dbf.e(bArr2, i14, dmdVar2);
                                    cbe.d.o(obj3, j, dmdVar2.b != 0 ? i10 : 0);
                                    int i36222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36222;
                                    i17 = i2;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar222222 = (eud) obj2;
                                    l9eVar = eudVar222222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i35222222 = i21;
                                    int b222222 = dbf.b(i35222222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i35222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b222222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                dmdVar2 = dmdVar;
                                if (i28 == 2) {
                                    if ((i29 & TLObject.FLAG_29) == 0) {
                                        g = dbf.d(bArr2, i14, dmdVar2);
                                        int i39 = dmdVar2.a;
                                        if (i39 == 0) {
                                            dmdVar2.c = "";
                                        } else {
                                            dmdVar2.c = new String(bArr2, g, i39, nud.a);
                                            g += i39;
                                        }
                                    } else {
                                        g = dbf.g(bArr2, i14, dmdVar2);
                                    }
                                    i19 = g;
                                    unsafe2.putObject(obj3, j, dmdVar2.c);
                                    int i362222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362222;
                                    i17 = i2;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar2222222 = (eud) obj2;
                                    l9eVar = eudVar2222222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i352222222 = i21;
                                    int b2222222 = dbf.b(i352222222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i352222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b2222222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                dmdVar2 = dmdVar;
                                if (i28 != 2) {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar22222222 = (eud) obj2;
                                    l9eVar = eudVar22222222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i3522222222 = i21;
                                    int b22222222 = dbf.b(i3522222222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i3522222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b22222222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                } else {
                                    i19 = m(u2eVar2.s(w), bArr3, i14, i15, dmdVar2);
                                    if ((i11 & i32) != 0) {
                                        a = nud.a(unsafe2.getObject(obj3, j), dmdVar2.c);
                                        unsafe2.putObject(obj3, j, a);
                                        int i40 = i12;
                                        i22 = i11 | i32;
                                        bArr5 = bArr3;
                                        i20 = i40;
                                        i17 = i15;
                                        dmdVar4 = dmdVar2;
                                        i18 = i4;
                                        i21 = i25;
                                        break;
                                    }
                                    a = dmdVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i402 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i402;
                                    i17 = i15;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                }
                                break;
                            case 10:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                dmdVar2 = dmdVar;
                                if (i28 == 2) {
                                    i19 = dbf.i(bArr3, i14, dmdVar2);
                                    a = dmdVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i4022 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i4022;
                                    i17 = i15;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar222222222 = (eud) obj2;
                                    l9eVar = eudVar222222222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i35222222222 = i21;
                                    int b222222222 = dbf.b(i35222222222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i35222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b222222222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 12:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                dmdVar2 = dmdVar;
                                if (i28 == 0) {
                                    i19 = dbf.d(bArr3, i14, dmdVar2);
                                    int i41 = dmdVar2.a;
                                    u2eVar2.u(w);
                                    unsafe2.putInt(obj3, j, i41);
                                    int i40222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i40222;
                                    i17 = i15;
                                    dmdVar4 = dmdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar2222222222 = (eud) obj2;
                                    l9eVar = eudVar2222222222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i352222222222 = i21;
                                    int b2222222222 = dbf.b(i352222222222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i352222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b2222222222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i14 = i26;
                                i16 = i2;
                                dmdVar3 = dmdVar;
                                unsafe2 = unsafe4;
                                if (i28 == 0) {
                                    i19 = dbf.d(bArr4, i14, dmdVar3);
                                    int i42 = dmdVar3.a;
                                    unsafe2.putInt(obj3, j, (i42 >>> 1) ^ (-(i42 & 1)));
                                    int i43 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i43;
                                    i17 = i16;
                                    dmdVar4 = dmdVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar22222222222 = (eud) obj2;
                                    l9eVar = eudVar22222222222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i3522222222222 = i21;
                                    int b22222222222 = dbf.b(i3522222222222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i3522222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b22222222222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 16:
                                i16 = i2;
                                dmdVar3 = dmdVar;
                                if (i28 == 0) {
                                    int e2 = dbf.e(bArr, i26, dmdVar3);
                                    long j2 = dmdVar3.b;
                                    unsafe4.putLong(obj3, j, (j2 >>> i10) ^ (-(j2 & 1)));
                                    int i44 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i44;
                                    i19 = e2;
                                    i17 = i16;
                                    dmdVar4 = dmdVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar222222222222 = (eud) obj2;
                                    l9eVar = eudVar222222222222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i35222222222222 = i21;
                                    int b222222222222 = dbf.b(i35222222222222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i35222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b222222222222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    i19 = l(u2eVar2.s(w), bArr, i26, i2, (i27 << 3) | 4, dmdVar);
                                    i16 = i2;
                                    dmdVar3 = dmdVar;
                                    bArr4 = bArr;
                                    unsafe4.putObject(obj3, j, (i11 & i32) == 0 ? dmdVar3.c : nud.a(unsafe4.getObject(obj3, j), dmdVar3.c));
                                    int i432 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i432;
                                    i17 = i16;
                                    dmdVar4 = dmdVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    u2eVar = u2eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    eud eudVar2222222222222 = (eud) obj2;
                                    l9eVar = eudVar2222222222222.zzjp;
                                    if (l9eVar == l9e.e) {
                                    }
                                    int i352222222222222 = i21;
                                    int b2222222222222 = dbf.b(i352222222222222, bArr, i9, i2, l9eVar, dmdVar);
                                    i21 = i352222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    u2eVar2 = u2eVar;
                                    i18 = i4;
                                    i19 = b2222222222222;
                                    obj3 = obj2;
                                    dmdVar4 = dmdVar;
                                    break;
                                }
                                break;
                            default:
                                i13 = i26;
                                obj2 = obj3;
                                unsafe2 = unsafe4;
                                i5 = i3;
                                u2eVar = u2eVar2;
                                unsafe = unsafe2;
                                i20 = i12;
                                i9 = i13;
                                i21 = i25;
                                i22 = i11;
                                if (i21 != i5) {
                                }
                                eud eudVar22222222222222 = (eud) obj2;
                                l9eVar = eudVar22222222222222.zzjp;
                                if (l9eVar == l9e.e) {
                                }
                                int i3522222222222222 = i21;
                                int b22222222222222 = dbf.b(i3522222222222222, bArr, i9, i2, l9eVar, dmdVar);
                                i21 = i3522222222222222;
                                bArr5 = bArr;
                                i17 = i2;
                                u2eVar2 = u2eVar;
                                i18 = i4;
                                i19 = b22222222222222;
                                obj3 = obj2;
                                dmdVar4 = dmdVar;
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
                                h = u2eVar2.i(obj2, bArr, i8, i2, i21, i27, i28, w, i29, i30, j, dmdVar);
                                obj3 = obj2;
                                if (h == i8) {
                                    i20 = i45;
                                    u2eVar = u2eVar2;
                                    obj2 = obj3;
                                } else {
                                    bArr5 = bArr;
                                    i20 = i45;
                                    i17 = i2;
                                    dmdVar4 = dmdVar;
                                    i19 = h;
                                    i18 = -1;
                                    i22 = i7;
                                }
                            } else {
                                unsafe = unsafe4;
                                i6 = i20;
                                i7 = i22;
                                if (i30 != 50) {
                                    h = u2eVar2.h(obj2, bArr, i8, i2, i21, i27, i28, i29, i30, j, w, dmdVar);
                                    u2eVar = u2eVar2;
                                    obj2 = obj2;
                                    if (h == i8) {
                                        i20 = i6;
                                    } else {
                                        bArr5 = bArr;
                                        i20 = i6;
                                        i17 = i2;
                                        i19 = h;
                                        u2eVar2 = u2eVar;
                                        obj3 = obj2;
                                        i18 = -1;
                                        i22 = i7;
                                        dmdVar4 = dmdVar;
                                    }
                                } else {
                                    if (i28 == 2) {
                                        u2eVar2.o(j, obj2, w);
                                        throw null;
                                    }
                                    u2eVar = u2eVar2;
                                    obj2 = obj2;
                                }
                            }
                            i9 = h;
                            i22 = i7;
                            i5 = i3;
                            if (i21 != i5) {
                            }
                            eud eudVar222222222222222 = (eud) obj2;
                            l9eVar = eudVar222222222222222.zzjp;
                            if (l9eVar == l9e.e) {
                            }
                            int i35222222222222222 = i21;
                            int b222222222222222 = dbf.b(i35222222222222222, bArr, i9, i2, l9eVar, dmdVar);
                            i21 = i35222222222222222;
                            bArr5 = bArr;
                            i17 = i2;
                            u2eVar2 = u2eVar;
                            i18 = i4;
                            i19 = b222222222222222;
                            obj3 = obj2;
                            dmdVar4 = dmdVar;
                        } else if (i28 == 2) {
                            vvd vvdVar = (vvd) unsafe4.getObject(obj2, j);
                            if (!((old) vvdVar).a) {
                                int size = vvdVar.size();
                                vvdVar = vvdVar.f(size == 0 ? 10 : size << 1);
                                unsafe4.putObject(obj2, j, vvdVar);
                            }
                            i21 = i25;
                            i17 = i2;
                            i19 = k(u2eVar2.s(w), i25, bArr, i8, i2, vvdVar, dmdVar);
                            obj3 = obj2;
                            i18 = -1;
                            bArr5 = bArr;
                            dmdVar4 = dmdVar;
                        } else {
                            u2eVar = u2eVar2;
                            unsafe = unsafe4;
                            i6 = i20;
                            i21 = i25;
                            i7 = i22;
                        }
                    }
                } else {
                    u2eVar = u2eVar2;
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
                eud eudVar2222222222222222 = (eud) obj2;
                l9eVar = eudVar2222222222222222.zzjp;
                if (l9eVar == l9e.e) {
                }
                int i352222222222222222 = i21;
                int b2222222222222222 = dbf.b(i352222222222222222, bArr, i9, i2, l9eVar, dmdVar);
                i21 = i352222222222222222;
                bArr5 = bArr;
                i17 = i2;
                u2eVar2 = u2eVar;
                i18 = i4;
                i19 = b2222222222222222;
                obj3 = obj2;
                dmdVar4 = dmdVar;
            } else {
                u2eVar = u2eVar2;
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
        int[] iArr3 = u2eVar.i;
        if (iArr3 != null) {
            for (int i46 : iArr3) {
                int i47 = iArr[i46];
                if (cbe.l(u2eVar.v(i46) & 1048575, obj2) != null) {
                    u2eVar.u(i46);
                }
            }
        }
        if (i5 != 0 ? i19 > i17 || i21 != i5 : i19 != i17) {
            throw ewd.b();
        }
        return i19;
    }

    public final void o(long j, Object obj, int i) {
        t0e t0eVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((t0e) object).a) {
            t0e t0eVar2 = t0e.b;
            if (t0eVar2.isEmpty()) {
                t0eVar = new t0e();
            } else {
                t0e t0eVar3 = new t0e(t0eVar2);
                t0eVar3.a = true;
                t0eVar = t0eVar3;
            }
            g1e.a(t0eVar, object);
            unsafe.putObject(obj, j, t0eVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(eud eudVar, eud eudVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, eudVar2)) {
            Object l = cbe.l(v, eudVar);
            Object l2 = cbe.l(v, eudVar2);
            if (l != null && l2 != null) {
                l2 = nud.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            cbe.d(v, eudVar, l2);
            x(eudVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return cbe.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
                    return cbe.d.A(obj, j) != 0.0d;
                case 1:
                    if (cbe.d.z(j, obj) != 0.0f) {
                    }
                    break;
                case 2:
                    if (cbe.k(j, obj) != 0) {
                    }
                    break;
                case 3:
                    if (cbe.k(j, obj) != 0) {
                    }
                    break;
                case 4:
                    if (cbe.j(j, obj) != 0) {
                    }
                    break;
                case 5:
                    if (cbe.k(j, obj) != 0) {
                    }
                    break;
                case 6:
                    if (cbe.j(j, obj) != 0) {
                    }
                    break;
                case 7:
                    return cbe.d.y(j, obj);
                case 8:
                    Object l = cbe.l(j, obj);
                    if (!(l instanceof String)) {
                        if (l instanceof ood) {
                            if (!ood.c.equals(l)) {
                            }
                        }
                        zf8.d();
                        return false;
                    }
                    if (!((String) l).isEmpty()) {
                    }
                    break;
                case 9:
                    if (cbe.l(j, obj) != null) {
                    }
                    break;
                case 10:
                    if (!ood.c.equals(cbe.l(j, obj))) {
                    }
                    break;
                case 11:
                    if (cbe.j(j, obj) != 0) {
                    }
                    break;
                case 12:
                    if (cbe.j(j, obj) != 0) {
                    }
                    break;
                case 13:
                    if (cbe.j(j, obj) != 0) {
                    }
                    break;
                case 14:
                    if (cbe.k(j, obj) != 0) {
                    }
                    break;
                case 15:
                    if (cbe.j(j, obj) != 0) {
                    }
                    break;
                case 16:
                    if (cbe.k(j, obj) != 0) {
                    }
                    break;
                case 17:
                    if (cbe.l(j, obj) != null) {
                    }
                    break;
                default:
                    zf8.d();
                    return false;
            }
        } else {
            if ((cbe.j(r6 & 1048575, obj) & (1 << (this.a[i + 2] >>> 20))) != 0) {
            }
        }
    }

    public final d6e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        d6e d6eVar = (d6e) objArr[i2];
        if (d6eVar != null) {
            return d6eVar;
        }
        d6e a = b5e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final fle u(int i) {
        return (fle) this.b[((i / 4) << 1) + 1];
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

    public final void x(eud eudVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        cbe.c(j, eudVar, cbe.j(j, eudVar) | (1 << (i2 >>> 20)));
    }

    public final void y(eud eudVar, eud eudVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, eudVar2)) {
            Object l = cbe.l(j, eudVar);
            Object l2 = cbe.l(j, eudVar2);
            if (l != null && l2 != null) {
                cbe.d(j, eudVar, nud.a(l, l2));
                i2 = iArr[i + 2];
            } else {
                if (l2 == null) {
                    return;
                }
                cbe.d(j, eudVar, l2);
                i2 = iArr[i + 2];
            }
            cbe.c(i2 & 1048575, eudVar, i3);
        }
    }

    public final boolean z(eud eudVar, eud eudVar2, int i) {
        return r(i, eudVar) == r(i, eudVar2);
    }
}

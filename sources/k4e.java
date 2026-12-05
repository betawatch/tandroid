// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class k4e implements t7e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final uvd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final m5e k;
    public final szd l;
    public final hbe m;
    public final w2e n;

    static {
        Unsafe unsafe;
        Logger logger = sce.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public k4e(int[] iArr, Object[] objArr, int i, int i2, int i3, uvd uvdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, m5e m5eVar, szd szdVar, hbe hbeVar, jsd jsdVar, w2e w2eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = m5eVar;
        this.l = szdVar;
        this.m = hbeVar;
        this.f = uvdVar;
        this.n = w2eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) sce.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) sce.l(j, obj)).longValue();
    }

    public static int k(t7e t7eVar, int i, byte[] bArr, int i2, int i3, lxd lxdVar, tnd tndVar) {
        int m = m(t7eVar, bArr, i2, i3, tndVar);
        while (true) {
            lxdVar.add(tndVar.c);
            if (m >= i3) {
                break;
            }
            int d = fdf.d(bArr, m, tndVar);
            if (i != tndVar.a) {
                break;
            }
            m = m(t7eVar, bArr, d, i3, tndVar);
        }
        return m;
    }

    public static int l(t7e t7eVar, byte[] bArr, int i, int i2, int i3, tnd tndVar) {
        k4e k4eVar = (k4e) t7eVar;
        Object a = k4eVar.a();
        int j = k4eVar.j(a, bArr, i, i2, i3, tndVar);
        k4eVar.b(a);
        tndVar.c = a;
        return j;
    }

    public static int m(t7e t7eVar, byte[] bArr, int i, int i2, tnd tndVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = fdf.c(i4, bArr, i3, tndVar);
            i4 = tndVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw uxd.a();
        }
        Object a = t7eVar.a();
        int i6 = i5 + i4;
        t7eVar.c(a, bArr, i5, i6, tndVar);
        t7eVar.b(a);
        tndVar.c = a;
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
    public static k4e n(d7e d7eVar, m5e m5eVar, szd szdVar, hbe hbeVar, jsd jsdVar, w2e w2eVar) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        oud oudVar;
        int i4;
        int i5;
        Field b;
        int i6;
        int i7;
        Object obj;
        int i8;
        Field b2;
        Field b3;
        if (!(d7eVar instanceof d7e)) {
            ucc.d();
            return null;
        }
        e7e e7eVar = d7eVar.b;
        int i9 = 1;
        boolean z = (e7eVar.d & 1) != 1;
        if (e7eVar.e == 0) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            int i10 = e7eVar.g;
            int i11 = e7eVar.h;
            i = e7eVar.k;
            i2 = i10;
            i3 = i11;
        }
        int[] iArr2 = new int[i << 2];
        Object[] objArr = new Object[i << 1];
        int i12 = e7eVar.i;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int i13 = e7eVar.l;
        int[] iArr4 = i13 > 0 ? new int[i13] : null;
        boolean a = e7eVar.a();
        Class cls = e7eVar.c;
        Object[] objArr2 = e7eVar.b;
        if (a) {
            int i14 = e7eVar.s;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= e7eVar.j || i15 >= ((i14 - i2) << 2)) {
                    int i18 = i9;
                    int i19 = e7eVar.u;
                    oud oudVar2 = oud.s;
                    if (i19 <= oudVar2.a) {
                        iArr = iArr2;
                        oudVar = oudVar2;
                        Field field = e7eVar.x;
                        rhc rhcVar = sce.d;
                        int objectFieldOffset = (int) rhcVar.a.objectFieldOffset(field);
                        if ((e7eVar.d & 1) == i18 && e7eVar.u <= oud.d.a) {
                            int i20 = (e7eVar.w / 32) + (e7eVar.f << 1);
                            Object obj2 = objArr2[i20];
                            if (obj2 instanceof Field) {
                                b = (Field) obj2;
                            } else {
                                b = e7e.b(cls, (String) obj2);
                                objArr2[i20] = b;
                            }
                            i5 = (int) rhcVar.a.objectFieldOffset(b);
                            i6 = e7eVar.w % 32;
                            i4 = objectFieldOffset;
                            iArr[i15] = e7eVar.s;
                            int i21 = i15 + 1;
                            int i22 = i5;
                            int i23 = e7eVar.t;
                            int i24 = i4;
                            int i25 = ((i23 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i23 & 256) == 0 ? TLObject.FLAG_28 : 0);
                            i7 = e7eVar.u;
                            iArr[i21] = i25 | (i7 << 20) | i24;
                            iArr[i15 + 2] = (i6 << 20) | i22;
                            obj = e7eVar.A;
                            if (obj == null) {
                                int i26 = (i15 / 4) << 1;
                                objArr[i26] = obj;
                                Object obj3 = e7eVar.y;
                                if (obj3 != null) {
                                    objArr[i26 + 1] = obj3;
                                } else {
                                    Object obj4 = e7eVar.z;
                                    if (obj4 != null) {
                                        objArr[i26 + 1] = obj4;
                                    }
                                }
                                i8 = 1;
                            } else {
                                Object obj5 = e7eVar.y;
                                if (obj5 != null) {
                                    i8 = 1;
                                    objArr[((i15 / 4) << 1) + 1] = obj5;
                                } else {
                                    i8 = 1;
                                    Object obj6 = e7eVar.z;
                                    if (obj6 != null) {
                                        objArr[((i15 / 4) << 1) + 1] = obj6;
                                    }
                                }
                            }
                            if (i7 != oudVar.ordinal()) {
                                iArr3[i16] = i15;
                                i16++;
                            } else if (i7 >= 18 && i7 <= 49) {
                                iArr4[i17] = iArr[i21] & 1048575;
                                i17++;
                            }
                            if (e7eVar.a()) {
                                break;
                            }
                            i14 = e7eVar.s;
                        } else {
                            i4 = objectFieldOffset;
                            i5 = 0;
                        }
                    } else {
                        int i27 = e7eVar.v << 1;
                        Object obj7 = objArr2[i27];
                        if (obj7 instanceof Field) {
                            b2 = (Field) obj7;
                        } else {
                            b2 = e7e.b(cls, (String) obj7);
                            objArr2[i27] = b2;
                        }
                        rhc rhcVar2 = sce.d;
                        iArr = iArr2;
                        oudVar = oudVar2;
                        int objectFieldOffset2 = (int) rhcVar2.a.objectFieldOffset(b2);
                        int i28 = (e7eVar.v << 1) + 1;
                        Object obj8 = objArr2[i28];
                        if (obj8 instanceof Field) {
                            b3 = (Field) obj8;
                        } else {
                            b3 = e7e.b(cls, (String) obj8);
                            objArr2[i28] = b3;
                        }
                        i5 = (int) rhcVar2.a.objectFieldOffset(b3);
                        i4 = objectFieldOffset2;
                    }
                    i6 = 0;
                    iArr[i15] = e7eVar.s;
                    int i212 = i15 + 1;
                    int i222 = i5;
                    int i232 = e7eVar.t;
                    int i242 = i4;
                    int i252 = ((i232 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i232 & 256) == 0 ? TLObject.FLAG_28 : 0);
                    i7 = e7eVar.u;
                    iArr[i212] = i252 | (i7 << 20) | i242;
                    iArr[i15 + 2] = (i6 << 20) | i222;
                    obj = e7eVar.A;
                    if (obj == null) {
                    }
                    if (i7 != oudVar.ordinal()) {
                    }
                    if (e7eVar.a()) {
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
        return new k4e(iArr, objArr, i2, i3, e7eVar.j, d7eVar.a, z, e7eVar.m, iArr3, iArr4, m5eVar, szdVar, hbeVar, jsdVar, w2eVar);
    }

    @Override // t7e
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override // t7e
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = sce.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((j2e) l).a = false;
                    sce.d(v, obj, l);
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
        ((uvd) obj).zzjp.d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    @Override // t7e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, tnd tndVar) {
        int i3;
        int i4;
        bbe bbeVar;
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
        k4e k4eVar = this;
        byte[] bArr2 = bArr;
        int i6 = i2;
        tnd tndVar2 = tndVar;
        if (!k4eVar.g) {
            j(obj, bArr, i, i6, 0, tndVar);
            return;
        }
        int i7 = i;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = bArr2[i7];
            if (i9 < 0) {
                i8 = fdf.c(i9, bArr2, i8, tndVar2);
                i9 = tndVar2.a;
            }
            int i10 = i9;
            int i11 = i8;
            int i12 = i10 >>> 3;
            int i13 = i10 & 7;
            int w = k4eVar.w(i12);
            if (w >= 0) {
                int i14 = k4eVar.a[w + 1];
                int i15 = (267386880 & i14) >>> 20;
                long j2 = 1048575 & i14;
                Unsafe unsafe3 = o;
                if (i15 <= 17) {
                    switch (i15) {
                        case 0:
                            if (i13 != 1) {
                                break;
                            } else {
                                sce.d.m(obj, j2, Double.longBitsToDouble(fdf.h(i11, bArr2)));
                                i7 = i11 + 8;
                                break;
                            }
                        case 1:
                            if (i13 != 5) {
                                break;
                            } else {
                                sce.d.n(obj, j2, Float.intBitsToFloat(fdf.f(i11, bArr2)));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = fdf.e(bArr2, i11, tndVar2);
                                j = tndVar2.b;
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
                                i5 = fdf.d(bArr2, i11, tndVar2);
                                unsafe.putInt(obj3, j2, tndVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i13 != 1) {
                                break;
                            } else {
                                unsafe3.putLong(obj, j2, fdf.h(i11, bArr2));
                                i5 = i11 + 8;
                                i7 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 != 5) {
                                break;
                            } else {
                                unsafe3.putInt(obj, j2, fdf.f(i11, bArr2));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = fdf.e(bArr2, i11, tndVar2);
                                sce.d.o(obj, j2, tndVar2.b != 0);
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
                                    i5 = fdf.d(bArr2, i11, tndVar2);
                                    int i16 = tndVar2.a;
                                    if (i16 == 0) {
                                        tndVar2.c = "";
                                    } else {
                                        tndVar2.c = new String(bArr2, i5, i16, dwd.a);
                                        i5 += i16;
                                    }
                                } else {
                                    i5 = fdf.g(bArr2, i11, tndVar2);
                                }
                                a = tndVar2.c;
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
                                i5 = m(k4eVar.s(w), bArr2, i11, i6, tndVar2);
                                Object object = unsafe2.getObject(obj4, j2);
                                Object obj5 = tndVar2.c;
                                if (object == null) {
                                    unsafe2.putObject(obj4, j2, obj5);
                                    i7 = i5;
                                    break;
                                } else {
                                    a = dwd.a(object, obj5);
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
                                i5 = fdf.i(bArr2, i11, tndVar2);
                                a = tndVar2.c;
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
                                i5 = fdf.d(bArr2, i11, tndVar2);
                                unsafe.putInt(obj3, j2, tndVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 15:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = fdf.d(bArr2, i11, tndVar2);
                                int i17 = tndVar2.a;
                                unsafe3.putInt(obj, j2, (i17 >>> 1) ^ (-(i17 & 1)));
                                i7 = i5;
                                break;
                            }
                        case 16:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = fdf.e(bArr2, i11, tndVar2);
                                long j3 = tndVar2.b;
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
                        h = k4eVar.i(obj, bArr, i11, i2, i10, i12, i13, w, i14, i15, j2, tndVar);
                        if (h != i11) {
                            bArr2 = bArr;
                            i6 = i2;
                            tndVar2 = tndVar;
                            i7 = h;
                        } else {
                            i4 = h;
                            uvd uvdVar = (uvd) obj;
                            bbeVar = uvdVar.zzjp;
                            if (bbeVar == bbe.e) {
                                bbeVar = bbe.b();
                                uvdVar.zzjp = bbeVar;
                            }
                            bArr2 = bArr;
                            tndVar2 = tndVar;
                            i7 = fdf.b(i10, bArr, i4, i2, bbeVar, tndVar);
                            i6 = i2;
                            k4eVar = this;
                        }
                    } else {
                        i3 = i11;
                        if (i15 != 50) {
                            h = k4eVar.h(obj, bArr, i3, i2, i10, i12, i13, i14, i15, j2, w, tndVar);
                            if (h == i3) {
                                i4 = h;
                                uvd uvdVar2 = (uvd) obj;
                                bbeVar = uvdVar2.zzjp;
                                if (bbeVar == bbe.e) {
                                }
                                bArr2 = bArr;
                                tndVar2 = tndVar;
                                i7 = fdf.b(i10, bArr, i4, i2, bbeVar, tndVar);
                                i6 = i2;
                                k4eVar = this;
                            } else {
                                k4eVar = this;
                                bArr2 = bArr;
                                i6 = i2;
                                tndVar2 = tndVar;
                                i7 = h;
                            }
                        } else if (i13 == 2) {
                            k4eVar.o(j2, obj, w);
                            throw null;
                        }
                    }
                } else if (i13 == 2) {
                    lxd lxdVar = (lxd) unsafe3.getObject(obj, j2);
                    if (!((end) lxdVar).a) {
                        int size = lxdVar.size();
                        lxdVar = lxdVar.f(size == 0 ? 10 : size << 1);
                        unsafe3.putObject(obj, j2, lxdVar);
                    }
                    i7 = k(k4eVar.s(w), i10, bArr2, i11, i6, lxdVar, tndVar2);
                    bArr2 = bArr;
                    i6 = i2;
                    tndVar2 = tndVar;
                } else {
                    i10 = i10;
                }
                i4 = i3;
                uvd uvdVar22 = (uvd) obj;
                bbeVar = uvdVar22.zzjp;
                if (bbeVar == bbe.e) {
                }
                bArr2 = bArr;
                tndVar2 = tndVar;
                i7 = fdf.b(i10, bArr, i4, i2, bbeVar, tndVar);
                i6 = i2;
                k4eVar = this;
            }
            i3 = i11;
            i4 = i3;
            uvd uvdVar222 = (uvd) obj;
            bbeVar = uvdVar222.zzjp;
            if (bbeVar == bbe.e) {
            }
            bArr2 = bArr;
            tndVar2 = tndVar;
            i7 = fdf.b(i10, bArr, i4, i2, bbeVar, tndVar);
            i6 = i2;
            k4eVar = this;
        }
        if (i7 != i6) {
            throw uxd.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // t7e
    public final void d(uvd uvdVar, uvd uvdVar2) {
        uvd uvdVar3;
        long k;
        Unsafe unsafe;
        int i;
        uvdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                uvd uvdVar4 = uvdVar;
                if (this.g) {
                    return;
                }
                e8e.a(this.m, uvdVar4, uvdVar2);
                return;
            }
            int v = v(i2);
            long j = v & 1048575;
            int i3 = iArr[i2];
            switch ((v & 267386880) >>> 20) {
                case 0:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    } else {
                        rhc rhcVar = sce.d;
                        rhcVar.m(uvdVar3, j, rhcVar.A(uvdVar2, j));
                        x(uvdVar3, i2);
                        break;
                    }
                case 1:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    } else {
                        rhc rhcVar2 = sce.d;
                        rhcVar2.n(uvdVar3, j, rhcVar2.z(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    }
                case 2:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    k = sce.k(j, uvdVar2);
                    unsafe = sce.d.a;
                    unsafe.putLong(uvdVar3, j, k);
                    x(uvdVar3, i2);
                    break;
                case 3:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    k = sce.k(j, uvdVar2);
                    unsafe = sce.d.a;
                    unsafe.putLong(uvdVar3, j, k);
                    x(uvdVar3, i2);
                    break;
                case 4:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                    x(uvdVar3, i2);
                    break;
                case 5:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    k = sce.k(j, uvdVar2);
                    unsafe = sce.d.a;
                    unsafe.putLong(uvdVar3, j, k);
                    x(uvdVar3, i2);
                    break;
                case 6:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                    x(uvdVar3, i2);
                    break;
                case 7:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    } else {
                        rhc rhcVar3 = sce.d;
                        rhcVar3.o(uvdVar3, j, rhcVar3.y(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    }
                case 8:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    sce.d(j, uvdVar3, sce.l(j, uvdVar2));
                    x(uvdVar3, i2);
                    break;
                case 9:
                    uvdVar3 = uvdVar;
                    p(uvdVar3, uvdVar2, i2);
                    break;
                case 10:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    sce.d(j, uvdVar3, sce.l(j, uvdVar2));
                    x(uvdVar3, i2);
                    break;
                case 11:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                    x(uvdVar3, i2);
                    break;
                case 12:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                    x(uvdVar3, i2);
                    break;
                case 13:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                    x(uvdVar3, i2);
                    break;
                case 14:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    k = sce.k(j, uvdVar2);
                    unsafe = sce.d.a;
                    unsafe.putLong(uvdVar3, j, k);
                    x(uvdVar3, i2);
                    break;
                case 15:
                    uvdVar3 = uvdVar;
                    if (!r(i2, uvdVar2)) {
                        break;
                    }
                    sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                    x(uvdVar3, i2);
                    break;
                case 16:
                    if (r(i2, uvdVar2)) {
                        k = sce.k(j, uvdVar2);
                        unsafe = sce.d.a;
                        uvdVar3 = uvdVar;
                        unsafe.putLong(uvdVar3, j, k);
                        x(uvdVar3, i2);
                        break;
                    }
                    uvdVar3 = uvdVar;
                    break;
                case 17:
                    p(uvdVar, uvdVar2, i2);
                    uvdVar3 = uvdVar;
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
                case rt7.S /* 30 */:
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
                    this.l.b(uvdVar, uvdVar2, j);
                    uvdVar3 = uvdVar;
                    break;
                case 50:
                    Class cls = e8e.a;
                    Object l = sce.l(j, uvdVar);
                    Object l2 = sce.l(j, uvdVar2);
                    this.n.getClass();
                    sce.d(j, uvdVar, w2e.a(l, l2));
                    uvdVar3 = uvdVar;
                    break;
                case rt7.n0 /* 51 */:
                case rt7.o0 /* 52 */:
                case rt7.p0 /* 53 */:
                case rt7.q0 /* 54 */:
                case rt7.r0 /* 55 */:
                case 56:
                case rt7.t0 /* 57 */:
                case rt7.u0 /* 58 */:
                case rt7.v0 /* 59 */:
                    if (q(i3, i2, uvdVar2)) {
                        sce.d(j, uvdVar, sce.l(j, uvdVar2));
                        i = iArr[i2 + 2];
                        sce.c(i & 1048575, uvdVar, i3);
                    }
                    uvdVar3 = uvdVar;
                    break;
                case rt7.w0 /* 60 */:
                case rt7.E0 /* 68 */:
                    y(uvdVar, uvdVar2, i2);
                    uvdVar3 = uvdVar;
                    break;
                case rt7.x0 /* 61 */:
                case rt7.y0 /* 62 */:
                case rt7.z0 /* 63 */:
                case 64:
                case 65:
                case rt7.C0 /* 66 */:
                case rt7.D0 /* 67 */:
                    if (q(i3, i2, uvdVar2)) {
                        sce.d(j, uvdVar, sce.l(j, uvdVar2));
                        i = iArr[i2 + 2];
                        sce.c(i & 1048575, uvdVar, i3);
                    }
                    uvdVar3 = uvdVar;
                    break;
                default:
                    uvdVar3 = uvdVar;
                    break;
            }
            i2 += 4;
            uvdVar = uvdVar3;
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
    @Override // t7e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(uvd uvdVar) {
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
                    doubleToLongBits = Double.doubleToLongBits(sce.d.A(uvdVar, j));
                    floatToIntBits = dwd.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 1:
                    i = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(sce.d.z(j, uvdVar));
                    i3 = floatToIntBits + i;
                    break;
                case 2:
                case 3:
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = sce.k(j, uvdVar);
                    floatToIntBits = dwd.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 4:
                case 6:
                    i = i3 * 53;
                    floatToIntBits = sce.j(j, uvdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean y = sce.d.y(j, uvdVar);
                    Charset charset = dwd.a;
                    break;
                case 8:
                    i = i3 * 53;
                    floatToIntBits = ((String) sce.l(j, uvdVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 9:
                    l = sce.l(j, uvdVar);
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
                case rt7.S /* 30 */:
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
                    l2 = sce.l(j, uvdVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i3 * 53;
                    floatToIntBits = sce.j(j, uvdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 14:
                case 16:
                    i = i3 * 53;
                    k = sce.k(j, uvdVar);
                    floatToIntBits = dwd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case 17:
                    l = sce.l(j, uvdVar);
                    break;
                case rt7.n0 /* 51 */:
                    if (q(i5, i4, uvdVar)) {
                        i = i3 * 53;
                        k = Double.doubleToLongBits(((Double) sce.l(j, uvdVar)).doubleValue());
                        floatToIntBits = dwd.b(k);
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case rt7.o0 /* 52 */:
                    if (q(i5, i4, uvdVar)) {
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) sce.l(j, uvdVar)).floatValue());
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case rt7.p0 /* 53 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, uvdVar);
                    floatToIntBits = dwd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case rt7.q0 /* 54 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, uvdVar);
                    floatToIntBits = dwd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case rt7.r0 /* 55 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, uvdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 56:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, uvdVar);
                    floatToIntBits = dwd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case rt7.t0 /* 57 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, uvdVar);
                    i3 = floatToIntBits + i;
                    break;
                case rt7.u0 /* 58 */:
                    if (q(i5, i4, uvdVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) sce.l(j, uvdVar)).booleanValue();
                        Charset charset2 = dwd.a;
                        break;
                    } else {
                        break;
                    }
                case rt7.v0 /* 59 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = ((String) sce.l(j, uvdVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case rt7.w0 /* 60 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    l2 = sce.l(j, uvdVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case rt7.x0 /* 61 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    l2 = sce.l(j, uvdVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case rt7.y0 /* 62 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, uvdVar);
                    i3 = floatToIntBits + i;
                    break;
                case rt7.z0 /* 63 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, uvdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 64:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, uvdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 65:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, uvdVar);
                    floatToIntBits = dwd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case rt7.C0 /* 66 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, uvdVar);
                    i3 = floatToIntBits + i;
                    break;
                case rt7.D0 /* 67 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, uvdVar);
                    floatToIntBits = dwd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case rt7.E0 /* 68 */:
                    if (!q(i5, i4, uvdVar)) {
                        break;
                    }
                    l2 = sce.l(j, uvdVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
            }
        }
        this.m.getClass();
        return uvdVar.zzjp.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (e8e.c(sce.l(r7, r11), sce.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (sce.k(r7, r11) == sce.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (sce.j(r7, r11) == sce.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (sce.k(r7, r11) == sce.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (sce.j(r7, r11) == sce.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (sce.j(r7, r11) == sce.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        if (sce.j(r7, r11) == sce.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (e8e.c(sce.l(r7, r11), sce.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        if (e8e.c(sce.l(r7, r11), sce.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (e8e.c(sce.l(r7, r11), sce.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        if (r5.y(r7, r11) != r5.y(r7, r12)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
    
        if (sce.j(r7, r11) == sce.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        if (sce.k(r7, r11) == sce.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (sce.j(r7, r11) == sce.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016c, code lost:
    
        if (sce.k(r7, r11) == sce.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017f, code lost:
    
        if (sce.k(r7, r11) == sce.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        if (sce.j(r7, r11) == sce.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (sce.k(r7, r11) == sce.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (e8e.c(sce.l(r7, r11), sce.l(r7, r12)) != false) goto L104;
     */
    @Override // t7e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(uvd uvdVar, uvd uvdVar2) {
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
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (z(uvdVar, uvdVar2, i)) {
                            rhc rhcVar = sce.d;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (z(uvdVar, uvdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (z(uvdVar, uvdVar2, i)) {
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
                    case rt7.S /* 30 */:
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
                        z = e8e.c(sce.l(j, uvdVar), sce.l(j, uvdVar2));
                        break;
                    case rt7.n0 /* 51 */:
                    case rt7.o0 /* 52 */:
                    case rt7.p0 /* 53 */:
                    case rt7.q0 /* 54 */:
                    case rt7.r0 /* 55 */:
                    case 56:
                    case rt7.t0 /* 57 */:
                    case rt7.u0 /* 58 */:
                    case rt7.v0 /* 59 */:
                    case rt7.w0 /* 60 */:
                    case rt7.x0 /* 61 */:
                    case rt7.y0 /* 62 */:
                    case rt7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case rt7.C0 /* 66 */:
                    case rt7.D0 /* 67 */:
                    case rt7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (sce.j(j2, uvdVar) == sce.j(j2, uvdVar2)) {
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
                if (uvdVar.zzjp.equals(uvdVar2.zzjp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // t7e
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
                    if ((z3 ? r(w, obj) : (i & i4) != 0 ? z : false) && !s(w).g(sce.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                } else {
                    if (i8 != 27) {
                        if (i8 == 60 || i8 == 68) {
                            if (q(i5, w, obj) && !s(w).g(sce.l(v & 1048575, obj))) {
                                return false;
                            }
                        } else if (i8 != 49) {
                            if (i8 == 50) {
                                Object l = sce.l(v & 1048575, obj);
                                this.n.getClass();
                                if (!((j2e) l).isEmpty()) {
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
                    List list = (List) sce.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        t7e s = s(w);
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, tnd tndVar) {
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
            case rt7.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Double.valueOf(Double.longBitsToDouble(fdf.h(i9, bArr)));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Float.valueOf(Float.intBitsToFloat(fdf.f(i10, bArr)));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.p0 /* 53 */:
            case rt7.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                e = fdf.e(bArr, i, tndVar);
                valueOf3 = Long.valueOf(tndVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.r0 /* 55 */:
            case rt7.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                e = fdf.d(bArr, i, tndVar);
                valueOf3 = Integer.valueOf(tndVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Long.valueOf(fdf.h(i9, bArr));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Integer.valueOf(fdf.f(i10, bArr));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                e = fdf.e(bArr, i, tndVar);
                valueOf3 = Boolean.valueOf(tndVar.b != 0);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                e = fdf.d(bArr, i, tndVar);
                i11 = tndVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & TLObject.FLAG_29) != 0) {
                    if (!jde.a.b(bArr, e, e + i11)) {
                        throw new uxd("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, dwd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, tndVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                valueOf3 = tndVar.c;
                if (object != null) {
                    valueOf3 = dwd.a(object, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                e = fdf.d(bArr, i, tndVar);
                i11 = tndVar.a;
                if (i11 == 0) {
                    valueOf3 = eqd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = eqd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int d = fdf.d(bArr, i, tndVar);
                int i12 = tndVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                e = fdf.d(bArr, i, tndVar);
                int i13 = tndVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                e = fdf.e(bArr, i, tndVar);
                long j3 = tndVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case rt7.E0 /* 68 */:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, tndVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj2 = tndVar.c;
                    if (object != null) {
                        obj2 = dwd.a(object, obj2);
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
    
        ucc.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0181, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        r5.add(eqd.i(r9, r12, r11));
        r9 = r9 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9 >= r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r12 = fdf.d(r11, r9, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 != r23.a) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r9 = fdf.d(r11, r12, r23);
        r12 = r23.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        if (r12 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r5.add(eqd.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r5.add(eqd.c);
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
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, tnd tndVar) {
        Unsafe unsafe = o;
        lxd lxdVar = (lxd) unsafe.getObject(obj, j2);
        if (!((end) lxdVar).a) {
            int size = lxdVar.size();
            lxdVar = lxdVar.f(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, lxdVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 19:
            case 36:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 25:
            case 42:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int d = fdf.d(bArr, i, tndVar);
                        int i8 = tndVar.a;
                        if (i8 != 0) {
                            String str = new String(bArr, d, i8, dwd.a);
                            lxdVar.add(str);
                            d += i8;
                            while (d < i2) {
                                int d2 = fdf.d(bArr, d, tndVar);
                                if (i3 != tndVar.a) {
                                    return d;
                                }
                                d = fdf.d(bArr, d2, tndVar);
                                i8 = tndVar.a;
                                if (i8 != 0) {
                                    str = new String(bArr, d, i8, dwd.a);
                                    lxdVar.add(str);
                                    d += i8;
                                    while (d < i2) {
                                    }
                                }
                            }
                            return d;
                        }
                        lxdVar.add("");
                    } else {
                        int d3 = fdf.d(bArr, i, tndVar);
                        int i9 = tndVar.a;
                        if (i9 != 0) {
                            int i10 = d3 + i9;
                            if (!jde.a.b(bArr, d3, i10)) {
                                throw new uxd("Protocol message had invalid UTF-8.");
                            }
                            String str2 = new String(bArr, d3, i9, dwd.a);
                            lxdVar.add(str2);
                            d3 = i10;
                            while (d3 < i2) {
                                int d4 = fdf.d(bArr, d3, tndVar);
                                if (i3 != tndVar.a) {
                                    return d3;
                                }
                                d3 = fdf.d(bArr, d4, tndVar);
                                int i11 = tndVar.a;
                                if (i11 != 0) {
                                    i10 = d3 + i11;
                                    if (!jde.a.b(bArr, d3, i10)) {
                                        throw new uxd("Protocol message had invalid UTF-8.");
                                    }
                                    str2 = new String(bArr, d3, i11, dwd.a);
                                    lxdVar.add(str2);
                                    d3 = i10;
                                    while (d3 < i2) {
                                    }
                                }
                            }
                            return d3;
                        }
                        lxdVar.add("");
                    }
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return k(s(i6), i3, bArr, i, i2, lxdVar, tndVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int d5 = fdf.d(bArr, i, tndVar);
                    int i12 = tndVar.a;
                    break;
                }
                return i;
            case rt7.S /* 30 */:
            case 44:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 33:
            case 47:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 34:
            case 48:
                if (i5 != 2) {
                }
                ucc.d();
                return 0;
            case 49:
                if (i5 == 3) {
                    t7e s = s(i6);
                    int i13 = (i3 & (-8)) | 4;
                    int l = l(s, bArr, i, i2, i13, tndVar);
                    int i14 = i13;
                    tnd tndVar2 = tndVar;
                    lxdVar.add(tndVar2.c);
                    while (l < i2) {
                        int d6 = fdf.d(bArr, l, tndVar2);
                        if (i3 != tndVar2.a) {
                            return l;
                        }
                        tnd tndVar3 = tndVar2;
                        int i15 = i14;
                        l = l(s, bArr, d6, i2, i15, tndVar3);
                        lxdVar.add(tndVar3.c);
                        i14 = i15;
                        tndVar2 = tndVar3;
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
    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, tnd tndVar) {
        k4e k4eVar;
        Object obj2;
        int[] iArr;
        int i4;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        bbe bbeVar;
        int i10;
        int i11;
        int i12;
        byte[] bArr2;
        Unsafe unsafe2;
        int i13;
        tnd tndVar2;
        Unsafe unsafe3;
        int i14;
        int g;
        byte[] bArr3;
        int i15;
        Object a;
        byte[] bArr4;
        int i16;
        tnd tndVar3;
        int h;
        k4e k4eVar2 = this;
        Object obj3 = obj;
        byte[] bArr5 = bArr;
        int i17 = i2;
        tnd tndVar4 = tndVar;
        int i18 = -1;
        int i19 = i;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            int[] iArr2 = k4eVar2.a;
            Unsafe unsafe4 = o;
            if (i19 < i17) {
                int i23 = i19 + 1;
                int i24 = bArr5[i19];
                if (i24 < 0) {
                    i23 = fdf.c(i24, bArr5, i23, tndVar4);
                    i24 = tndVar4.a;
                }
                int i25 = i24;
                int i26 = i23;
                int i27 = i25 >>> 3;
                int i28 = i25 & 7;
                int w = k4eVar2.w(i27);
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
                                    sce.d.m(obj3, j, Double.longBitsToDouble(fdf.h(i13, bArr)));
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
                                    tndVar4 = tndVar;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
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
                                        uvd uvdVar = (uvd) obj2;
                                        bbeVar = uvdVar.zzjp;
                                        if (bbeVar == bbe.e) {
                                            bbeVar = bbe.b();
                                            uvdVar.zzjp = bbeVar;
                                        }
                                        int i35 = i21;
                                        int b = fdf.b(i35, bArr, i9, i2, bbeVar, tndVar);
                                        i21 = i35;
                                        bArr5 = bArr;
                                        i17 = i2;
                                        k4eVar2 = k4eVar;
                                        i18 = i4;
                                        i19 = b;
                                        obj3 = obj2;
                                        tndVar4 = tndVar;
                                        break;
                                    }
                                }
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i13 = i26;
                                tndVar2 = tndVar;
                                if (i28 == 5) {
                                    sce.d.n(obj3, j, Float.intBitsToFloat(fdf.f(i13, bArr2)));
                                    i19 = i13 + 4;
                                    int i36 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36;
                                    i17 = i2;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar2 = (uvd) obj2;
                                    bbeVar = uvdVar2.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i352 = i21;
                                    int b2 = fdf.b(i352, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i352;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b2;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                tndVar2 = tndVar;
                                if (i28 == 0) {
                                    int e = fdf.e(bArr, i13, tndVar2);
                                    unsafe3.putLong(obj3, j, tndVar2.b);
                                    int i37 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i37;
                                    i17 = i2;
                                    i19 = e;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar22 = (uvd) obj2;
                                    bbeVar = uvdVar22.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i3522 = i21;
                                    int b22 = fdf.b(i3522, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i3522;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b22;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                tndVar2 = tndVar;
                                if (i28 == 0) {
                                    int d = fdf.d(bArr, i13, tndVar2);
                                    unsafe3.putInt(obj3, j, tndVar2.a);
                                    int i38 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i38;
                                    i17 = i2;
                                    i19 = d;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar222 = (uvd) obj2;
                                    bbeVar = uvdVar222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i35222 = i21;
                                    int b222 = fdf.b(i35222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i35222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                tndVar2 = tndVar;
                                if (i28 == i10) {
                                    unsafe2.putLong(obj3, j, fdf.h(i14, bArr2));
                                    i19 = i14 + 8;
                                    int i362 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362;
                                    i17 = i2;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar2222 = (uvd) obj2;
                                    bbeVar = uvdVar2222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i352222 = i21;
                                    int b2222 = fdf.b(i352222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i352222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b2222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                tndVar2 = tndVar;
                                if (i28 == 5) {
                                    unsafe2.putInt(obj3, j, fdf.f(i14, bArr2));
                                    i19 = i14 + 4;
                                    int i3622 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i3622;
                                    i17 = i2;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar22222 = (uvd) obj2;
                                    bbeVar = uvdVar22222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i3522222 = i21;
                                    int b22222 = fdf.b(i3522222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i3522222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b22222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                tndVar2 = tndVar;
                                if (i28 == 0) {
                                    i19 = fdf.e(bArr2, i14, tndVar2);
                                    sce.d.o(obj3, j, tndVar2.b != 0 ? i10 : 0);
                                    int i36222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36222;
                                    i17 = i2;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar222222 = (uvd) obj2;
                                    bbeVar = uvdVar222222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i35222222 = i21;
                                    int b222222 = fdf.b(i35222222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i35222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b222222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                tndVar2 = tndVar;
                                if (i28 == 2) {
                                    if ((i29 & TLObject.FLAG_29) == 0) {
                                        g = fdf.d(bArr2, i14, tndVar2);
                                        int i39 = tndVar2.a;
                                        if (i39 == 0) {
                                            tndVar2.c = "";
                                        } else {
                                            tndVar2.c = new String(bArr2, g, i39, dwd.a);
                                            g += i39;
                                        }
                                    } else {
                                        g = fdf.g(bArr2, i14, tndVar2);
                                    }
                                    i19 = g;
                                    unsafe2.putObject(obj3, j, tndVar2.c);
                                    int i362222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362222;
                                    i17 = i2;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar2222222 = (uvd) obj2;
                                    bbeVar = uvdVar2222222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i352222222 = i21;
                                    int b2222222 = fdf.b(i352222222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i352222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b2222222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                tndVar2 = tndVar;
                                if (i28 != 2) {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar22222222 = (uvd) obj2;
                                    bbeVar = uvdVar22222222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i3522222222 = i21;
                                    int b22222222 = fdf.b(i3522222222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i3522222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b22222222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                } else {
                                    i19 = m(k4eVar2.s(w), bArr3, i14, i15, tndVar2);
                                    if ((i11 & i32) != 0) {
                                        a = dwd.a(unsafe2.getObject(obj3, j), tndVar2.c);
                                        unsafe2.putObject(obj3, j, a);
                                        int i40 = i12;
                                        i22 = i11 | i32;
                                        bArr5 = bArr3;
                                        i20 = i40;
                                        i17 = i15;
                                        tndVar4 = tndVar2;
                                        i18 = i4;
                                        i21 = i25;
                                        break;
                                    }
                                    a = tndVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i402 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i402;
                                    i17 = i15;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                }
                                break;
                            case 10:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                tndVar2 = tndVar;
                                if (i28 == 2) {
                                    i19 = fdf.i(bArr3, i14, tndVar2);
                                    a = tndVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i4022 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i4022;
                                    i17 = i15;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar222222222 = (uvd) obj2;
                                    bbeVar = uvdVar222222222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i35222222222 = i21;
                                    int b222222222 = fdf.b(i35222222222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i35222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b222222222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 12:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                tndVar2 = tndVar;
                                if (i28 == 0) {
                                    i19 = fdf.d(bArr3, i14, tndVar2);
                                    int i41 = tndVar2.a;
                                    k4eVar2.u(w);
                                    unsafe2.putInt(obj3, j, i41);
                                    int i40222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i40222;
                                    i17 = i15;
                                    tndVar4 = tndVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar2222222222 = (uvd) obj2;
                                    bbeVar = uvdVar2222222222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i352222222222 = i21;
                                    int b2222222222 = fdf.b(i352222222222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i352222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b2222222222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i14 = i26;
                                i16 = i2;
                                tndVar3 = tndVar;
                                unsafe2 = unsafe4;
                                if (i28 == 0) {
                                    i19 = fdf.d(bArr4, i14, tndVar3);
                                    int i42 = tndVar3.a;
                                    unsafe2.putInt(obj3, j, (i42 >>> 1) ^ (-(i42 & 1)));
                                    int i43 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i43;
                                    i17 = i16;
                                    tndVar4 = tndVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar22222222222 = (uvd) obj2;
                                    bbeVar = uvdVar22222222222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i3522222222222 = i21;
                                    int b22222222222 = fdf.b(i3522222222222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i3522222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b22222222222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 16:
                                i16 = i2;
                                tndVar3 = tndVar;
                                if (i28 == 0) {
                                    int e2 = fdf.e(bArr, i26, tndVar3);
                                    long j2 = tndVar3.b;
                                    unsafe4.putLong(obj3, j, (j2 >>> i10) ^ (-(j2 & 1)));
                                    int i44 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i44;
                                    i19 = e2;
                                    i17 = i16;
                                    tndVar4 = tndVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar222222222222 = (uvd) obj2;
                                    bbeVar = uvdVar222222222222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i35222222222222 = i21;
                                    int b222222222222 = fdf.b(i35222222222222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i35222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b222222222222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    i19 = l(k4eVar2.s(w), bArr, i26, i2, (i27 << 3) | 4, tndVar);
                                    i16 = i2;
                                    tndVar3 = tndVar;
                                    bArr4 = bArr;
                                    unsafe4.putObject(obj3, j, (i11 & i32) == 0 ? tndVar3.c : dwd.a(unsafe4.getObject(obj3, j), tndVar3.c));
                                    int i432 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i432;
                                    i17 = i16;
                                    tndVar4 = tndVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    k4eVar = k4eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    uvd uvdVar2222222222222 = (uvd) obj2;
                                    bbeVar = uvdVar2222222222222.zzjp;
                                    if (bbeVar == bbe.e) {
                                    }
                                    int i352222222222222 = i21;
                                    int b2222222222222 = fdf.b(i352222222222222, bArr, i9, i2, bbeVar, tndVar);
                                    i21 = i352222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    k4eVar2 = k4eVar;
                                    i18 = i4;
                                    i19 = b2222222222222;
                                    obj3 = obj2;
                                    tndVar4 = tndVar;
                                    break;
                                }
                                break;
                            default:
                                i13 = i26;
                                obj2 = obj3;
                                unsafe2 = unsafe4;
                                i5 = i3;
                                k4eVar = k4eVar2;
                                unsafe = unsafe2;
                                i20 = i12;
                                i9 = i13;
                                i21 = i25;
                                i22 = i11;
                                if (i21 != i5) {
                                }
                                uvd uvdVar22222222222222 = (uvd) obj2;
                                bbeVar = uvdVar22222222222222.zzjp;
                                if (bbeVar == bbe.e) {
                                }
                                int i3522222222222222 = i21;
                                int b22222222222222 = fdf.b(i3522222222222222, bArr, i9, i2, bbeVar, tndVar);
                                i21 = i3522222222222222;
                                bArr5 = bArr;
                                i17 = i2;
                                k4eVar2 = k4eVar;
                                i18 = i4;
                                i19 = b22222222222222;
                                obj3 = obj2;
                                tndVar4 = tndVar;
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
                                h = k4eVar2.i(obj2, bArr, i8, i2, i21, i27, i28, w, i29, i30, j, tndVar);
                                obj3 = obj2;
                                if (h == i8) {
                                    i20 = i45;
                                    k4eVar = k4eVar2;
                                    obj2 = obj3;
                                } else {
                                    bArr5 = bArr;
                                    i20 = i45;
                                    i17 = i2;
                                    tndVar4 = tndVar;
                                    i19 = h;
                                    i18 = -1;
                                    i22 = i7;
                                }
                            } else {
                                unsafe = unsafe4;
                                i6 = i20;
                                i7 = i22;
                                if (i30 != 50) {
                                    h = k4eVar2.h(obj2, bArr, i8, i2, i21, i27, i28, i29, i30, j, w, tndVar);
                                    k4eVar = k4eVar2;
                                    obj2 = obj2;
                                    if (h == i8) {
                                        i20 = i6;
                                    } else {
                                        bArr5 = bArr;
                                        i20 = i6;
                                        i17 = i2;
                                        i19 = h;
                                        k4eVar2 = k4eVar;
                                        obj3 = obj2;
                                        i18 = -1;
                                        i22 = i7;
                                        tndVar4 = tndVar;
                                    }
                                } else {
                                    if (i28 == 2) {
                                        k4eVar2.o(j, obj2, w);
                                        throw null;
                                    }
                                    k4eVar = k4eVar2;
                                    obj2 = obj2;
                                }
                            }
                            i9 = h;
                            i22 = i7;
                            i5 = i3;
                            if (i21 != i5) {
                            }
                            uvd uvdVar222222222222222 = (uvd) obj2;
                            bbeVar = uvdVar222222222222222.zzjp;
                            if (bbeVar == bbe.e) {
                            }
                            int i35222222222222222 = i21;
                            int b222222222222222 = fdf.b(i35222222222222222, bArr, i9, i2, bbeVar, tndVar);
                            i21 = i35222222222222222;
                            bArr5 = bArr;
                            i17 = i2;
                            k4eVar2 = k4eVar;
                            i18 = i4;
                            i19 = b222222222222222;
                            obj3 = obj2;
                            tndVar4 = tndVar;
                        } else if (i28 == 2) {
                            lxd lxdVar = (lxd) unsafe4.getObject(obj2, j);
                            if (!((end) lxdVar).a) {
                                int size = lxdVar.size();
                                lxdVar = lxdVar.f(size == 0 ? 10 : size << 1);
                                unsafe4.putObject(obj2, j, lxdVar);
                            }
                            i21 = i25;
                            i17 = i2;
                            i19 = k(k4eVar2.s(w), i25, bArr, i8, i2, lxdVar, tndVar);
                            obj3 = obj2;
                            i18 = -1;
                            bArr5 = bArr;
                            tndVar4 = tndVar;
                        } else {
                            k4eVar = k4eVar2;
                            unsafe = unsafe4;
                            i6 = i20;
                            i21 = i25;
                            i7 = i22;
                        }
                    }
                } else {
                    k4eVar = k4eVar2;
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
                uvd uvdVar2222222222222222 = (uvd) obj2;
                bbeVar = uvdVar2222222222222222.zzjp;
                if (bbeVar == bbe.e) {
                }
                int i352222222222222222 = i21;
                int b2222222222222222 = fdf.b(i352222222222222222, bArr, i9, i2, bbeVar, tndVar);
                i21 = i352222222222222222;
                bArr5 = bArr;
                i17 = i2;
                k4eVar2 = k4eVar;
                i18 = i4;
                i19 = b2222222222222222;
                obj3 = obj2;
                tndVar4 = tndVar;
            } else {
                k4eVar = k4eVar2;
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
        int[] iArr3 = k4eVar.i;
        if (iArr3 != null) {
            for (int i46 : iArr3) {
                int i47 = iArr[i46];
                if (sce.l(k4eVar.v(i46) & 1048575, obj2) != null) {
                    k4eVar.u(i46);
                }
            }
        }
        if (i5 != 0 ? i19 > i17 || i21 != i5 : i19 != i17) {
            throw uxd.b();
        }
        return i19;
    }

    public final void o(long j, Object obj, int i) {
        j2e j2eVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((j2e) object).a) {
            j2e j2eVar2 = j2e.b;
            if (j2eVar2.isEmpty()) {
                j2eVar = new j2e();
            } else {
                j2e j2eVar3 = new j2e(j2eVar2);
                j2eVar3.a = true;
                j2eVar = j2eVar3;
            }
            w2e.a(j2eVar, object);
            unsafe.putObject(obj, j, j2eVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(uvd uvdVar, uvd uvdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, uvdVar2)) {
            Object l = sce.l(v, uvdVar);
            Object l2 = sce.l(v, uvdVar2);
            if (l != null && l2 != null) {
                l2 = dwd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            sce.d(v, uvdVar, l2);
            x(uvdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return sce.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
                    return sce.d.A(obj, j) != 0.0d;
                case 1:
                    if (sce.d.z(j, obj) != 0.0f) {
                    }
                    break;
                case 2:
                    if (sce.k(j, obj) != 0) {
                    }
                    break;
                case 3:
                    if (sce.k(j, obj) != 0) {
                    }
                    break;
                case 4:
                    if (sce.j(j, obj) != 0) {
                    }
                    break;
                case 5:
                    if (sce.k(j, obj) != 0) {
                    }
                    break;
                case 6:
                    if (sce.j(j, obj) != 0) {
                    }
                    break;
                case 7:
                    return sce.d.y(j, obj);
                case 8:
                    Object l = sce.l(j, obj);
                    if (!(l instanceof String)) {
                        if (l instanceof eqd) {
                            if (!eqd.c.equals(l)) {
                            }
                        }
                        ab8.i();
                        return false;
                    }
                    if (!((String) l).isEmpty()) {
                    }
                    break;
                case 9:
                    if (sce.l(j, obj) != null) {
                    }
                    break;
                case 10:
                    if (!eqd.c.equals(sce.l(j, obj))) {
                    }
                    break;
                case 11:
                    if (sce.j(j, obj) != 0) {
                    }
                    break;
                case 12:
                    if (sce.j(j, obj) != 0) {
                    }
                    break;
                case 13:
                    if (sce.j(j, obj) != 0) {
                    }
                    break;
                case 14:
                    if (sce.k(j, obj) != 0) {
                    }
                    break;
                case 15:
                    if (sce.j(j, obj) != 0) {
                    }
                    break;
                case 16:
                    if (sce.k(j, obj) != 0) {
                    }
                    break;
                case 17:
                    if (sce.l(j, obj) != null) {
                    }
                    break;
                default:
                    ab8.i();
                    return false;
            }
        } else {
            if ((sce.j(r6 & 1048575, obj) & (1 << (this.a[i + 2] >>> 20))) != 0) {
            }
        }
    }

    public final t7e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        t7e t7eVar = (t7e) objArr[i2];
        if (t7eVar != null) {
            return t7eVar;
        }
        t7e a = r6e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final ume u(int i) {
        return (ume) this.b[((i / 4) << 1) + 1];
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

    public final void x(uvd uvdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        sce.c(j, uvdVar, sce.j(j, uvdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(uvd uvdVar, uvd uvdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, uvdVar2)) {
            Object l = sce.l(j, uvdVar);
            Object l2 = sce.l(j, uvdVar2);
            if (l != null && l2 != null) {
                sce.d(j, uvdVar, dwd.a(l, l2));
                i2 = iArr[i + 2];
            } else {
                if (l2 == null) {
                    return;
                }
                sce.d(j, uvdVar, l2);
                i2 = iArr[i + 2];
            }
            sce.c(i2 & 1048575, uvdVar, i3);
        }
    }

    public final boolean z(uvd uvdVar, uvd uvdVar2, int i) {
        return r(i, uvdVar) == r(i, uvdVar2);
    }
}

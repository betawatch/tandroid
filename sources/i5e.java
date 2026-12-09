// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class i5e implements r8e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final swd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final k6e k;
    public final p0e l;
    public final fce m;
    public final u3e n;

    static {
        Unsafe unsafe;
        Logger logger = qde.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public i5e(int[] iArr, Object[] objArr, int i, int i2, int i3, swd swdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, k6e k6eVar, p0e p0eVar, fce fceVar, gtd gtdVar, u3e u3eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = k6eVar;
        this.l = p0eVar;
        this.m = fceVar;
        this.f = swdVar;
        this.n = u3eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) qde.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) qde.l(j, obj)).longValue();
    }

    public static int k(r8e r8eVar, int i, byte[] bArr, int i2, int i3, jyd jydVar, rod rodVar) {
        int m = m(r8eVar, bArr, i2, i3, rodVar);
        while (true) {
            jydVar.add(rodVar.c);
            if (m >= i3) {
                break;
            }
            int d = hef.d(bArr, m, rodVar);
            if (i != rodVar.a) {
                break;
            }
            m = m(r8eVar, bArr, d, i3, rodVar);
        }
        return m;
    }

    public static int l(r8e r8eVar, byte[] bArr, int i, int i2, int i3, rod rodVar) {
        i5e i5eVar = (i5e) r8eVar;
        Object a = i5eVar.a();
        int j = i5eVar.j(a, bArr, i, i2, i3, rodVar);
        i5eVar.b(a);
        rodVar.c = a;
        return j;
    }

    public static int m(r8e r8eVar, byte[] bArr, int i, int i2, rod rodVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = hef.c(i4, bArr, i3, rodVar);
            i4 = rodVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw syd.a();
        }
        Object a = r8eVar.a();
        int i6 = i5 + i4;
        r8eVar.c(a, bArr, i5, i6, rodVar);
        r8eVar.b(a);
        rodVar.c = a;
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
    public static i5e n(b8e b8eVar, k6e k6eVar, p0e p0eVar, fce fceVar, gtd gtdVar, u3e u3eVar) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        lvd lvdVar;
        int i4;
        int i5;
        Field b;
        int i6;
        int i7;
        Object obj;
        int i8;
        Field b2;
        Field b3;
        if (!(b8eVar instanceof b8e)) {
            ffc.d();
            return null;
        }
        c8e c8eVar = b8eVar.b;
        int i9 = 1;
        boolean z = (c8eVar.d & 1) != 1;
        if (c8eVar.e == 0) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            int i10 = c8eVar.g;
            int i11 = c8eVar.h;
            i = c8eVar.k;
            i2 = i10;
            i3 = i11;
        }
        int[] iArr2 = new int[i << 2];
        Object[] objArr = new Object[i << 1];
        int i12 = c8eVar.i;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int i13 = c8eVar.l;
        int[] iArr4 = i13 > 0 ? new int[i13] : null;
        boolean a = c8eVar.a();
        Class cls = c8eVar.c;
        Object[] objArr2 = c8eVar.b;
        if (a) {
            int i14 = c8eVar.s;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= c8eVar.j || i15 >= ((i14 - i2) << 2)) {
                    int i18 = i9;
                    int i19 = c8eVar.u;
                    lvd lvdVar2 = lvd.s;
                    if (i19 <= lvdVar2.a) {
                        iArr = iArr2;
                        lvdVar = lvdVar2;
                        Field field = c8eVar.x;
                        sic sicVar = qde.d;
                        int objectFieldOffset = (int) sicVar.a.objectFieldOffset(field);
                        if ((c8eVar.d & 1) == i18 && c8eVar.u <= lvd.d.a) {
                            int i20 = (c8eVar.w / 32) + (c8eVar.f << 1);
                            Object obj2 = objArr2[i20];
                            if (obj2 instanceof Field) {
                                b = (Field) obj2;
                            } else {
                                b = c8e.b(cls, (String) obj2);
                                objArr2[i20] = b;
                            }
                            i5 = (int) sicVar.a.objectFieldOffset(b);
                            i6 = c8eVar.w % 32;
                            i4 = objectFieldOffset;
                            iArr[i15] = c8eVar.s;
                            int i21 = i15 + 1;
                            int i22 = i5;
                            int i23 = c8eVar.t;
                            int i24 = i4;
                            int i25 = ((i23 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i23 & 256) == 0 ? TLObject.FLAG_28 : 0);
                            i7 = c8eVar.u;
                            iArr[i21] = i25 | (i7 << 20) | i24;
                            iArr[i15 + 2] = (i6 << 20) | i22;
                            obj = c8eVar.A;
                            if (obj == null) {
                                int i26 = (i15 / 4) << 1;
                                objArr[i26] = obj;
                                Object obj3 = c8eVar.y;
                                if (obj3 != null) {
                                    objArr[i26 + 1] = obj3;
                                } else {
                                    Object obj4 = c8eVar.z;
                                    if (obj4 != null) {
                                        objArr[i26 + 1] = obj4;
                                    }
                                }
                                i8 = 1;
                            } else {
                                Object obj5 = c8eVar.y;
                                if (obj5 != null) {
                                    i8 = 1;
                                    objArr[((i15 / 4) << 1) + 1] = obj5;
                                } else {
                                    i8 = 1;
                                    Object obj6 = c8eVar.z;
                                    if (obj6 != null) {
                                        objArr[((i15 / 4) << 1) + 1] = obj6;
                                    }
                                }
                            }
                            if (i7 != lvdVar.ordinal()) {
                                iArr3[i16] = i15;
                                i16++;
                            } else if (i7 >= 18 && i7 <= 49) {
                                iArr4[i17] = iArr[i21] & 1048575;
                                i17++;
                            }
                            if (c8eVar.a()) {
                                break;
                            }
                            i14 = c8eVar.s;
                        } else {
                            i4 = objectFieldOffset;
                            i5 = 0;
                        }
                    } else {
                        int i27 = c8eVar.v << 1;
                        Object obj7 = objArr2[i27];
                        if (obj7 instanceof Field) {
                            b2 = (Field) obj7;
                        } else {
                            b2 = c8e.b(cls, (String) obj7);
                            objArr2[i27] = b2;
                        }
                        sic sicVar2 = qde.d;
                        iArr = iArr2;
                        lvdVar = lvdVar2;
                        int objectFieldOffset2 = (int) sicVar2.a.objectFieldOffset(b2);
                        int i28 = (c8eVar.v << 1) + 1;
                        Object obj8 = objArr2[i28];
                        if (obj8 instanceof Field) {
                            b3 = (Field) obj8;
                        } else {
                            b3 = c8e.b(cls, (String) obj8);
                            objArr2[i28] = b3;
                        }
                        i5 = (int) sicVar2.a.objectFieldOffset(b3);
                        i4 = objectFieldOffset2;
                    }
                    i6 = 0;
                    iArr[i15] = c8eVar.s;
                    int i212 = i15 + 1;
                    int i222 = i5;
                    int i232 = c8eVar.t;
                    int i242 = i4;
                    int i252 = ((i232 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i232 & 256) == 0 ? TLObject.FLAG_28 : 0);
                    i7 = c8eVar.u;
                    iArr[i212] = i252 | (i7 << 20) | i242;
                    iArr[i15 + 2] = (i6 << 20) | i222;
                    obj = c8eVar.A;
                    if (obj == null) {
                    }
                    if (i7 != lvdVar.ordinal()) {
                    }
                    if (c8eVar.a()) {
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
        return new i5e(iArr, objArr, i2, i3, c8eVar.j, b8eVar.a, z, c8eVar.m, iArr3, iArr4, k6eVar, p0eVar, fceVar, gtdVar, u3eVar);
    }

    @Override // r8e
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override // r8e
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = qde.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((h3e) l).a = false;
                    qde.d(v, obj, l);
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
        ((swd) obj).zzjp.d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    @Override // r8e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, rod rodVar) {
        int i3;
        int i4;
        zbe zbeVar;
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
        i5e i5eVar = this;
        byte[] bArr2 = bArr;
        int i6 = i2;
        rod rodVar2 = rodVar;
        if (!i5eVar.g) {
            j(obj, bArr, i, i6, 0, rodVar);
            return;
        }
        int i7 = i;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = bArr2[i7];
            if (i9 < 0) {
                i8 = hef.c(i9, bArr2, i8, rodVar2);
                i9 = rodVar2.a;
            }
            int i10 = i9;
            int i11 = i8;
            int i12 = i10 >>> 3;
            int i13 = i10 & 7;
            int w = i5eVar.w(i12);
            if (w >= 0) {
                int i14 = i5eVar.a[w + 1];
                int i15 = (267386880 & i14) >>> 20;
                long j2 = 1048575 & i14;
                Unsafe unsafe3 = o;
                if (i15 <= 17) {
                    switch (i15) {
                        case 0:
                            if (i13 != 1) {
                                break;
                            } else {
                                qde.d.m(obj, j2, Double.longBitsToDouble(hef.h(i11, bArr2)));
                                i7 = i11 + 8;
                                break;
                            }
                        case 1:
                            if (i13 != 5) {
                                break;
                            } else {
                                qde.d.n(obj, j2, Float.intBitsToFloat(hef.f(i11, bArr2)));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = hef.e(bArr2, i11, rodVar2);
                                j = rodVar2.b;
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
                                i5 = hef.d(bArr2, i11, rodVar2);
                                unsafe.putInt(obj3, j2, rodVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i13 != 1) {
                                break;
                            } else {
                                unsafe3.putLong(obj, j2, hef.h(i11, bArr2));
                                i5 = i11 + 8;
                                i7 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 != 5) {
                                break;
                            } else {
                                unsafe3.putInt(obj, j2, hef.f(i11, bArr2));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = hef.e(bArr2, i11, rodVar2);
                                qde.d.o(obj, j2, rodVar2.b != 0);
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
                                    i5 = hef.d(bArr2, i11, rodVar2);
                                    int i16 = rodVar2.a;
                                    if (i16 == 0) {
                                        rodVar2.c = "";
                                    } else {
                                        rodVar2.c = new String(bArr2, i5, i16, bxd.a);
                                        i5 += i16;
                                    }
                                } else {
                                    i5 = hef.g(bArr2, i11, rodVar2);
                                }
                                a = rodVar2.c;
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
                                i5 = m(i5eVar.s(w), bArr2, i11, i6, rodVar2);
                                Object object = unsafe2.getObject(obj4, j2);
                                Object obj5 = rodVar2.c;
                                if (object == null) {
                                    unsafe2.putObject(obj4, j2, obj5);
                                    i7 = i5;
                                    break;
                                } else {
                                    a = bxd.a(object, obj5);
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
                                i5 = hef.i(bArr2, i11, rodVar2);
                                a = rodVar2.c;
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
                                i5 = hef.d(bArr2, i11, rodVar2);
                                unsafe.putInt(obj3, j2, rodVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 15:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = hef.d(bArr2, i11, rodVar2);
                                int i17 = rodVar2.a;
                                unsafe3.putInt(obj, j2, (i17 >>> 1) ^ (-(i17 & 1)));
                                i7 = i5;
                                break;
                            }
                        case 16:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = hef.e(bArr2, i11, rodVar2);
                                long j3 = rodVar2.b;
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
                        h = i5eVar.i(obj, bArr, i11, i2, i10, i12, i13, w, i14, i15, j2, rodVar);
                        if (h != i11) {
                            bArr2 = bArr;
                            i6 = i2;
                            rodVar2 = rodVar;
                            i7 = h;
                        } else {
                            i4 = h;
                            swd swdVar = (swd) obj;
                            zbeVar = swdVar.zzjp;
                            if (zbeVar == zbe.e) {
                                zbeVar = zbe.b();
                                swdVar.zzjp = zbeVar;
                            }
                            bArr2 = bArr;
                            rodVar2 = rodVar;
                            i7 = hef.b(i10, bArr, i4, i2, zbeVar, rodVar);
                            i6 = i2;
                            i5eVar = this;
                        }
                    } else {
                        i3 = i11;
                        if (i15 != 50) {
                            h = i5eVar.h(obj, bArr, i3, i2, i10, i12, i13, i14, i15, j2, w, rodVar);
                            if (h == i3) {
                                i4 = h;
                                swd swdVar2 = (swd) obj;
                                zbeVar = swdVar2.zzjp;
                                if (zbeVar == zbe.e) {
                                }
                                bArr2 = bArr;
                                rodVar2 = rodVar;
                                i7 = hef.b(i10, bArr, i4, i2, zbeVar, rodVar);
                                i6 = i2;
                                i5eVar = this;
                            } else {
                                i5eVar = this;
                                bArr2 = bArr;
                                i6 = i2;
                                rodVar2 = rodVar;
                                i7 = h;
                            }
                        } else if (i13 == 2) {
                            i5eVar.o(j2, obj, w);
                            throw null;
                        }
                    }
                } else if (i13 == 2) {
                    jyd jydVar = (jyd) unsafe3.getObject(obj, j2);
                    if (!((cod) jydVar).a) {
                        int size = jydVar.size();
                        jydVar = jydVar.f(size == 0 ? 10 : size << 1);
                        unsafe3.putObject(obj, j2, jydVar);
                    }
                    i7 = k(i5eVar.s(w), i10, bArr2, i11, i6, jydVar, rodVar2);
                    bArr2 = bArr;
                    i6 = i2;
                    rodVar2 = rodVar;
                } else {
                    i10 = i10;
                }
                i4 = i3;
                swd swdVar22 = (swd) obj;
                zbeVar = swdVar22.zzjp;
                if (zbeVar == zbe.e) {
                }
                bArr2 = bArr;
                rodVar2 = rodVar;
                i7 = hef.b(i10, bArr, i4, i2, zbeVar, rodVar);
                i6 = i2;
                i5eVar = this;
            }
            i3 = i11;
            i4 = i3;
            swd swdVar222 = (swd) obj;
            zbeVar = swdVar222.zzjp;
            if (zbeVar == zbe.e) {
            }
            bArr2 = bArr;
            rodVar2 = rodVar;
            i7 = hef.b(i10, bArr, i4, i2, zbeVar, rodVar);
            i6 = i2;
            i5eVar = this;
        }
        if (i7 != i6) {
            throw syd.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // r8e
    public final void d(swd swdVar, swd swdVar2) {
        swd swdVar3;
        long k;
        Unsafe unsafe;
        int i;
        swdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                swd swdVar4 = swdVar;
                if (this.g) {
                    return;
                }
                c9e.a(this.m, swdVar4, swdVar2);
                return;
            }
            int v = v(i2);
            long j = v & 1048575;
            int i3 = iArr[i2];
            switch ((v & 267386880) >>> 20) {
                case 0:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    } else {
                        sic sicVar = qde.d;
                        sicVar.m(swdVar3, j, sicVar.A(swdVar2, j));
                        x(swdVar3, i2);
                        break;
                    }
                case 1:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    } else {
                        sic sicVar2 = qde.d;
                        sicVar2.n(swdVar3, j, sicVar2.z(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    }
                case 2:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    k = qde.k(j, swdVar2);
                    unsafe = qde.d.a;
                    unsafe.putLong(swdVar3, j, k);
                    x(swdVar3, i2);
                    break;
                case 3:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    k = qde.k(j, swdVar2);
                    unsafe = qde.d.a;
                    unsafe.putLong(swdVar3, j, k);
                    x(swdVar3, i2);
                    break;
                case 4:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    qde.c(j, swdVar3, qde.j(j, swdVar2));
                    x(swdVar3, i2);
                    break;
                case 5:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    k = qde.k(j, swdVar2);
                    unsafe = qde.d.a;
                    unsafe.putLong(swdVar3, j, k);
                    x(swdVar3, i2);
                    break;
                case 6:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    qde.c(j, swdVar3, qde.j(j, swdVar2));
                    x(swdVar3, i2);
                    break;
                case 7:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    } else {
                        sic sicVar3 = qde.d;
                        sicVar3.o(swdVar3, j, sicVar3.y(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    }
                case 8:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    qde.d(j, swdVar3, qde.l(j, swdVar2));
                    x(swdVar3, i2);
                    break;
                case 9:
                    swdVar3 = swdVar;
                    p(swdVar3, swdVar2, i2);
                    break;
                case 10:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    qde.d(j, swdVar3, qde.l(j, swdVar2));
                    x(swdVar3, i2);
                    break;
                case 11:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    qde.c(j, swdVar3, qde.j(j, swdVar2));
                    x(swdVar3, i2);
                    break;
                case 12:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    qde.c(j, swdVar3, qde.j(j, swdVar2));
                    x(swdVar3, i2);
                    break;
                case 13:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    qde.c(j, swdVar3, qde.j(j, swdVar2));
                    x(swdVar3, i2);
                    break;
                case 14:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    k = qde.k(j, swdVar2);
                    unsafe = qde.d.a;
                    unsafe.putLong(swdVar3, j, k);
                    x(swdVar3, i2);
                    break;
                case 15:
                    swdVar3 = swdVar;
                    if (!r(i2, swdVar2)) {
                        break;
                    }
                    qde.c(j, swdVar3, qde.j(j, swdVar2));
                    x(swdVar3, i2);
                    break;
                case 16:
                    if (r(i2, swdVar2)) {
                        k = qde.k(j, swdVar2);
                        unsafe = qde.d.a;
                        swdVar3 = swdVar;
                        unsafe.putLong(swdVar3, j, k);
                        x(swdVar3, i2);
                        break;
                    }
                    swdVar3 = swdVar;
                    break;
                case 17:
                    p(swdVar, swdVar2, i2);
                    swdVar3 = swdVar;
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
                    this.l.b(swdVar, swdVar2, j);
                    swdVar3 = swdVar;
                    break;
                case 50:
                    Class cls = c9e.a;
                    Object l = qde.l(j, swdVar);
                    Object l2 = qde.l(j, swdVar2);
                    this.n.getClass();
                    qde.d(j, swdVar, u3e.a(l, l2));
                    swdVar3 = swdVar;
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
                    if (q(i3, i2, swdVar2)) {
                        qde.d(j, swdVar, qde.l(j, swdVar2));
                        i = iArr[i2 + 2];
                        qde.c(i & 1048575, swdVar, i3);
                    }
                    swdVar3 = swdVar;
                    break;
                case dv7.w0 /* 60 */:
                case dv7.E0 /* 68 */:
                    y(swdVar, swdVar2, i2);
                    swdVar3 = swdVar;
                    break;
                case dv7.x0 /* 61 */:
                case dv7.y0 /* 62 */:
                case dv7.z0 /* 63 */:
                case 64:
                case 65:
                case dv7.C0 /* 66 */:
                case dv7.D0 /* 67 */:
                    if (q(i3, i2, swdVar2)) {
                        qde.d(j, swdVar, qde.l(j, swdVar2));
                        i = iArr[i2 + 2];
                        qde.c(i & 1048575, swdVar, i3);
                    }
                    swdVar3 = swdVar;
                    break;
                default:
                    swdVar3 = swdVar;
                    break;
            }
            i2 += 4;
            swdVar = swdVar3;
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
    @Override // r8e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(swd swdVar) {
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
                    doubleToLongBits = Double.doubleToLongBits(qde.d.A(swdVar, j));
                    floatToIntBits = bxd.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 1:
                    i = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(qde.d.z(j, swdVar));
                    i3 = floatToIntBits + i;
                    break;
                case 2:
                case 3:
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = qde.k(j, swdVar);
                    floatToIntBits = bxd.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 4:
                case 6:
                    i = i3 * 53;
                    floatToIntBits = qde.j(j, swdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean y = qde.d.y(j, swdVar);
                    Charset charset = bxd.a;
                    break;
                case 8:
                    i = i3 * 53;
                    floatToIntBits = ((String) qde.l(j, swdVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 9:
                    l = qde.l(j, swdVar);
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
                case 50:
                    i = i3 * 53;
                    l2 = qde.l(j, swdVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i3 * 53;
                    floatToIntBits = qde.j(j, swdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 14:
                case 16:
                    i = i3 * 53;
                    k = qde.k(j, swdVar);
                    floatToIntBits = bxd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case 17:
                    l = qde.l(j, swdVar);
                    break;
                case dv7.n0 /* 51 */:
                    if (q(i5, i4, swdVar)) {
                        i = i3 * 53;
                        k = Double.doubleToLongBits(((Double) qde.l(j, swdVar)).doubleValue());
                        floatToIntBits = bxd.b(k);
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case dv7.o0 /* 52 */:
                    if (q(i5, i4, swdVar)) {
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) qde.l(j, swdVar)).floatValue());
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case dv7.p0 /* 53 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, swdVar);
                    floatToIntBits = bxd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case dv7.q0 /* 54 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, swdVar);
                    floatToIntBits = bxd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case dv7.r0 /* 55 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, swdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 56:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, swdVar);
                    floatToIntBits = bxd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case dv7.t0 /* 57 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, swdVar);
                    i3 = floatToIntBits + i;
                    break;
                case dv7.u0 /* 58 */:
                    if (q(i5, i4, swdVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) qde.l(j, swdVar)).booleanValue();
                        Charset charset2 = bxd.a;
                        break;
                    } else {
                        break;
                    }
                case dv7.v0 /* 59 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = ((String) qde.l(j, swdVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case dv7.w0 /* 60 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    l2 = qde.l(j, swdVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case dv7.x0 /* 61 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    l2 = qde.l(j, swdVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case dv7.y0 /* 62 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, swdVar);
                    i3 = floatToIntBits + i;
                    break;
                case dv7.z0 /* 63 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, swdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 64:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, swdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 65:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, swdVar);
                    floatToIntBits = bxd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case dv7.C0 /* 66 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, swdVar);
                    i3 = floatToIntBits + i;
                    break;
                case dv7.D0 /* 67 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, swdVar);
                    floatToIntBits = bxd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case dv7.E0 /* 68 */:
                    if (!q(i5, i4, swdVar)) {
                        break;
                    }
                    l2 = qde.l(j, swdVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
            }
        }
        this.m.getClass();
        return swdVar.zzjp.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (c9e.c(qde.l(r7, r11), qde.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (qde.k(r7, r11) == qde.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (qde.j(r7, r11) == qde.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (qde.k(r7, r11) == qde.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (qde.j(r7, r11) == qde.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (qde.j(r7, r11) == qde.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        if (qde.j(r7, r11) == qde.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (c9e.c(qde.l(r7, r11), qde.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        if (c9e.c(qde.l(r7, r11), qde.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (c9e.c(qde.l(r7, r11), qde.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        if (r5.y(r7, r11) != r5.y(r7, r12)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
    
        if (qde.j(r7, r11) == qde.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        if (qde.k(r7, r11) == qde.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (qde.j(r7, r11) == qde.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016c, code lost:
    
        if (qde.k(r7, r11) == qde.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017f, code lost:
    
        if (qde.k(r7, r11) == qde.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        if (qde.j(r7, r11) == qde.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (qde.k(r7, r11) == qde.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (c9e.c(qde.l(r7, r11), qde.l(r7, r12)) != false) goto L104;
     */
    @Override // r8e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(swd swdVar, swd swdVar2) {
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
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (z(swdVar, swdVar2, i)) {
                            sic sicVar = qde.d;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (z(swdVar, swdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (z(swdVar, swdVar2, i)) {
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
                    case 50:
                        z = c9e.c(qde.l(j, swdVar), qde.l(j, swdVar2));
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
                        long j2 = iArr[i + 2] & 1048575;
                        if (qde.j(j2, swdVar) == qde.j(j2, swdVar2)) {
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
                if (swdVar.zzjp.equals(swdVar2.zzjp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // r8e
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
                    if ((z3 ? r(w, obj) : (i & i4) != 0 ? z : false) && !s(w).g(qde.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                } else {
                    if (i8 != 27) {
                        if (i8 == 60 || i8 == 68) {
                            if (q(i5, w, obj) && !s(w).g(qde.l(v & 1048575, obj))) {
                                return false;
                            }
                        } else if (i8 != 49) {
                            if (i8 == 50) {
                                Object l = qde.l(v & 1048575, obj);
                                this.n.getClass();
                                if (!((h3e) l).isEmpty()) {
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
                    List list = (List) qde.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        r8e s = s(w);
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, rod rodVar) {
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
            case dv7.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Double.valueOf(Double.longBitsToDouble(hef.h(i9, bArr)));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Float.valueOf(Float.intBitsToFloat(hef.f(i10, bArr)));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.p0 /* 53 */:
            case dv7.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                e = hef.e(bArr, i, rodVar);
                valueOf3 = Long.valueOf(rodVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.r0 /* 55 */:
            case dv7.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                e = hef.d(bArr, i, rodVar);
                valueOf3 = Integer.valueOf(rodVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Long.valueOf(hef.h(i9, bArr));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Integer.valueOf(hef.f(i10, bArr));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                e = hef.e(bArr, i, rodVar);
                valueOf3 = Boolean.valueOf(rodVar.b != 0);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                e = hef.d(bArr, i, rodVar);
                i11 = rodVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & TLObject.FLAG_29) != 0) {
                    if (!hee.a.b(bArr, e, e + i11)) {
                        throw new syd("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, bxd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, rodVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                valueOf3 = rodVar.c;
                if (object != null) {
                    valueOf3 = bxd.a(object, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                e = hef.d(bArr, i, rodVar);
                i11 = rodVar.a;
                if (i11 == 0) {
                    valueOf3 = brd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = brd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int d = hef.d(bArr, i, rodVar);
                int i12 = rodVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                e = hef.d(bArr, i, rodVar);
                int i13 = rodVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                e = hef.e(bArr, i, rodVar);
                long j3 = rodVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case dv7.E0 /* 68 */:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, rodVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj2 = rodVar.c;
                    if (object != null) {
                        obj2 = bxd.a(object, obj2);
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
    
        ffc.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0181, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        r5.add(brd.i(r9, r12, r11));
        r9 = r9 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9 >= r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r12 = hef.d(r11, r9, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 != r23.a) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r9 = hef.d(r11, r12, r23);
        r12 = r23.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        if (r12 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r5.add(brd.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r5.add(brd.c);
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
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, rod rodVar) {
        Unsafe unsafe = o;
        jyd jydVar = (jyd) unsafe.getObject(obj, j2);
        if (!((cod) jydVar).a) {
            int size = jydVar.size();
            jydVar = jydVar.f(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, jydVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 19:
            case 36:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 25:
            case 42:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int d = hef.d(bArr, i, rodVar);
                        int i8 = rodVar.a;
                        if (i8 != 0) {
                            String str = new String(bArr, d, i8, bxd.a);
                            jydVar.add(str);
                            d += i8;
                            while (d < i2) {
                                int d2 = hef.d(bArr, d, rodVar);
                                if (i3 != rodVar.a) {
                                    return d;
                                }
                                d = hef.d(bArr, d2, rodVar);
                                i8 = rodVar.a;
                                if (i8 != 0) {
                                    str = new String(bArr, d, i8, bxd.a);
                                    jydVar.add(str);
                                    d += i8;
                                    while (d < i2) {
                                    }
                                }
                            }
                            return d;
                        }
                        jydVar.add("");
                    } else {
                        int d3 = hef.d(bArr, i, rodVar);
                        int i9 = rodVar.a;
                        if (i9 != 0) {
                            int i10 = d3 + i9;
                            if (!hee.a.b(bArr, d3, i10)) {
                                throw new syd("Protocol message had invalid UTF-8.");
                            }
                            String str2 = new String(bArr, d3, i9, bxd.a);
                            jydVar.add(str2);
                            d3 = i10;
                            while (d3 < i2) {
                                int d4 = hef.d(bArr, d3, rodVar);
                                if (i3 != rodVar.a) {
                                    return d3;
                                }
                                d3 = hef.d(bArr, d4, rodVar);
                                int i11 = rodVar.a;
                                if (i11 != 0) {
                                    i10 = d3 + i11;
                                    if (!hee.a.b(bArr, d3, i10)) {
                                        throw new syd("Protocol message had invalid UTF-8.");
                                    }
                                    str2 = new String(bArr, d3, i11, bxd.a);
                                    jydVar.add(str2);
                                    d3 = i10;
                                    while (d3 < i2) {
                                    }
                                }
                            }
                            return d3;
                        }
                        jydVar.add("");
                    }
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return k(s(i6), i3, bArr, i, i2, jydVar, rodVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int d5 = hef.d(bArr, i, rodVar);
                    int i12 = rodVar.a;
                    break;
                }
                return i;
            case dv7.S /* 30 */:
            case 44:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 33:
            case 47:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 34:
            case 48:
                if (i5 != 2) {
                }
                ffc.d();
                return 0;
            case 49:
                if (i5 == 3) {
                    r8e s = s(i6);
                    int i13 = (i3 & (-8)) | 4;
                    int l = l(s, bArr, i, i2, i13, rodVar);
                    int i14 = i13;
                    rod rodVar2 = rodVar;
                    jydVar.add(rodVar2.c);
                    while (l < i2) {
                        int d6 = hef.d(bArr, l, rodVar2);
                        if (i3 != rodVar2.a) {
                            return l;
                        }
                        rod rodVar3 = rodVar2;
                        int i15 = i14;
                        l = l(s, bArr, d6, i2, i15, rodVar3);
                        jydVar.add(rodVar3.c);
                        i14 = i15;
                        rodVar2 = rodVar3;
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
    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, rod rodVar) {
        i5e i5eVar;
        Object obj2;
        int[] iArr;
        int i4;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        zbe zbeVar;
        int i10;
        int i11;
        int i12;
        byte[] bArr2;
        Unsafe unsafe2;
        int i13;
        rod rodVar2;
        Unsafe unsafe3;
        int i14;
        int g;
        byte[] bArr3;
        int i15;
        Object a;
        byte[] bArr4;
        int i16;
        rod rodVar3;
        int h;
        i5e i5eVar2 = this;
        Object obj3 = obj;
        byte[] bArr5 = bArr;
        int i17 = i2;
        rod rodVar4 = rodVar;
        int i18 = -1;
        int i19 = i;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            int[] iArr2 = i5eVar2.a;
            Unsafe unsafe4 = o;
            if (i19 < i17) {
                int i23 = i19 + 1;
                int i24 = bArr5[i19];
                if (i24 < 0) {
                    i23 = hef.c(i24, bArr5, i23, rodVar4);
                    i24 = rodVar4.a;
                }
                int i25 = i24;
                int i26 = i23;
                int i27 = i25 >>> 3;
                int i28 = i25 & 7;
                int w = i5eVar2.w(i27);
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
                                    qde.d.m(obj3, j, Double.longBitsToDouble(hef.h(i13, bArr)));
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
                                    rodVar4 = rodVar;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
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
                                        swd swdVar = (swd) obj2;
                                        zbeVar = swdVar.zzjp;
                                        if (zbeVar == zbe.e) {
                                            zbeVar = zbe.b();
                                            swdVar.zzjp = zbeVar;
                                        }
                                        int i35 = i21;
                                        int b = hef.b(i35, bArr, i9, i2, zbeVar, rodVar);
                                        i21 = i35;
                                        bArr5 = bArr;
                                        i17 = i2;
                                        i5eVar2 = i5eVar;
                                        i18 = i4;
                                        i19 = b;
                                        obj3 = obj2;
                                        rodVar4 = rodVar;
                                        break;
                                    }
                                }
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i13 = i26;
                                rodVar2 = rodVar;
                                if (i28 == 5) {
                                    qde.d.n(obj3, j, Float.intBitsToFloat(hef.f(i13, bArr2)));
                                    i19 = i13 + 4;
                                    int i36 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36;
                                    i17 = i2;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar2 = (swd) obj2;
                                    zbeVar = swdVar2.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i352 = i21;
                                    int b2 = hef.b(i352, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i352;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b2;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                rodVar2 = rodVar;
                                if (i28 == 0) {
                                    int e = hef.e(bArr, i13, rodVar2);
                                    unsafe3.putLong(obj3, j, rodVar2.b);
                                    int i37 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i37;
                                    i17 = i2;
                                    i19 = e;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar22 = (swd) obj2;
                                    zbeVar = swdVar22.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i3522 = i21;
                                    int b22 = hef.b(i3522, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i3522;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b22;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                rodVar2 = rodVar;
                                if (i28 == 0) {
                                    int d = hef.d(bArr, i13, rodVar2);
                                    unsafe3.putInt(obj3, j, rodVar2.a);
                                    int i38 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i38;
                                    i17 = i2;
                                    i19 = d;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar222 = (swd) obj2;
                                    zbeVar = swdVar222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i35222 = i21;
                                    int b222 = hef.b(i35222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i35222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                rodVar2 = rodVar;
                                if (i28 == i10) {
                                    unsafe2.putLong(obj3, j, hef.h(i14, bArr2));
                                    i19 = i14 + 8;
                                    int i362 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362;
                                    i17 = i2;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar2222 = (swd) obj2;
                                    zbeVar = swdVar2222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i352222 = i21;
                                    int b2222 = hef.b(i352222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i352222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b2222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                rodVar2 = rodVar;
                                if (i28 == 5) {
                                    unsafe2.putInt(obj3, j, hef.f(i14, bArr2));
                                    i19 = i14 + 4;
                                    int i3622 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i3622;
                                    i17 = i2;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar22222 = (swd) obj2;
                                    zbeVar = swdVar22222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i3522222 = i21;
                                    int b22222 = hef.b(i3522222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i3522222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b22222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                rodVar2 = rodVar;
                                if (i28 == 0) {
                                    i19 = hef.e(bArr2, i14, rodVar2);
                                    qde.d.o(obj3, j, rodVar2.b != 0 ? i10 : 0);
                                    int i36222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36222;
                                    i17 = i2;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar222222 = (swd) obj2;
                                    zbeVar = swdVar222222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i35222222 = i21;
                                    int b222222 = hef.b(i35222222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i35222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b222222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                rodVar2 = rodVar;
                                if (i28 == 2) {
                                    if ((i29 & TLObject.FLAG_29) == 0) {
                                        g = hef.d(bArr2, i14, rodVar2);
                                        int i39 = rodVar2.a;
                                        if (i39 == 0) {
                                            rodVar2.c = "";
                                        } else {
                                            rodVar2.c = new String(bArr2, g, i39, bxd.a);
                                            g += i39;
                                        }
                                    } else {
                                        g = hef.g(bArr2, i14, rodVar2);
                                    }
                                    i19 = g;
                                    unsafe2.putObject(obj3, j, rodVar2.c);
                                    int i362222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362222;
                                    i17 = i2;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar2222222 = (swd) obj2;
                                    zbeVar = swdVar2222222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i352222222 = i21;
                                    int b2222222 = hef.b(i352222222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i352222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b2222222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                rodVar2 = rodVar;
                                if (i28 != 2) {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar22222222 = (swd) obj2;
                                    zbeVar = swdVar22222222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i3522222222 = i21;
                                    int b22222222 = hef.b(i3522222222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i3522222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b22222222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                } else {
                                    i19 = m(i5eVar2.s(w), bArr3, i14, i15, rodVar2);
                                    if ((i11 & i32) != 0) {
                                        a = bxd.a(unsafe2.getObject(obj3, j), rodVar2.c);
                                        unsafe2.putObject(obj3, j, a);
                                        int i40 = i12;
                                        i22 = i11 | i32;
                                        bArr5 = bArr3;
                                        i20 = i40;
                                        i17 = i15;
                                        rodVar4 = rodVar2;
                                        i18 = i4;
                                        i21 = i25;
                                        break;
                                    }
                                    a = rodVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i402 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i402;
                                    i17 = i15;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                }
                                break;
                            case 10:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                rodVar2 = rodVar;
                                if (i28 == 2) {
                                    i19 = hef.i(bArr3, i14, rodVar2);
                                    a = rodVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i4022 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i4022;
                                    i17 = i15;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar222222222 = (swd) obj2;
                                    zbeVar = swdVar222222222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i35222222222 = i21;
                                    int b222222222 = hef.b(i35222222222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i35222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b222222222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 12:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                rodVar2 = rodVar;
                                if (i28 == 0) {
                                    i19 = hef.d(bArr3, i14, rodVar2);
                                    int i41 = rodVar2.a;
                                    i5eVar2.u(w);
                                    unsafe2.putInt(obj3, j, i41);
                                    int i40222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i40222;
                                    i17 = i15;
                                    rodVar4 = rodVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar2222222222 = (swd) obj2;
                                    zbeVar = swdVar2222222222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i352222222222 = i21;
                                    int b2222222222 = hef.b(i352222222222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i352222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b2222222222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i14 = i26;
                                i16 = i2;
                                rodVar3 = rodVar;
                                unsafe2 = unsafe4;
                                if (i28 == 0) {
                                    i19 = hef.d(bArr4, i14, rodVar3);
                                    int i42 = rodVar3.a;
                                    unsafe2.putInt(obj3, j, (i42 >>> 1) ^ (-(i42 & 1)));
                                    int i43 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i43;
                                    i17 = i16;
                                    rodVar4 = rodVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar22222222222 = (swd) obj2;
                                    zbeVar = swdVar22222222222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i3522222222222 = i21;
                                    int b22222222222 = hef.b(i3522222222222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i3522222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b22222222222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 16:
                                i16 = i2;
                                rodVar3 = rodVar;
                                if (i28 == 0) {
                                    int e2 = hef.e(bArr, i26, rodVar3);
                                    long j2 = rodVar3.b;
                                    unsafe4.putLong(obj3, j, (j2 >>> i10) ^ (-(j2 & 1)));
                                    int i44 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i44;
                                    i19 = e2;
                                    i17 = i16;
                                    rodVar4 = rodVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar222222222222 = (swd) obj2;
                                    zbeVar = swdVar222222222222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i35222222222222 = i21;
                                    int b222222222222 = hef.b(i35222222222222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i35222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b222222222222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    i19 = l(i5eVar2.s(w), bArr, i26, i2, (i27 << 3) | 4, rodVar);
                                    i16 = i2;
                                    rodVar3 = rodVar;
                                    bArr4 = bArr;
                                    unsafe4.putObject(obj3, j, (i11 & i32) == 0 ? rodVar3.c : bxd.a(unsafe4.getObject(obj3, j), rodVar3.c));
                                    int i432 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i432;
                                    i17 = i16;
                                    rodVar4 = rodVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    i5eVar = i5eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    swd swdVar2222222222222 = (swd) obj2;
                                    zbeVar = swdVar2222222222222.zzjp;
                                    if (zbeVar == zbe.e) {
                                    }
                                    int i352222222222222 = i21;
                                    int b2222222222222 = hef.b(i352222222222222, bArr, i9, i2, zbeVar, rodVar);
                                    i21 = i352222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    i5eVar2 = i5eVar;
                                    i18 = i4;
                                    i19 = b2222222222222;
                                    obj3 = obj2;
                                    rodVar4 = rodVar;
                                    break;
                                }
                                break;
                            default:
                                i13 = i26;
                                obj2 = obj3;
                                unsafe2 = unsafe4;
                                i5 = i3;
                                i5eVar = i5eVar2;
                                unsafe = unsafe2;
                                i20 = i12;
                                i9 = i13;
                                i21 = i25;
                                i22 = i11;
                                if (i21 != i5) {
                                }
                                swd swdVar22222222222222 = (swd) obj2;
                                zbeVar = swdVar22222222222222.zzjp;
                                if (zbeVar == zbe.e) {
                                }
                                int i3522222222222222 = i21;
                                int b22222222222222 = hef.b(i3522222222222222, bArr, i9, i2, zbeVar, rodVar);
                                i21 = i3522222222222222;
                                bArr5 = bArr;
                                i17 = i2;
                                i5eVar2 = i5eVar;
                                i18 = i4;
                                i19 = b22222222222222;
                                obj3 = obj2;
                                rodVar4 = rodVar;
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
                                h = i5eVar2.i(obj2, bArr, i8, i2, i21, i27, i28, w, i29, i30, j, rodVar);
                                obj3 = obj2;
                                if (h == i8) {
                                    i20 = i45;
                                    i5eVar = i5eVar2;
                                    obj2 = obj3;
                                } else {
                                    bArr5 = bArr;
                                    i20 = i45;
                                    i17 = i2;
                                    rodVar4 = rodVar;
                                    i19 = h;
                                    i18 = -1;
                                    i22 = i7;
                                }
                            } else {
                                unsafe = unsafe4;
                                i6 = i20;
                                i7 = i22;
                                if (i30 != 50) {
                                    h = i5eVar2.h(obj2, bArr, i8, i2, i21, i27, i28, i29, i30, j, w, rodVar);
                                    i5eVar = i5eVar2;
                                    obj2 = obj2;
                                    if (h == i8) {
                                        i20 = i6;
                                    } else {
                                        bArr5 = bArr;
                                        i20 = i6;
                                        i17 = i2;
                                        i19 = h;
                                        i5eVar2 = i5eVar;
                                        obj3 = obj2;
                                        i18 = -1;
                                        i22 = i7;
                                        rodVar4 = rodVar;
                                    }
                                } else {
                                    if (i28 == 2) {
                                        i5eVar2.o(j, obj2, w);
                                        throw null;
                                    }
                                    i5eVar = i5eVar2;
                                    obj2 = obj2;
                                }
                            }
                            i9 = h;
                            i22 = i7;
                            i5 = i3;
                            if (i21 != i5) {
                            }
                            swd swdVar222222222222222 = (swd) obj2;
                            zbeVar = swdVar222222222222222.zzjp;
                            if (zbeVar == zbe.e) {
                            }
                            int i35222222222222222 = i21;
                            int b222222222222222 = hef.b(i35222222222222222, bArr, i9, i2, zbeVar, rodVar);
                            i21 = i35222222222222222;
                            bArr5 = bArr;
                            i17 = i2;
                            i5eVar2 = i5eVar;
                            i18 = i4;
                            i19 = b222222222222222;
                            obj3 = obj2;
                            rodVar4 = rodVar;
                        } else if (i28 == 2) {
                            jyd jydVar = (jyd) unsafe4.getObject(obj2, j);
                            if (!((cod) jydVar).a) {
                                int size = jydVar.size();
                                jydVar = jydVar.f(size == 0 ? 10 : size << 1);
                                unsafe4.putObject(obj2, j, jydVar);
                            }
                            i21 = i25;
                            i17 = i2;
                            i19 = k(i5eVar2.s(w), i25, bArr, i8, i2, jydVar, rodVar);
                            obj3 = obj2;
                            i18 = -1;
                            bArr5 = bArr;
                            rodVar4 = rodVar;
                        } else {
                            i5eVar = i5eVar2;
                            unsafe = unsafe4;
                            i6 = i20;
                            i21 = i25;
                            i7 = i22;
                        }
                    }
                } else {
                    i5eVar = i5eVar2;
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
                swd swdVar2222222222222222 = (swd) obj2;
                zbeVar = swdVar2222222222222222.zzjp;
                if (zbeVar == zbe.e) {
                }
                int i352222222222222222 = i21;
                int b2222222222222222 = hef.b(i352222222222222222, bArr, i9, i2, zbeVar, rodVar);
                i21 = i352222222222222222;
                bArr5 = bArr;
                i17 = i2;
                i5eVar2 = i5eVar;
                i18 = i4;
                i19 = b2222222222222222;
                obj3 = obj2;
                rodVar4 = rodVar;
            } else {
                i5eVar = i5eVar2;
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
        int[] iArr3 = i5eVar.i;
        if (iArr3 != null) {
            for (int i46 : iArr3) {
                int i47 = iArr[i46];
                if (qde.l(i5eVar.v(i46) & 1048575, obj2) != null) {
                    i5eVar.u(i46);
                }
            }
        }
        if (i5 != 0 ? i19 > i17 || i21 != i5 : i19 != i17) {
            throw syd.b();
        }
        return i19;
    }

    public final void o(long j, Object obj, int i) {
        h3e h3eVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((h3e) object).a) {
            h3e h3eVar2 = h3e.b;
            if (h3eVar2.isEmpty()) {
                h3eVar = new h3e();
            } else {
                h3e h3eVar3 = new h3e(h3eVar2);
                h3eVar3.a = true;
                h3eVar = h3eVar3;
            }
            u3e.a(h3eVar, object);
            unsafe.putObject(obj, j, h3eVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(swd swdVar, swd swdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, swdVar2)) {
            Object l = qde.l(v, swdVar);
            Object l2 = qde.l(v, swdVar2);
            if (l != null && l2 != null) {
                l2 = bxd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            qde.d(v, swdVar, l2);
            x(swdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return qde.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
                    return qde.d.A(obj, j) != 0.0d;
                case 1:
                    if (qde.d.z(j, obj) != 0.0f) {
                    }
                    break;
                case 2:
                    if (qde.k(j, obj) != 0) {
                    }
                    break;
                case 3:
                    if (qde.k(j, obj) != 0) {
                    }
                    break;
                case 4:
                    if (qde.j(j, obj) != 0) {
                    }
                    break;
                case 5:
                    if (qde.k(j, obj) != 0) {
                    }
                    break;
                case 6:
                    if (qde.j(j, obj) != 0) {
                    }
                    break;
                case 7:
                    return qde.d.y(j, obj);
                case 8:
                    Object l = qde.l(j, obj);
                    if (!(l instanceof String)) {
                        if (l instanceof brd) {
                            if (!brd.c.equals(l)) {
                            }
                        }
                        mc8.i();
                        return false;
                    }
                    if (!((String) l).isEmpty()) {
                    }
                    break;
                case 9:
                    if (qde.l(j, obj) != null) {
                    }
                    break;
                case 10:
                    if (!brd.c.equals(qde.l(j, obj))) {
                    }
                    break;
                case 11:
                    if (qde.j(j, obj) != 0) {
                    }
                    break;
                case 12:
                    if (qde.j(j, obj) != 0) {
                    }
                    break;
                case 13:
                    if (qde.j(j, obj) != 0) {
                    }
                    break;
                case 14:
                    if (qde.k(j, obj) != 0) {
                    }
                    break;
                case 15:
                    if (qde.j(j, obj) != 0) {
                    }
                    break;
                case 16:
                    if (qde.k(j, obj) != 0) {
                    }
                    break;
                case 17:
                    if (qde.l(j, obj) != null) {
                    }
                    break;
                default:
                    mc8.i();
                    return false;
            }
        } else {
            if ((qde.j(r6 & 1048575, obj) & (1 << (this.a[i + 2] >>> 20))) != 0) {
            }
        }
    }

    public final r8e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        r8e r8eVar = (r8e) objArr[i2];
        if (r8eVar != null) {
            return r8eVar;
        }
        r8e a = p7e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final tne u(int i) {
        return (tne) this.b[((i / 4) << 1) + 1];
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

    public final void x(swd swdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        qde.c(j, swdVar, qde.j(j, swdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(swd swdVar, swd swdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, swdVar2)) {
            Object l = qde.l(j, swdVar);
            Object l2 = qde.l(j, swdVar2);
            if (l != null && l2 != null) {
                qde.d(j, swdVar, bxd.a(l, l2));
                i2 = iArr[i + 2];
            } else {
                if (l2 == null) {
                    return;
                }
                qde.d(j, swdVar, l2);
                i2 = iArr[i + 2];
            }
            qde.c(i2 & 1048575, swdVar, i3);
        }
    }

    public final boolean z(swd swdVar, swd swdVar2, int i) {
        return r(i, swdVar) == r(i, swdVar2);
    }
}

// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class r4h implements a8h {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final dwg f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final u5h k;
    public final zzg l;
    public final obh m;
    public final d3h n;

    static {
        Unsafe unsafe;
        Logger logger = zch.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new zgf((byte) 2));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public r4h(int[] iArr, Object[] objArr, int i, int i2, int i3, dwg dwgVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, u5h u5hVar, zzg zzgVar, obh obhVar, rsg rsgVar, d3h d3hVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = u5hVar;
        this.l = zzgVar;
        this.m = obhVar;
        this.f = dwgVar;
        this.n = d3hVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) zch.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) zch.l(j, obj)).longValue();
    }

    public static int k(a8h a8hVar, int i, byte[] bArr, int i2, int i3, txg txgVar, fog fogVar) {
        int m = m(a8hVar, bArr, i2, i3, fogVar);
        while (true) {
            txgVar.add(fogVar.c);
            if (m >= i3) {
                break;
            }
            int d = nii.d(bArr, m, fogVar);
            if (i != fogVar.a) {
                break;
            }
            m = m(a8hVar, bArr, d, i3, fogVar);
        }
        return m;
    }

    public static int l(a8h a8hVar, byte[] bArr, int i, int i2, int i3, fog fogVar) {
        r4h r4hVar = (r4h) a8hVar;
        Object a = r4hVar.a();
        int j = r4hVar.j(a, bArr, i, i2, i3, fogVar);
        r4hVar.b(a);
        fogVar.c = a;
        return j;
    }

    public static int m(a8h a8hVar, byte[] bArr, int i, int i2, fog fogVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = nii.c(i4, bArr, i3, fogVar);
            i4 = fogVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw cyg.a();
        }
        Object a = a8hVar.a();
        int i6 = i5 + i4;
        a8hVar.c(a, bArr, i5, i6, fogVar);
        a8hVar.b(a);
        fogVar.c = a;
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
    public static r4h n(k7h k7hVar, u5h u5hVar, zzg zzgVar, obh obhVar, rsg rsgVar, d3h d3hVar) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        xug xugVar;
        int i4;
        int i5;
        Field b;
        int i6;
        int i7;
        Object obj;
        int i8;
        Field b2;
        Field b3;
        if (!(k7hVar instanceof k7h)) {
            o7f.e();
            return null;
        }
        l7h l7hVar = k7hVar.b;
        int i9 = 1;
        boolean z = (l7hVar.d & 1) != 1;
        if (l7hVar.e == 0) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            int i10 = l7hVar.g;
            int i11 = l7hVar.h;
            i = l7hVar.k;
            i2 = i10;
            i3 = i11;
        }
        int[] iArr2 = new int[i << 2];
        Object[] objArr = new Object[i << 1];
        int i12 = l7hVar.i;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int i13 = l7hVar.l;
        int[] iArr4 = i13 > 0 ? new int[i13] : null;
        boolean a = l7hVar.a();
        Class cls = l7hVar.c;
        Object[] objArr2 = l7hVar.b;
        if (a) {
            int i14 = l7hVar.s;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= l7hVar.j || i15 >= ((i14 - i2) << 2)) {
                    int i18 = i9;
                    int i19 = l7hVar.u;
                    xug xugVar2 = xug.s;
                    if (i19 <= xugVar2.a) {
                        iArr = iArr2;
                        xugVar = xugVar2;
                        Field field = l7hVar.x;
                        chf chfVar = zch.d;
                        int objectFieldOffset = (int) chfVar.a.objectFieldOffset(field);
                        if ((l7hVar.d & 1) == i18 && l7hVar.u <= xug.d.a) {
                            int i20 = (l7hVar.w / 32) + (l7hVar.f << 1);
                            Object obj2 = objArr2[i20];
                            if (obj2 instanceof Field) {
                                b = (Field) obj2;
                            } else {
                                b = l7h.b(cls, (String) obj2);
                                objArr2[i20] = b;
                            }
                            i5 = (int) chfVar.a.objectFieldOffset(b);
                            i6 = l7hVar.w % 32;
                            i4 = objectFieldOffset;
                            iArr[i15] = l7hVar.s;
                            int i21 = i15 + 1;
                            int i22 = i5;
                            int i23 = l7hVar.t;
                            int i24 = i4;
                            int i25 = ((i23 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i23 & 256) == 0 ? TLObject.FLAG_28 : 0);
                            i7 = l7hVar.u;
                            iArr[i21] = i25 | (i7 << 20) | i24;
                            iArr[i15 + 2] = (i6 << 20) | i22;
                            obj = l7hVar.A;
                            if (obj == null) {
                                int i26 = (i15 / 4) << 1;
                                objArr[i26] = obj;
                                Object obj3 = l7hVar.y;
                                if (obj3 != null) {
                                    objArr[i26 + 1] = obj3;
                                } else {
                                    Object obj4 = l7hVar.z;
                                    if (obj4 != null) {
                                        objArr[i26 + 1] = obj4;
                                    }
                                }
                                i8 = 1;
                            } else {
                                Object obj5 = l7hVar.y;
                                if (obj5 != null) {
                                    i8 = 1;
                                    objArr[((i15 / 4) << 1) + 1] = obj5;
                                } else {
                                    i8 = 1;
                                    Object obj6 = l7hVar.z;
                                    if (obj6 != null) {
                                        objArr[((i15 / 4) << 1) + 1] = obj6;
                                    }
                                }
                            }
                            if (i7 != xugVar.ordinal()) {
                                iArr3[i16] = i15;
                                i16++;
                            } else if (i7 >= 18 && i7 <= 49) {
                                iArr4[i17] = iArr[i21] & 1048575;
                                i17++;
                            }
                            if (l7hVar.a()) {
                                break;
                            }
                            i14 = l7hVar.s;
                        } else {
                            i4 = objectFieldOffset;
                            i5 = 0;
                        }
                    } else {
                        int i27 = l7hVar.v << 1;
                        Object obj7 = objArr2[i27];
                        if (obj7 instanceof Field) {
                            b2 = (Field) obj7;
                        } else {
                            b2 = l7h.b(cls, (String) obj7);
                            objArr2[i27] = b2;
                        }
                        chf chfVar2 = zch.d;
                        iArr = iArr2;
                        xugVar = xugVar2;
                        int objectFieldOffset2 = (int) chfVar2.a.objectFieldOffset(b2);
                        int i28 = (l7hVar.v << 1) + 1;
                        Object obj8 = objArr2[i28];
                        if (obj8 instanceof Field) {
                            b3 = (Field) obj8;
                        } else {
                            b3 = l7h.b(cls, (String) obj8);
                            objArr2[i28] = b3;
                        }
                        i5 = (int) chfVar2.a.objectFieldOffset(b3);
                        i4 = objectFieldOffset2;
                    }
                    i6 = 0;
                    iArr[i15] = l7hVar.s;
                    int i212 = i15 + 1;
                    int i222 = i5;
                    int i232 = l7hVar.t;
                    int i242 = i4;
                    int i252 = ((i232 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i232 & 256) == 0 ? TLObject.FLAG_28 : 0);
                    i7 = l7hVar.u;
                    iArr[i212] = i252 | (i7 << 20) | i242;
                    iArr[i15 + 2] = (i6 << 20) | i222;
                    obj = l7hVar.A;
                    if (obj == null) {
                    }
                    if (i7 != xugVar.ordinal()) {
                    }
                    if (l7hVar.a()) {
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
        return new r4h(iArr, objArr, i2, i3, l7hVar.j, k7hVar.a, z, l7hVar.m, iArr3, iArr4, u5hVar, zzgVar, obhVar, rsgVar, d3hVar);
    }

    @Override // a8h
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override // a8h
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = zch.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((q2h) l).a = false;
                    zch.d(v, obj, l);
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
        ((dwg) obj).zzjp.d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    @Override // a8h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, fog fogVar) {
        int i3;
        int i4;
        ibh ibhVar;
        int f;
        long j;
        Object obj2;
        Unsafe unsafe;
        Object obj3;
        int i5;
        Unsafe unsafe2;
        Object obj4;
        Object a;
        int h;
        r4h r4hVar = this;
        byte[] bArr2 = bArr;
        int i6 = i2;
        fog fogVar2 = fogVar;
        if (!r4hVar.g) {
            j(obj, bArr, i, i6, 0, fogVar);
            return;
        }
        int i7 = i;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = bArr2[i7];
            if (i9 < 0) {
                i8 = nii.c(i9, bArr2, i8, fogVar2);
                i9 = fogVar2.a;
            }
            int i10 = i9;
            int i11 = i8;
            int i12 = i10 >>> 3;
            int i13 = i10 & 7;
            int w = r4hVar.w(i12);
            if (w >= 0) {
                int i14 = r4hVar.a[w + 1];
                int i15 = (267386880 & i14) >>> 20;
                long j2 = 1048575 & i14;
                Unsafe unsafe3 = o;
                if (i15 <= 17) {
                    switch (i15) {
                        case 0:
                            if (i13 != 1) {
                                break;
                            } else {
                                zch.d.m(obj, j2, Double.longBitsToDouble(nii.j(i11, bArr2)));
                                i7 = i11 + 8;
                                break;
                            }
                        case 1:
                            if (i13 != 5) {
                                break;
                            } else {
                                zch.d.n(obj, j2, Float.intBitsToFloat(nii.h(i11, bArr2)));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i13 != 0) {
                                break;
                            } else {
                                f = nii.f(bArr2, i11, fogVar2);
                                j = fogVar2.b;
                                obj2 = obj;
                                unsafe3 = unsafe3;
                                unsafe3.putLong(obj2, j2, j);
                                i7 = f;
                                break;
                            }
                        case 4:
                        case 11:
                            unsafe = unsafe3;
                            obj3 = obj;
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = nii.d(bArr2, i11, fogVar2);
                                unsafe.putInt(obj3, j2, fogVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i13 != 1) {
                                break;
                            } else {
                                unsafe3.putLong(obj, j2, nii.j(i11, bArr2));
                                i5 = i11 + 8;
                                i7 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 != 5) {
                                break;
                            } else {
                                unsafe3.putInt(obj, j2, nii.h(i11, bArr2));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = nii.f(bArr2, i11, fogVar2);
                                zch.d.o(obj, j2, fogVar2.b != 0);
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
                                    i5 = nii.d(bArr2, i11, fogVar2);
                                    int i16 = fogVar2.a;
                                    if (i16 == 0) {
                                        fogVar2.c = "";
                                    } else {
                                        fogVar2.c = new String(bArr2, i5, i16, mwg.a);
                                        i5 += i16;
                                    }
                                } else {
                                    i5 = nii.i(bArr2, i11, fogVar2);
                                }
                                a = fogVar2.c;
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
                                i5 = m(r4hVar.s(w), bArr2, i11, i6, fogVar2);
                                Object object = unsafe2.getObject(obj4, j2);
                                Object obj5 = fogVar2.c;
                                if (object == null) {
                                    unsafe2.putObject(obj4, j2, obj5);
                                    i7 = i5;
                                    break;
                                } else {
                                    a = mwg.a(object, obj5);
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
                                i5 = nii.k(bArr2, i11, fogVar2);
                                a = fogVar2.c;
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
                                i5 = nii.d(bArr2, i11, fogVar2);
                                unsafe.putInt(obj3, j2, fogVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 15:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = nii.d(bArr2, i11, fogVar2);
                                int i17 = fogVar2.a;
                                unsafe3.putInt(obj, j2, (i17 >>> 1) ^ (-(i17 & 1)));
                                i7 = i5;
                                break;
                            }
                        case 16:
                            if (i13 != 0) {
                                break;
                            } else {
                                f = nii.f(bArr2, i11, fogVar2);
                                long j3 = fogVar2.b;
                                j = (-(j3 & 1)) ^ (j3 >>> 1);
                                obj2 = obj;
                                unsafe3.putLong(obj2, j2, j);
                                i7 = f;
                                break;
                            }
                    }
                } else if (i15 != 27) {
                    i10 = i10;
                    if (i15 <= 49) {
                        h = r4hVar.i(obj, bArr, i11, i2, i10, i12, i13, w, i14, i15, j2, fogVar);
                        if (h != i11) {
                            bArr2 = bArr;
                            i6 = i2;
                            fogVar2 = fogVar;
                            i7 = h;
                        } else {
                            i4 = h;
                            dwg dwgVar = (dwg) obj;
                            ibhVar = dwgVar.zzjp;
                            if (ibhVar == ibh.e) {
                                ibhVar = ibh.b();
                                dwgVar.zzjp = ibhVar;
                            }
                            bArr2 = bArr;
                            fogVar2 = fogVar;
                            i7 = nii.b(i10, bArr, i4, i2, ibhVar, fogVar);
                            i6 = i2;
                            r4hVar = this;
                        }
                    } else {
                        i3 = i11;
                        if (i15 != 50) {
                            h = r4hVar.h(obj, bArr, i3, i2, i10, i12, i13, i14, i15, j2, w, fogVar);
                            if (h == i3) {
                                i4 = h;
                                dwg dwgVar2 = (dwg) obj;
                                ibhVar = dwgVar2.zzjp;
                                if (ibhVar == ibh.e) {
                                }
                                bArr2 = bArr;
                                fogVar2 = fogVar;
                                i7 = nii.b(i10, bArr, i4, i2, ibhVar, fogVar);
                                i6 = i2;
                                r4hVar = this;
                            } else {
                                r4hVar = this;
                                bArr2 = bArr;
                                i6 = i2;
                                fogVar2 = fogVar;
                                i7 = h;
                            }
                        } else if (i13 == 2) {
                            r4hVar.o(j2, obj, w);
                            throw null;
                        }
                    }
                } else if (i13 == 2) {
                    txg txgVar = (txg) unsafe3.getObject(obj, j2);
                    if (!((qng) txgVar).a) {
                        int size = txgVar.size();
                        txgVar = txgVar.i(size == 0 ? 10 : size << 1);
                        unsafe3.putObject(obj, j2, txgVar);
                    }
                    i7 = k(r4hVar.s(w), i10, bArr2, i11, i6, txgVar, fogVar2);
                    bArr2 = bArr;
                    i6 = i2;
                    fogVar2 = fogVar;
                } else {
                    i10 = i10;
                }
                i4 = i3;
                dwg dwgVar22 = (dwg) obj;
                ibhVar = dwgVar22.zzjp;
                if (ibhVar == ibh.e) {
                }
                bArr2 = bArr;
                fogVar2 = fogVar;
                i7 = nii.b(i10, bArr, i4, i2, ibhVar, fogVar);
                i6 = i2;
                r4hVar = this;
            }
            i3 = i11;
            i4 = i3;
            dwg dwgVar222 = (dwg) obj;
            ibhVar = dwgVar222.zzjp;
            if (ibhVar == ibh.e) {
            }
            bArr2 = bArr;
            fogVar2 = fogVar;
            i7 = nii.b(i10, bArr, i4, i2, ibhVar, fogVar);
            i6 = i2;
            r4hVar = this;
        }
        if (i7 != i6) {
            throw cyg.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // a8h
    public final void d(dwg dwgVar, dwg dwgVar2) {
        dwg dwgVar3;
        long k;
        Unsafe unsafe;
        int i;
        dwgVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                dwg dwgVar4 = dwgVar;
                if (this.g) {
                    return;
                }
                l8h.a(this.m, dwgVar4, dwgVar2);
                return;
            }
            int v = v(i2);
            long j = v & 1048575;
            int i3 = iArr[i2];
            switch ((v & 267386880) >>> 20) {
                case 0:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    } else {
                        chf chfVar = zch.d;
                        chfVar.m(dwgVar3, j, chfVar.A(dwgVar2, j));
                        x(dwgVar3, i2);
                        break;
                    }
                case 1:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    } else {
                        chf chfVar2 = zch.d;
                        chfVar2.n(dwgVar3, j, chfVar2.z(j, dwgVar2));
                        x(dwgVar3, i2);
                        break;
                    }
                case 2:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    k = zch.k(j, dwgVar2);
                    unsafe = zch.d.a;
                    unsafe.putLong(dwgVar3, j, k);
                    x(dwgVar3, i2);
                    break;
                case 3:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    k = zch.k(j, dwgVar2);
                    unsafe = zch.d.a;
                    unsafe.putLong(dwgVar3, j, k);
                    x(dwgVar3, i2);
                    break;
                case 4:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    zch.c(j, dwgVar3, zch.j(j, dwgVar2));
                    x(dwgVar3, i2);
                    break;
                case 5:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    k = zch.k(j, dwgVar2);
                    unsafe = zch.d.a;
                    unsafe.putLong(dwgVar3, j, k);
                    x(dwgVar3, i2);
                    break;
                case 6:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    zch.c(j, dwgVar3, zch.j(j, dwgVar2));
                    x(dwgVar3, i2);
                    break;
                case 7:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    } else {
                        chf chfVar3 = zch.d;
                        chfVar3.o(dwgVar3, j, chfVar3.y(j, dwgVar2));
                        x(dwgVar3, i2);
                        break;
                    }
                case 8:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    zch.d(j, dwgVar3, zch.l(j, dwgVar2));
                    x(dwgVar3, i2);
                    break;
                case 9:
                    dwgVar3 = dwgVar;
                    p(dwgVar3, dwgVar2, i2);
                    break;
                case 10:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    zch.d(j, dwgVar3, zch.l(j, dwgVar2));
                    x(dwgVar3, i2);
                    break;
                case 11:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    zch.c(j, dwgVar3, zch.j(j, dwgVar2));
                    x(dwgVar3, i2);
                    break;
                case 12:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    zch.c(j, dwgVar3, zch.j(j, dwgVar2));
                    x(dwgVar3, i2);
                    break;
                case 13:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    zch.c(j, dwgVar3, zch.j(j, dwgVar2));
                    x(dwgVar3, i2);
                    break;
                case 14:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    k = zch.k(j, dwgVar2);
                    unsafe = zch.d.a;
                    unsafe.putLong(dwgVar3, j, k);
                    x(dwgVar3, i2);
                    break;
                case 15:
                    dwgVar3 = dwgVar;
                    if (!r(i2, dwgVar2)) {
                        break;
                    }
                    zch.c(j, dwgVar3, zch.j(j, dwgVar2));
                    x(dwgVar3, i2);
                    break;
                case 16:
                    if (r(i2, dwgVar2)) {
                        k = zch.k(j, dwgVar2);
                        unsafe = zch.d.a;
                        dwgVar3 = dwgVar;
                        unsafe.putLong(dwgVar3, j, k);
                        x(dwgVar3, i2);
                        break;
                    }
                    dwgVar3 = dwgVar;
                    break;
                case 17:
                    p(dwgVar, dwgVar2, i2);
                    dwgVar3 = dwgVar;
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
                case jq7.S /* 30 */:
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
                    this.l.b(dwgVar, dwgVar2, j);
                    dwgVar3 = dwgVar;
                    break;
                case 50:
                    Class cls = l8h.a;
                    Object l = zch.l(j, dwgVar);
                    Object l2 = zch.l(j, dwgVar2);
                    this.n.getClass();
                    zch.d(j, dwgVar, d3h.a(l, l2));
                    dwgVar3 = dwgVar;
                    break;
                case jq7.n0 /* 51 */:
                case jq7.o0 /* 52 */:
                case jq7.p0 /* 53 */:
                case jq7.q0 /* 54 */:
                case jq7.r0 /* 55 */:
                case 56:
                case jq7.t0 /* 57 */:
                case jq7.u0 /* 58 */:
                case jq7.v0 /* 59 */:
                    if (q(i3, i2, dwgVar2)) {
                        zch.d(j, dwgVar, zch.l(j, dwgVar2));
                        i = iArr[i2 + 2];
                        zch.c(i & 1048575, dwgVar, i3);
                    }
                    dwgVar3 = dwgVar;
                    break;
                case jq7.w0 /* 60 */:
                case jq7.E0 /* 68 */:
                    y(dwgVar, dwgVar2, i2);
                    dwgVar3 = dwgVar;
                    break;
                case jq7.x0 /* 61 */:
                case jq7.y0 /* 62 */:
                case jq7.z0 /* 63 */:
                case 64:
                case 65:
                case jq7.C0 /* 66 */:
                case jq7.D0 /* 67 */:
                    if (q(i3, i2, dwgVar2)) {
                        zch.d(j, dwgVar, zch.l(j, dwgVar2));
                        i = iArr[i2 + 2];
                        zch.c(i & 1048575, dwgVar, i3);
                    }
                    dwgVar3 = dwgVar;
                    break;
                default:
                    dwgVar3 = dwgVar;
                    break;
            }
            i2 += 4;
            dwgVar = dwgVar3;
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
    @Override // a8h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(dwg dwgVar) {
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
                    doubleToLongBits = Double.doubleToLongBits(zch.d.A(dwgVar, j));
                    floatToIntBits = mwg.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 1:
                    i = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(zch.d.z(j, dwgVar));
                    i3 = floatToIntBits + i;
                    break;
                case 2:
                case 3:
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = zch.k(j, dwgVar);
                    floatToIntBits = mwg.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 4:
                case 6:
                    i = i3 * 53;
                    floatToIntBits = zch.j(j, dwgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean y = zch.d.y(j, dwgVar);
                    Charset charset = mwg.a;
                    break;
                case 8:
                    i = i3 * 53;
                    floatToIntBits = ((String) zch.l(j, dwgVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 9:
                    l = zch.l(j, dwgVar);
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
                case jq7.S /* 30 */:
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
                    l2 = zch.l(j, dwgVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i3 * 53;
                    floatToIntBits = zch.j(j, dwgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 14:
                case 16:
                    i = i3 * 53;
                    k = zch.k(j, dwgVar);
                    floatToIntBits = mwg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case 17:
                    l = zch.l(j, dwgVar);
                    break;
                case jq7.n0 /* 51 */:
                    if (q(i5, i4, dwgVar)) {
                        i = i3 * 53;
                        k = Double.doubleToLongBits(((Double) zch.l(j, dwgVar)).doubleValue());
                        floatToIntBits = mwg.b(k);
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case jq7.o0 /* 52 */:
                    if (q(i5, i4, dwgVar)) {
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) zch.l(j, dwgVar)).floatValue());
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case jq7.p0 /* 53 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, dwgVar);
                    floatToIntBits = mwg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case jq7.q0 /* 54 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, dwgVar);
                    floatToIntBits = mwg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case jq7.r0 /* 55 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, dwgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 56:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, dwgVar);
                    floatToIntBits = mwg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case jq7.t0 /* 57 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, dwgVar);
                    i3 = floatToIntBits + i;
                    break;
                case jq7.u0 /* 58 */:
                    if (q(i5, i4, dwgVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) zch.l(j, dwgVar)).booleanValue();
                        Charset charset2 = mwg.a;
                        break;
                    } else {
                        break;
                    }
                case jq7.v0 /* 59 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = ((String) zch.l(j, dwgVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case jq7.w0 /* 60 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    l2 = zch.l(j, dwgVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case jq7.x0 /* 61 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    l2 = zch.l(j, dwgVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case jq7.y0 /* 62 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, dwgVar);
                    i3 = floatToIntBits + i;
                    break;
                case jq7.z0 /* 63 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, dwgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 64:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, dwgVar);
                    i3 = floatToIntBits + i;
                    break;
                case 65:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, dwgVar);
                    floatToIntBits = mwg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case jq7.C0 /* 66 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, dwgVar);
                    i3 = floatToIntBits + i;
                    break;
                case jq7.D0 /* 67 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, dwgVar);
                    floatToIntBits = mwg.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case jq7.E0 /* 68 */:
                    if (!q(i5, i4, dwgVar)) {
                        break;
                    }
                    l2 = zch.l(j, dwgVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
            }
        }
        this.m.getClass();
        return dwgVar.zzjp.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (l8h.c(zch.l(r7, r11), zch.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (zch.k(r7, r11) == zch.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (zch.j(r7, r11) == zch.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (zch.k(r7, r11) == zch.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (zch.j(r7, r11) == zch.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (zch.j(r7, r11) == zch.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        if (zch.j(r7, r11) == zch.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (l8h.c(zch.l(r7, r11), zch.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        if (l8h.c(zch.l(r7, r11), zch.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (l8h.c(zch.l(r7, r11), zch.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        if (r5.y(r7, r11) != r5.y(r7, r12)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
    
        if (zch.j(r7, r11) == zch.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        if (zch.k(r7, r11) == zch.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (zch.j(r7, r11) == zch.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016c, code lost:
    
        if (zch.k(r7, r11) == zch.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017f, code lost:
    
        if (zch.k(r7, r11) == zch.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        if (zch.j(r7, r11) == zch.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (zch.k(r7, r11) == zch.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (l8h.c(zch.l(r7, r11), zch.l(r7, r12)) != false) goto L104;
     */
    @Override // a8h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(dwg dwgVar, dwg dwgVar2) {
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
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (z(dwgVar, dwgVar2, i)) {
                            chf chfVar = zch.d;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (z(dwgVar, dwgVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (z(dwgVar, dwgVar2, i)) {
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
                    case jq7.S /* 30 */:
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
                        z = l8h.c(zch.l(j, dwgVar), zch.l(j, dwgVar2));
                        break;
                    case jq7.n0 /* 51 */:
                    case jq7.o0 /* 52 */:
                    case jq7.p0 /* 53 */:
                    case jq7.q0 /* 54 */:
                    case jq7.r0 /* 55 */:
                    case 56:
                    case jq7.t0 /* 57 */:
                    case jq7.u0 /* 58 */:
                    case jq7.v0 /* 59 */:
                    case jq7.w0 /* 60 */:
                    case jq7.x0 /* 61 */:
                    case jq7.y0 /* 62 */:
                    case jq7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case jq7.C0 /* 66 */:
                    case jq7.D0 /* 67 */:
                    case jq7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (zch.j(j2, dwgVar) == zch.j(j2, dwgVar2)) {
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
                if (dwgVar.zzjp.equals(dwgVar2.zzjp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // a8h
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
                    if ((z3 ? r(w, obj) : (i & i4) != 0 ? z : false) && !s(w).g(zch.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                } else {
                    if (i8 != 27) {
                        if (i8 == 60 || i8 == 68) {
                            if (q(i5, w, obj) && !s(w).g(zch.l(v & 1048575, obj))) {
                                return false;
                            }
                        } else if (i8 != 49) {
                            if (i8 == 50) {
                                Object l = zch.l(v & 1048575, obj);
                                this.n.getClass();
                                if (!((q2h) l).isEmpty()) {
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
                    List list = (List) zch.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        a8h s = s(w);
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, fog fogVar) {
        int i9;
        Object valueOf;
        int i10;
        Object valueOf2;
        int f;
        Object valueOf3;
        int i11;
        Object str;
        Object object;
        long j2 = this.a[i8 + 2] & 1048575;
        Unsafe unsafe = o;
        switch (i7) {
            case jq7.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Double.valueOf(Double.longBitsToDouble(nii.j(i9, bArr)));
                unsafe.putObject(obj, j, valueOf);
                f = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Float.valueOf(Float.intBitsToFloat(nii.h(i10, bArr)));
                unsafe.putObject(obj, j, valueOf2);
                f = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.p0 /* 53 */:
            case jq7.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                f = nii.f(bArr, i, fogVar);
                valueOf3 = Long.valueOf(fogVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.r0 /* 55 */:
            case jq7.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                f = nii.d(bArr, i, fogVar);
                valueOf3 = Integer.valueOf(fogVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return f;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Long.valueOf(nii.j(i9, bArr));
                unsafe.putObject(obj, j, valueOf);
                f = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Integer.valueOf(nii.h(i10, bArr));
                unsafe.putObject(obj, j, valueOf2);
                f = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                f = nii.f(bArr, i, fogVar);
                valueOf3 = Boolean.valueOf(fogVar.b != 0);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                f = nii.d(bArr, i, fogVar);
                i11 = fogVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return f;
                }
                if ((i6 & TLObject.FLAG_29) != 0) {
                    if (!qdh.a.b(bArr, f, f + i11)) {
                        throw new cyg("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, f, i11, mwg.a);
                unsafe.putObject(obj, j, str);
                f += i11;
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                f = m(s(i8), bArr, i, i2, fogVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                valueOf3 = fogVar.c;
                if (object != null) {
                    valueOf3 = mwg.a(object, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                f = nii.d(bArr, i, fogVar);
                i11 = fogVar.a;
                if (i11 == 0) {
                    valueOf3 = mqg.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return f;
                }
                str = mqg.g(f, i11, bArr);
                unsafe.putObject(obj, j, str);
                f += i11;
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int d = nii.d(bArr, i, fogVar);
                int i12 = fogVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                f = d;
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                f = nii.d(bArr, i, fogVar);
                int i13 = fogVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                f = nii.f(bArr, i, fogVar);
                long j3 = fogVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return f;
            case jq7.E0 /* 68 */:
                if (i5 == 3) {
                    f = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, fogVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj2 = fogVar.c;
                    if (object != null) {
                        obj2 = mwg.a(object, obj2);
                    }
                    unsafe.putObject(obj, j, obj2);
                    unsafe.putInt(obj, j2, i4);
                    return f;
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
    
        o7f.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0181, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        r5.add(mqg.g(r9, r12, r11));
        r9 = r9 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9 >= r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r12 = nii.d(r11, r9, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 != r23.a) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r9 = nii.d(r11, r12, r23);
        r12 = r23.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        if (r12 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r5.add(mqg.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r5.add(mqg.c);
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
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, fog fogVar) {
        Unsafe unsafe = o;
        txg txgVar = (txg) unsafe.getObject(obj, j2);
        if (!((qng) txgVar).a) {
            int size = txgVar.size();
            txgVar = txgVar.i(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, txgVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 19:
            case 36:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 25:
            case 42:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int d = nii.d(bArr, i, fogVar);
                        int i8 = fogVar.a;
                        if (i8 != 0) {
                            String str = new String(bArr, d, i8, mwg.a);
                            txgVar.add(str);
                            d += i8;
                            while (d < i2) {
                                int d2 = nii.d(bArr, d, fogVar);
                                if (i3 != fogVar.a) {
                                    return d;
                                }
                                d = nii.d(bArr, d2, fogVar);
                                i8 = fogVar.a;
                                if (i8 != 0) {
                                    str = new String(bArr, d, i8, mwg.a);
                                    txgVar.add(str);
                                    d += i8;
                                    while (d < i2) {
                                    }
                                }
                            }
                            return d;
                        }
                        txgVar.add("");
                    } else {
                        int d3 = nii.d(bArr, i, fogVar);
                        int i9 = fogVar.a;
                        if (i9 != 0) {
                            int i10 = d3 + i9;
                            if (!qdh.a.b(bArr, d3, i10)) {
                                throw new cyg("Protocol message had invalid UTF-8.");
                            }
                            String str2 = new String(bArr, d3, i9, mwg.a);
                            txgVar.add(str2);
                            d3 = i10;
                            while (d3 < i2) {
                                int d4 = nii.d(bArr, d3, fogVar);
                                if (i3 != fogVar.a) {
                                    return d3;
                                }
                                d3 = nii.d(bArr, d4, fogVar);
                                int i11 = fogVar.a;
                                if (i11 != 0) {
                                    i10 = d3 + i11;
                                    if (!qdh.a.b(bArr, d3, i10)) {
                                        throw new cyg("Protocol message had invalid UTF-8.");
                                    }
                                    str2 = new String(bArr, d3, i11, mwg.a);
                                    txgVar.add(str2);
                                    d3 = i10;
                                    while (d3 < i2) {
                                    }
                                }
                            }
                            return d3;
                        }
                        txgVar.add("");
                    }
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return k(s(i6), i3, bArr, i, i2, txgVar, fogVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int d5 = nii.d(bArr, i, fogVar);
                    int i12 = fogVar.a;
                    break;
                }
                return i;
            case jq7.S /* 30 */:
            case 44:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 33:
            case 47:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 34:
            case 48:
                if (i5 != 2) {
                }
                o7f.e();
                return 0;
            case 49:
                if (i5 == 3) {
                    a8h s = s(i6);
                    int i13 = (i3 & (-8)) | 4;
                    int l = l(s, bArr, i, i2, i13, fogVar);
                    int i14 = i13;
                    fog fogVar2 = fogVar;
                    txgVar.add(fogVar2.c);
                    while (l < i2) {
                        int d6 = nii.d(bArr, l, fogVar2);
                        if (i3 != fogVar2.a) {
                            return l;
                        }
                        fog fogVar3 = fogVar2;
                        int i15 = i14;
                        l = l(s, bArr, d6, i2, i15, fogVar3);
                        txgVar.add(fogVar3.c);
                        i14 = i15;
                        fogVar2 = fogVar3;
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
    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, fog fogVar) {
        r4h r4hVar;
        Object obj2;
        int[] iArr;
        int i4;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ibh ibhVar;
        int i10;
        int i11;
        int i12;
        byte[] bArr2;
        Unsafe unsafe2;
        int i13;
        fog fogVar2;
        Unsafe unsafe3;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object a;
        byte[] bArr4;
        int i17;
        fog fogVar3;
        int h;
        r4h r4hVar2 = this;
        Object obj3 = obj;
        byte[] bArr5 = bArr;
        int i18 = i2;
        fog fogVar4 = fogVar;
        int i19 = -1;
        int i20 = i;
        int i21 = -1;
        int i22 = 0;
        int i23 = 0;
        while (true) {
            int[] iArr2 = r4hVar2.a;
            Unsafe unsafe4 = o;
            if (i20 < i18) {
                int i24 = i20 + 1;
                int i25 = bArr5[i20];
                if (i25 < 0) {
                    i24 = nii.c(i25, bArr5, i24, fogVar4);
                    i25 = fogVar4.a;
                }
                int i26 = i25;
                int i27 = i24;
                int i28 = i26 >>> 3;
                int i29 = i26 & 7;
                int w = r4hVar2.w(i28);
                if (w != i19) {
                    int i30 = iArr2[w + 1];
                    int i31 = (i30 & 267386880) >>> 20;
                    long j = i30 & 1048575;
                    if (i31 <= 17) {
                        int i32 = iArr2[w + 2];
                        int i33 = 1 << (i32 >>> 20);
                        int i34 = i32 & 1048575;
                        if (i34 != i21) {
                            i4 = -1;
                            i10 = 1;
                            iArr = iArr2;
                            if (i21 != -1) {
                                unsafe4.putInt(obj3, i21, i23);
                            }
                            i11 = unsafe4.getInt(obj3, i34);
                            i12 = i34;
                        } else {
                            i10 = 1;
                            iArr = iArr2;
                            i4 = -1;
                            i11 = i23;
                            i12 = i21;
                        }
                        switch (i31) {
                            case 0:
                                unsafe2 = unsafe4;
                                i13 = i27;
                                if (i29 == i10) {
                                    zch.d.m(obj3, j, Double.longBitsToDouble(nii.j(i13, bArr)));
                                    Object obj4 = obj3;
                                    i20 = i13 + 8;
                                    int i35 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr;
                                    i21 = i35;
                                    i18 = i2;
                                    obj3 = obj4;
                                    i19 = i4;
                                    i22 = i26;
                                    fogVar4 = fogVar;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5 && i5 != 0) {
                                        i18 = i2;
                                        i20 = i9;
                                        break;
                                    } else {
                                        dwg dwgVar = (dwg) obj2;
                                        ibhVar = dwgVar.zzjp;
                                        if (ibhVar == ibh.e) {
                                            ibhVar = ibh.b();
                                            dwgVar.zzjp = ibhVar;
                                        }
                                        int i36 = i22;
                                        int b = nii.b(i36, bArr, i9, i2, ibhVar, fogVar);
                                        i22 = i36;
                                        bArr5 = bArr;
                                        i18 = i2;
                                        r4hVar2 = r4hVar;
                                        i19 = i4;
                                        i20 = b;
                                        obj3 = obj2;
                                        fogVar4 = fogVar;
                                        break;
                                    }
                                }
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i13 = i27;
                                fogVar2 = fogVar;
                                if (i29 == 5) {
                                    zch.d.n(obj3, j, Float.intBitsToFloat(nii.h(i13, bArr2)));
                                    i20 = i13 + 4;
                                    int i37 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr2;
                                    i21 = i37;
                                    i18 = i2;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar2 = (dwg) obj2;
                                    ibhVar = dwgVar2.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i362 = i22;
                                    int b2 = nii.b(i362, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i362;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b2;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe4;
                                i13 = i27;
                                fogVar2 = fogVar;
                                if (i29 == 0) {
                                    int f = nii.f(bArr, i13, fogVar2);
                                    unsafe3.putLong(obj3, j, fogVar2.b);
                                    int i38 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr;
                                    i21 = i38;
                                    i18 = i2;
                                    i20 = f;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar22 = (dwg) obj2;
                                    ibhVar = dwgVar22.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i3622 = i22;
                                    int b22 = nii.b(i3622, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i3622;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b22;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe4;
                                i13 = i27;
                                fogVar2 = fogVar;
                                if (i29 == 0) {
                                    int d = nii.d(bArr, i13, fogVar2);
                                    unsafe3.putInt(obj3, j, fogVar2.a);
                                    int i39 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr;
                                    i21 = i39;
                                    i18 = i2;
                                    i20 = d;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar222 = (dwg) obj2;
                                    ibhVar = dwgVar222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i36222 = i22;
                                    int b222 = nii.b(i36222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i36222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i27;
                                unsafe2 = unsafe4;
                                fogVar2 = fogVar;
                                if (i29 == i10) {
                                    unsafe2.putLong(obj3, j, nii.j(i14, bArr2));
                                    i20 = i14 + 8;
                                    int i372 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr2;
                                    i21 = i372;
                                    i18 = i2;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar2222 = (dwg) obj2;
                                    ibhVar = dwgVar2222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i362222 = i22;
                                    int b2222 = nii.b(i362222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i362222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b2222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i14 = i27;
                                unsafe2 = unsafe4;
                                fogVar2 = fogVar;
                                if (i29 == 5) {
                                    unsafe2.putInt(obj3, j, nii.h(i14, bArr2));
                                    i20 = i14 + 4;
                                    int i3722 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr2;
                                    i21 = i3722;
                                    i18 = i2;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar22222 = (dwg) obj2;
                                    ibhVar = dwgVar22222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i3622222 = i22;
                                    int b22222 = nii.b(i3622222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i3622222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b22222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i14 = i27;
                                unsafe2 = unsafe4;
                                fogVar2 = fogVar;
                                if (i29 == 0) {
                                    i20 = nii.f(bArr2, i14, fogVar2);
                                    zch.d.o(obj3, j, fogVar2.b != 0 ? i10 : 0);
                                    int i37222 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr2;
                                    i21 = i37222;
                                    i18 = i2;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar222222 = (dwg) obj2;
                                    ibhVar = dwgVar222222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i36222222 = i22;
                                    int b222222 = nii.b(i36222222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i36222222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b222222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i14 = i27;
                                unsafe2 = unsafe4;
                                fogVar2 = fogVar;
                                if (i29 == 2) {
                                    if ((i30 & TLObject.FLAG_29) == 0) {
                                        i15 = nii.d(bArr2, i14, fogVar2);
                                        int i40 = fogVar2.a;
                                        if (i40 == 0) {
                                            fogVar2.c = "";
                                        } else {
                                            fogVar2.c = new String(bArr2, i15, i40, mwg.a);
                                            i15 += i40;
                                        }
                                    } else {
                                        i15 = nii.i(bArr2, i14, fogVar2);
                                    }
                                    i20 = i15;
                                    unsafe2.putObject(obj3, j, fogVar2.c);
                                    int i372222 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr2;
                                    i21 = i372222;
                                    i18 = i2;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar2222222 = (dwg) obj2;
                                    ibhVar = dwgVar2222222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i362222222 = i22;
                                    int b2222222 = nii.b(i362222222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i362222222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b2222222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i27;
                                i16 = i2;
                                unsafe2 = unsafe4;
                                fogVar2 = fogVar;
                                if (i29 != 2) {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar22222222 = (dwg) obj2;
                                    ibhVar = dwgVar22222222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i3622222222 = i22;
                                    int b22222222 = nii.b(i3622222222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i3622222222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b22222222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                } else {
                                    i20 = m(r4hVar2.s(w), bArr3, i14, i16, fogVar2);
                                    if ((i11 & i33) != 0) {
                                        a = mwg.a(unsafe2.getObject(obj3, j), fogVar2.c);
                                        unsafe2.putObject(obj3, j, a);
                                        int i41 = i12;
                                        i23 = i11 | i33;
                                        bArr5 = bArr3;
                                        i21 = i41;
                                        i18 = i16;
                                        fogVar4 = fogVar2;
                                        i19 = i4;
                                        i22 = i26;
                                        break;
                                    }
                                    a = fogVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i412 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr3;
                                    i21 = i412;
                                    i18 = i16;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                }
                                break;
                            case 10:
                                bArr3 = bArr;
                                i14 = i27;
                                i16 = i2;
                                unsafe2 = unsafe4;
                                fogVar2 = fogVar;
                                if (i29 == 2) {
                                    i20 = nii.k(bArr3, i14, fogVar2);
                                    a = fogVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i4122 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr3;
                                    i21 = i4122;
                                    i18 = i16;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar222222222 = (dwg) obj2;
                                    ibhVar = dwgVar222222222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i36222222222 = i22;
                                    int b222222222 = nii.b(i36222222222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i36222222222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b222222222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 12:
                                bArr3 = bArr;
                                i14 = i27;
                                i16 = i2;
                                unsafe2 = unsafe4;
                                fogVar2 = fogVar;
                                if (i29 == 0) {
                                    i20 = nii.d(bArr3, i14, fogVar2);
                                    int i42 = fogVar2.a;
                                    r4hVar2.u(w);
                                    unsafe2.putInt(obj3, j, i42);
                                    int i41222 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr3;
                                    i21 = i41222;
                                    i18 = i16;
                                    fogVar4 = fogVar2;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar2222222222 = (dwg) obj2;
                                    ibhVar = dwgVar2222222222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i362222222222 = i22;
                                    int b2222222222 = nii.b(i362222222222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i362222222222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b2222222222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i14 = i27;
                                i17 = i2;
                                fogVar3 = fogVar;
                                unsafe2 = unsafe4;
                                if (i29 == 0) {
                                    i20 = nii.d(bArr4, i14, fogVar3);
                                    int i43 = fogVar3.a;
                                    unsafe2.putInt(obj3, j, (i43 >>> 1) ^ (-(i43 & 1)));
                                    int i44 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr4;
                                    i21 = i44;
                                    i18 = i17;
                                    fogVar4 = fogVar3;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar22222222222 = (dwg) obj2;
                                    ibhVar = dwgVar22222222222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i3622222222222 = i22;
                                    int b22222222222 = nii.b(i3622222222222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i3622222222222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b22222222222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 16:
                                i17 = i2;
                                fogVar3 = fogVar;
                                if (i29 == 0) {
                                    int f2 = nii.f(bArr, i27, fogVar3);
                                    long j2 = fogVar3.b;
                                    unsafe4.putLong(obj3, j, (j2 >>> i10) ^ (-(j2 & 1)));
                                    int i45 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr;
                                    i21 = i45;
                                    i20 = f2;
                                    i18 = i17;
                                    fogVar4 = fogVar3;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i27;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar222222222222 = (dwg) obj2;
                                    ibhVar = dwgVar222222222222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i36222222222222 = i22;
                                    int b222222222222 = nii.b(i36222222222222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i36222222222222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b222222222222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i29 == 3) {
                                    i20 = l(r4hVar2.s(w), bArr, i27, i2, (i28 << 3) | 4, fogVar);
                                    i17 = i2;
                                    fogVar3 = fogVar;
                                    bArr4 = bArr;
                                    unsafe4.putObject(obj3, j, (i11 & i33) == 0 ? fogVar3.c : mwg.a(unsafe4.getObject(obj3, j), fogVar3.c));
                                    int i442 = i12;
                                    i23 = i11 | i33;
                                    bArr5 = bArr4;
                                    i21 = i442;
                                    i18 = i17;
                                    fogVar4 = fogVar3;
                                    i19 = i4;
                                    i22 = i26;
                                    break;
                                } else {
                                    i13 = i27;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    r4hVar = r4hVar2;
                                    unsafe = unsafe2;
                                    i21 = i12;
                                    i9 = i13;
                                    i22 = i26;
                                    i23 = i11;
                                    if (i22 != i5) {
                                    }
                                    dwg dwgVar2222222222222 = (dwg) obj2;
                                    ibhVar = dwgVar2222222222222.zzjp;
                                    if (ibhVar == ibh.e) {
                                    }
                                    int i362222222222222 = i22;
                                    int b2222222222222 = nii.b(i362222222222222, bArr, i9, i2, ibhVar, fogVar);
                                    i22 = i362222222222222;
                                    bArr5 = bArr;
                                    i18 = i2;
                                    r4hVar2 = r4hVar;
                                    i19 = i4;
                                    i20 = b2222222222222;
                                    obj3 = obj2;
                                    fogVar4 = fogVar;
                                    break;
                                }
                                break;
                            default:
                                i13 = i27;
                                obj2 = obj3;
                                unsafe2 = unsafe4;
                                i5 = i3;
                                r4hVar = r4hVar2;
                                unsafe = unsafe2;
                                i21 = i12;
                                i9 = i13;
                                i22 = i26;
                                i23 = i11;
                                if (i22 != i5) {
                                }
                                dwg dwgVar22222222222222 = (dwg) obj2;
                                ibhVar = dwgVar22222222222222.zzjp;
                                if (ibhVar == ibh.e) {
                                }
                                int i3622222222222222 = i22;
                                int b22222222222222 = nii.b(i3622222222222222, bArr, i9, i2, ibhVar, fogVar);
                                i22 = i3622222222222222;
                                bArr5 = bArr;
                                i18 = i2;
                                r4hVar2 = r4hVar;
                                i19 = i4;
                                i20 = b22222222222222;
                                obj3 = obj2;
                                fogVar4 = fogVar;
                                break;
                        }
                    } else {
                        obj2 = obj3;
                        i8 = i27;
                        iArr = iArr2;
                        i4 = -1;
                        if (i31 != 27) {
                            i22 = i26;
                            if (i31 <= 49) {
                                unsafe = unsafe4;
                                int i46 = i21;
                                i7 = i23;
                                h = r4hVar2.i(obj2, bArr, i8, i2, i22, i28, i29, w, i30, i31, j, fogVar);
                                obj3 = obj2;
                                if (h == i8) {
                                    i21 = i46;
                                    r4hVar = r4hVar2;
                                    obj2 = obj3;
                                } else {
                                    bArr5 = bArr;
                                    i21 = i46;
                                    i18 = i2;
                                    fogVar4 = fogVar;
                                    i20 = h;
                                    i19 = -1;
                                    i23 = i7;
                                }
                            } else {
                                unsafe = unsafe4;
                                i6 = i21;
                                i7 = i23;
                                if (i31 != 50) {
                                    h = r4hVar2.h(obj2, bArr, i8, i2, i22, i28, i29, i30, i31, j, w, fogVar);
                                    r4hVar = r4hVar2;
                                    obj2 = obj2;
                                    if (h == i8) {
                                        i21 = i6;
                                    } else {
                                        bArr5 = bArr;
                                        i21 = i6;
                                        i18 = i2;
                                        i20 = h;
                                        r4hVar2 = r4hVar;
                                        obj3 = obj2;
                                        i19 = -1;
                                        i23 = i7;
                                        fogVar4 = fogVar;
                                    }
                                } else {
                                    if (i29 == 2) {
                                        r4hVar2.o(j, obj2, w);
                                        throw null;
                                    }
                                    r4hVar = r4hVar2;
                                    obj2 = obj2;
                                }
                            }
                            i9 = h;
                            i23 = i7;
                            i5 = i3;
                            if (i22 != i5) {
                            }
                            dwg dwgVar222222222222222 = (dwg) obj2;
                            ibhVar = dwgVar222222222222222.zzjp;
                            if (ibhVar == ibh.e) {
                            }
                            int i36222222222222222 = i22;
                            int b222222222222222 = nii.b(i36222222222222222, bArr, i9, i2, ibhVar, fogVar);
                            i22 = i36222222222222222;
                            bArr5 = bArr;
                            i18 = i2;
                            r4hVar2 = r4hVar;
                            i19 = i4;
                            i20 = b222222222222222;
                            obj3 = obj2;
                            fogVar4 = fogVar;
                        } else if (i29 == 2) {
                            txg txgVar = (txg) unsafe4.getObject(obj2, j);
                            if (!((qng) txgVar).a) {
                                int size = txgVar.size();
                                txgVar = txgVar.i(size == 0 ? 10 : size << 1);
                                unsafe4.putObject(obj2, j, txgVar);
                            }
                            i22 = i26;
                            i18 = i2;
                            i20 = k(r4hVar2.s(w), i26, bArr, i8, i2, txgVar, fogVar);
                            obj3 = obj2;
                            i19 = -1;
                            bArr5 = bArr;
                            fogVar4 = fogVar;
                        } else {
                            r4hVar = r4hVar2;
                            unsafe = unsafe4;
                            i6 = i21;
                            i22 = i26;
                            i7 = i23;
                        }
                    }
                } else {
                    r4hVar = r4hVar2;
                    obj2 = obj3;
                    iArr = iArr2;
                    i6 = i21;
                    i4 = i19;
                    i7 = i23;
                    unsafe = unsafe4;
                    i22 = i26;
                    i8 = i27;
                }
                i21 = i6;
                i5 = i3;
                i9 = i8;
                i23 = i7;
                if (i22 != i5) {
                }
                dwg dwgVar2222222222222222 = (dwg) obj2;
                ibhVar = dwgVar2222222222222222.zzjp;
                if (ibhVar == ibh.e) {
                }
                int i362222222222222222 = i22;
                int b2222222222222222 = nii.b(i362222222222222222, bArr, i9, i2, ibhVar, fogVar);
                i22 = i362222222222222222;
                bArr5 = bArr;
                i18 = i2;
                r4hVar2 = r4hVar;
                i19 = i4;
                i20 = b2222222222222222;
                obj3 = obj2;
                fogVar4 = fogVar;
            } else {
                r4hVar = r4hVar2;
                obj2 = obj3;
                iArr = iArr2;
                i4 = i19;
                unsafe = unsafe4;
                i5 = i3;
            }
        }
        if (i21 != i4) {
            unsafe.putInt(obj2, i21, i23);
        }
        int[] iArr3 = r4hVar.i;
        if (iArr3 != null) {
            for (int i47 : iArr3) {
                int i48 = iArr[i47];
                if (zch.l(r4hVar.v(i47) & 1048575, obj2) != null) {
                    r4hVar.u(i47);
                }
            }
        }
        if (i5 != 0 ? i20 > i18 || i22 != i5 : i20 != i18) {
            throw cyg.b();
        }
        return i20;
    }

    public final void o(long j, Object obj, int i) {
        q2h q2hVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((q2h) object).a) {
            q2h q2hVar2 = q2h.b;
            if (q2hVar2.isEmpty()) {
                q2hVar = new q2h();
            } else {
                q2h q2hVar3 = new q2h(q2hVar2);
                q2hVar3.a = true;
                q2hVar = q2hVar3;
            }
            d3h.a(q2hVar, object);
            unsafe.putObject(obj, j, q2hVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(dwg dwgVar, dwg dwgVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, dwgVar2)) {
            Object l = zch.l(v, dwgVar);
            Object l2 = zch.l(v, dwgVar2);
            if (l != null && l2 != null) {
                l2 = mwg.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            zch.d(v, dwgVar, l2);
            x(dwgVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return zch.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
                    return zch.d.A(obj, j) != 0.0d;
                case 1:
                    if (zch.d.z(j, obj) != 0.0f) {
                    }
                    break;
                case 2:
                    if (zch.k(j, obj) != 0) {
                    }
                    break;
                case 3:
                    if (zch.k(j, obj) != 0) {
                    }
                    break;
                case 4:
                    if (zch.j(j, obj) != 0) {
                    }
                    break;
                case 5:
                    if (zch.k(j, obj) != 0) {
                    }
                    break;
                case 6:
                    if (zch.j(j, obj) != 0) {
                    }
                    break;
                case 7:
                    return zch.d.y(j, obj);
                case 8:
                    Object l = zch.l(j, obj);
                    if (!(l instanceof String)) {
                        if (l instanceof mqg) {
                            if (!mqg.c.equals(l)) {
                            }
                        }
                        r28.d();
                        return false;
                    }
                    if (!((String) l).isEmpty()) {
                    }
                    break;
                case 9:
                    if (zch.l(j, obj) != null) {
                    }
                    break;
                case 10:
                    if (!mqg.c.equals(zch.l(j, obj))) {
                    }
                    break;
                case 11:
                    if (zch.j(j, obj) != 0) {
                    }
                    break;
                case 12:
                    if (zch.j(j, obj) != 0) {
                    }
                    break;
                case 13:
                    if (zch.j(j, obj) != 0) {
                    }
                    break;
                case 14:
                    if (zch.k(j, obj) != 0) {
                    }
                    break;
                case 15:
                    if (zch.j(j, obj) != 0) {
                    }
                    break;
                case 16:
                    if (zch.k(j, obj) != 0) {
                    }
                    break;
                case 17:
                    if (zch.l(j, obj) != null) {
                    }
                    break;
                default:
                    r28.d();
                    return false;
            }
        } else {
            if ((zch.j(r6 & 1048575, obj) & (1 << (this.a[i + 2] >>> 20))) != 0) {
            }
        }
    }

    public final a8h s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        a8h a8hVar = (a8h) objArr[i2];
        if (a8hVar != null) {
            return a8hVar;
        }
        a8h a = y6h.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final bnh u(int i) {
        return (bnh) this.b[((i / 4) << 1) + 1];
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

    public final void x(dwg dwgVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        zch.c(j, dwgVar, zch.j(j, dwgVar) | (1 << (i2 >>> 20)));
    }

    public final void y(dwg dwgVar, dwg dwgVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, dwgVar2)) {
            Object l = zch.l(j, dwgVar);
            Object l2 = zch.l(j, dwgVar2);
            if (l != null && l2 != null) {
                zch.d(j, dwgVar, mwg.a(l, l2));
                i2 = iArr[i + 2];
            } else {
                if (l2 == null) {
                    return;
                }
                zch.d(j, dwgVar, l2);
                i2 = iArr[i + 2];
            }
            zch.c(i2 & 1048575, dwgVar, i3);
        }
    }

    public final boolean z(dwg dwgVar, dwg dwgVar2, int i) {
        return r(i, dwgVar) == r(i, dwgVar2);
    }
}

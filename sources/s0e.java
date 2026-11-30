// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class s0e implements b4e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final bsd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final u1e k;
    public final zvd l;
    public final p7e m;
    public final ezd n;

    static {
        Unsafe unsafe;
        Logger logger = b9e.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public s0e(int[] iArr, Object[] objArr, int i, int i2, int i3, bsd bsdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, u1e u1eVar, zvd zvdVar, p7e p7eVar, pod podVar, ezd ezdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = u1eVar;
        this.l = zvdVar;
        this.m = p7eVar;
        this.f = bsdVar;
        this.n = ezdVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) b9e.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) b9e.l(j, obj)).longValue();
    }

    public static int k(b4e b4eVar, int i, byte[] bArr, int i2, int i3, std stdVar, akd akdVar) {
        int m = m(b4eVar, bArr, i2, i3, akdVar);
        while (true) {
            stdVar.add(akdVar.c);
            if (m >= i3) {
                break;
            }
            int d = z8f.d(bArr, m, akdVar);
            if (i != akdVar.a) {
                break;
            }
            m = m(b4eVar, bArr, d, i3, akdVar);
        }
        return m;
    }

    public static int l(b4e b4eVar, byte[] bArr, int i, int i2, int i3, akd akdVar) {
        s0e s0eVar = (s0e) b4eVar;
        Object a = s0eVar.a();
        int j = s0eVar.j(a, bArr, i, i2, i3, akdVar);
        s0eVar.b(a);
        akdVar.c = a;
        return j;
    }

    public static int m(b4e b4eVar, byte[] bArr, int i, int i2, akd akdVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = z8f.c(i4, bArr, i3, akdVar);
            i4 = akdVar.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw bud.a();
        }
        Object a = b4eVar.a();
        int i6 = i5 + i4;
        b4eVar.c(a, bArr, i5, i6, akdVar);
        b4eVar.b(a);
        akdVar.c = a;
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
    public static s0e n(l3e l3eVar, u1e u1eVar, zvd zvdVar, p7e p7eVar, pod podVar, ezd ezdVar) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        vqd vqdVar;
        int i4;
        int i5;
        Field b;
        int i6;
        int i7;
        Object obj;
        int i8;
        Field b2;
        Field b3;
        if (!(l3eVar instanceof l3e)) {
            fhc.d();
            return null;
        }
        m3e m3eVar = l3eVar.b;
        int i9 = 1;
        boolean z = (m3eVar.d & 1) != 1;
        if (m3eVar.e == 0) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            int i10 = m3eVar.g;
            int i11 = m3eVar.h;
            i = m3eVar.k;
            i2 = i10;
            i3 = i11;
        }
        int[] iArr2 = new int[i << 2];
        Object[] objArr = new Object[i << 1];
        int i12 = m3eVar.i;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int i13 = m3eVar.l;
        int[] iArr4 = i13 > 0 ? new int[i13] : null;
        boolean a = m3eVar.a();
        Class cls = m3eVar.c;
        Object[] objArr2 = m3eVar.b;
        if (a) {
            int i14 = m3eVar.s;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i14 >= m3eVar.j || i15 >= ((i14 - i2) << 2)) {
                    int i18 = i9;
                    int i19 = m3eVar.u;
                    vqd vqdVar2 = vqd.s;
                    if (i19 <= vqdVar2.a) {
                        iArr = iArr2;
                        vqdVar = vqdVar2;
                        Field field = m3eVar.x;
                        aec aecVar = b9e.d;
                        int objectFieldOffset = (int) aecVar.a.objectFieldOffset(field);
                        if ((m3eVar.d & 1) == i18 && m3eVar.u <= vqd.d.a) {
                            int i20 = (m3eVar.w / 32) + (m3eVar.f << 1);
                            Object obj2 = objArr2[i20];
                            if (obj2 instanceof Field) {
                                b = (Field) obj2;
                            } else {
                                b = m3e.b(cls, (String) obj2);
                                objArr2[i20] = b;
                            }
                            i5 = (int) aecVar.a.objectFieldOffset(b);
                            i6 = m3eVar.w % 32;
                            i4 = objectFieldOffset;
                            iArr[i15] = m3eVar.s;
                            int i21 = i15 + 1;
                            int i22 = i5;
                            int i23 = m3eVar.t;
                            int i24 = i4;
                            int i25 = ((i23 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i23 & 256) == 0 ? TLObject.FLAG_28 : 0);
                            i7 = m3eVar.u;
                            iArr[i21] = i25 | (i7 << 20) | i24;
                            iArr[i15 + 2] = (i6 << 20) | i22;
                            obj = m3eVar.A;
                            if (obj == null) {
                                int i26 = (i15 / 4) << 1;
                                objArr[i26] = obj;
                                Object obj3 = m3eVar.y;
                                if (obj3 != null) {
                                    objArr[i26 + 1] = obj3;
                                } else {
                                    Object obj4 = m3eVar.z;
                                    if (obj4 != null) {
                                        objArr[i26 + 1] = obj4;
                                    }
                                }
                                i8 = 1;
                            } else {
                                Object obj5 = m3eVar.y;
                                if (obj5 != null) {
                                    i8 = 1;
                                    objArr[((i15 / 4) << 1) + 1] = obj5;
                                } else {
                                    i8 = 1;
                                    Object obj6 = m3eVar.z;
                                    if (obj6 != null) {
                                        objArr[((i15 / 4) << 1) + 1] = obj6;
                                    }
                                }
                            }
                            if (i7 != vqdVar.ordinal()) {
                                iArr3[i16] = i15;
                                i16++;
                            } else if (i7 >= 18 && i7 <= 49) {
                                iArr4[i17] = iArr[i21] & 1048575;
                                i17++;
                            }
                            if (m3eVar.a()) {
                                break;
                            }
                            i14 = m3eVar.s;
                        } else {
                            i4 = objectFieldOffset;
                            i5 = 0;
                        }
                    } else {
                        int i27 = m3eVar.v << 1;
                        Object obj7 = objArr2[i27];
                        if (obj7 instanceof Field) {
                            b2 = (Field) obj7;
                        } else {
                            b2 = m3e.b(cls, (String) obj7);
                            objArr2[i27] = b2;
                        }
                        aec aecVar2 = b9e.d;
                        iArr = iArr2;
                        vqdVar = vqdVar2;
                        int objectFieldOffset2 = (int) aecVar2.a.objectFieldOffset(b2);
                        int i28 = (m3eVar.v << 1) + 1;
                        Object obj8 = objArr2[i28];
                        if (obj8 instanceof Field) {
                            b3 = (Field) obj8;
                        } else {
                            b3 = m3e.b(cls, (String) obj8);
                            objArr2[i28] = b3;
                        }
                        i5 = (int) aecVar2.a.objectFieldOffset(b3);
                        i4 = objectFieldOffset2;
                    }
                    i6 = 0;
                    iArr[i15] = m3eVar.s;
                    int i212 = i15 + 1;
                    int i222 = i5;
                    int i232 = m3eVar.t;
                    int i242 = i4;
                    int i252 = ((i232 & 512) == 0 ? TLObject.FLAG_29 : 0) | ((i232 & 256) == 0 ? TLObject.FLAG_28 : 0);
                    i7 = m3eVar.u;
                    iArr[i212] = i252 | (i7 << 20) | i242;
                    iArr[i15 + 2] = (i6 << 20) | i222;
                    obj = m3eVar.A;
                    if (obj == null) {
                    }
                    if (i7 != vqdVar.ordinal()) {
                    }
                    if (m3eVar.a()) {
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
        return new s0e(iArr, objArr, i2, i3, m3eVar.j, l3eVar.a, z, m3eVar.m, iArr3, iArr4, u1eVar, zvdVar, p7eVar, podVar, ezdVar);
    }

    @Override // b4e
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override // b4e
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = b9e.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((ryd) l).a = false;
                    b9e.d(v, obj, l);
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
        ((bsd) obj).zzjp.d = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    @Override // b4e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, akd akdVar) {
        int i3;
        int i4;
        j7e j7eVar;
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
        s0e s0eVar = this;
        byte[] bArr2 = bArr;
        int i6 = i2;
        akd akdVar2 = akdVar;
        if (!s0eVar.g) {
            j(obj, bArr, i, i6, 0, akdVar);
            return;
        }
        int i7 = i;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = bArr2[i7];
            if (i9 < 0) {
                i8 = z8f.c(i9, bArr2, i8, akdVar2);
                i9 = akdVar2.a;
            }
            int i10 = i9;
            int i11 = i8;
            int i12 = i10 >>> 3;
            int i13 = i10 & 7;
            int w = s0eVar.w(i12);
            if (w >= 0) {
                int i14 = s0eVar.a[w + 1];
                int i15 = (267386880 & i14) >>> 20;
                long j2 = 1048575 & i14;
                Unsafe unsafe3 = o;
                if (i15 <= 17) {
                    switch (i15) {
                        case 0:
                            if (i13 != 1) {
                                break;
                            } else {
                                b9e.d.m(obj, j2, Double.longBitsToDouble(z8f.h(i11, bArr2)));
                                i7 = i11 + 8;
                                break;
                            }
                        case 1:
                            if (i13 != 5) {
                                break;
                            } else {
                                b9e.d.n(obj, j2, Float.intBitsToFloat(z8f.f(i11, bArr2)));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = z8f.e(bArr2, i11, akdVar2);
                                j = akdVar2.b;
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
                                i5 = z8f.d(bArr2, i11, akdVar2);
                                unsafe.putInt(obj3, j2, akdVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 5:
                        case 14:
                            if (i13 != 1) {
                                break;
                            } else {
                                unsafe3.putLong(obj, j2, z8f.h(i11, bArr2));
                                i5 = i11 + 8;
                                i7 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 != 5) {
                                break;
                            } else {
                                unsafe3.putInt(obj, j2, z8f.f(i11, bArr2));
                                i5 = i11 + 4;
                                i7 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = z8f.e(bArr2, i11, akdVar2);
                                b9e.d.o(obj, j2, akdVar2.b != 0);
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
                                    i5 = z8f.d(bArr2, i11, akdVar2);
                                    int i16 = akdVar2.a;
                                    if (i16 == 0) {
                                        akdVar2.c = "";
                                    } else {
                                        akdVar2.c = new String(bArr2, i5, i16, ksd.a);
                                        i5 += i16;
                                    }
                                } else {
                                    i5 = z8f.g(bArr2, i11, akdVar2);
                                }
                                a = akdVar2.c;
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
                                i5 = m(s0eVar.s(w), bArr2, i11, i6, akdVar2);
                                Object object = unsafe2.getObject(obj4, j2);
                                Object obj5 = akdVar2.c;
                                if (object == null) {
                                    unsafe2.putObject(obj4, j2, obj5);
                                    i7 = i5;
                                    break;
                                } else {
                                    a = ksd.a(object, obj5);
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
                                i5 = z8f.i(bArr2, i11, akdVar2);
                                a = akdVar2.c;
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
                                i5 = z8f.d(bArr2, i11, akdVar2);
                                unsafe.putInt(obj3, j2, akdVar2.a);
                                i7 = i5;
                                break;
                            }
                        case 15:
                            if (i13 != 0) {
                                break;
                            } else {
                                i5 = z8f.d(bArr2, i11, akdVar2);
                                int i17 = akdVar2.a;
                                unsafe3.putInt(obj, j2, (i17 >>> 1) ^ (-(i17 & 1)));
                                i7 = i5;
                                break;
                            }
                        case 16:
                            if (i13 != 0) {
                                break;
                            } else {
                                e = z8f.e(bArr2, i11, akdVar2);
                                long j3 = akdVar2.b;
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
                        h = s0eVar.i(obj, bArr, i11, i2, i10, i12, i13, w, i14, i15, j2, akdVar);
                        if (h != i11) {
                            bArr2 = bArr;
                            i6 = i2;
                            akdVar2 = akdVar;
                            i7 = h;
                        } else {
                            i4 = h;
                            bsd bsdVar = (bsd) obj;
                            j7eVar = bsdVar.zzjp;
                            if (j7eVar == j7e.e) {
                                j7eVar = j7e.b();
                                bsdVar.zzjp = j7eVar;
                            }
                            bArr2 = bArr;
                            akdVar2 = akdVar;
                            i7 = z8f.b(i10, bArr, i4, i2, j7eVar, akdVar);
                            i6 = i2;
                            s0eVar = this;
                        }
                    } else {
                        i3 = i11;
                        if (i15 != 50) {
                            h = s0eVar.h(obj, bArr, i3, i2, i10, i12, i13, i14, i15, j2, w, akdVar);
                            if (h == i3) {
                                i4 = h;
                                bsd bsdVar2 = (bsd) obj;
                                j7eVar = bsdVar2.zzjp;
                                if (j7eVar == j7e.e) {
                                }
                                bArr2 = bArr;
                                akdVar2 = akdVar;
                                i7 = z8f.b(i10, bArr, i4, i2, j7eVar, akdVar);
                                i6 = i2;
                                s0eVar = this;
                            } else {
                                s0eVar = this;
                                bArr2 = bArr;
                                i6 = i2;
                                akdVar2 = akdVar;
                                i7 = h;
                            }
                        } else if (i13 == 2) {
                            s0eVar.o(j2, obj, w);
                            throw null;
                        }
                    }
                } else if (i13 == 2) {
                    std stdVar = (std) unsafe3.getObject(obj, j2);
                    if (!((ljd) stdVar).a) {
                        int size = stdVar.size();
                        stdVar = stdVar.f(size == 0 ? 10 : size << 1);
                        unsafe3.putObject(obj, j2, stdVar);
                    }
                    i7 = k(s0eVar.s(w), i10, bArr2, i11, i6, stdVar, akdVar2);
                    bArr2 = bArr;
                    i6 = i2;
                    akdVar2 = akdVar;
                } else {
                    i10 = i10;
                }
                i4 = i3;
                bsd bsdVar22 = (bsd) obj;
                j7eVar = bsdVar22.zzjp;
                if (j7eVar == j7e.e) {
                }
                bArr2 = bArr;
                akdVar2 = akdVar;
                i7 = z8f.b(i10, bArr, i4, i2, j7eVar, akdVar);
                i6 = i2;
                s0eVar = this;
            }
            i3 = i11;
            i4 = i3;
            bsd bsdVar222 = (bsd) obj;
            j7eVar = bsdVar222.zzjp;
            if (j7eVar == j7e.e) {
            }
            bArr2 = bArr;
            akdVar2 = akdVar;
            i7 = z8f.b(i10, bArr, i4, i2, j7eVar, akdVar);
            i6 = i2;
            s0eVar = this;
        }
        if (i7 != i6) {
            throw bud.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // b4e
    public final void d(bsd bsdVar, bsd bsdVar2) {
        bsd bsdVar3;
        long k;
        Unsafe unsafe;
        int i;
        bsdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                bsd bsdVar4 = bsdVar;
                if (this.g) {
                    return;
                }
                m4e.a(this.m, bsdVar4, bsdVar2);
                return;
            }
            int v = v(i2);
            long j = v & 1048575;
            int i3 = iArr[i2];
            switch ((v & 267386880) >>> 20) {
                case 0:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    } else {
                        aec aecVar = b9e.d;
                        aecVar.m(bsdVar3, j, aecVar.A(bsdVar2, j));
                        x(bsdVar3, i2);
                        break;
                    }
                case 1:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    } else {
                        aec aecVar2 = b9e.d;
                        aecVar2.n(bsdVar3, j, aecVar2.z(j, bsdVar2));
                        x(bsdVar3, i2);
                        break;
                    }
                case 2:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    k = b9e.k(j, bsdVar2);
                    unsafe = b9e.d.a;
                    unsafe.putLong(bsdVar3, j, k);
                    x(bsdVar3, i2);
                    break;
                case 3:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    k = b9e.k(j, bsdVar2);
                    unsafe = b9e.d.a;
                    unsafe.putLong(bsdVar3, j, k);
                    x(bsdVar3, i2);
                    break;
                case 4:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    b9e.c(j, bsdVar3, b9e.j(j, bsdVar2));
                    x(bsdVar3, i2);
                    break;
                case 5:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    k = b9e.k(j, bsdVar2);
                    unsafe = b9e.d.a;
                    unsafe.putLong(bsdVar3, j, k);
                    x(bsdVar3, i2);
                    break;
                case 6:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    b9e.c(j, bsdVar3, b9e.j(j, bsdVar2));
                    x(bsdVar3, i2);
                    break;
                case 7:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    } else {
                        aec aecVar3 = b9e.d;
                        aecVar3.o(bsdVar3, j, aecVar3.y(j, bsdVar2));
                        x(bsdVar3, i2);
                        break;
                    }
                case 8:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    b9e.d(j, bsdVar3, b9e.l(j, bsdVar2));
                    x(bsdVar3, i2);
                    break;
                case 9:
                    bsdVar3 = bsdVar;
                    p(bsdVar3, bsdVar2, i2);
                    break;
                case 10:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    b9e.d(j, bsdVar3, b9e.l(j, bsdVar2));
                    x(bsdVar3, i2);
                    break;
                case 11:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    b9e.c(j, bsdVar3, b9e.j(j, bsdVar2));
                    x(bsdVar3, i2);
                    break;
                case 12:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    b9e.c(j, bsdVar3, b9e.j(j, bsdVar2));
                    x(bsdVar3, i2);
                    break;
                case 13:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    b9e.c(j, bsdVar3, b9e.j(j, bsdVar2));
                    x(bsdVar3, i2);
                    break;
                case 14:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    k = b9e.k(j, bsdVar2);
                    unsafe = b9e.d.a;
                    unsafe.putLong(bsdVar3, j, k);
                    x(bsdVar3, i2);
                    break;
                case 15:
                    bsdVar3 = bsdVar;
                    if (!r(i2, bsdVar2)) {
                        break;
                    }
                    b9e.c(j, bsdVar3, b9e.j(j, bsdVar2));
                    x(bsdVar3, i2);
                    break;
                case 16:
                    if (r(i2, bsdVar2)) {
                        k = b9e.k(j, bsdVar2);
                        unsafe = b9e.d.a;
                        bsdVar3 = bsdVar;
                        unsafe.putLong(bsdVar3, j, k);
                        x(bsdVar3, i2);
                        break;
                    }
                    bsdVar3 = bsdVar;
                    break;
                case 17:
                    p(bsdVar, bsdVar2, i2);
                    bsdVar3 = bsdVar;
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
                case lq7.S /* 30 */:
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
                    this.l.b(bsdVar, bsdVar2, j);
                    bsdVar3 = bsdVar;
                    break;
                case 50:
                    Class cls = m4e.a;
                    Object l = b9e.l(j, bsdVar);
                    Object l2 = b9e.l(j, bsdVar2);
                    this.n.getClass();
                    b9e.d(j, bsdVar, ezd.a(l, l2));
                    bsdVar3 = bsdVar;
                    break;
                case lq7.n0 /* 51 */:
                case lq7.o0 /* 52 */:
                case lq7.p0 /* 53 */:
                case lq7.q0 /* 54 */:
                case lq7.r0 /* 55 */:
                case 56:
                case lq7.t0 /* 57 */:
                case lq7.u0 /* 58 */:
                case lq7.v0 /* 59 */:
                    if (q(i3, i2, bsdVar2)) {
                        b9e.d(j, bsdVar, b9e.l(j, bsdVar2));
                        i = iArr[i2 + 2];
                        b9e.c(i & 1048575, bsdVar, i3);
                    }
                    bsdVar3 = bsdVar;
                    break;
                case lq7.w0 /* 60 */:
                case lq7.E0 /* 68 */:
                    y(bsdVar, bsdVar2, i2);
                    bsdVar3 = bsdVar;
                    break;
                case lq7.x0 /* 61 */:
                case lq7.y0 /* 62 */:
                case lq7.z0 /* 63 */:
                case 64:
                case 65:
                case lq7.C0 /* 66 */:
                case lq7.D0 /* 67 */:
                    if (q(i3, i2, bsdVar2)) {
                        b9e.d(j, bsdVar, b9e.l(j, bsdVar2));
                        i = iArr[i2 + 2];
                        b9e.c(i & 1048575, bsdVar, i3);
                    }
                    bsdVar3 = bsdVar;
                    break;
                default:
                    bsdVar3 = bsdVar;
                    break;
            }
            i2 += 4;
            bsdVar = bsdVar3;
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
    @Override // b4e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(bsd bsdVar) {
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
                    doubleToLongBits = Double.doubleToLongBits(b9e.d.A(bsdVar, j));
                    floatToIntBits = ksd.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 1:
                    i = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(b9e.d.z(j, bsdVar));
                    i3 = floatToIntBits + i;
                    break;
                case 2:
                case 3:
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = b9e.k(j, bsdVar);
                    floatToIntBits = ksd.b(doubleToLongBits);
                    i3 = floatToIntBits + i;
                    break;
                case 4:
                case 6:
                    i = i3 * 53;
                    floatToIntBits = b9e.j(j, bsdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean y = b9e.d.y(j, bsdVar);
                    Charset charset = ksd.a;
                    break;
                case 8:
                    i = i3 * 53;
                    floatToIntBits = ((String) b9e.l(j, bsdVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 9:
                    l = b9e.l(j, bsdVar);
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
                case lq7.S /* 30 */:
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
                    l2 = b9e.l(j, bsdVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i3 * 53;
                    floatToIntBits = b9e.j(j, bsdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 14:
                case 16:
                    i = i3 * 53;
                    k = b9e.k(j, bsdVar);
                    floatToIntBits = ksd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case 17:
                    l = b9e.l(j, bsdVar);
                    break;
                case lq7.n0 /* 51 */:
                    if (q(i5, i4, bsdVar)) {
                        i = i3 * 53;
                        k = Double.doubleToLongBits(((Double) b9e.l(j, bsdVar)).doubleValue());
                        floatToIntBits = ksd.b(k);
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case lq7.o0 /* 52 */:
                    if (q(i5, i4, bsdVar)) {
                        i = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) b9e.l(j, bsdVar)).floatValue());
                        i3 = floatToIntBits + i;
                        break;
                    } else {
                        break;
                    }
                case lq7.p0 /* 53 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, bsdVar);
                    floatToIntBits = ksd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case lq7.q0 /* 54 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, bsdVar);
                    floatToIntBits = ksd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case lq7.r0 /* 55 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, bsdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 56:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, bsdVar);
                    floatToIntBits = ksd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case lq7.t0 /* 57 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, bsdVar);
                    i3 = floatToIntBits + i;
                    break;
                case lq7.u0 /* 58 */:
                    if (q(i5, i4, bsdVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) b9e.l(j, bsdVar)).booleanValue();
                        Charset charset2 = ksd.a;
                        break;
                    } else {
                        break;
                    }
                case lq7.v0 /* 59 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = ((String) b9e.l(j, bsdVar)).hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case lq7.w0 /* 60 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    l2 = b9e.l(j, bsdVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case lq7.x0 /* 61 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    l2 = b9e.l(j, bsdVar);
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
                case lq7.y0 /* 62 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, bsdVar);
                    i3 = floatToIntBits + i;
                    break;
                case lq7.z0 /* 63 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, bsdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 64:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, bsdVar);
                    i3 = floatToIntBits + i;
                    break;
                case 65:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, bsdVar);
                    floatToIntBits = ksd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case lq7.C0 /* 66 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    floatToIntBits = A(j, bsdVar);
                    i3 = floatToIntBits + i;
                    break;
                case lq7.D0 /* 67 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    i = i3 * 53;
                    k = B(j, bsdVar);
                    floatToIntBits = ksd.b(k);
                    i3 = floatToIntBits + i;
                    break;
                case lq7.E0 /* 68 */:
                    if (!q(i5, i4, bsdVar)) {
                        break;
                    }
                    l2 = b9e.l(j, bsdVar);
                    i = i3 * 53;
                    floatToIntBits = l2.hashCode();
                    i3 = floatToIntBits + i;
                    break;
            }
        }
        this.m.getClass();
        return bsdVar.zzjp.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (m4e.c(b9e.l(r7, r11), b9e.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (b9e.k(r7, r11) == b9e.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (b9e.j(r7, r11) == b9e.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (b9e.k(r7, r11) == b9e.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (b9e.j(r7, r11) == b9e.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (b9e.j(r7, r11) == b9e.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        if (b9e.j(r7, r11) == b9e.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        if (m4e.c(b9e.l(r7, r11), b9e.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
    
        if (m4e.c(b9e.l(r7, r11), b9e.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (m4e.c(b9e.l(r7, r11), b9e.l(r7, r12)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        if (r5.y(r7, r11) != r5.y(r7, r12)) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0134, code lost:
    
        if (b9e.j(r7, r11) == b9e.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0148, code lost:
    
        if (b9e.k(r7, r11) == b9e.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
    
        if (b9e.j(r7, r11) == b9e.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016c, code lost:
    
        if (b9e.k(r7, r11) == b9e.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017f, code lost:
    
        if (b9e.k(r7, r11) == b9e.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0190, code lost:
    
        if (b9e.j(r7, r11) == b9e.j(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        if (b9e.k(r7, r11) == b9e.k(r7, r12)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (m4e.c(b9e.l(r7, r11), b9e.l(r7, r12)) != false) goto L104;
     */
    @Override // b4e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(bsd bsdVar, bsd bsdVar2) {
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
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (z(bsdVar, bsdVar2, i)) {
                            aec aecVar = b9e.d;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (z(bsdVar, bsdVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (z(bsdVar, bsdVar2, i)) {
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
                    case lq7.S /* 30 */:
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
                        z = m4e.c(b9e.l(j, bsdVar), b9e.l(j, bsdVar2));
                        break;
                    case lq7.n0 /* 51 */:
                    case lq7.o0 /* 52 */:
                    case lq7.p0 /* 53 */:
                    case lq7.q0 /* 54 */:
                    case lq7.r0 /* 55 */:
                    case 56:
                    case lq7.t0 /* 57 */:
                    case lq7.u0 /* 58 */:
                    case lq7.v0 /* 59 */:
                    case lq7.w0 /* 60 */:
                    case lq7.x0 /* 61 */:
                    case lq7.y0 /* 62 */:
                    case lq7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case lq7.C0 /* 66 */:
                    case lq7.D0 /* 67 */:
                    case lq7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (b9e.j(j2, bsdVar) == b9e.j(j2, bsdVar2)) {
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
                if (bsdVar.zzjp.equals(bsdVar2.zzjp)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // b4e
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
                    if ((z3 ? r(w, obj) : (i & i4) != 0 ? z : false) && !s(w).g(b9e.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z2 = z;
                    iArr2 = iArr;
                } else {
                    if (i8 != 27) {
                        if (i8 == 60 || i8 == 68) {
                            if (q(i5, w, obj) && !s(w).g(b9e.l(v & 1048575, obj))) {
                                return false;
                            }
                        } else if (i8 != 49) {
                            if (i8 == 50) {
                                Object l = b9e.l(v & 1048575, obj);
                                this.n.getClass();
                                if (!((ryd) l).isEmpty()) {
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
                    List list = (List) b9e.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        b4e s = s(w);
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, akd akdVar) {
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
            case lq7.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Double.valueOf(Double.longBitsToDouble(z8f.h(i9, bArr)));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Float.valueOf(Float.intBitsToFloat(z8f.f(i10, bArr)));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.p0 /* 53 */:
            case lq7.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                e = z8f.e(bArr, i, akdVar);
                valueOf3 = Long.valueOf(akdVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.r0 /* 55 */:
            case lq7.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                e = z8f.d(bArr, i, akdVar);
                valueOf3 = Integer.valueOf(akdVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                valueOf = Long.valueOf(z8f.h(i9, bArr));
                unsafe.putObject(obj, j, valueOf);
                e = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                valueOf2 = Integer.valueOf(z8f.f(i10, bArr));
                unsafe.putObject(obj, j, valueOf2);
                e = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                e = z8f.e(bArr, i, akdVar);
                valueOf3 = Boolean.valueOf(akdVar.b != 0);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                e = z8f.d(bArr, i, akdVar);
                i11 = akdVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & TLObject.FLAG_29) != 0) {
                    if (!s9e.a.b(bArr, e, e + i11)) {
                        throw new bud("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, ksd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, akdVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                valueOf3 = akdVar.c;
                if (object != null) {
                    valueOf3 = ksd.a(object, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                e = z8f.d(bArr, i, akdVar);
                i11 = akdVar.a;
                if (i11 == 0) {
                    valueOf3 = kmd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = kmd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int d = z8f.d(bArr, i, akdVar);
                int i12 = akdVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                e = z8f.d(bArr, i, akdVar);
                int i13 = akdVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                e = z8f.e(bArr, i, akdVar);
                long j3 = akdVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case lq7.E0 /* 68 */:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, akdVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj2 = akdVar.c;
                    if (object != null) {
                        obj2 = ksd.a(object, obj2);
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
    
        fhc.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0181, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r12 == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        r5.add(kmd.i(r9, r12, r11));
        r9 = r9 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9 >= r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r12 = z8f.d(r11, r9, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r14 != r23.a) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        r9 = z8f.d(r11, r12, r23);
        r12 = r23.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        if (r12 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        r5.add(kmd.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b9, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r5.add(kmd.c);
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
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, akd akdVar) {
        Unsafe unsafe = o;
        std stdVar = (std) unsafe.getObject(obj, j2);
        if (!((ljd) stdVar).a) {
            int size = stdVar.size();
            stdVar = stdVar.f(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, stdVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 19:
            case 36:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 25:
            case 42:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int d = z8f.d(bArr, i, akdVar);
                        int i8 = akdVar.a;
                        if (i8 != 0) {
                            String str = new String(bArr, d, i8, ksd.a);
                            stdVar.add(str);
                            d += i8;
                            while (d < i2) {
                                int d2 = z8f.d(bArr, d, akdVar);
                                if (i3 != akdVar.a) {
                                    return d;
                                }
                                d = z8f.d(bArr, d2, akdVar);
                                i8 = akdVar.a;
                                if (i8 != 0) {
                                    str = new String(bArr, d, i8, ksd.a);
                                    stdVar.add(str);
                                    d += i8;
                                    while (d < i2) {
                                    }
                                }
                            }
                            return d;
                        }
                        stdVar.add("");
                    } else {
                        int d3 = z8f.d(bArr, i, akdVar);
                        int i9 = akdVar.a;
                        if (i9 != 0) {
                            int i10 = d3 + i9;
                            if (!s9e.a.b(bArr, d3, i10)) {
                                throw new bud("Protocol message had invalid UTF-8.");
                            }
                            String str2 = new String(bArr, d3, i9, ksd.a);
                            stdVar.add(str2);
                            d3 = i10;
                            while (d3 < i2) {
                                int d4 = z8f.d(bArr, d3, akdVar);
                                if (i3 != akdVar.a) {
                                    return d3;
                                }
                                d3 = z8f.d(bArr, d4, akdVar);
                                int i11 = akdVar.a;
                                if (i11 != 0) {
                                    i10 = d3 + i11;
                                    if (!s9e.a.b(bArr, d3, i10)) {
                                        throw new bud("Protocol message had invalid UTF-8.");
                                    }
                                    str2 = new String(bArr, d3, i11, ksd.a);
                                    stdVar.add(str2);
                                    d3 = i10;
                                    while (d3 < i2) {
                                    }
                                }
                            }
                            return d3;
                        }
                        stdVar.add("");
                    }
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return k(s(i6), i3, bArr, i, i2, stdVar, akdVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int d5 = z8f.d(bArr, i, akdVar);
                    int i12 = akdVar.a;
                    break;
                }
                return i;
            case lq7.S /* 30 */:
            case 44:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 33:
            case 47:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 34:
            case 48:
                if (i5 != 2) {
                }
                fhc.d();
                return 0;
            case 49:
                if (i5 == 3) {
                    b4e s = s(i6);
                    int i13 = (i3 & (-8)) | 4;
                    int l = l(s, bArr, i, i2, i13, akdVar);
                    int i14 = i13;
                    akd akdVar2 = akdVar;
                    stdVar.add(akdVar2.c);
                    while (l < i2) {
                        int d6 = z8f.d(bArr, l, akdVar2);
                        if (i3 != akdVar2.a) {
                            return l;
                        }
                        akd akdVar3 = akdVar2;
                        int i15 = i14;
                        l = l(s, bArr, d6, i2, i15, akdVar3);
                        stdVar.add(akdVar3.c);
                        i14 = i15;
                        akdVar2 = akdVar3;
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
    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, akd akdVar) {
        s0e s0eVar;
        Object obj2;
        int[] iArr;
        int i4;
        Unsafe unsafe;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        j7e j7eVar;
        int i10;
        int i11;
        int i12;
        byte[] bArr2;
        Unsafe unsafe2;
        int i13;
        akd akdVar2;
        Unsafe unsafe3;
        int i14;
        int g;
        byte[] bArr3;
        int i15;
        Object a;
        byte[] bArr4;
        int i16;
        akd akdVar3;
        int h;
        s0e s0eVar2 = this;
        Object obj3 = obj;
        byte[] bArr5 = bArr;
        int i17 = i2;
        akd akdVar4 = akdVar;
        int i18 = -1;
        int i19 = i;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            int[] iArr2 = s0eVar2.a;
            Unsafe unsafe4 = o;
            if (i19 < i17) {
                int i23 = i19 + 1;
                int i24 = bArr5[i19];
                if (i24 < 0) {
                    i23 = z8f.c(i24, bArr5, i23, akdVar4);
                    i24 = akdVar4.a;
                }
                int i25 = i24;
                int i26 = i23;
                int i27 = i25 >>> 3;
                int i28 = i25 & 7;
                int w = s0eVar2.w(i27);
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
                                    b9e.d.m(obj3, j, Double.longBitsToDouble(z8f.h(i13, bArr)));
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
                                    akdVar4 = akdVar;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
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
                                        bsd bsdVar = (bsd) obj2;
                                        j7eVar = bsdVar.zzjp;
                                        if (j7eVar == j7e.e) {
                                            j7eVar = j7e.b();
                                            bsdVar.zzjp = j7eVar;
                                        }
                                        int i35 = i21;
                                        int b = z8f.b(i35, bArr, i9, i2, j7eVar, akdVar);
                                        i21 = i35;
                                        bArr5 = bArr;
                                        i17 = i2;
                                        s0eVar2 = s0eVar;
                                        i18 = i4;
                                        i19 = b;
                                        obj3 = obj2;
                                        akdVar4 = akdVar;
                                        break;
                                    }
                                }
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i13 = i26;
                                akdVar2 = akdVar;
                                if (i28 == 5) {
                                    b9e.d.n(obj3, j, Float.intBitsToFloat(z8f.f(i13, bArr2)));
                                    i19 = i13 + 4;
                                    int i36 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36;
                                    i17 = i2;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar2 = (bsd) obj2;
                                    j7eVar = bsdVar2.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i352 = i21;
                                    int b2 = z8f.b(i352, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i352;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b2;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 2:
                            case 3:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                akdVar2 = akdVar;
                                if (i28 == 0) {
                                    int e = z8f.e(bArr, i13, akdVar2);
                                    unsafe3.putLong(obj3, j, akdVar2.b);
                                    int i37 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i37;
                                    i17 = i2;
                                    i19 = e;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar22 = (bsd) obj2;
                                    j7eVar = bsdVar22.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i3522 = i21;
                                    int b22 = z8f.b(i3522, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i3522;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b22;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 4:
                            case 11:
                                unsafe3 = unsafe4;
                                i13 = i26;
                                akdVar2 = akdVar;
                                if (i28 == 0) {
                                    int d = z8f.d(bArr, i13, akdVar2);
                                    unsafe3.putInt(obj3, j, akdVar2.a);
                                    int i38 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i38;
                                    i17 = i2;
                                    i19 = d;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar222 = (bsd) obj2;
                                    j7eVar = bsdVar222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i35222 = i21;
                                    int b222 = z8f.b(i35222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i35222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                akdVar2 = akdVar;
                                if (i28 == i10) {
                                    unsafe2.putLong(obj3, j, z8f.h(i14, bArr2));
                                    i19 = i14 + 8;
                                    int i362 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362;
                                    i17 = i2;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar2222 = (bsd) obj2;
                                    j7eVar = bsdVar2222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i352222 = i21;
                                    int b2222 = z8f.b(i352222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i352222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b2222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                akdVar2 = akdVar;
                                if (i28 == 5) {
                                    unsafe2.putInt(obj3, j, z8f.f(i14, bArr2));
                                    i19 = i14 + 4;
                                    int i3622 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i3622;
                                    i17 = i2;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar22222 = (bsd) obj2;
                                    j7eVar = bsdVar22222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i3522222 = i21;
                                    int b22222 = z8f.b(i3522222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i3522222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b22222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                akdVar2 = akdVar;
                                if (i28 == 0) {
                                    i19 = z8f.e(bArr2, i14, akdVar2);
                                    b9e.d.o(obj3, j, akdVar2.b != 0 ? i10 : 0);
                                    int i36222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i36222;
                                    i17 = i2;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar222222 = (bsd) obj2;
                                    j7eVar = bsdVar222222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i35222222 = i21;
                                    int b222222 = z8f.b(i35222222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i35222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b222222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i14 = i26;
                                unsafe2 = unsafe4;
                                akdVar2 = akdVar;
                                if (i28 == 2) {
                                    if ((i29 & TLObject.FLAG_29) == 0) {
                                        g = z8f.d(bArr2, i14, akdVar2);
                                        int i39 = akdVar2.a;
                                        if (i39 == 0) {
                                            akdVar2.c = "";
                                        } else {
                                            akdVar2.c = new String(bArr2, g, i39, ksd.a);
                                            g += i39;
                                        }
                                    } else {
                                        g = z8f.g(bArr2, i14, akdVar2);
                                    }
                                    i19 = g;
                                    unsafe2.putObject(obj3, j, akdVar2.c);
                                    int i362222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr2;
                                    i20 = i362222;
                                    i17 = i2;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar2222222 = (bsd) obj2;
                                    j7eVar = bsdVar2222222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i352222222 = i21;
                                    int b2222222 = z8f.b(i352222222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i352222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b2222222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                akdVar2 = akdVar;
                                if (i28 != 2) {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar22222222 = (bsd) obj2;
                                    j7eVar = bsdVar22222222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i3522222222 = i21;
                                    int b22222222 = z8f.b(i3522222222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i3522222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b22222222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                } else {
                                    i19 = m(s0eVar2.s(w), bArr3, i14, i15, akdVar2);
                                    if ((i11 & i32) != 0) {
                                        a = ksd.a(unsafe2.getObject(obj3, j), akdVar2.c);
                                        unsafe2.putObject(obj3, j, a);
                                        int i40 = i12;
                                        i22 = i11 | i32;
                                        bArr5 = bArr3;
                                        i20 = i40;
                                        i17 = i15;
                                        akdVar4 = akdVar2;
                                        i18 = i4;
                                        i21 = i25;
                                        break;
                                    }
                                    a = akdVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i402 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i402;
                                    i17 = i15;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                }
                                break;
                            case 10:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                akdVar2 = akdVar;
                                if (i28 == 2) {
                                    i19 = z8f.i(bArr3, i14, akdVar2);
                                    a = akdVar2.c;
                                    unsafe2.putObject(obj3, j, a);
                                    int i4022 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i4022;
                                    i17 = i15;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar222222222 = (bsd) obj2;
                                    j7eVar = bsdVar222222222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i35222222222 = i21;
                                    int b222222222 = z8f.b(i35222222222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i35222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b222222222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 12:
                                bArr3 = bArr;
                                i14 = i26;
                                i15 = i2;
                                unsafe2 = unsafe4;
                                akdVar2 = akdVar;
                                if (i28 == 0) {
                                    i19 = z8f.d(bArr3, i14, akdVar2);
                                    int i41 = akdVar2.a;
                                    s0eVar2.u(w);
                                    unsafe2.putInt(obj3, j, i41);
                                    int i40222 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr3;
                                    i20 = i40222;
                                    i17 = i15;
                                    akdVar4 = akdVar2;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar2222222222 = (bsd) obj2;
                                    j7eVar = bsdVar2222222222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i352222222222 = i21;
                                    int b2222222222 = z8f.b(i352222222222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i352222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b2222222222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i14 = i26;
                                i16 = i2;
                                akdVar3 = akdVar;
                                unsafe2 = unsafe4;
                                if (i28 == 0) {
                                    i19 = z8f.d(bArr4, i14, akdVar3);
                                    int i42 = akdVar3.a;
                                    unsafe2.putInt(obj3, j, (i42 >>> 1) ^ (-(i42 & 1)));
                                    int i43 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i43;
                                    i17 = i16;
                                    akdVar4 = akdVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i14;
                                    obj2 = obj3;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar22222222222 = (bsd) obj2;
                                    j7eVar = bsdVar22222222222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i3522222222222 = i21;
                                    int b22222222222 = z8f.b(i3522222222222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i3522222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b22222222222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 16:
                                i16 = i2;
                                akdVar3 = akdVar;
                                if (i28 == 0) {
                                    int e2 = z8f.e(bArr, i26, akdVar3);
                                    long j2 = akdVar3.b;
                                    unsafe4.putLong(obj3, j, (j2 >>> i10) ^ (-(j2 & 1)));
                                    int i44 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr;
                                    i20 = i44;
                                    i19 = e2;
                                    i17 = i16;
                                    akdVar4 = akdVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar222222222222 = (bsd) obj2;
                                    j7eVar = bsdVar222222222222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i35222222222222 = i21;
                                    int b222222222222 = z8f.b(i35222222222222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i35222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b222222222222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            case 17:
                                if (i28 == 3) {
                                    i19 = l(s0eVar2.s(w), bArr, i26, i2, (i27 << 3) | 4, akdVar);
                                    i16 = i2;
                                    akdVar3 = akdVar;
                                    bArr4 = bArr;
                                    unsafe4.putObject(obj3, j, (i11 & i32) == 0 ? akdVar3.c : ksd.a(unsafe4.getObject(obj3, j), akdVar3.c));
                                    int i432 = i12;
                                    i22 = i11 | i32;
                                    bArr5 = bArr4;
                                    i20 = i432;
                                    i17 = i16;
                                    akdVar4 = akdVar3;
                                    i18 = i4;
                                    i21 = i25;
                                    break;
                                } else {
                                    i13 = i26;
                                    obj2 = obj3;
                                    unsafe2 = unsafe4;
                                    i5 = i3;
                                    s0eVar = s0eVar2;
                                    unsafe = unsafe2;
                                    i20 = i12;
                                    i9 = i13;
                                    i21 = i25;
                                    i22 = i11;
                                    if (i21 != i5) {
                                    }
                                    bsd bsdVar2222222222222 = (bsd) obj2;
                                    j7eVar = bsdVar2222222222222.zzjp;
                                    if (j7eVar == j7e.e) {
                                    }
                                    int i352222222222222 = i21;
                                    int b2222222222222 = z8f.b(i352222222222222, bArr, i9, i2, j7eVar, akdVar);
                                    i21 = i352222222222222;
                                    bArr5 = bArr;
                                    i17 = i2;
                                    s0eVar2 = s0eVar;
                                    i18 = i4;
                                    i19 = b2222222222222;
                                    obj3 = obj2;
                                    akdVar4 = akdVar;
                                    break;
                                }
                                break;
                            default:
                                i13 = i26;
                                obj2 = obj3;
                                unsafe2 = unsafe4;
                                i5 = i3;
                                s0eVar = s0eVar2;
                                unsafe = unsafe2;
                                i20 = i12;
                                i9 = i13;
                                i21 = i25;
                                i22 = i11;
                                if (i21 != i5) {
                                }
                                bsd bsdVar22222222222222 = (bsd) obj2;
                                j7eVar = bsdVar22222222222222.zzjp;
                                if (j7eVar == j7e.e) {
                                }
                                int i3522222222222222 = i21;
                                int b22222222222222 = z8f.b(i3522222222222222, bArr, i9, i2, j7eVar, akdVar);
                                i21 = i3522222222222222;
                                bArr5 = bArr;
                                i17 = i2;
                                s0eVar2 = s0eVar;
                                i18 = i4;
                                i19 = b22222222222222;
                                obj3 = obj2;
                                akdVar4 = akdVar;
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
                                h = s0eVar2.i(obj2, bArr, i8, i2, i21, i27, i28, w, i29, i30, j, akdVar);
                                obj3 = obj2;
                                if (h == i8) {
                                    i20 = i45;
                                    s0eVar = s0eVar2;
                                    obj2 = obj3;
                                } else {
                                    bArr5 = bArr;
                                    i20 = i45;
                                    i17 = i2;
                                    akdVar4 = akdVar;
                                    i19 = h;
                                    i18 = -1;
                                    i22 = i7;
                                }
                            } else {
                                unsafe = unsafe4;
                                i6 = i20;
                                i7 = i22;
                                if (i30 != 50) {
                                    h = s0eVar2.h(obj2, bArr, i8, i2, i21, i27, i28, i29, i30, j, w, akdVar);
                                    s0eVar = s0eVar2;
                                    obj2 = obj2;
                                    if (h == i8) {
                                        i20 = i6;
                                    } else {
                                        bArr5 = bArr;
                                        i20 = i6;
                                        i17 = i2;
                                        i19 = h;
                                        s0eVar2 = s0eVar;
                                        obj3 = obj2;
                                        i18 = -1;
                                        i22 = i7;
                                        akdVar4 = akdVar;
                                    }
                                } else {
                                    if (i28 == 2) {
                                        s0eVar2.o(j, obj2, w);
                                        throw null;
                                    }
                                    s0eVar = s0eVar2;
                                    obj2 = obj2;
                                }
                            }
                            i9 = h;
                            i22 = i7;
                            i5 = i3;
                            if (i21 != i5) {
                            }
                            bsd bsdVar222222222222222 = (bsd) obj2;
                            j7eVar = bsdVar222222222222222.zzjp;
                            if (j7eVar == j7e.e) {
                            }
                            int i35222222222222222 = i21;
                            int b222222222222222 = z8f.b(i35222222222222222, bArr, i9, i2, j7eVar, akdVar);
                            i21 = i35222222222222222;
                            bArr5 = bArr;
                            i17 = i2;
                            s0eVar2 = s0eVar;
                            i18 = i4;
                            i19 = b222222222222222;
                            obj3 = obj2;
                            akdVar4 = akdVar;
                        } else if (i28 == 2) {
                            std stdVar = (std) unsafe4.getObject(obj2, j);
                            if (!((ljd) stdVar).a) {
                                int size = stdVar.size();
                                stdVar = stdVar.f(size == 0 ? 10 : size << 1);
                                unsafe4.putObject(obj2, j, stdVar);
                            }
                            i21 = i25;
                            i17 = i2;
                            i19 = k(s0eVar2.s(w), i25, bArr, i8, i2, stdVar, akdVar);
                            obj3 = obj2;
                            i18 = -1;
                            bArr5 = bArr;
                            akdVar4 = akdVar;
                        } else {
                            s0eVar = s0eVar2;
                            unsafe = unsafe4;
                            i6 = i20;
                            i21 = i25;
                            i7 = i22;
                        }
                    }
                } else {
                    s0eVar = s0eVar2;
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
                bsd bsdVar2222222222222222 = (bsd) obj2;
                j7eVar = bsdVar2222222222222222.zzjp;
                if (j7eVar == j7e.e) {
                }
                int i352222222222222222 = i21;
                int b2222222222222222 = z8f.b(i352222222222222222, bArr, i9, i2, j7eVar, akdVar);
                i21 = i352222222222222222;
                bArr5 = bArr;
                i17 = i2;
                s0eVar2 = s0eVar;
                i18 = i4;
                i19 = b2222222222222222;
                obj3 = obj2;
                akdVar4 = akdVar;
            } else {
                s0eVar = s0eVar2;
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
        int[] iArr3 = s0eVar.i;
        if (iArr3 != null) {
            for (int i46 : iArr3) {
                int i47 = iArr[i46];
                if (b9e.l(s0eVar.v(i46) & 1048575, obj2) != null) {
                    s0eVar.u(i46);
                }
            }
        }
        if (i5 != 0 ? i19 > i17 || i21 != i5 : i19 != i17) {
            throw bud.b();
        }
        return i19;
    }

    public final void o(long j, Object obj, int i) {
        ryd rydVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((ryd) object).a) {
            ryd rydVar2 = ryd.b;
            if (rydVar2.isEmpty()) {
                rydVar = new ryd();
            } else {
                ryd rydVar3 = new ryd(rydVar2);
                rydVar3.a = true;
                rydVar = rydVar3;
            }
            ezd.a(rydVar, object);
            unsafe.putObject(obj, j, rydVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(bsd bsdVar, bsd bsdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, bsdVar2)) {
            Object l = b9e.l(v, bsdVar);
            Object l2 = b9e.l(v, bsdVar2);
            if (l != null && l2 != null) {
                l2 = ksd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            b9e.d(v, bsdVar, l2);
            x(bsdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return b9e.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
                    return b9e.d.A(obj, j) != 0.0d;
                case 1:
                    if (b9e.d.z(j, obj) != 0.0f) {
                    }
                    break;
                case 2:
                    if (b9e.k(j, obj) != 0) {
                    }
                    break;
                case 3:
                    if (b9e.k(j, obj) != 0) {
                    }
                    break;
                case 4:
                    if (b9e.j(j, obj) != 0) {
                    }
                    break;
                case 5:
                    if (b9e.k(j, obj) != 0) {
                    }
                    break;
                case 6:
                    if (b9e.j(j, obj) != 0) {
                    }
                    break;
                case 7:
                    return b9e.d.y(j, obj);
                case 8:
                    Object l = b9e.l(j, obj);
                    if (!(l instanceof String)) {
                        if (l instanceof kmd) {
                            if (!kmd.c.equals(l)) {
                            }
                        }
                        vd8.d();
                        return false;
                    }
                    if (!((String) l).isEmpty()) {
                    }
                    break;
                case 9:
                    if (b9e.l(j, obj) != null) {
                    }
                    break;
                case 10:
                    if (!kmd.c.equals(b9e.l(j, obj))) {
                    }
                    break;
                case 11:
                    if (b9e.j(j, obj) != 0) {
                    }
                    break;
                case 12:
                    if (b9e.j(j, obj) != 0) {
                    }
                    break;
                case 13:
                    if (b9e.j(j, obj) != 0) {
                    }
                    break;
                case 14:
                    if (b9e.k(j, obj) != 0) {
                    }
                    break;
                case 15:
                    if (b9e.j(j, obj) != 0) {
                    }
                    break;
                case 16:
                    if (b9e.k(j, obj) != 0) {
                    }
                    break;
                case 17:
                    if (b9e.l(j, obj) != null) {
                    }
                    break;
                default:
                    vd8.d();
                    return false;
            }
        } else {
            if ((b9e.j(r6 & 1048575, obj) & (1 << (this.a[i + 2] >>> 20))) != 0) {
            }
        }
    }

    public final b4e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        b4e b4eVar = (b4e) objArr[i2];
        if (b4eVar != null) {
            return b4eVar;
        }
        b4e a = z2e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final eje u(int i) {
        return (eje) this.b[((i / 4) << 1) + 1];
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

    public final void x(bsd bsdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        b9e.c(j, bsdVar, b9e.j(j, bsdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(bsd bsdVar, bsd bsdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, bsdVar2)) {
            Object l = b9e.l(j, bsdVar);
            Object l2 = b9e.l(j, bsdVar2);
            if (l != null && l2 != null) {
                b9e.d(j, bsdVar, ksd.a(l, l2));
                i2 = iArr[i + 2];
            } else {
                if (l2 == null) {
                    return;
                }
                b9e.d(j, bsdVar, l2);
                i2 = iArr[i + 2];
            }
            b9e.c(i2 & 1048575, bsdVar, i3);
        }
    }

    public final boolean z(bsd bsdVar, bsd bsdVar2, int i) {
        return r(i, bsdVar) == r(i, bsdVar2);
    }
}

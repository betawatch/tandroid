// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class aj7 implements bca {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final c45 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final sz7 j;
    public final hk6 k;
    public final fee l;
    public final px6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public aj7(int[] iArr, Object[] objArr, int i, int i2, c45 c45Var, int[] iArr2, int i3, int i4, sz7 sz7Var, hk6 hk6Var, fee feeVar, cf4 cf4Var, px6 px6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = g19.B(c45Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = sz7Var;
        this.k = hk6Var;
        this.l = feeVar;
        this.e = c45Var;
        this.m = px6Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder p = g19.p("Field ", str, " for ");
            p.append(cls.getName());
            p.append(" not found. Known fields are ");
            p.append(Arrays.toString(declaredFields));
            throw new RuntimeException(p.toString());
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof c45) {
            return ((c45) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static aj7 w(lk9 lk9Var, sz7 sz7Var, hk6 hk6Var, fee feeVar, cf4 cf4Var, px6 px6Var) {
        int i;
        int charAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char charAt2;
        int i9;
        char charAt3;
        int i10;
        char charAt4;
        int i11;
        char charAt5;
        int i12;
        char charAt6;
        int i13;
        char charAt7;
        int i14;
        char charAt8;
        int i15;
        char charAt9;
        int i16;
        int i17;
        int i18;
        int[] iArr2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Field F;
        char charAt10;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field F2;
        Object obj2;
        Field F3;
        int i30;
        char charAt11;
        int i31;
        int i32;
        char charAt12;
        int i33;
        char charAt13;
        int i34;
        char charAt14;
        if (!(lk9Var instanceof lk9)) {
            zwd.f();
            return null;
        }
        String str = lk9Var.b;
        int length = str.length();
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i = i35 + 1;
                if (str.charAt(i35) < 55296) {
                    break;
                }
                i35 = i;
            }
        } else {
            i = 1;
        }
        int i36 = i + 1;
        int charAt15 = str.charAt(i);
        if (charAt15 >= 55296) {
            int i37 = charAt15 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                charAt14 = str.charAt(i36);
                if (charAt14 < 55296) {
                    break;
                }
                i37 |= (charAt14 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            charAt15 = i37 | (charAt14 << i38);
            i36 = i34;
        }
        if (charAt15 == 0) {
            i3 = 0;
            i6 = 0;
            charAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i39 = i36 + 1;
            int charAt16 = str.charAt(i36);
            if (charAt16 >= 55296) {
                int i40 = charAt16 & 8191;
                int i41 = 13;
                while (true) {
                    i15 = i39 + 1;
                    charAt9 = str.charAt(i39);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i40 |= (charAt9 & 8191) << i41;
                    i41 += 13;
                    i39 = i15;
                }
                charAt16 = i40 | (charAt9 << i41);
                i39 = i15;
            }
            int i42 = i39 + 1;
            int charAt17 = str.charAt(i39);
            if (charAt17 >= 55296) {
                int i43 = charAt17 & 8191;
                int i44 = 13;
                while (true) {
                    i14 = i42 + 1;
                    charAt8 = str.charAt(i42);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i43 |= (charAt8 & 8191) << i44;
                    i44 += 13;
                    i42 = i14;
                }
                charAt17 = i43 | (charAt8 << i44);
                i42 = i14;
            }
            int i45 = i42 + 1;
            int charAt18 = str.charAt(i42);
            if (charAt18 >= 55296) {
                int i46 = charAt18 & 8191;
                int i47 = 13;
                while (true) {
                    i13 = i45 + 1;
                    charAt7 = str.charAt(i45);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i46 |= (charAt7 & 8191) << i47;
                    i47 += 13;
                    i45 = i13;
                }
                charAt18 = i46 | (charAt7 << i47);
                i45 = i13;
            }
            int i48 = i45 + 1;
            int charAt19 = str.charAt(i45);
            if (charAt19 >= 55296) {
                int i49 = charAt19 & 8191;
                int i50 = 13;
                while (true) {
                    i12 = i48 + 1;
                    charAt6 = str.charAt(i48);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i49 |= (charAt6 & 8191) << i50;
                    i50 += 13;
                    i48 = i12;
                }
                charAt19 = i49 | (charAt6 << i50);
                i48 = i12;
            }
            int i51 = i48 + 1;
            charAt = str.charAt(i48);
            if (charAt >= 55296) {
                int i52 = charAt & 8191;
                int i53 = 13;
                while (true) {
                    i11 = i51 + 1;
                    charAt5 = str.charAt(i51);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i52 |= (charAt5 & 8191) << i53;
                    i53 += 13;
                    i51 = i11;
                }
                charAt = i52 | (charAt5 << i53);
                i51 = i11;
            }
            int i54 = i51 + 1;
            int charAt20 = str.charAt(i51);
            if (charAt20 >= 55296) {
                int i55 = charAt20 & 8191;
                int i56 = 13;
                while (true) {
                    i10 = i54 + 1;
                    charAt4 = str.charAt(i54);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i55 |= (charAt4 & 8191) << i56;
                    i56 += 13;
                    i54 = i10;
                }
                charAt20 = i55 | (charAt4 << i56);
                i54 = i10;
            }
            int i57 = i54 + 1;
            int charAt21 = str.charAt(i54);
            if (charAt21 >= 55296) {
                int i58 = charAt21 & 8191;
                int i59 = 13;
                while (true) {
                    i9 = i57 + 1;
                    charAt3 = str.charAt(i57);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i58 |= (charAt3 & 8191) << i59;
                    i59 += 13;
                    i57 = i9;
                }
                charAt21 = i58 | (charAt3 << i59);
                i57 = i9;
            }
            int i60 = i57 + 1;
            int charAt22 = str.charAt(i57);
            if (charAt22 >= 55296) {
                int i61 = charAt22 & 8191;
                int i62 = 13;
                while (true) {
                    i8 = i60 + 1;
                    charAt2 = str.charAt(i60);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i61 |= (charAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i8;
                }
                charAt22 = i61 | (charAt2 << i62);
                i60 = i8;
            }
            int[] iArr3 = new int[charAt22 + charAt20 + charAt21];
            int i63 = (charAt16 << 1) + charAt17;
            int i64 = charAt20;
            i2 = charAt18;
            i3 = i64;
            i4 = charAt16;
            i36 = i60;
            iArr = iArr3;
            i5 = charAt19;
            i6 = i63;
            i7 = charAt22;
        }
        Object[] objArr = lk9Var.c;
        Class<?> cls = lk9Var.a.getClass();
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr2 = new Object[charAt << 1];
        int i65 = i7 + i3;
        int i66 = i65;
        int i67 = i7;
        int i68 = 0;
        int i69 = 0;
        while (i36 < length) {
            int i70 = i36 + 1;
            int charAt23 = str.charAt(i36);
            if (charAt23 >= c) {
                int i71 = charAt23 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i33 = i72 + 1;
                    charAt13 = str.charAt(i72);
                    if (charAt13 < c) {
                        break;
                    }
                    i71 |= (charAt13 & 8191) << i73;
                    i73 += 13;
                    i72 = i33;
                }
                charAt23 = i71 | (charAt13 << i73);
                i16 = i33;
            } else {
                i16 = i70;
            }
            int i74 = i16 + 1;
            int charAt24 = str.charAt(i16);
            if (charAt24 >= c) {
                int i75 = charAt24 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i32 = i76 + 1;
                    charAt12 = str.charAt(i76);
                    i17 = length;
                    if (charAt12 < 55296) {
                        break;
                    }
                    i75 |= (charAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i32;
                    length = i17;
                }
                charAt24 = i75 | (charAt12 << i77);
                i18 = i32;
            } else {
                i17 = length;
                i18 = i74;
            }
            int i78 = charAt24 & e38.d4;
            int i79 = charAt23;
            if ((charAt24 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int i80 = i4;
            Unsafe unsafe = o;
            if (i78 >= 51) {
                int i81 = i18 + 1;
                int charAt25 = str.charAt(i18);
                if (charAt25 >= 55296) {
                    int i82 = charAt25 & 8191;
                    int i83 = i81;
                    int i84 = 13;
                    while (true) {
                        i30 = i83 + 1;
                        charAt11 = str.charAt(i83);
                        i31 = i82;
                        if (charAt11 < 55296) {
                            break;
                        }
                        i82 = i31 | ((charAt11 & 8191) << i84);
                        i84 += 13;
                        i83 = i30;
                    }
                    charAt25 = i31 | (charAt11 << i84);
                    i28 = i30;
                } else {
                    i28 = i81;
                }
                int i85 = charAt25;
                int i86 = i78 - 51;
                int i87 = i28;
                if (i86 == 9 || i86 == 17) {
                    i29 = i6 + 1;
                    objArr2[((i69 / 3) << 1) + 1] = objArr[i6];
                } else {
                    if (i86 == 12 && (g19.c(lk9Var.a(), 1) || (charAt24 & 2048) != 0)) {
                        i29 = i6 + 1;
                        objArr2[((i69 / 3) << 1) + 1] = objArr[i6];
                    }
                    int i88 = i85 << 1;
                    obj = objArr[i88];
                    if (obj instanceof Field) {
                        F2 = F(cls, (String) obj);
                        objArr[i88] = F2;
                    } else {
                        F2 = (Field) obj;
                    }
                    iArr2 = iArr4;
                    i19 = i65;
                    i26 = (int) unsafe.objectFieldOffset(F2);
                    int i89 = i88 + 1;
                    obj2 = objArr[i89];
                    if (obj2 instanceof Field) {
                        F3 = F(cls, (String) obj2);
                        objArr[i89] = F3;
                    } else {
                        F3 = (Field) obj2;
                    }
                    i22 = (int) unsafe.objectFieldOffset(F3);
                    i23 = i87;
                    i25 = 0;
                }
                i6 = i29;
                int i882 = i85 << 1;
                obj = objArr[i882];
                if (obj instanceof Field) {
                }
                iArr2 = iArr4;
                i19 = i65;
                i26 = (int) unsafe.objectFieldOffset(F2);
                int i892 = i882 + 1;
                obj2 = objArr[i892];
                if (obj2 instanceof Field) {
                }
                i22 = (int) unsafe.objectFieldOffset(F3);
                i23 = i87;
                i25 = 0;
            } else {
                iArr2 = iArr4;
                i19 = i65;
                int i90 = i6 + 1;
                Field F4 = F(cls, (String) objArr[i6]);
                if (i78 == 9 || i78 == 17) {
                    i20 = i90;
                    objArr2[((i69 / 3) << 1) + 1] = F4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        i27 = i6 + 2;
                        objArr2[((i69 / 3) << 1) + 1] = objArr[i90];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        i20 = i90;
                        if (lk9Var.a() == 1 || (charAt24 & 2048) != 0) {
                            i27 = i6 + 2;
                            objArr2[((i69 / 3) << 1) + 1] = objArr[i20];
                        }
                    } else if (i78 == 50) {
                        int i91 = i67 + 1;
                        iArr[i67] = i69;
                        int i92 = (i69 / 3) << 1;
                        i20 = i6 + 2;
                        objArr2[i92] = objArr[i90];
                        if ((charAt24 & 2048) != 0) {
                            i21 = i6 + 3;
                            objArr2[i92 + 1] = objArr[i20];
                            i67 = i91;
                            int objectFieldOffset = (int) unsafe.objectFieldOffset(F4);
                            if ((charAt24 & TLObject.FLAG_12) != 0 || i78 > 17) {
                                i22 = 1048575;
                                i23 = i18;
                                i24 = 0;
                            } else {
                                int i93 = i18 + 1;
                                int charAt26 = str.charAt(i18);
                                if (charAt26 >= 55296) {
                                    int i94 = charAt26 & 8191;
                                    int i95 = 13;
                                    while (true) {
                                        i23 = i93 + 1;
                                        charAt10 = str.charAt(i93);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i94 |= (charAt10 & 8191) << i95;
                                        i95 += 13;
                                        i93 = i23;
                                    }
                                    charAt26 = i94 | (charAt10 << i95);
                                } else {
                                    i23 = i93;
                                }
                                int i96 = (charAt26 / 32) + (i80 << 1);
                                Object obj3 = objArr[i96];
                                if (obj3 instanceof Field) {
                                    F = (Field) obj3;
                                } else {
                                    F = F(cls, (String) obj3);
                                    objArr[i96] = F;
                                }
                                i22 = (int) unsafe.objectFieldOffset(F);
                                i24 = charAt26 % 32;
                            }
                            if (i78 >= 18 || i78 > 49) {
                                i6 = i21;
                            } else {
                                iArr[i66] = objectFieldOffset;
                                i6 = i21;
                                i66++;
                            }
                            i25 = i24;
                            i26 = objectFieldOffset;
                        } else {
                            i67 = i91;
                        }
                    } else {
                        i20 = i90;
                    }
                    i21 = i27;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(F4);
                    if ((charAt24 & TLObject.FLAG_12) != 0) {
                    }
                    i22 = 1048575;
                    i23 = i18;
                    i24 = 0;
                    if (i78 >= 18) {
                    }
                    i6 = i21;
                    i25 = i24;
                    i26 = objectFieldOffset2;
                }
                i21 = i20;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(F4);
                if ((charAt24 & TLObject.FLAG_12) != 0) {
                }
                i22 = 1048575;
                i23 = i18;
                i24 = 0;
                if (i78 >= 18) {
                }
                i6 = i21;
                i25 = i24;
                i26 = objectFieldOffset22;
            }
            int i97 = i69 + 1;
            iArr2[i69] = i79;
            int i98 = i69 + 2;
            String str2 = str;
            iArr2[i97] = ((charAt24 & 512) != 0 ? TLObject.FLAG_29 : 0) | ((charAt24 & 256) != 0 ? TLObject.FLAG_28 : 0) | ((charAt24 & 2048) != 0 ? TLObject.FLAG_31 : 0) | (i78 << 20) | i26;
            i69 += 3;
            iArr2[i98] = (i25 << 20) | i22;
            str = str2;
            i36 = i23;
            length = i17;
            i4 = i80;
            iArr4 = iArr2;
            i65 = i19;
            c = 55296;
        }
        return new aj7(iArr4, objArr2, i2, i5, lk9Var.a, iArr, i7, i65, sz7Var, hk6Var, feeVar, cf4Var, px6Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) ree.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) ree.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    public final void B(Object obj, long j, uh0 uh0Var, bca bcaVar, bf4 bf4Var) {
        int u;
        this.k.getClass();
        c46 a = hk6.a(j, obj);
        ep2 ep2Var = (ep2) uh0Var.d;
        int i = uh0Var.a;
        if ((i & 7) != 3) {
            throw r46.b();
        }
        do {
            c45 a2 = bcaVar.a();
            uh0Var.e(a2, bcaVar, bf4Var);
            bcaVar.c(a2);
            a.add(a2);
            if (ep2Var.c() || uh0Var.c != 0) {
                return;
            } else {
                u = ep2Var.u();
            }
        } while (u == i);
        uh0Var.c = u;
    }

    public final void C(Object obj, int i, uh0 uh0Var, bca bcaVar, bf4 bf4Var) {
        int u;
        this.k.getClass();
        c46 a = hk6.a(i & 1048575, obj);
        ep2 ep2Var = (ep2) uh0Var.d;
        int i2 = uh0Var.a;
        if ((i2 & 7) != 2) {
            throw r46.b();
        }
        do {
            c45 a2 = bcaVar.a();
            uh0Var.f(a2, bcaVar, bf4Var);
            bcaVar.c(a2);
            a.add(a2);
            if (ep2Var.c() || uh0Var.c != 0) {
                return;
            } else {
                u = ep2Var.u();
            }
        } while (u == i2);
        uh0Var.c = u;
    }

    public final void D(int i, uh0 uh0Var, Object obj) {
        ep2 ep2Var = (ep2) uh0Var.d;
        if ((536870912 & i) != 0) {
            uh0Var.B(2);
            ree.o(i & 1048575, obj, ep2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (!this.f) {
            ree.o(i2, obj, uh0Var.h());
        } else {
            uh0Var.B(2);
            ree.o(i2, obj, ep2Var.s());
        }
    }

    public final void E(int i, uh0 uh0Var, Object obj) {
        boolean z = (536870912 & i) != 0;
        hk6 hk6Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            hk6Var.getClass();
            uh0Var.v(hk6.a(i2, obj), true);
        } else {
            hk6Var.getClass();
            uh0Var.v(hk6.a(i2, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        ree.m(j, obj, ree.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        ree.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override // bca
    public final c45 a() {
        this.j.getClass();
        return this.e.i();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // bca
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            po6.i(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                eca.k(this.l, obj, obj2);
                return;
            }
            int J = J(i);
            long j = 1048575 & J;
            int i2 = iArr[i];
            switch (I(J)) {
                case 0:
                    if (n(i, obj2)) {
                        qee qeeVar = ree.c;
                        obj3 = obj;
                        qeeVar.f(obj3, j, qeeVar.b(j, obj2));
                        G(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (n(i, obj2)) {
                        qee qeeVar2 = ree.c;
                        qeeVar2.g(obj, j, qeeVar2.c(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        ree.n(obj, j, ree.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        ree.n(obj, j, ree.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        ree.m(j, obj, ree.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        ree.n(obj, j, ree.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        ree.m(j, obj, ree.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        qee qeeVar3 = ree.c;
                        qeeVar3.d(obj, j, qeeVar3.a(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        ree.o(j, obj, ree.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        ree.o(j, obj, ree.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        ree.m(j, obj, ree.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        ree.m(j, obj, ree.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        ree.m(j, obj, ree.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        ree.n(obj, j, ree.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        ree.m(j, obj, ree.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        ree.n(obj, j, ree.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i, obj, obj2);
                    obj3 = obj;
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
                case e38.S /* 30 */:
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
                    this.k.getClass();
                    c46 c46Var = (c46) ree.h(j, obj);
                    c46 c46Var2 = (c46) ree.h(j, obj2);
                    int size = c46Var.size();
                    int size2 = c46Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((t3) c46Var).a) {
                            c46Var = ((ee9) c46Var).h(size2 + size);
                        }
                        c46Var.addAll(c46Var2);
                    }
                    if (size > 0) {
                        c46Var2 = c46Var;
                    }
                    ree.o(j, obj, c46Var2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = eca.a;
                    Object h = ree.h(j, obj);
                    Object h2 = ree.h(j, obj2);
                    this.m.getClass();
                    ree.o(j, obj, px6.a(h, h2));
                    obj3 = obj;
                    break;
                case e38.n0 /* 51 */:
                case e38.o0 /* 52 */:
                case e38.p0 /* 53 */:
                case e38.q0 /* 54 */:
                case e38.r0 /* 55 */:
                case 56:
                case e38.t0 /* 57 */:
                case e38.u0 /* 58 */:
                case e38.v0 /* 59 */:
                    if (q(i2, i, obj2)) {
                        ree.o(j, obj, ree.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case e38.w0 /* 60 */:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case e38.x0 /* 61 */:
                case e38.y0 /* 62 */:
                case e38.z0 /* 63 */:
                case 64:
                case 65:
                case e38.C0 /* 66 */:
                case e38.D0 /* 67 */:
                    if (q(i2, i, obj2)) {
                        ree.o(j, obj, ree.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case e38.E0 /* 68 */:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // bca
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof c45) {
                c45 c45Var = (c45) obj;
                c45Var.k(ConnectionsManager.DEFAULT_DATACENTER_ID);
                c45Var.memoizedHashCode = 0;
                c45Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int J = J(i);
                long j = 1048575 & J;
                int I = I(J);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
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
                            case e38.S /* 30 */:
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
                                this.k.getClass();
                                t3 t3Var = (t3) ((c46) ree.h(j, obj));
                                if (t3Var.a) {
                                    t3Var.a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((ox6) object).a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).c(unsafe.getObject(obj, j));
                    }
                }
                if (n(i, obj)) {
                    m(i).c(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            eee eeeVar = ((c45) obj).unknownFields;
            if (eeeVar.e) {
                eeeVar.e = false;
            }
        }
    }

    @Override // bca
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h) {
            int i7 = this.g[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int J = J(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & J) == 0 || o(obj, i2, i, i3, i11)) {
                int I = I(J);
                if (I == 9 || I == 17) {
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(ree.h(J & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (q(i8, i2, obj) && !m(i2).d(ree.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (I != 49) {
                            if (I == 50) {
                                Object h = ree.h(J & 1048575, obj);
                                this.m.getClass();
                                ox6 ox6Var = (ox6) h;
                                if (ox6Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((haf) ((mx6) this.b[(i2 / 3) << 1]).a.c).a == kaf.r) {
                                        bca bcaVar = null;
                                        for (Object obj2 : ox6Var.values()) {
                                            if (bcaVar == null) {
                                                bcaVar = ce9.c.a(obj2.getClass());
                                            }
                                            if (!bcaVar.d(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                continue;
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) ree.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        bca m = m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m.d(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        if (eca.l(ree.h(r7, r12), ree.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        if (ree.g(r7, r12) == ree.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (ree.f(r7, r12) == ree.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
    
        if (ree.g(r7, r12) == ree.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
    
        if (ree.f(r7, r12) == ree.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        if (ree.f(r7, r12) == ree.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d9, code lost:
    
        if (ree.f(r7, r12) == ree.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ef, code lost:
    
        if (eca.l(ree.h(r7, r12), ree.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0105, code lost:
    
        if (eca.l(ree.h(r7, r12), ree.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
    
        if (eca.l(ree.h(r7, r12), ree.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012f, code lost:
    
        if (r5.a(r7, r12) == r5.a(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0141, code lost:
    
        if (ree.f(r7, r12) == ree.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0155, code lost:
    
        if (ree.g(r7, r12) == ree.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0167, code lost:
    
        if (ree.f(r7, r12) == ree.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017a, code lost:
    
        if (ree.g(r7, r12) == ree.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018d, code lost:
    
        if (ree.g(r7, r12) == ree.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.c(r7, r12)) == java.lang.Float.floatToIntBits(r5.c(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c5, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.b(r7, r12)) != java.lang.Double.doubleToLongBits(r5.b(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (eca.l(ree.h(r7, r12), ree.h(r7, r13)) != false) goto L105;
     */
    @Override // bca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(c45 c45Var, c45 c45Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int J = J(i);
                long j = J & 1048575;
                switch (I(J)) {
                    case 0:
                        if (j(c45Var, c45Var2, i)) {
                            qee qeeVar = ree.c;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (j(c45Var, c45Var2, i)) {
                            qee qeeVar2 = ree.c;
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (j(c45Var, c45Var2, i)) {
                            qee qeeVar3 = ree.c;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (j(c45Var, c45Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (j(c45Var, c45Var2, i)) {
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
                    case e38.S /* 30 */:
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
                        z = eca.l(ree.h(j, c45Var), ree.h(j, c45Var2));
                        break;
                    case 50:
                        z = eca.l(ree.h(j, c45Var), ree.h(j, c45Var2));
                        break;
                    case e38.n0 /* 51 */:
                    case e38.o0 /* 52 */:
                    case e38.p0 /* 53 */:
                    case e38.q0 /* 54 */:
                    case e38.r0 /* 55 */:
                    case 56:
                    case e38.t0 /* 57 */:
                    case e38.u0 /* 58 */:
                    case e38.v0 /* 59 */:
                    case e38.w0 /* 60 */:
                    case e38.x0 /* 61 */:
                    case e38.y0 /* 62 */:
                    case e38.z0 /* 63 */:
                    case 64:
                    case 65:
                    case e38.C0 /* 66 */:
                    case e38.D0 /* 67 */:
                    case e38.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (ree.f(j2, c45Var) == ree.f(j2, c45Var2)) {
                            break;
                        }
                        z = false;
                        break;
                }
                if (z) {
                    i += 3;
                }
            } else {
                this.l.getClass();
                if (c45Var.unknownFields.equals(c45Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ed, code lost:
    
        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:
    
        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f0, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ef, code lost:
    
        r8 = 1231;
     */
    @Override // bca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(c45 c45Var) {
        int i;
        int b;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int J = J(i4);
            int i5 = iArr[i4];
            long j = 1048575 & J;
            int i6 = 1237;
            int i7 = 37;
            switch (I(J)) {
                case 0:
                    i = i3 * 53;
                    b = d46.b(Double.doubleToLongBits(ree.c.b(j, c45Var)));
                    i3 = b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    b = Float.floatToIntBits(ree.c.c(j, c45Var));
                    i3 = b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    b = d46.b(ree.g(j, c45Var));
                    i3 = b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    b = d46.b(ree.g(j, c45Var));
                    i3 = b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    b = ree.f(j, c45Var);
                    i3 = b + i;
                    break;
                case 5:
                    i = i3 * 53;
                    b = d46.b(ree.g(j, c45Var));
                    i3 = b + i;
                    break;
                case 6:
                    i = i3 * 53;
                    b = ree.f(j, c45Var);
                    i3 = b + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean a = ree.c.a(j, c45Var);
                    Charset charset = d46.a;
                    break;
                case 8:
                    i = i3 * 53;
                    b = ((String) ree.h(j, c45Var)).hashCode();
                    i3 = b + i;
                    break;
                case 9:
                    Object h = ree.h(j, c45Var);
                    if (h != null) {
                        i7 = h.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    b = ree.h(j, c45Var).hashCode();
                    i3 = b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    b = ree.f(j, c45Var);
                    i3 = b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    b = ree.f(j, c45Var);
                    i3 = b + i;
                    break;
                case 13:
                    i = i3 * 53;
                    b = ree.f(j, c45Var);
                    i3 = b + i;
                    break;
                case 14:
                    i = i3 * 53;
                    b = d46.b(ree.g(j, c45Var));
                    i3 = b + i;
                    break;
                case 15:
                    i = i3 * 53;
                    b = ree.f(j, c45Var);
                    i3 = b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    b = d46.b(ree.g(j, c45Var));
                    i3 = b + i;
                    break;
                case 17:
                    Object h2 = ree.h(j, c45Var);
                    if (h2 != null) {
                        i7 = h2.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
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
                case e38.S /* 30 */:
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
                    i = i3 * 53;
                    b = ree.h(j, c45Var).hashCode();
                    i3 = b + i;
                    break;
                case 50:
                    i = i3 * 53;
                    b = ree.h(j, c45Var).hashCode();
                    i3 = b + i;
                    break;
                case e38.n0 /* 51 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = d46.b(Double.doubleToLongBits(((Double) ree.h(j, c45Var)).doubleValue()));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.o0 /* 52 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = Float.floatToIntBits(((Float) ree.h(j, c45Var)).floatValue());
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.p0 /* 53 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = d46.b(z(j, c45Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.q0 /* 54 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = d46.b(z(j, c45Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.r0 /* 55 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = y(j, c45Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = d46.b(z(j, c45Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.t0 /* 57 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = y(j, c45Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.u0 /* 58 */:
                    if (q(i5, i4, c45Var)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) ree.h(j, c45Var)).booleanValue();
                        Charset charset2 = d46.a;
                        break;
                    } else {
                        break;
                    }
                case e38.v0 /* 59 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = ((String) ree.h(j, c45Var)).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.w0 /* 60 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = ree.h(j, c45Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.x0 /* 61 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = ree.h(j, c45Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.y0 /* 62 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = y(j, c45Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.z0 /* 63 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = y(j, c45Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = y(j, c45Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = d46.b(z(j, c45Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.C0 /* 66 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = y(j, c45Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.D0 /* 67 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = d46.b(z(j, c45Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case e38.E0 /* 68 */:
                    if (q(i5, i4, c45Var)) {
                        i = i3 * 53;
                        b = ree.h(j, c45Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return c45Var.unknownFields.hashCode() + (i3 * 53);
    }

    @Override // bca
    public final void g(Object obj, g4a g4aVar) {
        int i;
        int i2;
        int i3;
        aj7 aj7Var = this;
        g4aVar.getClass();
        gp2 gp2Var = (gp2) g4aVar.b;
        int[] iArr = aj7Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = aj7Var.J(i6);
            int i8 = iArr[i6];
            int I = I(J);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i9 = iArr[i6 + 2];
                i = 1;
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                int i11 = 1 << (i9 >>> 20);
                i2 = J;
                i3 = i11;
            } else {
                i = 1;
                i2 = J;
                i3 = 0;
            }
            long j = i2 & i4;
            switch (I) {
                case 0:
                    if (!aj7Var.o(obj, i6, i5, i7, i3)) {
                        break;
                    } else {
                        gp2Var.s(i8, Double.doubleToRawLongBits(ree.c.b(j, obj)));
                        continue;
                    }
                case 1:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.q(i8, Float.floatToRawIntBits(ree.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.n(i8, ree.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            gp2Var.y(i8, (String) object);
                            break;
                        } else {
                            gp2Var.o(i8, (k81) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.x(i8, (p3) unsafe.getObject(obj, j), aj7Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.o(i8, (k81) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        gp2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        gp2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        gp2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (aj7Var.o(obj, i6, i5, i7, i3)) {
                        g4aVar.T(i8, unsafe.getObject(obj, j), aj7Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    eca.n(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 19:
                    eca.r(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 20:
                    eca.t(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 21:
                    eca.z(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 22:
                    eca.s(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 23:
                    eca.q(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 24:
                    eca.p(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 25:
                    eca.m(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = eca.a;
                    if (list != null) {
                        if (list.isEmpty()) {
                            break;
                        } else if (list instanceof if6) {
                            if6 if6Var = (if6) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = if6Var.a();
                                if (a instanceof String) {
                                    gp2Var.y(i13, (String) a);
                                } else {
                                    gp2Var.o(i13, (k81) a);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                gp2Var.y(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    bca m = aj7Var.m(i6);
                    Class cls2 = eca.a;
                    if (list2 != null) {
                        if (list2.isEmpty()) {
                            break;
                        } else {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                gp2Var.x(i16, (p3) list2.get(i17), m);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = eca.a;
                    if (list3 != null) {
                        if (list3.isEmpty()) {
                            break;
                        } else {
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                gp2Var.o(i18, (k81) list3.get(i19));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 29:
                    eca.y(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case e38.S /* 30 */:
                    eca.o(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 31:
                    eca.u(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 32:
                    eca.v(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 33:
                    eca.w(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 34:
                    eca.x(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, false);
                    continue;
                case 35:
                    eca.n(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 36:
                    eca.r(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 37:
                    eca.t(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 38:
                    eca.z(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 39:
                    eca.s(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 40:
                    eca.q(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 41:
                    eca.p(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 42:
                    eca.m(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 43:
                    eca.y(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 44:
                    eca.o(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 45:
                    eca.u(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 46:
                    eca.v(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 47:
                    eca.w(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, i == true ? 1 : 0);
                    continue;
                case 48:
                    eca.x(iArr[i6], (List) unsafe.getObject(obj, j), g4aVar, true);
                    continue;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    bca m2 = aj7Var.m(i6);
                    Class cls4 = eca.a;
                    if (list4 != null) {
                        if (list4.isEmpty()) {
                            break;
                        } else {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                g4aVar.T(i20, list4.get(i21), m2);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = aj7Var.b[(i6 / 3) << 1];
                        aj7Var.m.getClass();
                        t63 t63Var = ((mx6) obj2).a;
                        for (Map.Entry entry : ((ox6) object2).entrySet()) {
                            gp2Var.A(i8, 2);
                            gp2Var.C(mx6.a(t63Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            dj4.b(gp2Var, (faf) t63Var.b, i, key);
                            dj4.b(gp2Var, (haf) t63Var.c, 2, value);
                            i = 1;
                        }
                        break;
                    } else {
                        continue;
                    }
                case e38.n0 /* 51 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.s(i8, Double.doubleToRawLongBits(((Double) ree.h(j, obj)).doubleValue()));
                        break;
                    } else {
                        continue;
                    }
                case e38.o0 /* 52 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.q(i8, Float.floatToRawIntBits(((Float) ree.h(j, obj)).floatValue()));
                        break;
                    } else {
                        continue;
                    }
                case e38.p0 /* 53 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case e38.q0 /* 54 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case e38.r0 /* 55 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 56:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case e38.t0 /* 57 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case e38.u0 /* 58 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.n(i8, ((Boolean) ree.h(j, obj)).booleanValue());
                        break;
                    } else {
                        continue;
                    }
                case e38.v0 /* 59 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            gp2Var.y(i8, (String) object3);
                            break;
                        } else {
                            gp2Var.o(i8, (k81) object3);
                            break;
                        }
                    } else {
                        continue;
                    }
                case e38.w0 /* 60 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.x(i8, (p3) unsafe.getObject(obj, j), aj7Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case e38.x0 /* 61 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.o(i8, (k81) unsafe.getObject(obj, j));
                        break;
                    } else {
                        continue;
                    }
                case e38.y0 /* 62 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.B(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case e38.z0 /* 63 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 64:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (aj7Var.q(i8, i6, obj)) {
                        gp2Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case e38.C0 /* 66 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        gp2Var.B(i8, (y << 1) ^ (y >> 31));
                        break;
                    } else {
                        continue;
                    }
                case e38.D0 /* 67 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        gp2Var.D(i8, (z << (i == true ? 1L : 0L)) ^ (z >> 63));
                        break;
                    } else {
                        continue;
                    }
                case e38.E0 /* 68 */:
                    if (aj7Var.q(i8, i6, obj)) {
                        g4aVar.T(i8, unsafe.getObject(obj, j), aj7Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
            }
            aj7Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        aj7Var.l.getClass();
        ((c45) obj).unknownFields.d(g4aVar);
    }

    @Override // bca
    public final int h(c45 c45Var) {
        int i;
        int g;
        int g2;
        int g3;
        int i2;
        int g4;
        int i3;
        int g5;
        int g6;
        int f;
        int g7;
        int a;
        int g8;
        int a2;
        int c;
        int g9;
        int size;
        int i4;
        int g10;
        int g11;
        int size2;
        int g12;
        int i5;
        int g13;
        int g14;
        int i6;
        int g15;
        int i7;
        int f2;
        aj7 aj7Var = this;
        c45 c45Var2 = c45Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = aj7Var.a;
            if (i8 >= iArr.length) {
                aj7Var.l.getClass();
                return c45Var2.unknownFields.b() + i10;
            }
            int J = aj7Var.J(i8);
            int I = I(J);
            int i12 = iArr[i8];
            int i13 = iArr[i8 + 2];
            int i14 = i13 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i14 != i11) {
                    i9 = i14 == 1048575 ? 0 : unsafe.getInt(c45Var2, i14);
                    i11 = i14;
                }
                i = 1 << (i13 >>> 20);
            } else {
                i = 0;
            }
            long j = J & 1048575;
            if (I >= ej4.b.a) {
                byte b = ej4.c.a;
            }
            switch (I) {
                case 0:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        g = gp2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        g2 = gp2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    aj7Var = this;
                    c45Var2 = c45Var;
                    break;
                case 2:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        long j2 = unsafe.getLong(c45Var2, j);
                        g3 = gp2.g(i12);
                        i2 = gp2.i(j2);
                        i10 += i2 + g3;
                    }
                    aj7Var = this;
                    break;
                case 3:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        long j3 = unsafe.getLong(c45Var2, j);
                        g3 = gp2.g(i12);
                        i2 = gp2.i(j3);
                        i10 += i2 + g3;
                    }
                    aj7Var = this;
                    break;
                case 4:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        int i15 = unsafe.getInt(c45Var2, j);
                        g4 = gp2.g(i12);
                        i3 = gp2.i(i15);
                        i10 += i3 + g4;
                    }
                    aj7Var = this;
                    break;
                case 5:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        g5 = gp2.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    aj7Var = this;
                    c45Var2 = c45Var;
                    break;
                case 6:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        g2 = gp2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    aj7Var = this;
                    c45Var2 = c45Var;
                    break;
                case 7:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        g6 = gp2.g(i12) + 1;
                        i10 += g6;
                    }
                    aj7Var = this;
                    c45Var2 = c45Var;
                    break;
                case 8:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        Object object = unsafe.getObject(c45Var2, j);
                        if (object instanceof k81) {
                            int g16 = gp2.g(i12);
                            int size3 = ((k81) object).size();
                            f = qz6.e(size3, size3, g16, i10);
                        } else {
                            f = gp2.f((String) object) + gp2.g(i12) + i10;
                        }
                        i10 = f;
                    }
                    aj7Var = this;
                    break;
                case 9:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        Object object2 = unsafe.getObject(c45Var2, j);
                        bca m = aj7Var.m(i8);
                        Class cls = eca.a;
                        g7 = gp2.g(i12);
                        a = ((p3) object2).a(m);
                        i10 = qz6.e(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        k81 k81Var = (k81) unsafe.getObject(c45Var2, j);
                        int g17 = gp2.g(i12);
                        int size4 = k81Var.size();
                        i10 = qz6.e(size4, size4, g17, i10);
                    }
                    aj7Var = this;
                    break;
                case 11:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        int i16 = unsafe.getInt(c45Var2, j);
                        g4 = gp2.g(i12);
                        i3 = gp2.h(i16);
                        i10 += i3 + g4;
                    }
                    aj7Var = this;
                    break;
                case 12:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        int i17 = unsafe.getInt(c45Var2, j);
                        g4 = gp2.g(i12);
                        i3 = gp2.i(i17);
                        i10 += i3 + g4;
                    }
                    aj7Var = this;
                    break;
                case 13:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        g2 = gp2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    aj7Var = this;
                    c45Var2 = c45Var;
                    break;
                case 14:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        g5 = gp2.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    aj7Var = this;
                    c45Var2 = c45Var;
                    break;
                case 15:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        int i18 = unsafe.getInt(c45Var2, j);
                        g4 = gp2.g(i12);
                        i3 = gp2.h((i18 << 1) ^ (i18 >> 31));
                        i10 += i3 + g4;
                    }
                    aj7Var = this;
                    break;
                case 16:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        long j4 = unsafe.getLong(c45Var2, j);
                        g3 = gp2.g(i12);
                        i2 = gp2.i((j4 << 1) ^ (j4 >> 63));
                        i10 += i2 + g3;
                    }
                    aj7Var = this;
                    break;
                case 17:
                    if (aj7Var.o(c45Var2, i8, i11, i9, i)) {
                        p3 p3Var = (p3) unsafe.getObject(c45Var2, j);
                        bca m2 = aj7Var.m(i8);
                        g8 = gp2.g(i12) << 1;
                        a2 = p3Var.a(m2);
                        c = a2 + g8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    c = eca.c(i12, (List) unsafe.getObject(c45Var2, j));
                    i10 += c;
                    break;
                case 19:
                    c = eca.b(i12, (List) unsafe.getObject(c45Var2, j));
                    i10 += c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(c45Var2, j);
                    Class cls2 = eca.a;
                    if (list.size() != 0) {
                        g9 = (gp2.g(i12) * list.size()) + eca.e(list);
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 21:
                    List list2 = (List) unsafe.getObject(c45Var2, j);
                    Class cls3 = eca.a;
                    size = list2.size();
                    if (size != 0) {
                        i4 = eca.i(list2);
                        g10 = gp2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 22:
                    List list3 = (List) unsafe.getObject(c45Var2, j);
                    Class cls4 = eca.a;
                    size = list3.size();
                    if (size != 0) {
                        i4 = eca.d(list3);
                        g10 = gp2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 23:
                    c = eca.c(i12, (List) unsafe.getObject(c45Var2, j));
                    i10 += c;
                    break;
                case 24:
                    c = eca.b(i12, (List) unsafe.getObject(c45Var2, j));
                    i10 += c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(c45Var2, j);
                    Class cls5 = eca.a;
                    int size5 = list4.size();
                    i10 += size5 == 0 ? 0 : (gp2.g(i12) + 1) * size5;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(c45Var2, j);
                    Class cls6 = eca.a;
                    int size6 = list5.size();
                    if (size6 != 0) {
                        g9 = gp2.g(i12) * size6;
                        if (list5 instanceof if6) {
                            if6 if6Var = (if6) list5;
                            for (int i19 = 0; i19 < size6; i19++) {
                                Object a3 = if6Var.a();
                                if (a3 instanceof k81) {
                                    int size7 = ((k81) a3).size();
                                    g9 = gp2.h(size7) + size7 + g9;
                                } else {
                                    g9 = gp2.f((String) a3) + g9;
                                }
                            }
                        } else {
                            for (int i20 = 0; i20 < size6; i20++) {
                                Object obj = list5.get(i20);
                                if (obj instanceof k81) {
                                    int size8 = ((k81) obj).size();
                                    g9 = gp2.h(size8) + size8 + g9;
                                } else {
                                    g9 = gp2.f((String) obj) + g9;
                                }
                            }
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 27:
                    List list6 = (List) unsafe.getObject(c45Var2, j);
                    bca m3 = aj7Var.m(i8);
                    Class cls7 = eca.a;
                    int size9 = list6.size();
                    if (size9 == 0) {
                        g11 = 0;
                    } else {
                        g11 = gp2.g(i12) * size9;
                        for (int i21 = 0; i21 < size9; i21++) {
                            int a4 = ((p3) list6.get(i21)).a(m3);
                            g11 += gp2.h(a4) + a4;
                        }
                    }
                    i10 += g11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(c45Var2, j);
                    Class cls8 = eca.a;
                    int size10 = list7.size();
                    if (size10 != 0) {
                        g9 = gp2.g(i12) * size10;
                        for (int i22 = 0; i22 < list7.size(); i22++) {
                            int size11 = ((k81) list7.get(i22)).size();
                            g9 += gp2.h(size11) + size11;
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 29:
                    List list8 = (List) unsafe.getObject(c45Var2, j);
                    Class cls9 = eca.a;
                    size = list8.size();
                    if (size != 0) {
                        i4 = eca.h(list8);
                        g10 = gp2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case e38.S /* 30 */:
                    List list9 = (List) unsafe.getObject(c45Var2, j);
                    Class cls10 = eca.a;
                    size = list9.size();
                    if (size != 0) {
                        i4 = eca.a(list9);
                        g10 = gp2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 31:
                    c = eca.b(i12, (List) unsafe.getObject(c45Var2, j));
                    i10 += c;
                    break;
                case 32:
                    c = eca.c(i12, (List) unsafe.getObject(c45Var2, j));
                    i10 += c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(c45Var2, j);
                    Class cls11 = eca.a;
                    size = list10.size();
                    if (size != 0) {
                        i4 = eca.f(list10);
                        g10 = gp2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 34:
                    List list11 = (List) unsafe.getObject(c45Var2, j);
                    Class cls12 = eca.a;
                    size = list11.size();
                    if (size != 0) {
                        i4 = eca.g(list11);
                        g10 = gp2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 35:
                    List list12 = (List) unsafe.getObject(c45Var2, j);
                    Class cls13 = eca.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(c45Var2, j);
                    Class cls14 = eca.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    size2 = eca.e((List) unsafe.getObject(c45Var2, j));
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    size2 = eca.i((List) unsafe.getObject(c45Var2, j));
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    size2 = eca.d((List) unsafe.getObject(c45Var2, j));
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(c45Var2, j);
                    Class cls15 = eca.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(c45Var2, j);
                    Class cls16 = eca.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(c45Var2, j);
                    Class cls17 = eca.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    size2 = eca.h((List) unsafe.getObject(c45Var2, j));
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    size2 = eca.a((List) unsafe.getObject(c45Var2, j));
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(c45Var2, j);
                    Class cls18 = eca.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(c45Var2, j);
                    Class cls19 = eca.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    size2 = eca.f((List) unsafe.getObject(c45Var2, j));
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    size2 = eca.g((List) unsafe.getObject(c45Var2, j));
                    if (size2 > 0) {
                        g12 = gp2.g(i12);
                        i10 = qz6.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(c45Var2, j);
                    bca m4 = aj7Var.m(i8);
                    Class cls20 = eca.a;
                    int size12 = list19.size();
                    if (size12 == 0) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (int i23 = 0; i23 < size12; i23++) {
                            i5 += ((p3) list19.get(i23)).a(m4) + (gp2.g(i12) << 1);
                        }
                    }
                    i10 += i5;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(c45Var2, j);
                    Object obj2 = aj7Var.b[(i8 / 3) << 1];
                    aj7Var.m.getClass();
                    ox6 ox6Var = (ox6) object3;
                    mx6 mx6Var = (mx6) obj2;
                    if (!ox6Var.isEmpty()) {
                        g9 = 0;
                        for (Map.Entry entry : ox6Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            mx6Var.getClass();
                            int g18 = gp2.g(i12);
                            int a5 = mx6.a(mx6Var.a, key, value);
                            g9 = qz6.e(a5, a5, g18, g9);
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case e38.n0 /* 51 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        g = gp2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case e38.o0 /* 52 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        g13 = gp2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case e38.p0 /* 53 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        long z = z(j, c45Var2);
                        g14 = gp2.g(i12);
                        i6 = gp2.i(z);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case e38.q0 /* 54 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        long z2 = z(j, c45Var2);
                        g14 = gp2.g(i12);
                        i6 = gp2.i(z2);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case e38.r0 /* 55 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        int y = y(j, c45Var2);
                        g15 = gp2.g(i12);
                        i7 = gp2.i(y);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        g = gp2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case e38.t0 /* 57 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        g13 = gp2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case e38.u0 /* 58 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        c = gp2.g(i12) + 1;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case e38.v0 /* 59 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        Object object4 = unsafe.getObject(c45Var2, j);
                        if (object4 instanceof k81) {
                            int g19 = gp2.g(i12);
                            int size13 = ((k81) object4).size();
                            f2 = qz6.e(size13, size13, g19, i10);
                        } else {
                            f2 = gp2.f((String) object4) + gp2.g(i12) + i10;
                        }
                        i10 = f2;
                        break;
                    } else {
                        break;
                    }
                case e38.w0 /* 60 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        Object object5 = unsafe.getObject(c45Var2, j);
                        bca m5 = aj7Var.m(i8);
                        Class cls21 = eca.a;
                        g7 = gp2.g(i12);
                        a = ((p3) object5).a(m5);
                        i10 = qz6.e(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case e38.x0 /* 61 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        k81 k81Var2 = (k81) unsafe.getObject(c45Var2, j);
                        int g20 = gp2.g(i12);
                        int size14 = k81Var2.size();
                        i10 = qz6.e(size14, size14, g20, i10);
                        break;
                    } else {
                        break;
                    }
                case e38.y0 /* 62 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        int y2 = y(j, c45Var2);
                        g15 = gp2.g(i12);
                        i7 = gp2.h(y2);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case e38.z0 /* 63 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        int y3 = y(j, c45Var2);
                        g15 = gp2.g(i12);
                        i7 = gp2.i(y3);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        g13 = gp2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        g = gp2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case e38.C0 /* 66 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        int y4 = y(j, c45Var2);
                        g15 = gp2.g(i12);
                        i7 = gp2.h((y4 << 1) ^ (y4 >> 31));
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case e38.D0 /* 67 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        long z3 = z(j, c45Var2);
                        g14 = gp2.g(i12);
                        i6 = gp2.i((z3 << 1) ^ (z3 >> 63));
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case e38.E0 /* 68 */:
                    if (aj7Var.q(i12, i8, c45Var2)) {
                        p3 p3Var2 = (p3) unsafe.getObject(c45Var2, j);
                        bca m6 = aj7Var.m(i8);
                        g8 = gp2.g(i12) << 1;
                        a2 = p3Var2.a(m6);
                        c = a2 + g8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
            }
            i8 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x082c A[Catch: all -> 0x0852, TryCatch #12 {all -> 0x0852, blocks: (B:57:0x0827, B:59:0x082c, B:60:0x0831, B:124:0x04f9, B:127:0x04fe, B:128:0x0516, B:129:0x052e, B:130:0x0546, B:131:0x055e, B:132:0x0576, B:133:0x058e, B:134:0x05a6, B:135:0x05be, B:136:0x05e6, B:137:0x0606, B:138:0x0626, B:139:0x0647, B:140:0x0668, B:141:0x068b, B:142:0x06ab, B:143:0x06c4, B:144:0x06ec, B:145:0x06fd, B:146:0x071f, B:147:0x0740, B:148:0x0761, B:149:0x0781, B:150:0x07a1, B:151:0x07c1, B:152:0x07e4, B:160:0x0806), top: B:56:0x0827 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0837 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x085a A[LOOP:3: B:73:0x0858->B:74:0x085a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0864  */
    @Override // bca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Object obj, uh0 uh0Var, bf4 bf4Var) {
        aj7 aj7Var;
        int[] iArr;
        int i;
        int i2;
        uh0 uh0Var2;
        bf4 bf4Var2;
        int I;
        Unsafe unsafe;
        hk6 hk6Var;
        aj7 aj7Var2 = this;
        Object obj2 = obj;
        uh0 uh0Var3 = uh0Var;
        bf4 bf4Var3 = bf4Var;
        bf4Var3.getClass();
        if (!p(obj2)) {
            po6.i(obj2, "Mutating immutable message: ");
            return;
        }
        fee feeVar = aj7Var2.l;
        int[] iArr2 = aj7Var2.g;
        int i3 = aj7Var2.i;
        int i4 = aj7Var2.h;
        eee eeeVar = null;
        while (true) {
            try {
                int c = uh0Var3.c();
                int A = aj7Var2.A(c);
                if (A >= 0) {
                    int J = aj7Var2.J(A);
                    try {
                        try {
                            I = I(J);
                            unsafe = o;
                            hk6Var = aj7Var2.k;
                        } catch (Throwable th) {
                            th = th;
                            aj7Var = aj7Var2;
                            iArr = iArr2;
                            i2 = i3;
                        }
                    } catch (q46 unused) {
                        aj7Var = aj7Var2;
                        iArr = iArr2;
                        i2 = i3;
                    }
                    switch (I) {
                        case 0:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x = x(J);
                            uh0Var2.B(1);
                            try {
                                try {
                                    ree.c.f(obj, x, ((ep2) uh0Var2.d).h());
                                    obj2 = obj;
                                    aj7Var.G(A, obj2);
                                } catch (q46 unused2) {
                                    obj2 = obj;
                                    try {
                                        feeVar.getClass();
                                        if (eeeVar == null) {
                                        }
                                        if (!fee.b(0, uh0Var2, eeeVar)) {
                                        }
                                        uh0Var3 = uh0Var2;
                                        bf4Var3 = bf4Var2;
                                        iArr2 = iArr;
                                        i3 = i2;
                                        aj7Var2 = aj7Var;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i = i2;
                                        while (i4 < i) {
                                        }
                                        if (eeeVar != null) {
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj;
                                    i = i2;
                                    while (i4 < i) {
                                    }
                                    if (eeeVar != null) {
                                    }
                                    throw th;
                                }
                            } catch (q46 unused3) {
                                obj2 = obj;
                            } catch (Throwable th4) {
                                th = th4;
                                obj2 = obj;
                            }
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                            break;
                        case 1:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x2 = x(J);
                            uh0Var2.B(5);
                            ree.c.g(obj2, x2, ((ep2) uh0Var2.d).l());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 2:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x3 = x(J);
                            uh0Var2.B(0);
                            ree.n(obj2, x3, ((ep2) uh0Var2.d).n());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 3:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x4 = x(J);
                            uh0Var2.B(0);
                            ree.n(obj2, x4, ((ep2) uh0Var2.d).w());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 4:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x5 = x(J);
                            uh0Var2.B(0);
                            ree.m(x5, obj2, ((ep2) uh0Var2.d).m());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 5:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x6 = x(J);
                            uh0Var2.B(1);
                            ree.n(obj2, x6, ((ep2) uh0Var2.d).k());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 6:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x7 = x(J);
                            uh0Var2.B(5);
                            ree.m(x7, obj2, ((ep2) uh0Var2.d).j());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 7:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x8 = x(J);
                            uh0Var2.B(0);
                            ree.c.d(obj2, x8, ((ep2) uh0Var2.d).f());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 8:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            aj7Var.D(J, uh0Var2, obj2);
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 9:
                            aj7Var = aj7Var2;
                            iArr = iArr2;
                            i2 = i3;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            p3 p3Var = (p3) aj7Var.u(A, obj2);
                            bca m = aj7Var.m(A);
                            uh0Var2.B(2);
                            uh0Var2.f(p3Var, m, bf4Var2);
                            unsafe.putObject(obj2, aj7Var.J(A) & 1048575, p3Var);
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 10:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            ree.o(x(J), obj2, uh0Var2.h());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 11:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x9 = x(J);
                            uh0Var2.B(0);
                            ree.m(x9, obj2, ((ep2) uh0Var2.d).v());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 12:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var2.B(0);
                            int i5 = ((ep2) uh0Var2.d).i();
                            aj7Var.l(A);
                            ree.m(x(J), obj2, i5);
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 13:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x10 = x(J);
                            uh0Var2.B(5);
                            ree.m(x10, obj2, ((ep2) uh0Var2.d).o());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 14:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x11 = x(J);
                            uh0Var2.B(1);
                            ree.n(obj2, x11, ((ep2) uh0Var2.d).p());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 15:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x12 = x(J);
                            uh0Var2.B(0);
                            ree.m(x12, obj2, ((ep2) uh0Var2.d).q());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 16:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x13 = x(J);
                            uh0Var2.B(0);
                            ree.n(obj2, x13, ((ep2) uh0Var2.d).r());
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 17:
                            aj7Var = aj7Var2;
                            iArr = iArr2;
                            i2 = i3;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            p3 p3Var2 = (p3) aj7Var.u(A, obj2);
                            bca m2 = aj7Var.m(A);
                            uh0Var2.B(3);
                            uh0Var2.e(p3Var2, m2, bf4Var2);
                            unsafe.putObject(obj2, aj7Var.J(A) & 1048575, p3Var2);
                            aj7Var.G(A, obj2);
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 18:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x14 = x(J);
                            hk6Var.getClass();
                            uh0Var2.j(hk6.a(x14, obj2));
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 19:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x15 = x(J);
                            hk6Var.getClass();
                            uh0Var2.o(hk6.a(x15, obj2));
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 20:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x16 = x(J);
                            hk6Var.getClass();
                            uh0Var2.q(hk6.a(x16, obj2));
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 21:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x17 = x(J);
                            hk6Var.getClass();
                            uh0Var2.x(hk6.a(x17, obj2));
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 22:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x18 = x(J);
                            hk6Var.getClass();
                            uh0Var2.p(hk6.a(x18, obj2));
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 23:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x19 = x(J);
                            hk6Var.getClass();
                            uh0Var2.n(hk6.a(x19, obj2));
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 24:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x20 = x(J);
                            hk6Var.getClass();
                            uh0Var2.m(hk6.a(x20, obj2));
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 25:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            long x21 = x(J);
                            hk6Var.getClass();
                            uh0Var2.g(hk6.a(x21, obj2));
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 26:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            try {
                                aj7Var.E(J, uh0Var2, obj2);
                            } catch (q46 unused4) {
                                feeVar.getClass();
                                if (eeeVar == null) {
                                    eeeVar = fee.a(obj2);
                                }
                                if (!fee.b(0, uh0Var2, eeeVar)) {
                                    int i6 = i2;
                                    while (i4 < i6) {
                                        aj7Var.k(iArr[i4], obj2, eeeVar);
                                        i4++;
                                    }
                                    if (eeeVar == null) {
                                        return;
                                    }
                                    ((c45) obj2).unknownFields = eeeVar;
                                    return;
                                }
                                uh0Var3 = uh0Var2;
                                bf4Var3 = bf4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                aj7Var2 = aj7Var;
                            }
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 27:
                            iArr = iArr2;
                            i2 = i3;
                            try {
                                aj7Var2.C(obj2, J, uh0Var3, aj7Var2.m(A), bf4Var);
                                uh0Var2 = uh0Var3;
                                bf4Var2 = bf4Var;
                                aj7Var = aj7Var2;
                            } catch (q46 unused5) {
                                uh0Var2 = uh0Var3;
                                bf4Var2 = bf4Var;
                                aj7Var = aj7Var2;
                                feeVar.getClass();
                                if (eeeVar == null) {
                                }
                                if (!fee.b(0, uh0Var2, eeeVar)) {
                                }
                                uh0Var3 = uh0Var2;
                                bf4Var3 = bf4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                aj7Var2 = aj7Var;
                            }
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                            break;
                        case 28:
                            iArr = iArr2;
                            i2 = i3;
                            long x22 = x(J);
                            hk6Var.getClass();
                            uh0Var3.i(hk6.a(x22, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 29:
                            iArr = iArr2;
                            i2 = i3;
                            long x23 = x(J);
                            hk6Var.getClass();
                            uh0Var3.w(hk6.a(x23, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.S /* 30 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x24 = x(J);
                            hk6Var.getClass();
                            c46 a = hk6.a(x24, obj2);
                            uh0Var3.k(a);
                            aj7Var2.l(A);
                            eca.j(obj2, c, a, eeeVar, feeVar);
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 31:
                            iArr = iArr2;
                            i2 = i3;
                            long x25 = x(J);
                            hk6Var.getClass();
                            uh0Var3.r(hk6.a(x25, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 32:
                            iArr = iArr2;
                            i2 = i3;
                            long x26 = x(J);
                            hk6Var.getClass();
                            uh0Var3.s(hk6.a(x26, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 33:
                            iArr = iArr2;
                            i2 = i3;
                            long x27 = x(J);
                            hk6Var.getClass();
                            uh0Var3.t(hk6.a(x27, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 34:
                            iArr = iArr2;
                            i2 = i3;
                            long x28 = x(J);
                            hk6Var.getClass();
                            uh0Var3.u(hk6.a(x28, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 35:
                            iArr = iArr2;
                            i2 = i3;
                            long x29 = x(J);
                            hk6Var.getClass();
                            uh0Var3.j(hk6.a(x29, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 36:
                            iArr = iArr2;
                            i2 = i3;
                            long x30 = x(J);
                            hk6Var.getClass();
                            uh0Var3.o(hk6.a(x30, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 37:
                            iArr = iArr2;
                            i2 = i3;
                            long x31 = x(J);
                            hk6Var.getClass();
                            uh0Var3.q(hk6.a(x31, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 38:
                            iArr = iArr2;
                            i2 = i3;
                            long x32 = x(J);
                            hk6Var.getClass();
                            uh0Var3.x(hk6.a(x32, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 39:
                            iArr = iArr2;
                            i2 = i3;
                            long x33 = x(J);
                            hk6Var.getClass();
                            uh0Var3.p(hk6.a(x33, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 40:
                            iArr = iArr2;
                            i2 = i3;
                            long x34 = x(J);
                            hk6Var.getClass();
                            uh0Var3.n(hk6.a(x34, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 41:
                            iArr = iArr2;
                            i2 = i3;
                            long x35 = x(J);
                            hk6Var.getClass();
                            uh0Var3.m(hk6.a(x35, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 42:
                            iArr = iArr2;
                            i2 = i3;
                            long x36 = x(J);
                            hk6Var.getClass();
                            uh0Var3.g(hk6.a(x36, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 43:
                            iArr = iArr2;
                            i2 = i3;
                            long x37 = x(J);
                            hk6Var.getClass();
                            uh0Var3.w(hk6.a(x37, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 44:
                            iArr = iArr2;
                            i2 = i3;
                            long x38 = x(J);
                            hk6Var.getClass();
                            c46 a2 = hk6.a(x38, obj2);
                            uh0Var3.k(a2);
                            aj7Var2.l(A);
                            eca.j(obj2, c, a2, eeeVar, feeVar);
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 45:
                            iArr = iArr2;
                            i2 = i3;
                            long x39 = x(J);
                            hk6Var.getClass();
                            uh0Var3.r(hk6.a(x39, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 46:
                            iArr = iArr2;
                            i2 = i3;
                            long x40 = x(J);
                            hk6Var.getClass();
                            uh0Var3.s(hk6.a(x40, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 47:
                            iArr = iArr2;
                            i2 = i3;
                            long x41 = x(J);
                            hk6Var.getClass();
                            uh0Var3.t(hk6.a(x41, obj2));
                            bf4Var2 = bf4Var;
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 48:
                            iArr = iArr2;
                            i2 = i3;
                            try {
                                long x42 = x(J);
                                hk6Var.getClass();
                                uh0Var3.u(hk6.a(x42, obj2));
                                bf4Var2 = bf4Var;
                                aj7Var = aj7Var2;
                                uh0Var2 = uh0Var3;
                            } catch (q46 unused6) {
                                bf4Var2 = bf4Var;
                                aj7Var = aj7Var2;
                                uh0Var2 = uh0Var3;
                                feeVar.getClass();
                                if (eeeVar == null) {
                                }
                                if (!fee.b(0, uh0Var2, eeeVar)) {
                                }
                                uh0Var3 = uh0Var2;
                                bf4Var3 = bf4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                aj7Var2 = aj7Var;
                            }
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                            break;
                        case 49:
                            iArr = iArr2;
                            i2 = i3;
                            obj2 = obj;
                            try {
                                aj7Var2.B(obj2, x(J), uh0Var, aj7Var2.m(A), bf4Var);
                                uh0Var3 = uh0Var;
                                bf4Var2 = bf4Var;
                                aj7Var = aj7Var2;
                                uh0Var2 = uh0Var3;
                            } catch (q46 unused7) {
                                bf4Var2 = bf4Var;
                                aj7Var = aj7Var2;
                                uh0Var2 = uh0Var;
                                feeVar.getClass();
                                if (eeeVar == null) {
                                }
                                if (!fee.b(0, uh0Var2, eeeVar)) {
                                }
                                uh0Var3 = uh0Var2;
                                bf4Var3 = bf4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                aj7Var2 = aj7Var;
                            }
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                            break;
                        case 50:
                            iArr = iArr2;
                            i2 = i3;
                            try {
                                aj7Var2.r(obj2, A, aj7Var2.b[(A / 3) << 1], bf4Var3, uh0Var3);
                                obj2 = obj;
                                uh0Var2 = uh0Var;
                                bf4Var2 = bf4Var;
                                aj7Var = aj7Var2;
                            } catch (q46 unused8) {
                                obj2 = obj;
                                uh0Var2 = uh0Var;
                                bf4Var2 = bf4Var;
                                aj7Var = aj7Var2;
                                feeVar.getClass();
                                if (eeeVar == null) {
                                }
                                if (!fee.b(0, uh0Var2, eeeVar)) {
                                }
                                uh0Var3 = uh0Var2;
                                bf4Var3 = bf4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                aj7Var2 = aj7Var;
                            } catch (Throwable th5) {
                                th = th5;
                                obj2 = obj;
                                aj7Var = aj7Var2;
                                i = i2;
                                while (i4 < i) {
                                }
                                if (eeeVar != null) {
                                }
                                throw th;
                            }
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                            break;
                        case e38.n0 /* 51 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x43 = x(J);
                            uh0Var3.B(1);
                            ree.o(x43, obj2, Double.valueOf(((ep2) uh0Var3.d).h()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.o0 /* 52 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x44 = x(J);
                            uh0Var3.B(5);
                            ree.o(x44, obj2, Float.valueOf(((ep2) uh0Var3.d).l()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.p0 /* 53 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x45 = x(J);
                            uh0Var3.B(0);
                            ree.o(x45, obj2, Long.valueOf(((ep2) uh0Var3.d).n()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.q0 /* 54 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x46 = x(J);
                            uh0Var3.B(0);
                            ree.o(x46, obj2, Long.valueOf(((ep2) uh0Var3.d).w()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.r0 /* 55 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x47 = x(J);
                            uh0Var3.B(0);
                            ree.o(x47, obj2, Integer.valueOf(((ep2) uh0Var3.d).m()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 56:
                            iArr = iArr2;
                            i2 = i3;
                            long x48 = x(J);
                            uh0Var3.B(1);
                            ree.o(x48, obj2, Long.valueOf(((ep2) uh0Var3.d).k()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.t0 /* 57 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x49 = x(J);
                            uh0Var3.B(5);
                            ree.o(x49, obj2, Integer.valueOf(((ep2) uh0Var3.d).j()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.u0 /* 58 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x50 = x(J);
                            uh0Var3.B(0);
                            ree.o(x50, obj2, Boolean.valueOf(((ep2) uh0Var3.d).f()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.v0 /* 59 */:
                            iArr = iArr2;
                            i2 = i3;
                            aj7Var2.D(J, uh0Var3, obj2);
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.w0 /* 60 */:
                            iArr = iArr2;
                            i2 = i3;
                            p3 p3Var3 = (p3) aj7Var2.v(c, A, obj2);
                            bca m3 = aj7Var2.m(A);
                            uh0Var3.B(2);
                            uh0Var3.f(p3Var3, m3, bf4Var3);
                            unsafe.putObject(obj2, aj7Var2.J(A) & 1048575, p3Var3);
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.x0 /* 61 */:
                            iArr = iArr2;
                            i2 = i3;
                            ree.o(x(J), obj2, uh0Var3.h());
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.y0 /* 62 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x51 = x(J);
                            uh0Var3.B(0);
                            ree.o(x51, obj2, Integer.valueOf(((ep2) uh0Var3.d).v()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.z0 /* 63 */:
                            iArr = iArr2;
                            i2 = i3;
                            uh0Var3.B(0);
                            int i7 = ((ep2) uh0Var3.d).i();
                            aj7Var2.l(A);
                            ree.o(x(J), obj2, Integer.valueOf(i7));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 64:
                            iArr = iArr2;
                            i2 = i3;
                            long x52 = x(J);
                            uh0Var3.B(5);
                            ree.o(x52, obj2, Integer.valueOf(((ep2) uh0Var3.d).o()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case 65:
                            iArr = iArr2;
                            i2 = i3;
                            long x53 = x(J);
                            uh0Var3.B(1);
                            ree.o(x53, obj2, Long.valueOf(((ep2) uh0Var3.d).p()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.C0 /* 66 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x54 = x(J);
                            uh0Var3.B(0);
                            ree.o(x54, obj2, Integer.valueOf(((ep2) uh0Var3.d).q()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.D0 /* 67 */:
                            iArr = iArr2;
                            i2 = i3;
                            long x55 = x(J);
                            uh0Var3.B(0);
                            ree.o(x55, obj2, Long.valueOf(((ep2) uh0Var3.d).r()));
                            aj7Var2.H(c, A, obj2);
                            aj7Var = aj7Var2;
                            uh0Var2 = uh0Var3;
                            bf4Var2 = bf4Var3;
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                        case e38.E0 /* 68 */:
                            try {
                                p3 p3Var4 = (p3) aj7Var2.v(c, A, obj2);
                                bca m4 = aj7Var2.m(A);
                                uh0Var3.B(3);
                                uh0Var3.e(p3Var4, m4, bf4Var3);
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    try {
                                        unsafe.putObject(obj2, aj7Var2.J(A) & 1048575, p3Var4);
                                        aj7Var2.H(c, A, obj2);
                                        aj7Var = aj7Var2;
                                        uh0Var2 = uh0Var3;
                                        bf4Var2 = bf4Var3;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        aj7Var = aj7Var2;
                                        i = i2;
                                        while (i4 < i) {
                                            aj7Var.k(iArr[i4], obj2, eeeVar);
                                            i4++;
                                        }
                                        if (eeeVar != null) {
                                            feeVar.getClass();
                                            ((c45) obj2).unknownFields = eeeVar;
                                        }
                                        throw th;
                                    }
                                } catch (q46 unused9) {
                                    aj7Var = aj7Var2;
                                    uh0Var2 = uh0Var3;
                                    bf4Var2 = bf4Var3;
                                    feeVar.getClass();
                                    if (eeeVar == null) {
                                    }
                                    if (!fee.b(0, uh0Var2, eeeVar)) {
                                    }
                                    uh0Var3 = uh0Var2;
                                    bf4Var3 = bf4Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    aj7Var2 = aj7Var;
                                }
                            } catch (q46 unused10) {
                                iArr = iArr2;
                                i2 = i3;
                            } catch (Throwable th7) {
                                th = th7;
                                iArr = iArr2;
                                i2 = i3;
                            }
                            uh0Var3 = uh0Var2;
                            bf4Var3 = bf4Var2;
                            iArr2 = iArr;
                            i3 = i2;
                            aj7Var2 = aj7Var;
                            break;
                        default:
                            if (eeeVar == null) {
                                feeVar.getClass();
                                eeeVar = fee.a(obj2);
                            }
                            feeVar.getClass();
                            if (fee.b(0, uh0Var3, eeeVar)) {
                                aj7Var = aj7Var2;
                                iArr = iArr2;
                                i2 = i3;
                                uh0Var2 = uh0Var3;
                                bf4Var2 = bf4Var3;
                                uh0Var3 = uh0Var2;
                                bf4Var3 = bf4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                aj7Var2 = aj7Var;
                            } else {
                                while (i4 < i3) {
                                    aj7Var2.k(iArr2[i4], obj2, eeeVar);
                                    i4++;
                                }
                                if (eeeVar == null) {
                                    return;
                                }
                            }
                            break;
                    }
                } else if (c == Integer.MAX_VALUE) {
                    while (i4 < i3) {
                        aj7Var2.k(iArr2[i4], obj2, eeeVar);
                        i4++;
                    }
                    if (eeeVar == null) {
                        return;
                    } else {
                        feeVar.getClass();
                    }
                } else {
                    feeVar.getClass();
                    if (eeeVar == null) {
                        eeeVar = fee.a(obj2);
                    }
                    if (!fee.b(0, uh0Var3, eeeVar)) {
                        while (i4 < i3) {
                            aj7Var2.k(iArr2[i4], obj2, eeeVar);
                            i4++;
                        }
                        if (eeeVar == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                aj7Var = aj7Var2;
                iArr = iArr2;
                i = i3;
            }
        }
    }

    public final boolean j(c45 c45Var, c45 c45Var2, int i) {
        return n(i, c45Var) == n(i, c45Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (ree.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        zwd.f();
    }

    public final bca m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        bca bcaVar = (bca) objArr[i2];
        if (bcaVar != null) {
            return bcaVar;
        }
        bca a = ce9.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00ef A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int J = J(i);
            long j2 = 1048575 & J;
            switch (I(J)) {
                case 0:
                    return Double.doubleToRawLongBits(ree.c.b(j2, obj)) != 0;
                case 1:
                    if (Float.floatToRawIntBits(ree.c.c(j2, obj)) != 0) {
                    }
                    break;
                case 2:
                    if (ree.g(j2, obj) != 0) {
                    }
                    break;
                case 3:
                    if (ree.g(j2, obj) != 0) {
                    }
                    break;
                case 4:
                    if (ree.f(j2, obj) != 0) {
                    }
                    break;
                case 5:
                    if (ree.g(j2, obj) != 0) {
                    }
                    break;
                case 6:
                    if (ree.f(j2, obj) != 0) {
                    }
                    break;
                case 7:
                    return ree.c.a(j2, obj);
                case 8:
                    Object h = ree.h(j2, obj);
                    if (h instanceof String) {
                        return !((String) h).isEmpty();
                    }
                    if (h instanceof k81) {
                        return !k81.c.equals(h);
                    }
                    lf8.d();
                    return false;
                case 9:
                    if (ree.h(j2, obj) != null) {
                    }
                    break;
                case 10:
                    return !k81.c.equals(ree.h(j2, obj));
                case 11:
                    if (ree.f(j2, obj) != 0) {
                    }
                    break;
                case 12:
                    if (ree.f(j2, obj) != 0) {
                    }
                    break;
                case 13:
                    if (ree.f(j2, obj) != 0) {
                    }
                    break;
                case 14:
                    if (ree.g(j2, obj) != 0) {
                    }
                    break;
                case 15:
                    if (ree.f(j2, obj) != 0) {
                    }
                    break;
                case 16:
                    if (ree.g(j2, obj) != 0) {
                    }
                    break;
                case 17:
                    if (ree.h(j2, obj) != null) {
                    }
                    break;
                default:
                    lf8.d();
                    return false;
            }
        } else {
            if ((ree.f(j, obj) & (1 << (i2 >>> 20))) != 0) {
            }
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? n(i, obj) : (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return ree.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        r9.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(Object obj, int i, Object obj2, bf4 bf4Var, uh0 uh0Var) {
        long J = J(i) & 1048575;
        Object h = ree.h(J, obj);
        px6 px6Var = this.m;
        if (h == null) {
            px6Var.getClass();
            h = ox6.b.c();
            ree.o(J, obj, h);
        } else {
            px6Var.getClass();
            if (!((ox6) h).a) {
                Object c = ox6.b.c();
                px6.a(c, h);
                ree.o(J, obj, c);
                h = c;
            }
        }
        px6Var.getClass();
        ox6 ox6Var = (ox6) h;
        t63 t63Var = ((mx6) obj2).a;
        uh0Var.B(2);
        ep2 ep2Var = (ep2) uh0Var.d;
        int e = ep2Var.e(ep2Var.v());
        h19 h19Var = (h19) t63Var.d;
        Object obj3 = "";
        Object obj4 = h19Var;
        while (true) {
            try {
                int c2 = uh0Var.c();
                if (c2 == Integer.MAX_VALUE || ep2Var.c()) {
                    break;
                }
                if (c2 == 1) {
                    obj3 = uh0Var.l((faf) t63Var.b, null, null);
                } else if (c2 != 2) {
                    try {
                        if (!uh0Var.D()) {
                            throw new r46("Unable to parse map entry.");
                        }
                        continue;
                    } catch (q46 unused) {
                        if (!uh0Var.D()) {
                            throw new r46("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj4 = uh0Var.l((haf) t63Var.c, h19Var.getClass(), bf4Var);
                }
            } finally {
                ep2Var.d(e);
            }
        }
    }

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            bca m = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    c45 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                c45 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            bca m = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    c45 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                c45 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        bca m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        c45 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        bca m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        c45 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}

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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class e97 implements zy9 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final xw4 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final fp7 j;
    public final la6 k;
    public final yec l;
    public final nn6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public e97(int[] iArr, Object[] objArr, int i, int i2, xw4 xw4Var, int[] iArr2, int i3, int i4, fp7 fp7Var, la6 la6Var, yec yecVar, c94 c94Var, nn6 nn6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = zo8.A(xw4Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = fp7Var;
        this.k = la6Var;
        this.l = yecVar;
        this.e = xw4Var;
        this.m = nn6Var;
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
            StringBuilder p = zo8.p("Field ", str, " for ");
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
        if (obj instanceof xw4) {
            return ((xw4) obj).g();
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
    public static e97 w(n79 n79Var, fp7 fp7Var, la6 la6Var, yec yecVar, c94 c94Var, nn6 nn6Var) {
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
        if (!(n79Var instanceof n79)) {
            nic.d();
            return null;
        }
        String str = n79Var.b;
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
        Object[] objArr = n79Var.c;
        Class<?> cls = n79Var.a.getClass();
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
            int i78 = charAt24 & or7.d4;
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
                    if (i86 == 12 && (zo8.c(n79Var.a(), 1) || (charAt24 & 2048) != 0)) {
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
                        if (n79Var.a() == 1 || (charAt24 & 2048) != 0) {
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
        return new e97(iArr4, objArr2, i2, i5, n79Var.a, iArr, i7, i65, fp7Var, la6Var, yecVar, c94Var, nn6Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) ifc.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) ifc.h(j, obj)).longValue();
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

    public final void B(Object obj, long j, mf0 mf0Var, zy9 zy9Var, b94 b94Var) {
        int u;
        this.k.getClass();
        ou5 a = la6.a(j, obj);
        yl2 yl2Var = (yl2) mf0Var.d;
        int i = mf0Var.a;
        if ((i & 7) != 3) {
            throw bv5.b();
        }
        do {
            xw4 a2 = zy9Var.a();
            mf0Var.e(a2, zy9Var, b94Var);
            zy9Var.c(a2);
            a.add(a2);
            if (yl2Var.c() || mf0Var.c != 0) {
                return;
            } else {
                u = yl2Var.u();
            }
        } while (u == i);
        mf0Var.c = u;
    }

    public final void C(Object obj, int i, mf0 mf0Var, zy9 zy9Var, b94 b94Var) {
        int u;
        this.k.getClass();
        ou5 a = la6.a(i & 1048575, obj);
        yl2 yl2Var = (yl2) mf0Var.d;
        int i2 = mf0Var.a;
        if ((i2 & 7) != 2) {
            throw bv5.b();
        }
        do {
            xw4 a2 = zy9Var.a();
            mf0Var.f(a2, zy9Var, b94Var);
            zy9Var.c(a2);
            a.add(a2);
            if (yl2Var.c() || mf0Var.c != 0) {
                return;
            } else {
                u = yl2Var.u();
            }
        } while (u == i2);
        mf0Var.c = u;
    }

    public final void D(int i, mf0 mf0Var, Object obj) {
        yl2 yl2Var = (yl2) mf0Var.d;
        if ((536870912 & i) != 0) {
            mf0Var.B(2);
            ifc.o(i & 1048575, obj, yl2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (!this.f) {
            ifc.o(i2, obj, mf0Var.h());
        } else {
            mf0Var.B(2);
            ifc.o(i2, obj, yl2Var.s());
        }
    }

    public final void E(int i, mf0 mf0Var, Object obj) {
        boolean z = (536870912 & i) != 0;
        la6 la6Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            la6Var.getClass();
            mf0Var.v(la6.a(i2, obj), true);
        } else {
            la6Var.getClass();
            mf0Var.v(la6.a(i2, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        ifc.m(j, obj, ifc.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        ifc.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override // zy9
    public final xw4 a() {
        this.j.getClass();
        return this.e.i();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // zy9
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            te6.h(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                cz9.k(this.l, obj, obj2);
                return;
            }
            int J = J(i);
            long j = 1048575 & J;
            int i2 = iArr[i];
            switch (I(J)) {
                case 0:
                    if (n(i, obj2)) {
                        hfc hfcVar = ifc.c;
                        obj3 = obj;
                        hfcVar.f(obj3, j, hfcVar.b(j, obj2));
                        G(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (n(i, obj2)) {
                        hfc hfcVar2 = ifc.c;
                        hfcVar2.g(obj, j, hfcVar2.c(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        ifc.n(obj, j, ifc.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        ifc.n(obj, j, ifc.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        ifc.m(j, obj, ifc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        ifc.n(obj, j, ifc.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        ifc.m(j, obj, ifc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        hfc hfcVar3 = ifc.c;
                        hfcVar3.d(obj, j, hfcVar3.a(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        ifc.o(j, obj, ifc.h(j, obj2));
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
                        ifc.o(j, obj, ifc.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        ifc.m(j, obj, ifc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        ifc.m(j, obj, ifc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        ifc.m(j, obj, ifc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        ifc.n(obj, j, ifc.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        ifc.m(j, obj, ifc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        ifc.n(obj, j, ifc.g(j, obj2));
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
                case or7.S /* 30 */:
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
                    ou5 ou5Var = (ou5) ifc.h(j, obj);
                    ou5 ou5Var2 = (ou5) ifc.h(j, obj2);
                    int size = ou5Var.size();
                    int size2 = ou5Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((t3) ou5Var).a) {
                            ou5Var = ((i19) ou5Var).j(size2 + size);
                        }
                        ou5Var.addAll(ou5Var2);
                    }
                    if (size > 0) {
                        ou5Var2 = ou5Var;
                    }
                    ifc.o(j, obj, ou5Var2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = cz9.a;
                    Object h = ifc.h(j, obj);
                    Object h2 = ifc.h(j, obj2);
                    this.m.getClass();
                    ifc.o(j, obj, nn6.a(h, h2));
                    obj3 = obj;
                    break;
                case or7.n0 /* 51 */:
                case or7.o0 /* 52 */:
                case or7.p0 /* 53 */:
                case or7.q0 /* 54 */:
                case or7.r0 /* 55 */:
                case 56:
                case or7.t0 /* 57 */:
                case or7.u0 /* 58 */:
                case or7.v0 /* 59 */:
                    if (q(i2, i, obj2)) {
                        ifc.o(j, obj, ifc.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case or7.w0 /* 60 */:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case or7.x0 /* 61 */:
                case or7.y0 /* 62 */:
                case or7.z0 /* 63 */:
                case 64:
                case 65:
                case or7.C0 /* 66 */:
                case or7.D0 /* 67 */:
                    if (q(i2, i, obj2)) {
                        ifc.o(j, obj, ifc.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case or7.E0 /* 68 */:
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

    @Override // zy9
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof xw4) {
                xw4 xw4Var = (xw4) obj;
                xw4Var.k(ConnectionsManager.DEFAULT_DATACENTER_ID);
                xw4Var.memoizedHashCode = 0;
                xw4Var.h();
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
                            case or7.S /* 30 */:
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
                                t3 t3Var = (t3) ((ou5) ifc.h(j, obj));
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
                                    ((mn6) object).a = false;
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
            xec xecVar = ((xw4) obj).unknownFields;
            if (xecVar.e) {
                xecVar.e = false;
            }
        }
    }

    @Override // zy9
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
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(ifc.h(J & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (q(i8, i2, obj) && !m(i2).d(ifc.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (I != 49) {
                            if (I == 50) {
                                Object h = ifc.h(J & 1048575, obj);
                                this.m.getClass();
                                mn6 mn6Var = (mn6) h;
                                if (mn6Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((s8d) ((ln6) this.b[(i2 / 3) << 1]).a.c).a == v8d.r) {
                                        zy9 zy9Var = null;
                                        for (Object obj2 : mn6Var.values()) {
                                            if (zy9Var == null) {
                                                zy9Var = h19.c.a(obj2.getClass());
                                            }
                                            if (!zy9Var.d(obj2)) {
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
                    List list = (List) ifc.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        zy9 m = m(i2);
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
    
        if (cz9.l(ifc.h(r7, r12), ifc.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        if (ifc.g(r7, r12) == ifc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (ifc.f(r7, r12) == ifc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
    
        if (ifc.g(r7, r12) == ifc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
    
        if (ifc.f(r7, r12) == ifc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        if (ifc.f(r7, r12) == ifc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d9, code lost:
    
        if (ifc.f(r7, r12) == ifc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ef, code lost:
    
        if (cz9.l(ifc.h(r7, r12), ifc.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0105, code lost:
    
        if (cz9.l(ifc.h(r7, r12), ifc.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
    
        if (cz9.l(ifc.h(r7, r12), ifc.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012f, code lost:
    
        if (r5.a(r7, r12) == r5.a(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0141, code lost:
    
        if (ifc.f(r7, r12) == ifc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0155, code lost:
    
        if (ifc.g(r7, r12) == ifc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0167, code lost:
    
        if (ifc.f(r7, r12) == ifc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017a, code lost:
    
        if (ifc.g(r7, r12) == ifc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018d, code lost:
    
        if (ifc.g(r7, r12) == ifc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.c(r7, r12)) == java.lang.Float.floatToIntBits(r5.c(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c5, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.b(r7, r12)) != java.lang.Double.doubleToLongBits(r5.b(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (cz9.l(ifc.h(r7, r12), ifc.h(r7, r13)) != false) goto L105;
     */
    @Override // zy9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(xw4 xw4Var, xw4 xw4Var2) {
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
                        if (j(xw4Var, xw4Var2, i)) {
                            hfc hfcVar = ifc.c;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (j(xw4Var, xw4Var2, i)) {
                            hfc hfcVar2 = ifc.c;
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (j(xw4Var, xw4Var2, i)) {
                            hfc hfcVar3 = ifc.c;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (j(xw4Var, xw4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (j(xw4Var, xw4Var2, i)) {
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
                    case or7.S /* 30 */:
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
                        z = cz9.l(ifc.h(j, xw4Var), ifc.h(j, xw4Var2));
                        break;
                    case 50:
                        z = cz9.l(ifc.h(j, xw4Var), ifc.h(j, xw4Var2));
                        break;
                    case or7.n0 /* 51 */:
                    case or7.o0 /* 52 */:
                    case or7.p0 /* 53 */:
                    case or7.q0 /* 54 */:
                    case or7.r0 /* 55 */:
                    case 56:
                    case or7.t0 /* 57 */:
                    case or7.u0 /* 58 */:
                    case or7.v0 /* 59 */:
                    case or7.w0 /* 60 */:
                    case or7.x0 /* 61 */:
                    case or7.y0 /* 62 */:
                    case or7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case or7.C0 /* 66 */:
                    case or7.D0 /* 67 */:
                    case or7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (ifc.f(j2, xw4Var) == ifc.f(j2, xw4Var2)) {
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
                if (xw4Var.unknownFields.equals(xw4Var2.unknownFields)) {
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
    @Override // zy9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(xw4 xw4Var) {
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
                    b = pu5.b(Double.doubleToLongBits(ifc.c.b(j, xw4Var)));
                    i3 = b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    b = Float.floatToIntBits(ifc.c.c(j, xw4Var));
                    i3 = b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    b = pu5.b(ifc.g(j, xw4Var));
                    i3 = b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    b = pu5.b(ifc.g(j, xw4Var));
                    i3 = b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    b = ifc.f(j, xw4Var);
                    i3 = b + i;
                    break;
                case 5:
                    i = i3 * 53;
                    b = pu5.b(ifc.g(j, xw4Var));
                    i3 = b + i;
                    break;
                case 6:
                    i = i3 * 53;
                    b = ifc.f(j, xw4Var);
                    i3 = b + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean a = ifc.c.a(j, xw4Var);
                    Charset charset = pu5.a;
                    break;
                case 8:
                    i = i3 * 53;
                    b = ((String) ifc.h(j, xw4Var)).hashCode();
                    i3 = b + i;
                    break;
                case 9:
                    Object h = ifc.h(j, xw4Var);
                    if (h != null) {
                        i7 = h.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    b = ifc.h(j, xw4Var).hashCode();
                    i3 = b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    b = ifc.f(j, xw4Var);
                    i3 = b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    b = ifc.f(j, xw4Var);
                    i3 = b + i;
                    break;
                case 13:
                    i = i3 * 53;
                    b = ifc.f(j, xw4Var);
                    i3 = b + i;
                    break;
                case 14:
                    i = i3 * 53;
                    b = pu5.b(ifc.g(j, xw4Var));
                    i3 = b + i;
                    break;
                case 15:
                    i = i3 * 53;
                    b = ifc.f(j, xw4Var);
                    i3 = b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    b = pu5.b(ifc.g(j, xw4Var));
                    i3 = b + i;
                    break;
                case 17:
                    Object h2 = ifc.h(j, xw4Var);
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
                case or7.S /* 30 */:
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
                    b = ifc.h(j, xw4Var).hashCode();
                    i3 = b + i;
                    break;
                case 50:
                    i = i3 * 53;
                    b = ifc.h(j, xw4Var).hashCode();
                    i3 = b + i;
                    break;
                case or7.n0 /* 51 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = pu5.b(Double.doubleToLongBits(((Double) ifc.h(j, xw4Var)).doubleValue()));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.o0 /* 52 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = Float.floatToIntBits(((Float) ifc.h(j, xw4Var)).floatValue());
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.p0 /* 53 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = pu5.b(z(j, xw4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.q0 /* 54 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = pu5.b(z(j, xw4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.r0 /* 55 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = y(j, xw4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = pu5.b(z(j, xw4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.t0 /* 57 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = y(j, xw4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.u0 /* 58 */:
                    if (q(i5, i4, xw4Var)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) ifc.h(j, xw4Var)).booleanValue();
                        Charset charset2 = pu5.a;
                        break;
                    } else {
                        break;
                    }
                case or7.v0 /* 59 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = ((String) ifc.h(j, xw4Var)).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.w0 /* 60 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = ifc.h(j, xw4Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.x0 /* 61 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = ifc.h(j, xw4Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.y0 /* 62 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = y(j, xw4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.z0 /* 63 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = y(j, xw4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = y(j, xw4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = pu5.b(z(j, xw4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.C0 /* 66 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = y(j, xw4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.D0 /* 67 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = pu5.b(z(j, xw4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case or7.E0 /* 68 */:
                    if (q(i5, i4, xw4Var)) {
                        i = i3 * 53;
                        b = ifc.h(j, xw4Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return xw4Var.unknownFields.hashCode() + (i3 * 53);
    }

    @Override // zy9
    public final int g(xw4 xw4Var) {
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
        e97 e97Var = this;
        xw4 xw4Var2 = xw4Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = e97Var.a;
            if (i8 >= iArr.length) {
                e97Var.l.getClass();
                return xw4Var2.unknownFields.b() + i10;
            }
            int J = e97Var.J(i8);
            int I = I(J);
            int i12 = iArr[i8];
            int i13 = iArr[i8 + 2];
            int i14 = i13 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i14 != i11) {
                    i9 = i14 == 1048575 ? 0 : unsafe.getInt(xw4Var2, i14);
                    i11 = i14;
                }
                i = 1 << (i13 >>> 20);
            } else {
                i = 0;
            }
            long j = J & 1048575;
            if (I >= rc4.b.a) {
                byte b = rc4.c.a;
            }
            switch (I) {
                case 0:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        g = am2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        g2 = am2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    e97Var = this;
                    xw4Var2 = xw4Var;
                    break;
                case 2:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        long j2 = unsafe.getLong(xw4Var2, j);
                        g3 = am2.g(i12);
                        i2 = am2.i(j2);
                        i10 += i2 + g3;
                    }
                    e97Var = this;
                    break;
                case 3:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        long j3 = unsafe.getLong(xw4Var2, j);
                        g3 = am2.g(i12);
                        i2 = am2.i(j3);
                        i10 += i2 + g3;
                    }
                    e97Var = this;
                    break;
                case 4:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        int i15 = unsafe.getInt(xw4Var2, j);
                        g4 = am2.g(i12);
                        i3 = am2.i(i15);
                        i10 += i3 + g4;
                    }
                    e97Var = this;
                    break;
                case 5:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        g5 = am2.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    e97Var = this;
                    xw4Var2 = xw4Var;
                    break;
                case 6:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        g2 = am2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    e97Var = this;
                    xw4Var2 = xw4Var;
                    break;
                case 7:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        g6 = am2.g(i12) + 1;
                        i10 += g6;
                    }
                    e97Var = this;
                    xw4Var2 = xw4Var;
                    break;
                case 8:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        Object object = unsafe.getObject(xw4Var2, j);
                        if (object instanceof z51) {
                            int g16 = am2.g(i12);
                            int size3 = ((z51) object).size();
                            f = rw6.f(size3, size3, g16, i10);
                        } else {
                            f = am2.f((String) object) + am2.g(i12) + i10;
                        }
                        i10 = f;
                    }
                    e97Var = this;
                    break;
                case 9:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        Object object2 = unsafe.getObject(xw4Var2, j);
                        zy9 m = e97Var.m(i8);
                        Class cls = cz9.a;
                        g7 = am2.g(i12);
                        a = ((p3) object2).a(m);
                        i10 = rw6.f(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        z51 z51Var = (z51) unsafe.getObject(xw4Var2, j);
                        int g17 = am2.g(i12);
                        int size4 = z51Var.size();
                        i10 = rw6.f(size4, size4, g17, i10);
                    }
                    e97Var = this;
                    break;
                case 11:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        int i16 = unsafe.getInt(xw4Var2, j);
                        g4 = am2.g(i12);
                        i3 = am2.h(i16);
                        i10 += i3 + g4;
                    }
                    e97Var = this;
                    break;
                case 12:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        int i17 = unsafe.getInt(xw4Var2, j);
                        g4 = am2.g(i12);
                        i3 = am2.i(i17);
                        i10 += i3 + g4;
                    }
                    e97Var = this;
                    break;
                case 13:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        g2 = am2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    e97Var = this;
                    xw4Var2 = xw4Var;
                    break;
                case 14:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        g5 = am2.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    e97Var = this;
                    xw4Var2 = xw4Var;
                    break;
                case 15:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        int i18 = unsafe.getInt(xw4Var2, j);
                        g4 = am2.g(i12);
                        i3 = am2.h((i18 << 1) ^ (i18 >> 31));
                        i10 += i3 + g4;
                    }
                    e97Var = this;
                    break;
                case 16:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        long j4 = unsafe.getLong(xw4Var2, j);
                        g3 = am2.g(i12);
                        i2 = am2.i((j4 << 1) ^ (j4 >> 63));
                        i10 += i2 + g3;
                    }
                    e97Var = this;
                    break;
                case 17:
                    if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                        p3 p3Var = (p3) unsafe.getObject(xw4Var2, j);
                        zy9 m2 = e97Var.m(i8);
                        g8 = am2.g(i12) << 1;
                        a2 = p3Var.a(m2);
                        c = a2 + g8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    c = cz9.c(i12, (List) unsafe.getObject(xw4Var2, j));
                    i10 += c;
                    break;
                case 19:
                    c = cz9.b(i12, (List) unsafe.getObject(xw4Var2, j));
                    i10 += c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(xw4Var2, j);
                    Class cls2 = cz9.a;
                    if (list.size() != 0) {
                        g9 = (am2.g(i12) * list.size()) + cz9.e(list);
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 21:
                    List list2 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls3 = cz9.a;
                    size = list2.size();
                    if (size != 0) {
                        i4 = cz9.i(list2);
                        g10 = am2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 22:
                    List list3 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls4 = cz9.a;
                    size = list3.size();
                    if (size != 0) {
                        i4 = cz9.d(list3);
                        g10 = am2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 23:
                    c = cz9.c(i12, (List) unsafe.getObject(xw4Var2, j));
                    i10 += c;
                    break;
                case 24:
                    c = cz9.b(i12, (List) unsafe.getObject(xw4Var2, j));
                    i10 += c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls5 = cz9.a;
                    int size5 = list4.size();
                    i10 += size5 == 0 ? 0 : (am2.g(i12) + 1) * size5;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls6 = cz9.a;
                    int size6 = list5.size();
                    if (size6 != 0) {
                        g9 = am2.g(i12) * size6;
                        if (list5 instanceof n56) {
                            n56 n56Var = (n56) list5;
                            for (int i19 = 0; i19 < size6; i19++) {
                                Object a3 = n56Var.a();
                                if (a3 instanceof z51) {
                                    int size7 = ((z51) a3).size();
                                    g9 = am2.h(size7) + size7 + g9;
                                } else {
                                    g9 = am2.f((String) a3) + g9;
                                }
                            }
                        } else {
                            for (int i20 = 0; i20 < size6; i20++) {
                                Object obj = list5.get(i20);
                                if (obj instanceof z51) {
                                    int size8 = ((z51) obj).size();
                                    g9 = am2.h(size8) + size8 + g9;
                                } else {
                                    g9 = am2.f((String) obj) + g9;
                                }
                            }
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 27:
                    List list6 = (List) unsafe.getObject(xw4Var2, j);
                    zy9 m3 = e97Var.m(i8);
                    Class cls7 = cz9.a;
                    int size9 = list6.size();
                    if (size9 == 0) {
                        g11 = 0;
                    } else {
                        g11 = am2.g(i12) * size9;
                        for (int i21 = 0; i21 < size9; i21++) {
                            int a4 = ((p3) list6.get(i21)).a(m3);
                            g11 += am2.h(a4) + a4;
                        }
                    }
                    i10 += g11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls8 = cz9.a;
                    int size10 = list7.size();
                    if (size10 != 0) {
                        g9 = am2.g(i12) * size10;
                        for (int i22 = 0; i22 < list7.size(); i22++) {
                            int size11 = ((z51) list7.get(i22)).size();
                            g9 += am2.h(size11) + size11;
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 29:
                    List list8 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls9 = cz9.a;
                    size = list8.size();
                    if (size != 0) {
                        i4 = cz9.h(list8);
                        g10 = am2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case or7.S /* 30 */:
                    List list9 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls10 = cz9.a;
                    size = list9.size();
                    if (size != 0) {
                        i4 = cz9.a(list9);
                        g10 = am2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 31:
                    c = cz9.b(i12, (List) unsafe.getObject(xw4Var2, j));
                    i10 += c;
                    break;
                case 32:
                    c = cz9.c(i12, (List) unsafe.getObject(xw4Var2, j));
                    i10 += c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls11 = cz9.a;
                    size = list10.size();
                    if (size != 0) {
                        i4 = cz9.f(list10);
                        g10 = am2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 34:
                    List list11 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls12 = cz9.a;
                    size = list11.size();
                    if (size != 0) {
                        i4 = cz9.g(list11);
                        g10 = am2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 35:
                    List list12 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls13 = cz9.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls14 = cz9.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    size2 = cz9.e((List) unsafe.getObject(xw4Var2, j));
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    size2 = cz9.i((List) unsafe.getObject(xw4Var2, j));
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    size2 = cz9.d((List) unsafe.getObject(xw4Var2, j));
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls15 = cz9.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls16 = cz9.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls17 = cz9.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    size2 = cz9.h((List) unsafe.getObject(xw4Var2, j));
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    size2 = cz9.a((List) unsafe.getObject(xw4Var2, j));
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls18 = cz9.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(xw4Var2, j);
                    Class cls19 = cz9.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    size2 = cz9.f((List) unsafe.getObject(xw4Var2, j));
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    size2 = cz9.g((List) unsafe.getObject(xw4Var2, j));
                    if (size2 > 0) {
                        g12 = am2.g(i12);
                        i10 = rw6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(xw4Var2, j);
                    zy9 m4 = e97Var.m(i8);
                    Class cls20 = cz9.a;
                    int size12 = list19.size();
                    if (size12 == 0) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (int i23 = 0; i23 < size12; i23++) {
                            i5 += ((p3) list19.get(i23)).a(m4) + (am2.g(i12) << 1);
                        }
                    }
                    i10 += i5;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(xw4Var2, j);
                    Object obj2 = e97Var.b[(i8 / 3) << 1];
                    e97Var.m.getClass();
                    mn6 mn6Var = (mn6) object3;
                    ln6 ln6Var = (ln6) obj2;
                    if (!mn6Var.isEmpty()) {
                        g9 = 0;
                        for (Map.Entry entry : mn6Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ln6Var.getClass();
                            int g18 = am2.g(i12);
                            int a5 = ln6.a(ln6Var.a, key, value);
                            g9 = rw6.f(a5, a5, g18, g9);
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case or7.n0 /* 51 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        g = am2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case or7.o0 /* 52 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        g13 = am2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case or7.p0 /* 53 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        long z = z(j, xw4Var2);
                        g14 = am2.g(i12);
                        i6 = am2.i(z);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case or7.q0 /* 54 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        long z2 = z(j, xw4Var2);
                        g14 = am2.g(i12);
                        i6 = am2.i(z2);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case or7.r0 /* 55 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        int y = y(j, xw4Var2);
                        g15 = am2.g(i12);
                        i7 = am2.i(y);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        g = am2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case or7.t0 /* 57 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        g13 = am2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case or7.u0 /* 58 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        c = am2.g(i12) + 1;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case or7.v0 /* 59 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        Object object4 = unsafe.getObject(xw4Var2, j);
                        if (object4 instanceof z51) {
                            int g19 = am2.g(i12);
                            int size13 = ((z51) object4).size();
                            f2 = rw6.f(size13, size13, g19, i10);
                        } else {
                            f2 = am2.f((String) object4) + am2.g(i12) + i10;
                        }
                        i10 = f2;
                        break;
                    } else {
                        break;
                    }
                case or7.w0 /* 60 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        Object object5 = unsafe.getObject(xw4Var2, j);
                        zy9 m5 = e97Var.m(i8);
                        Class cls21 = cz9.a;
                        g7 = am2.g(i12);
                        a = ((p3) object5).a(m5);
                        i10 = rw6.f(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case or7.x0 /* 61 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        z51 z51Var2 = (z51) unsafe.getObject(xw4Var2, j);
                        int g20 = am2.g(i12);
                        int size14 = z51Var2.size();
                        i10 = rw6.f(size14, size14, g20, i10);
                        break;
                    } else {
                        break;
                    }
                case or7.y0 /* 62 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        int y2 = y(j, xw4Var2);
                        g15 = am2.g(i12);
                        i7 = am2.h(y2);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case or7.z0 /* 63 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        int y3 = y(j, xw4Var2);
                        g15 = am2.g(i12);
                        i7 = am2.i(y3);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        g13 = am2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        g = am2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case or7.C0 /* 66 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        int y4 = y(j, xw4Var2);
                        g15 = am2.g(i12);
                        i7 = am2.h((y4 << 1) ^ (y4 >> 31));
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case or7.D0 /* 67 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        long z3 = z(j, xw4Var2);
                        g14 = am2.g(i12);
                        i6 = am2.i((z3 << 1) ^ (z3 >> 63));
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case or7.E0 /* 68 */:
                    if (e97Var.q(i12, i8, xw4Var2)) {
                        p3 p3Var2 = (p3) unsafe.getObject(xw4Var2, j);
                        zy9 m6 = e97Var.m(i8);
                        g8 = am2.g(i12) << 1;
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

    /* JADX WARN: Removed duplicated region for block: B:59:0x082c A[Catch: all -> 0x0852, TryCatch #8 {all -> 0x0852, blocks: (B:57:0x0827, B:59:0x082c, B:60:0x0831, B:124:0x04f9, B:127:0x04fe, B:128:0x0516, B:129:0x052e, B:130:0x0546, B:131:0x055e, B:132:0x0576, B:133:0x058e, B:134:0x05a6, B:135:0x05be, B:136:0x05e6, B:137:0x0606, B:138:0x0626, B:139:0x0647, B:140:0x0668, B:141:0x068b, B:142:0x06ab, B:143:0x06c4, B:144:0x06ec, B:145:0x06fd, B:146:0x071f, B:147:0x0740, B:148:0x0761, B:149:0x0781, B:150:0x07a1, B:151:0x07c1, B:152:0x07e4, B:160:0x0806), top: B:56:0x0827 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0837 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x085a A[LOOP:3: B:73:0x0858->B:74:0x085a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0864  */
    @Override // zy9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(Object obj, mf0 mf0Var, b94 b94Var) {
        e97 e97Var;
        int[] iArr;
        int i;
        int i2;
        mf0 mf0Var2;
        b94 b94Var2;
        int I;
        Unsafe unsafe;
        la6 la6Var;
        e97 e97Var2 = this;
        Object obj2 = obj;
        mf0 mf0Var3 = mf0Var;
        b94 b94Var3 = b94Var;
        b94Var3.getClass();
        if (!p(obj2)) {
            te6.h(obj2, "Mutating immutable message: ");
            return;
        }
        yec yecVar = e97Var2.l;
        int[] iArr2 = e97Var2.g;
        int i3 = e97Var2.i;
        int i4 = e97Var2.h;
        xec xecVar = null;
        while (true) {
            try {
                int c = mf0Var3.c();
                int A = e97Var2.A(c);
                if (A >= 0) {
                    int J = e97Var2.J(A);
                    try {
                        try {
                            I = I(J);
                            unsafe = o;
                            la6Var = e97Var2.k;
                        } catch (av5 unused) {
                            e97Var = e97Var2;
                            iArr = iArr2;
                            i2 = i3;
                        }
                        switch (I) {
                            case 0:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x = x(J);
                                mf0Var2.B(1);
                                try {
                                    try {
                                        ifc.c.f(obj, x, ((yl2) mf0Var2.d).h());
                                        obj2 = obj;
                                        e97Var.G(A, obj2);
                                    } catch (av5 unused2) {
                                        obj2 = obj;
                                        try {
                                            yecVar.getClass();
                                            if (xecVar == null) {
                                            }
                                            if (!yec.b(0, mf0Var2, xecVar)) {
                                            }
                                            mf0Var3 = mf0Var2;
                                            b94Var3 = b94Var2;
                                            iArr2 = iArr;
                                            i3 = i2;
                                            e97Var2 = e97Var;
                                        } catch (Throwable th) {
                                            th = th;
                                            i = i2;
                                            while (i4 < i) {
                                            }
                                            if (xecVar != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj2 = obj;
                                        i = i2;
                                        while (i4 < i) {
                                        }
                                        if (xecVar != null) {
                                        }
                                        throw th;
                                    }
                                } catch (av5 unused3) {
                                    obj2 = obj;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj;
                                }
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                                break;
                            case 1:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x2 = x(J);
                                mf0Var2.B(5);
                                ifc.c.g(obj2, x2, ((yl2) mf0Var2.d).l());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 2:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x3 = x(J);
                                mf0Var2.B(0);
                                ifc.n(obj2, x3, ((yl2) mf0Var2.d).n());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 3:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x4 = x(J);
                                mf0Var2.B(0);
                                ifc.n(obj2, x4, ((yl2) mf0Var2.d).w());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 4:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x5 = x(J);
                                mf0Var2.B(0);
                                ifc.m(x5, obj2, ((yl2) mf0Var2.d).m());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 5:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x6 = x(J);
                                mf0Var2.B(1);
                                ifc.n(obj2, x6, ((yl2) mf0Var2.d).k());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 6:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x7 = x(J);
                                mf0Var2.B(5);
                                ifc.m(x7, obj2, ((yl2) mf0Var2.d).j());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 7:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x8 = x(J);
                                mf0Var2.B(0);
                                ifc.c.d(obj2, x8, ((yl2) mf0Var2.d).f());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 8:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                e97Var.D(J, mf0Var2, obj2);
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 9:
                                e97Var = e97Var2;
                                iArr = iArr2;
                                i2 = i3;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                p3 p3Var = (p3) e97Var.u(A, obj2);
                                zy9 m = e97Var.m(A);
                                mf0Var2.B(2);
                                mf0Var2.f(p3Var, m, b94Var2);
                                unsafe.putObject(obj2, e97Var.J(A) & 1048575, p3Var);
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 10:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                ifc.o(x(J), obj2, mf0Var2.h());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 11:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x9 = x(J);
                                mf0Var2.B(0);
                                ifc.m(x9, obj2, ((yl2) mf0Var2.d).v());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 12:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var2.B(0);
                                int i5 = ((yl2) mf0Var2.d).i();
                                e97Var.l(A);
                                ifc.m(x(J), obj2, i5);
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 13:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x10 = x(J);
                                mf0Var2.B(5);
                                ifc.m(x10, obj2, ((yl2) mf0Var2.d).o());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 14:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x11 = x(J);
                                mf0Var2.B(1);
                                ifc.n(obj2, x11, ((yl2) mf0Var2.d).p());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 15:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x12 = x(J);
                                mf0Var2.B(0);
                                ifc.m(x12, obj2, ((yl2) mf0Var2.d).q());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 16:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x13 = x(J);
                                mf0Var2.B(0);
                                ifc.n(obj2, x13, ((yl2) mf0Var2.d).r());
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 17:
                                e97Var = e97Var2;
                                iArr = iArr2;
                                i2 = i3;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                p3 p3Var2 = (p3) e97Var.u(A, obj2);
                                zy9 m2 = e97Var.m(A);
                                mf0Var2.B(3);
                                mf0Var2.e(p3Var2, m2, b94Var2);
                                unsafe.putObject(obj2, e97Var.J(A) & 1048575, p3Var2);
                                e97Var.G(A, obj2);
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 18:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x14 = x(J);
                                la6Var.getClass();
                                mf0Var2.j(la6.a(x14, obj2));
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 19:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x15 = x(J);
                                la6Var.getClass();
                                mf0Var2.o(la6.a(x15, obj2));
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 20:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x16 = x(J);
                                la6Var.getClass();
                                mf0Var2.q(la6.a(x16, obj2));
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 21:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x17 = x(J);
                                la6Var.getClass();
                                mf0Var2.x(la6.a(x17, obj2));
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 22:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x18 = x(J);
                                la6Var.getClass();
                                mf0Var2.p(la6.a(x18, obj2));
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 23:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x19 = x(J);
                                la6Var.getClass();
                                mf0Var2.n(la6.a(x19, obj2));
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 24:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x20 = x(J);
                                la6Var.getClass();
                                mf0Var2.m(la6.a(x20, obj2));
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 25:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                long x21 = x(J);
                                la6Var.getClass();
                                mf0Var2.g(la6.a(x21, obj2));
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 26:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                try {
                                    e97Var.E(J, mf0Var2, obj2);
                                } catch (av5 unused4) {
                                    yecVar.getClass();
                                    if (xecVar == null) {
                                    }
                                    if (!yec.b(0, mf0Var2, xecVar)) {
                                    }
                                    mf0Var3 = mf0Var2;
                                    b94Var3 = b94Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    e97Var2 = e97Var;
                                }
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                                break;
                            case 27:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    e97Var2.C(obj2, J, mf0Var3, e97Var2.m(A), b94Var);
                                    mf0Var2 = mf0Var3;
                                    b94Var2 = b94Var;
                                    e97Var = e97Var2;
                                } catch (av5 unused5) {
                                    mf0Var2 = mf0Var3;
                                    b94Var2 = b94Var;
                                    e97Var = e97Var2;
                                    yecVar.getClass();
                                    if (xecVar == null) {
                                    }
                                    if (!yec.b(0, mf0Var2, xecVar)) {
                                    }
                                    mf0Var3 = mf0Var2;
                                    b94Var3 = b94Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    e97Var2 = e97Var;
                                }
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                                break;
                            case 28:
                                iArr = iArr2;
                                i2 = i3;
                                long x22 = x(J);
                                la6Var.getClass();
                                mf0Var3.i(la6.a(x22, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 29:
                                iArr = iArr2;
                                i2 = i3;
                                long x23 = x(J);
                                la6Var.getClass();
                                mf0Var3.w(la6.a(x23, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.S /* 30 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x24 = x(J);
                                la6Var.getClass();
                                ou5 a = la6.a(x24, obj2);
                                mf0Var3.k(a);
                                e97Var2.l(A);
                                cz9.j(obj2, c, a, xecVar, yecVar);
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 31:
                                iArr = iArr2;
                                i2 = i3;
                                long x25 = x(J);
                                la6Var.getClass();
                                mf0Var3.r(la6.a(x25, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 32:
                                iArr = iArr2;
                                i2 = i3;
                                long x26 = x(J);
                                la6Var.getClass();
                                mf0Var3.s(la6.a(x26, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 33:
                                iArr = iArr2;
                                i2 = i3;
                                long x27 = x(J);
                                la6Var.getClass();
                                mf0Var3.t(la6.a(x27, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 34:
                                iArr = iArr2;
                                i2 = i3;
                                long x28 = x(J);
                                la6Var.getClass();
                                mf0Var3.u(la6.a(x28, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 35:
                                iArr = iArr2;
                                i2 = i3;
                                long x29 = x(J);
                                la6Var.getClass();
                                mf0Var3.j(la6.a(x29, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 36:
                                iArr = iArr2;
                                i2 = i3;
                                long x30 = x(J);
                                la6Var.getClass();
                                mf0Var3.o(la6.a(x30, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 37:
                                iArr = iArr2;
                                i2 = i3;
                                long x31 = x(J);
                                la6Var.getClass();
                                mf0Var3.q(la6.a(x31, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 38:
                                iArr = iArr2;
                                i2 = i3;
                                long x32 = x(J);
                                la6Var.getClass();
                                mf0Var3.x(la6.a(x32, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 39:
                                iArr = iArr2;
                                i2 = i3;
                                long x33 = x(J);
                                la6Var.getClass();
                                mf0Var3.p(la6.a(x33, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 40:
                                iArr = iArr2;
                                i2 = i3;
                                long x34 = x(J);
                                la6Var.getClass();
                                mf0Var3.n(la6.a(x34, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 41:
                                iArr = iArr2;
                                i2 = i3;
                                long x35 = x(J);
                                la6Var.getClass();
                                mf0Var3.m(la6.a(x35, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 42:
                                iArr = iArr2;
                                i2 = i3;
                                long x36 = x(J);
                                la6Var.getClass();
                                mf0Var3.g(la6.a(x36, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 43:
                                iArr = iArr2;
                                i2 = i3;
                                long x37 = x(J);
                                la6Var.getClass();
                                mf0Var3.w(la6.a(x37, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 44:
                                iArr = iArr2;
                                i2 = i3;
                                long x38 = x(J);
                                la6Var.getClass();
                                ou5 a2 = la6.a(x38, obj2);
                                mf0Var3.k(a2);
                                e97Var2.l(A);
                                cz9.j(obj2, c, a2, xecVar, yecVar);
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 45:
                                iArr = iArr2;
                                i2 = i3;
                                long x39 = x(J);
                                la6Var.getClass();
                                mf0Var3.r(la6.a(x39, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 46:
                                iArr = iArr2;
                                i2 = i3;
                                long x40 = x(J);
                                la6Var.getClass();
                                mf0Var3.s(la6.a(x40, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 47:
                                iArr = iArr2;
                                i2 = i3;
                                long x41 = x(J);
                                la6Var.getClass();
                                mf0Var3.t(la6.a(x41, obj2));
                                b94Var2 = b94Var;
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 48:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    long x42 = x(J);
                                    la6Var.getClass();
                                    mf0Var3.u(la6.a(x42, obj2));
                                    b94Var2 = b94Var;
                                    e97Var = e97Var2;
                                    mf0Var2 = mf0Var3;
                                } catch (av5 unused6) {
                                    b94Var2 = b94Var;
                                    e97Var = e97Var2;
                                    mf0Var2 = mf0Var3;
                                    yecVar.getClass();
                                    if (xecVar == null) {
                                        xecVar = yec.a(obj2);
                                    }
                                    if (!yec.b(0, mf0Var2, xecVar)) {
                                        int i6 = i2;
                                        while (i4 < i6) {
                                            e97Var.k(iArr[i4], obj2, xecVar);
                                            i4++;
                                        }
                                        if (xecVar == null) {
                                            return;
                                        }
                                        ((xw4) obj2).unknownFields = xecVar;
                                        return;
                                    }
                                    mf0Var3 = mf0Var2;
                                    b94Var3 = b94Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    e97Var2 = e97Var;
                                }
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 49:
                                iArr = iArr2;
                                i2 = i3;
                                obj2 = obj;
                                try {
                                    e97Var2.B(obj2, x(J), mf0Var, e97Var2.m(A), b94Var);
                                    mf0Var3 = mf0Var;
                                    b94Var2 = b94Var;
                                    e97Var = e97Var2;
                                    mf0Var2 = mf0Var3;
                                } catch (av5 unused7) {
                                    b94Var2 = b94Var;
                                    e97Var = e97Var2;
                                    mf0Var2 = mf0Var;
                                    yecVar.getClass();
                                    if (xecVar == null) {
                                    }
                                    if (!yec.b(0, mf0Var2, xecVar)) {
                                    }
                                    mf0Var3 = mf0Var2;
                                    b94Var3 = b94Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    e97Var2 = e97Var;
                                }
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                                break;
                            case 50:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    e97Var2.r(obj2, A, e97Var2.b[(A / 3) << 1], b94Var3, mf0Var3);
                                    obj2 = obj;
                                    mf0Var2 = mf0Var;
                                    b94Var2 = b94Var;
                                    e97Var = e97Var2;
                                } catch (av5 unused8) {
                                    obj2 = obj;
                                    mf0Var2 = mf0Var;
                                    b94Var2 = b94Var;
                                    e97Var = e97Var2;
                                    yecVar.getClass();
                                    if (xecVar == null) {
                                    }
                                    if (!yec.b(0, mf0Var2, xecVar)) {
                                    }
                                    mf0Var3 = mf0Var2;
                                    b94Var3 = b94Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    e97Var2 = e97Var;
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj2 = obj;
                                    e97Var = e97Var2;
                                    i = i2;
                                    while (i4 < i) {
                                    }
                                    if (xecVar != null) {
                                    }
                                    throw th;
                                }
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                                break;
                            case or7.n0 /* 51 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x43 = x(J);
                                mf0Var3.B(1);
                                ifc.o(x43, obj2, Double.valueOf(((yl2) mf0Var3.d).h()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.o0 /* 52 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x44 = x(J);
                                mf0Var3.B(5);
                                ifc.o(x44, obj2, Float.valueOf(((yl2) mf0Var3.d).l()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.p0 /* 53 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x45 = x(J);
                                mf0Var3.B(0);
                                ifc.o(x45, obj2, Long.valueOf(((yl2) mf0Var3.d).n()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.q0 /* 54 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x46 = x(J);
                                mf0Var3.B(0);
                                ifc.o(x46, obj2, Long.valueOf(((yl2) mf0Var3.d).w()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.r0 /* 55 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x47 = x(J);
                                mf0Var3.B(0);
                                ifc.o(x47, obj2, Integer.valueOf(((yl2) mf0Var3.d).m()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 56:
                                iArr = iArr2;
                                i2 = i3;
                                long x48 = x(J);
                                mf0Var3.B(1);
                                ifc.o(x48, obj2, Long.valueOf(((yl2) mf0Var3.d).k()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.t0 /* 57 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x49 = x(J);
                                mf0Var3.B(5);
                                ifc.o(x49, obj2, Integer.valueOf(((yl2) mf0Var3.d).j()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.u0 /* 58 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x50 = x(J);
                                mf0Var3.B(0);
                                ifc.o(x50, obj2, Boolean.valueOf(((yl2) mf0Var3.d).f()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.v0 /* 59 */:
                                iArr = iArr2;
                                i2 = i3;
                                e97Var2.D(J, mf0Var3, obj2);
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.w0 /* 60 */:
                                iArr = iArr2;
                                i2 = i3;
                                p3 p3Var3 = (p3) e97Var2.v(c, A, obj2);
                                zy9 m3 = e97Var2.m(A);
                                mf0Var3.B(2);
                                mf0Var3.f(p3Var3, m3, b94Var3);
                                unsafe.putObject(obj2, e97Var2.J(A) & 1048575, p3Var3);
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.x0 /* 61 */:
                                iArr = iArr2;
                                i2 = i3;
                                ifc.o(x(J), obj2, mf0Var3.h());
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.y0 /* 62 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x51 = x(J);
                                mf0Var3.B(0);
                                ifc.o(x51, obj2, Integer.valueOf(((yl2) mf0Var3.d).v()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.z0 /* 63 */:
                                iArr = iArr2;
                                i2 = i3;
                                mf0Var3.B(0);
                                int i7 = ((yl2) mf0Var3.d).i();
                                e97Var2.l(A);
                                ifc.o(x(J), obj2, Integer.valueOf(i7));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 64:
                                iArr = iArr2;
                                i2 = i3;
                                long x52 = x(J);
                                mf0Var3.B(5);
                                ifc.o(x52, obj2, Integer.valueOf(((yl2) mf0Var3.d).o()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case 65:
                                iArr = iArr2;
                                i2 = i3;
                                long x53 = x(J);
                                mf0Var3.B(1);
                                ifc.o(x53, obj2, Long.valueOf(((yl2) mf0Var3.d).p()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.C0 /* 66 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x54 = x(J);
                                mf0Var3.B(0);
                                ifc.o(x54, obj2, Integer.valueOf(((yl2) mf0Var3.d).q()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.D0 /* 67 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x55 = x(J);
                                mf0Var3.B(0);
                                ifc.o(x55, obj2, Long.valueOf(((yl2) mf0Var3.d).r()));
                                e97Var2.H(c, A, obj2);
                                e97Var = e97Var2;
                                mf0Var2 = mf0Var3;
                                b94Var2 = b94Var3;
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                            case or7.E0 /* 68 */:
                                try {
                                    p3 p3Var4 = (p3) e97Var2.v(c, A, obj2);
                                    zy9 m4 = e97Var2.m(A);
                                    mf0Var3.B(3);
                                    mf0Var3.e(p3Var4, m4, b94Var3);
                                    iArr = iArr2;
                                    i2 = i3;
                                    try {
                                        try {
                                            unsafe.putObject(obj2, e97Var2.J(A) & 1048575, p3Var4);
                                            e97Var2.H(c, A, obj2);
                                            e97Var = e97Var2;
                                            mf0Var2 = mf0Var3;
                                            b94Var2 = b94Var3;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            e97Var = e97Var2;
                                            i = i2;
                                            while (i4 < i) {
                                                e97Var.k(iArr[i4], obj2, xecVar);
                                                i4++;
                                            }
                                            if (xecVar != null) {
                                                yecVar.getClass();
                                                ((xw4) obj2).unknownFields = xecVar;
                                            }
                                            throw th;
                                        }
                                    } catch (av5 unused9) {
                                        e97Var = e97Var2;
                                        mf0Var2 = mf0Var3;
                                        b94Var2 = b94Var3;
                                        yecVar.getClass();
                                        if (xecVar == null) {
                                        }
                                        if (!yec.b(0, mf0Var2, xecVar)) {
                                        }
                                        mf0Var3 = mf0Var2;
                                        b94Var3 = b94Var2;
                                        iArr2 = iArr;
                                        i3 = i2;
                                        e97Var2 = e97Var;
                                    }
                                } catch (av5 unused10) {
                                    iArr = iArr2;
                                    i2 = i3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    iArr = iArr2;
                                    i2 = i3;
                                }
                                mf0Var3 = mf0Var2;
                                b94Var3 = b94Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                e97Var2 = e97Var;
                                break;
                            default:
                                if (xecVar == null) {
                                    yecVar.getClass();
                                    xecVar = yec.a(obj2);
                                }
                                yecVar.getClass();
                                if (yec.b(0, mf0Var3, xecVar)) {
                                    e97Var = e97Var2;
                                    iArr = iArr2;
                                    i2 = i3;
                                    mf0Var2 = mf0Var3;
                                    b94Var2 = b94Var3;
                                    mf0Var3 = mf0Var2;
                                    b94Var3 = b94Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    e97Var2 = e97Var;
                                } else {
                                    while (i4 < i3) {
                                        e97Var2.k(iArr2[i4], obj2, xecVar);
                                        i4++;
                                    }
                                    if (xecVar == null) {
                                        return;
                                    }
                                }
                                break;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        e97Var = e97Var2;
                        iArr = iArr2;
                        i2 = i3;
                    }
                } else if (c == Integer.MAX_VALUE) {
                    while (i4 < i3) {
                        e97Var2.k(iArr2[i4], obj2, xecVar);
                        i4++;
                    }
                    if (xecVar == null) {
                        return;
                    } else {
                        yecVar.getClass();
                    }
                } else {
                    yecVar.getClass();
                    if (xecVar == null) {
                        xecVar = yec.a(obj2);
                    }
                    if (!yec.b(0, mf0Var3, xecVar)) {
                        while (i4 < i3) {
                            e97Var2.k(iArr2[i4], obj2, xecVar);
                            i4++;
                        }
                        if (xecVar == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                e97Var = e97Var2;
                iArr = iArr2;
                i = i3;
            }
        }
    }

    @Override // zy9
    public final void i(Object obj, l25 l25Var) {
        int i;
        int i2;
        int i3;
        e97 e97Var = this;
        l25Var.getClass();
        am2 am2Var = (am2) l25Var.a;
        int[] iArr = e97Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = e97Var.J(i6);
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
                    if (!e97Var.o(obj, i6, i5, i7, i3)) {
                        break;
                    } else {
                        am2Var.s(i8, Double.doubleToRawLongBits(ifc.c.b(j, obj)));
                        continue;
                    }
                case 1:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.q(i8, Float.floatToRawIntBits(ifc.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.n(i8, ifc.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            am2Var.y(i8, (String) object);
                            break;
                        } else {
                            am2Var.o(i8, (z51) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.x(i8, (p3) unsafe.getObject(obj, j), e97Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.o(i8, (z51) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        am2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        am2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        l25Var.R(i8, unsafe.getObject(obj, j), e97Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    cz9.n(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 19:
                    cz9.r(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 20:
                    cz9.t(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 21:
                    cz9.z(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 22:
                    cz9.s(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 23:
                    cz9.q(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 24:
                    cz9.p(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 25:
                    cz9.m(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = cz9.a;
                    if (list != null) {
                        if (list.isEmpty()) {
                            break;
                        } else if (list instanceof n56) {
                            n56 n56Var = (n56) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = n56Var.a();
                                if (a instanceof String) {
                                    am2Var.y(i13, (String) a);
                                } else {
                                    am2Var.o(i13, (z51) a);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                am2Var.y(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zy9 m = e97Var.m(i6);
                    Class cls2 = cz9.a;
                    if (list2 != null) {
                        if (list2.isEmpty()) {
                            break;
                        } else {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                am2Var.x(i16, (p3) list2.get(i17), m);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = cz9.a;
                    if (list3 != null) {
                        if (list3.isEmpty()) {
                            break;
                        } else {
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                am2Var.o(i18, (z51) list3.get(i19));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 29:
                    cz9.y(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case or7.S /* 30 */:
                    cz9.o(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 31:
                    cz9.u(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 32:
                    cz9.v(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 33:
                    cz9.w(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 34:
                    cz9.x(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                case 35:
                    cz9.n(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 36:
                    cz9.r(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 37:
                    cz9.t(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 38:
                    cz9.z(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 39:
                    cz9.s(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 40:
                    cz9.q(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 41:
                    cz9.p(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 42:
                    cz9.m(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 43:
                    cz9.y(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 44:
                    cz9.o(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 45:
                    cz9.u(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 46:
                    cz9.v(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 47:
                    cz9.w(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == true ? 1 : 0);
                    continue;
                case 48:
                    cz9.x(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, true);
                    continue;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zy9 m2 = e97Var.m(i6);
                    Class cls4 = cz9.a;
                    if (list4 != null) {
                        if (list4.isEmpty()) {
                            break;
                        } else {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                l25Var.R(i20, list4.get(i21), m2);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = e97Var.b[(i6 / 3) << 1];
                        e97Var.m.getClass();
                        un3 un3Var = ((ln6) obj2).a;
                        for (Map.Entry entry : ((mn6) object2).entrySet()) {
                            am2Var.A(i8, 2);
                            am2Var.C(ln6.a(un3Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            qc4.b(am2Var, (q8d) un3Var.b, i, key);
                            qc4.b(am2Var, (s8d) un3Var.c, 2, value);
                            i = 1;
                        }
                        break;
                    } else {
                        continue;
                    }
                case or7.n0 /* 51 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.s(i8, Double.doubleToRawLongBits(((Double) ifc.h(j, obj)).doubleValue()));
                        break;
                    } else {
                        continue;
                    }
                case or7.o0 /* 52 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.q(i8, Float.floatToRawIntBits(((Float) ifc.h(j, obj)).floatValue()));
                        break;
                    } else {
                        continue;
                    }
                case or7.p0 /* 53 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case or7.q0 /* 54 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case or7.r0 /* 55 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 56:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case or7.t0 /* 57 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case or7.u0 /* 58 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.n(i8, ((Boolean) ifc.h(j, obj)).booleanValue());
                        break;
                    } else {
                        continue;
                    }
                case or7.v0 /* 59 */:
                    if (e97Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            am2Var.y(i8, (String) object3);
                            break;
                        } else {
                            am2Var.o(i8, (z51) object3);
                            break;
                        }
                    } else {
                        continue;
                    }
                case or7.w0 /* 60 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.x(i8, (p3) unsafe.getObject(obj, j), e97Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case or7.x0 /* 61 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.o(i8, (z51) unsafe.getObject(obj, j));
                        break;
                    } else {
                        continue;
                    }
                case or7.y0 /* 62 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.B(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case or7.z0 /* 63 */:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 64:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case or7.C0 /* 66 */:
                    if (e97Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        am2Var.B(i8, (y << 1) ^ (y >> 31));
                        break;
                    } else {
                        continue;
                    }
                case or7.D0 /* 67 */:
                    if (e97Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        am2Var.D(i8, (z << (i == true ? 1L : 0L)) ^ (z >> 63));
                        break;
                    } else {
                        continue;
                    }
                case or7.E0 /* 68 */:
                    if (e97Var.q(i8, i6, obj)) {
                        l25Var.R(i8, unsafe.getObject(obj, j), e97Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
            }
            e97Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        e97Var.l.getClass();
        ((xw4) obj).unknownFields.d(l25Var);
    }

    public final boolean j(xw4 xw4Var, xw4 xw4Var2, int i) {
        return n(i, xw4Var) == n(i, xw4Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (ifc.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        nic.d();
    }

    public final zy9 m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        zy9 zy9Var = (zy9) objArr[i2];
        if (zy9Var != null) {
            return zy9Var;
        }
        zy9 a = h19.c.a((Class) objArr[i2 + 1]);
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
                    return Double.doubleToRawLongBits(ifc.c.b(j2, obj)) != 0;
                case 1:
                    if (Float.floatToRawIntBits(ifc.c.c(j2, obj)) != 0) {
                    }
                    break;
                case 2:
                    if (ifc.g(j2, obj) != 0) {
                    }
                    break;
                case 3:
                    if (ifc.g(j2, obj) != 0) {
                    }
                    break;
                case 4:
                    if (ifc.f(j2, obj) != 0) {
                    }
                    break;
                case 5:
                    if (ifc.g(j2, obj) != 0) {
                    }
                    break;
                case 6:
                    if (ifc.f(j2, obj) != 0) {
                    }
                    break;
                case 7:
                    return ifc.c.a(j2, obj);
                case 8:
                    Object h = ifc.h(j2, obj);
                    if (h instanceof String) {
                        return !((String) h).isEmpty();
                    }
                    if (h instanceof z51) {
                        return !z51.c.equals(h);
                    }
                    af8.d();
                    return false;
                case 9:
                    if (ifc.h(j2, obj) != null) {
                    }
                    break;
                case 10:
                    return !z51.c.equals(ifc.h(j2, obj));
                case 11:
                    if (ifc.f(j2, obj) != 0) {
                    }
                    break;
                case 12:
                    if (ifc.f(j2, obj) != 0) {
                    }
                    break;
                case 13:
                    if (ifc.f(j2, obj) != 0) {
                    }
                    break;
                case 14:
                    if (ifc.g(j2, obj) != 0) {
                    }
                    break;
                case 15:
                    if (ifc.f(j2, obj) != 0) {
                    }
                    break;
                case 16:
                    if (ifc.g(j2, obj) != 0) {
                    }
                    break;
                case 17:
                    if (ifc.h(j2, obj) != null) {
                    }
                    break;
                default:
                    af8.d();
                    return false;
            }
        } else {
            if ((ifc.f(j, obj) & (1 << (i2 >>> 20))) != 0) {
            }
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? n(i, obj) : (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return ifc.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
    public final void r(Object obj, int i, Object obj2, b94 b94Var, mf0 mf0Var) {
        long J = J(i) & 1048575;
        Object h = ifc.h(J, obj);
        nn6 nn6Var = this.m;
        if (h == null) {
            nn6Var.getClass();
            h = mn6.b.c();
            ifc.o(J, obj, h);
        } else {
            nn6Var.getClass();
            if (!((mn6) h).a) {
                Object c = mn6.b.c();
                nn6.a(c, h);
                ifc.o(J, obj, c);
                h = c;
            }
        }
        nn6Var.getClass();
        mn6 mn6Var = (mn6) h;
        un3 un3Var = ((ln6) obj2).a;
        mf0Var.B(2);
        yl2 yl2Var = (yl2) mf0Var.d;
        int e = yl2Var.e(yl2Var.v());
        ap8 ap8Var = (ap8) un3Var.d;
        Object obj3 = "";
        Object obj4 = ap8Var;
        while (true) {
            try {
                int c2 = mf0Var.c();
                if (c2 == Integer.MAX_VALUE || yl2Var.c()) {
                    break;
                }
                if (c2 == 1) {
                    obj3 = mf0Var.l((q8d) un3Var.b, null, null);
                } else if (c2 != 2) {
                    try {
                        if (!mf0Var.D()) {
                            throw new bv5("Unable to parse map entry.");
                        }
                        continue;
                    } catch (av5 unused) {
                        if (!mf0Var.D()) {
                            throw new bv5("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj4 = mf0Var.l((s8d) un3Var.c, ap8Var.getClass(), b94Var);
                }
            } finally {
                yl2Var.d(e);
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
            zy9 m = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    xw4 a = m.a();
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
                xw4 a2 = m.a();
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
            zy9 m = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    xw4 a = m.a();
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
                xw4 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        zy9 m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        xw4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        zy9 m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        xw4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}

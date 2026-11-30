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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class c77 implements ow9 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final gv4 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final dn7 j;
    public final k86 k;
    public final kcc l;
    public final ml6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public c77(int[] iArr, Object[] objArr, int i, int i2, gv4 gv4Var, int[] iArr2, int i3, int i4, dn7 dn7Var, k86 k86Var, kcc kccVar, f84 f84Var, ml6 ml6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = km8.A(gv4Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = dn7Var;
        this.k = k86Var;
        this.l = kccVar;
        this.e = gv4Var;
        this.m = ml6Var;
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
            StringBuilder p = km8.p("Field ", str, " for ");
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
        if (obj instanceof gv4) {
            return ((gv4) obj).g();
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
    public static c77 w(d59 d59Var, dn7 dn7Var, k86 k86Var, kcc kccVar, f84 f84Var, ml6 ml6Var) {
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
        if (!(d59Var instanceof d59)) {
            wtb.o();
            return null;
        }
        String str = d59Var.b;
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
        Object[] objArr = d59Var.c;
        Class<?> cls = d59Var.a.getClass();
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
            int i78 = charAt24 & ep7.d4;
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
                    if (i86 == 12 && (km8.c(d59Var.a(), 1) || (charAt24 & 2048) != 0)) {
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
                        if (d59Var.a() == 1 || (charAt24 & 2048) != 0) {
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
        return new c77(iArr4, objArr2, i2, i5, d59Var.a, iArr, i7, i65, dn7Var, k86Var, kccVar, f84Var, ml6Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) ucc.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) ucc.h(j, obj)).longValue();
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

    public final void B(Object obj, long j, cf0 cf0Var, ow9 ow9Var, e84 e84Var) {
        int u;
        this.k.getClass();
        os5 a = k86.a(j, obj);
        el2 el2Var = (el2) cf0Var.d;
        int i = cf0Var.a;
        if ((i & 7) != 3) {
            throw bt5.b();
        }
        do {
            gv4 a2 = ow9Var.a();
            cf0Var.e(a2, ow9Var, e84Var);
            ow9Var.c(a2);
            a.add(a2);
            if (el2Var.c() || cf0Var.c != 0) {
                return;
            } else {
                u = el2Var.u();
            }
        } while (u == i);
        cf0Var.c = u;
    }

    public final void C(Object obj, int i, cf0 cf0Var, ow9 ow9Var, e84 e84Var) {
        int u;
        this.k.getClass();
        os5 a = k86.a(i & 1048575, obj);
        el2 el2Var = (el2) cf0Var.d;
        int i2 = cf0Var.a;
        if ((i2 & 7) != 2) {
            throw bt5.b();
        }
        do {
            gv4 a2 = ow9Var.a();
            cf0Var.f(a2, ow9Var, e84Var);
            ow9Var.c(a2);
            a.add(a2);
            if (el2Var.c() || cf0Var.c != 0) {
                return;
            } else {
                u = el2Var.u();
            }
        } while (u == i2);
        cf0Var.c = u;
    }

    public final void D(int i, cf0 cf0Var, Object obj) {
        el2 el2Var = (el2) cf0Var.d;
        if ((536870912 & i) != 0) {
            cf0Var.B(2);
            ucc.o(i & 1048575, obj, el2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (!this.f) {
            ucc.o(i2, obj, cf0Var.h());
        } else {
            cf0Var.B(2);
            ucc.o(i2, obj, el2Var.s());
        }
    }

    public final void E(int i, cf0 cf0Var, Object obj) {
        boolean z = (536870912 & i) != 0;
        k86 k86Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            k86Var.getClass();
            cf0Var.v(k86.a(i2, obj), true);
        } else {
            k86Var.getClass();
            cf0Var.v(k86.a(i2, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        ucc.m(j, obj, ucc.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        ucc.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override // ow9
    public final gv4 a() {
        this.j.getClass();
        return this.e.i();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ow9
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            kr5.q(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                rw9.k(this.l, obj, obj2);
                return;
            }
            int J = J(i);
            long j = 1048575 & J;
            int i2 = iArr[i];
            switch (I(J)) {
                case 0:
                    if (n(i, obj2)) {
                        tcc tccVar = ucc.c;
                        obj3 = obj;
                        tccVar.f(obj3, j, tccVar.b(j, obj2));
                        G(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (n(i, obj2)) {
                        tcc tccVar2 = ucc.c;
                        tccVar2.g(obj, j, tccVar2.c(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        ucc.n(obj, j, ucc.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        ucc.n(obj, j, ucc.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        ucc.m(j, obj, ucc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        ucc.n(obj, j, ucc.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        ucc.m(j, obj, ucc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        tcc tccVar3 = ucc.c;
                        tccVar3.d(obj, j, tccVar3.a(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        ucc.o(j, obj, ucc.h(j, obj2));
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
                        ucc.o(j, obj, ucc.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        ucc.m(j, obj, ucc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        ucc.m(j, obj, ucc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        ucc.m(j, obj, ucc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        ucc.n(obj, j, ucc.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        ucc.m(j, obj, ucc.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        ucc.n(obj, j, ucc.g(j, obj2));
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
                case ep7.S /* 30 */:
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
                    os5 os5Var = (os5) ucc.h(j, obj);
                    os5 os5Var2 = (os5) ucc.h(j, obj2);
                    int size = os5Var.size();
                    int size2 = os5Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((t3) os5Var).a) {
                            os5Var = ((vy8) os5Var).j(size2 + size);
                        }
                        os5Var.addAll(os5Var2);
                    }
                    if (size > 0) {
                        os5Var2 = os5Var;
                    }
                    ucc.o(j, obj, os5Var2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = rw9.a;
                    Object h = ucc.h(j, obj);
                    Object h2 = ucc.h(j, obj2);
                    this.m.getClass();
                    ucc.o(j, obj, ml6.a(h, h2));
                    obj3 = obj;
                    break;
                case ep7.n0 /* 51 */:
                case ep7.o0 /* 52 */:
                case ep7.p0 /* 53 */:
                case ep7.q0 /* 54 */:
                case ep7.r0 /* 55 */:
                case 56:
                case ep7.t0 /* 57 */:
                case ep7.u0 /* 58 */:
                case ep7.v0 /* 59 */:
                    if (q(i2, i, obj2)) {
                        ucc.o(j, obj, ucc.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case ep7.w0 /* 60 */:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case ep7.x0 /* 61 */:
                case ep7.y0 /* 62 */:
                case ep7.z0 /* 63 */:
                case 64:
                case 65:
                case ep7.C0 /* 66 */:
                case ep7.D0 /* 67 */:
                    if (q(i2, i, obj2)) {
                        ucc.o(j, obj, ucc.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case ep7.E0 /* 68 */:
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

    @Override // ow9
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof gv4) {
                gv4 gv4Var = (gv4) obj;
                gv4Var.k(ConnectionsManager.DEFAULT_DATACENTER_ID);
                gv4Var.memoizedHashCode = 0;
                gv4Var.h();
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
                            case ep7.S /* 30 */:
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
                                t3 t3Var = (t3) ((os5) ucc.h(j, obj));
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
                                    ((ll6) object).a = false;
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
            jcc jccVar = ((gv4) obj).unknownFields;
            if (jccVar.e) {
                jccVar.e = false;
            }
        }
    }

    @Override // ow9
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
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(ucc.h(J & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (q(i8, i2, obj) && !m(i2).d(ucc.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (I != 49) {
                            if (I == 50) {
                                Object h = ucc.h(J & 1048575, obj);
                                this.m.getClass();
                                ll6 ll6Var = (ll6) h;
                                if (ll6Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((v5d) ((kl6) this.b[(i2 / 3) << 1]).a.c).a == y5d.r) {
                                        ow9 ow9Var = null;
                                        for (Object obj2 : ll6Var.values()) {
                                            if (ow9Var == null) {
                                                ow9Var = uy8.c.a(obj2.getClass());
                                            }
                                            if (!ow9Var.d(obj2)) {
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
                    List list = (List) ucc.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ow9 m = m(i2);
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
    
        if (rw9.l(ucc.h(r7, r12), ucc.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        if (ucc.g(r7, r12) == ucc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (ucc.f(r7, r12) == ucc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
    
        if (ucc.g(r7, r12) == ucc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
    
        if (ucc.f(r7, r12) == ucc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        if (ucc.f(r7, r12) == ucc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d9, code lost:
    
        if (ucc.f(r7, r12) == ucc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ef, code lost:
    
        if (rw9.l(ucc.h(r7, r12), ucc.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0105, code lost:
    
        if (rw9.l(ucc.h(r7, r12), ucc.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
    
        if (rw9.l(ucc.h(r7, r12), ucc.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012f, code lost:
    
        if (r5.a(r7, r12) == r5.a(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0141, code lost:
    
        if (ucc.f(r7, r12) == ucc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0155, code lost:
    
        if (ucc.g(r7, r12) == ucc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0167, code lost:
    
        if (ucc.f(r7, r12) == ucc.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017a, code lost:
    
        if (ucc.g(r7, r12) == ucc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018d, code lost:
    
        if (ucc.g(r7, r12) == ucc.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.c(r7, r12)) == java.lang.Float.floatToIntBits(r5.c(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c5, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.b(r7, r12)) != java.lang.Double.doubleToLongBits(r5.b(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (rw9.l(ucc.h(r7, r12), ucc.h(r7, r13)) != false) goto L105;
     */
    @Override // ow9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(gv4 gv4Var, gv4 gv4Var2) {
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
                        if (j(gv4Var, gv4Var2, i)) {
                            tcc tccVar = ucc.c;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (j(gv4Var, gv4Var2, i)) {
                            tcc tccVar2 = ucc.c;
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (j(gv4Var, gv4Var2, i)) {
                            tcc tccVar3 = ucc.c;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (j(gv4Var, gv4Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (j(gv4Var, gv4Var2, i)) {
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
                    case ep7.S /* 30 */:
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
                        z = rw9.l(ucc.h(j, gv4Var), ucc.h(j, gv4Var2));
                        break;
                    case 50:
                        z = rw9.l(ucc.h(j, gv4Var), ucc.h(j, gv4Var2));
                        break;
                    case ep7.n0 /* 51 */:
                    case ep7.o0 /* 52 */:
                    case ep7.p0 /* 53 */:
                    case ep7.q0 /* 54 */:
                    case ep7.r0 /* 55 */:
                    case 56:
                    case ep7.t0 /* 57 */:
                    case ep7.u0 /* 58 */:
                    case ep7.v0 /* 59 */:
                    case ep7.w0 /* 60 */:
                    case ep7.x0 /* 61 */:
                    case ep7.y0 /* 62 */:
                    case ep7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case ep7.C0 /* 66 */:
                    case ep7.D0 /* 67 */:
                    case ep7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (ucc.f(j2, gv4Var) == ucc.f(j2, gv4Var2)) {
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
                if (gv4Var.unknownFields.equals(gv4Var2.unknownFields)) {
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
    @Override // ow9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(gv4 gv4Var) {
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
                    b = ps5.b(Double.doubleToLongBits(ucc.c.b(j, gv4Var)));
                    i3 = b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    b = Float.floatToIntBits(ucc.c.c(j, gv4Var));
                    i3 = b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    b = ps5.b(ucc.g(j, gv4Var));
                    i3 = b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    b = ps5.b(ucc.g(j, gv4Var));
                    i3 = b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    b = ucc.f(j, gv4Var);
                    i3 = b + i;
                    break;
                case 5:
                    i = i3 * 53;
                    b = ps5.b(ucc.g(j, gv4Var));
                    i3 = b + i;
                    break;
                case 6:
                    i = i3 * 53;
                    b = ucc.f(j, gv4Var);
                    i3 = b + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean a = ucc.c.a(j, gv4Var);
                    Charset charset = ps5.a;
                    break;
                case 8:
                    i = i3 * 53;
                    b = ((String) ucc.h(j, gv4Var)).hashCode();
                    i3 = b + i;
                    break;
                case 9:
                    Object h = ucc.h(j, gv4Var);
                    if (h != null) {
                        i7 = h.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    b = ucc.h(j, gv4Var).hashCode();
                    i3 = b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    b = ucc.f(j, gv4Var);
                    i3 = b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    b = ucc.f(j, gv4Var);
                    i3 = b + i;
                    break;
                case 13:
                    i = i3 * 53;
                    b = ucc.f(j, gv4Var);
                    i3 = b + i;
                    break;
                case 14:
                    i = i3 * 53;
                    b = ps5.b(ucc.g(j, gv4Var));
                    i3 = b + i;
                    break;
                case 15:
                    i = i3 * 53;
                    b = ucc.f(j, gv4Var);
                    i3 = b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    b = ps5.b(ucc.g(j, gv4Var));
                    i3 = b + i;
                    break;
                case 17:
                    Object h2 = ucc.h(j, gv4Var);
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
                case ep7.S /* 30 */:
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
                    b = ucc.h(j, gv4Var).hashCode();
                    i3 = b + i;
                    break;
                case 50:
                    i = i3 * 53;
                    b = ucc.h(j, gv4Var).hashCode();
                    i3 = b + i;
                    break;
                case ep7.n0 /* 51 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ps5.b(Double.doubleToLongBits(((Double) ucc.h(j, gv4Var)).doubleValue()));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.o0 /* 52 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = Float.floatToIntBits(((Float) ucc.h(j, gv4Var)).floatValue());
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.p0 /* 53 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ps5.b(z(j, gv4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.q0 /* 54 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ps5.b(z(j, gv4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.r0 /* 55 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = y(j, gv4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ps5.b(z(j, gv4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.t0 /* 57 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = y(j, gv4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.u0 /* 58 */:
                    if (q(i5, i4, gv4Var)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) ucc.h(j, gv4Var)).booleanValue();
                        Charset charset2 = ps5.a;
                        break;
                    } else {
                        break;
                    }
                case ep7.v0 /* 59 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ((String) ucc.h(j, gv4Var)).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.w0 /* 60 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ucc.h(j, gv4Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.x0 /* 61 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ucc.h(j, gv4Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.y0 /* 62 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = y(j, gv4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.z0 /* 63 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = y(j, gv4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = y(j, gv4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ps5.b(z(j, gv4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.C0 /* 66 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = y(j, gv4Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.D0 /* 67 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ps5.b(z(j, gv4Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case ep7.E0 /* 68 */:
                    if (q(i5, i4, gv4Var)) {
                        i = i3 * 53;
                        b = ucc.h(j, gv4Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return gv4Var.unknownFields.hashCode() + (i3 * 53);
    }

    @Override // ow9
    public final void g(Object obj, wbd wbdVar) {
        int i;
        int i2;
        int i3;
        c77 c77Var = this;
        wbdVar.getClass();
        gl2 gl2Var = (gl2) wbdVar.b;
        int[] iArr = c77Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = c77Var.J(i6);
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
                    if (!c77Var.o(obj, i6, i5, i7, i3)) {
                        break;
                    } else {
                        gl2Var.s(i8, Double.doubleToRawLongBits(ucc.c.b(j, obj)));
                        continue;
                    }
                case 1:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.q(i8, Float.floatToRawIntBits(ucc.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.n(i8, ucc.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            gl2Var.y(i8, (String) object);
                            break;
                        } else {
                            gl2Var.o(i8, (o51) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.x(i8, (p3) unsafe.getObject(obj, j), c77Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.o(i8, (o51) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        gl2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        gl2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        gl2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (c77Var.o(obj, i6, i5, i7, i3)) {
                        wbdVar.p1(i8, unsafe.getObject(obj, j), c77Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    rw9.n(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 19:
                    rw9.r(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 20:
                    rw9.t(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 21:
                    rw9.z(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 22:
                    rw9.s(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 23:
                    rw9.q(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 24:
                    rw9.p(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 25:
                    rw9.m(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = rw9.a;
                    if (list != null) {
                        if (list.isEmpty()) {
                            break;
                        } else if (list instanceof n36) {
                            n36 n36Var = (n36) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = n36Var.a();
                                if (a instanceof String) {
                                    gl2Var.y(i13, (String) a);
                                } else {
                                    gl2Var.o(i13, (o51) a);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                gl2Var.y(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    ow9 m = c77Var.m(i6);
                    Class cls2 = rw9.a;
                    if (list2 != null) {
                        if (list2.isEmpty()) {
                            break;
                        } else {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                gl2Var.x(i16, (p3) list2.get(i17), m);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = rw9.a;
                    if (list3 != null) {
                        if (list3.isEmpty()) {
                            break;
                        } else {
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                gl2Var.o(i18, (o51) list3.get(i19));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 29:
                    rw9.y(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case ep7.S /* 30 */:
                    rw9.o(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 31:
                    rw9.u(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 32:
                    rw9.v(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 33:
                    rw9.w(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 34:
                    rw9.x(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, false);
                    continue;
                case 35:
                    rw9.n(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 36:
                    rw9.r(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 37:
                    rw9.t(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 38:
                    rw9.z(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 39:
                    rw9.s(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 40:
                    rw9.q(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 41:
                    rw9.p(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 42:
                    rw9.m(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 43:
                    rw9.y(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 44:
                    rw9.o(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 45:
                    rw9.u(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 46:
                    rw9.v(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 47:
                    rw9.w(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, i == true ? 1 : 0);
                    continue;
                case 48:
                    rw9.x(iArr[i6], (List) unsafe.getObject(obj, j), wbdVar, true);
                    continue;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    ow9 m2 = c77Var.m(i6);
                    Class cls4 = rw9.a;
                    if (list4 != null) {
                        if (list4.isEmpty()) {
                            break;
                        } else {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                wbdVar.p1(i20, list4.get(i21), m2);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = c77Var.b[(i6 / 3) << 1];
                        c77Var.m.getClass();
                        zm3 zm3Var = ((kl6) obj2).a;
                        for (Map.Entry entry : ((ll6) object2).entrySet()) {
                            gl2Var.A(i8, 2);
                            gl2Var.C(kl6.a(zm3Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            pb4.b(gl2Var, (t5d) zm3Var.b, i, key);
                            pb4.b(gl2Var, (v5d) zm3Var.c, 2, value);
                            i = 1;
                        }
                        break;
                    } else {
                        continue;
                    }
                case ep7.n0 /* 51 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.s(i8, Double.doubleToRawLongBits(((Double) ucc.h(j, obj)).doubleValue()));
                        break;
                    } else {
                        continue;
                    }
                case ep7.o0 /* 52 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.q(i8, Float.floatToRawIntBits(((Float) ucc.h(j, obj)).floatValue()));
                        break;
                    } else {
                        continue;
                    }
                case ep7.p0 /* 53 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case ep7.q0 /* 54 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case ep7.r0 /* 55 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 56:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case ep7.t0 /* 57 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case ep7.u0 /* 58 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.n(i8, ((Boolean) ucc.h(j, obj)).booleanValue());
                        break;
                    } else {
                        continue;
                    }
                case ep7.v0 /* 59 */:
                    if (c77Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            gl2Var.y(i8, (String) object3);
                            break;
                        } else {
                            gl2Var.o(i8, (o51) object3);
                            break;
                        }
                    } else {
                        continue;
                    }
                case ep7.w0 /* 60 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.x(i8, (p3) unsafe.getObject(obj, j), c77Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case ep7.x0 /* 61 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.o(i8, (o51) unsafe.getObject(obj, j));
                        break;
                    } else {
                        continue;
                    }
                case ep7.y0 /* 62 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.B(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case ep7.z0 /* 63 */:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 64:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (c77Var.q(i8, i6, obj)) {
                        gl2Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case ep7.C0 /* 66 */:
                    if (c77Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        gl2Var.B(i8, (y << 1) ^ (y >> 31));
                        break;
                    } else {
                        continue;
                    }
                case ep7.D0 /* 67 */:
                    if (c77Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        gl2Var.D(i8, (z << (i == true ? 1L : 0L)) ^ (z >> 63));
                        break;
                    } else {
                        continue;
                    }
                case ep7.E0 /* 68 */:
                    if (c77Var.q(i8, i6, obj)) {
                        wbdVar.p1(i8, unsafe.getObject(obj, j), c77Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
            }
            c77Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        c77Var.l.getClass();
        ((gv4) obj).unknownFields.d(wbdVar);
    }

    @Override // ow9
    public final int h(gv4 gv4Var) {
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
        c77 c77Var = this;
        gv4 gv4Var2 = gv4Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = c77Var.a;
            if (i8 >= iArr.length) {
                c77Var.l.getClass();
                return gv4Var2.unknownFields.b() + i10;
            }
            int J = c77Var.J(i8);
            int I = I(J);
            int i12 = iArr[i8];
            int i13 = iArr[i8 + 2];
            int i14 = i13 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i14 != i11) {
                    i9 = i14 == 1048575 ? 0 : unsafe.getInt(gv4Var2, i14);
                    i11 = i14;
                }
                i = 1 << (i13 >>> 20);
            } else {
                i = 0;
            }
            long j = J & 1048575;
            if (I >= qb4.b.a) {
                byte b = qb4.c.a;
            }
            switch (I) {
                case 0:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        g = gl2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        g2 = gl2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    c77Var = this;
                    gv4Var2 = gv4Var;
                    break;
                case 2:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        long j2 = unsafe.getLong(gv4Var2, j);
                        g3 = gl2.g(i12);
                        i2 = gl2.i(j2);
                        i10 += i2 + g3;
                    }
                    c77Var = this;
                    break;
                case 3:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        long j3 = unsafe.getLong(gv4Var2, j);
                        g3 = gl2.g(i12);
                        i2 = gl2.i(j3);
                        i10 += i2 + g3;
                    }
                    c77Var = this;
                    break;
                case 4:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        int i15 = unsafe.getInt(gv4Var2, j);
                        g4 = gl2.g(i12);
                        i3 = gl2.i(i15);
                        i10 += i3 + g4;
                    }
                    c77Var = this;
                    break;
                case 5:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        g5 = gl2.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    c77Var = this;
                    gv4Var2 = gv4Var;
                    break;
                case 6:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        g2 = gl2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    c77Var = this;
                    gv4Var2 = gv4Var;
                    break;
                case 7:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        g6 = gl2.g(i12) + 1;
                        i10 += g6;
                    }
                    c77Var = this;
                    gv4Var2 = gv4Var;
                    break;
                case 8:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        Object object = unsafe.getObject(gv4Var2, j);
                        if (object instanceof o51) {
                            int g16 = gl2.g(i12);
                            int size3 = ((o51) object).size();
                            f = uv6.f(size3, size3, g16, i10);
                        } else {
                            f = gl2.f((String) object) + gl2.g(i12) + i10;
                        }
                        i10 = f;
                    }
                    c77Var = this;
                    break;
                case 9:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        Object object2 = unsafe.getObject(gv4Var2, j);
                        ow9 m = c77Var.m(i8);
                        Class cls = rw9.a;
                        g7 = gl2.g(i12);
                        a = ((p3) object2).a(m);
                        i10 = uv6.f(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        o51 o51Var = (o51) unsafe.getObject(gv4Var2, j);
                        int g17 = gl2.g(i12);
                        int size4 = o51Var.size();
                        i10 = uv6.f(size4, size4, g17, i10);
                    }
                    c77Var = this;
                    break;
                case 11:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        int i16 = unsafe.getInt(gv4Var2, j);
                        g4 = gl2.g(i12);
                        i3 = gl2.h(i16);
                        i10 += i3 + g4;
                    }
                    c77Var = this;
                    break;
                case 12:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        int i17 = unsafe.getInt(gv4Var2, j);
                        g4 = gl2.g(i12);
                        i3 = gl2.i(i17);
                        i10 += i3 + g4;
                    }
                    c77Var = this;
                    break;
                case 13:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        g2 = gl2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    c77Var = this;
                    gv4Var2 = gv4Var;
                    break;
                case 14:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        g5 = gl2.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    c77Var = this;
                    gv4Var2 = gv4Var;
                    break;
                case 15:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        int i18 = unsafe.getInt(gv4Var2, j);
                        g4 = gl2.g(i12);
                        i3 = gl2.h((i18 << 1) ^ (i18 >> 31));
                        i10 += i3 + g4;
                    }
                    c77Var = this;
                    break;
                case 16:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        long j4 = unsafe.getLong(gv4Var2, j);
                        g3 = gl2.g(i12);
                        i2 = gl2.i((j4 << 1) ^ (j4 >> 63));
                        i10 += i2 + g3;
                    }
                    c77Var = this;
                    break;
                case 17:
                    if (c77Var.o(gv4Var2, i8, i11, i9, i)) {
                        p3 p3Var = (p3) unsafe.getObject(gv4Var2, j);
                        ow9 m2 = c77Var.m(i8);
                        g8 = gl2.g(i12) << 1;
                        a2 = p3Var.a(m2);
                        c = a2 + g8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    c = rw9.c(i12, (List) unsafe.getObject(gv4Var2, j));
                    i10 += c;
                    break;
                case 19:
                    c = rw9.b(i12, (List) unsafe.getObject(gv4Var2, j));
                    i10 += c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(gv4Var2, j);
                    Class cls2 = rw9.a;
                    if (list.size() != 0) {
                        g9 = (gl2.g(i12) * list.size()) + rw9.e(list);
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 21:
                    List list2 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls3 = rw9.a;
                    size = list2.size();
                    if (size != 0) {
                        i4 = rw9.i(list2);
                        g10 = gl2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 22:
                    List list3 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls4 = rw9.a;
                    size = list3.size();
                    if (size != 0) {
                        i4 = rw9.d(list3);
                        g10 = gl2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 23:
                    c = rw9.c(i12, (List) unsafe.getObject(gv4Var2, j));
                    i10 += c;
                    break;
                case 24:
                    c = rw9.b(i12, (List) unsafe.getObject(gv4Var2, j));
                    i10 += c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls5 = rw9.a;
                    int size5 = list4.size();
                    i10 += size5 == 0 ? 0 : (gl2.g(i12) + 1) * size5;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls6 = rw9.a;
                    int size6 = list5.size();
                    if (size6 != 0) {
                        g9 = gl2.g(i12) * size6;
                        if (list5 instanceof n36) {
                            n36 n36Var = (n36) list5;
                            for (int i19 = 0; i19 < size6; i19++) {
                                Object a3 = n36Var.a();
                                if (a3 instanceof o51) {
                                    int size7 = ((o51) a3).size();
                                    g9 = gl2.h(size7) + size7 + g9;
                                } else {
                                    g9 = gl2.f((String) a3) + g9;
                                }
                            }
                        } else {
                            for (int i20 = 0; i20 < size6; i20++) {
                                Object obj = list5.get(i20);
                                if (obj instanceof o51) {
                                    int size8 = ((o51) obj).size();
                                    g9 = gl2.h(size8) + size8 + g9;
                                } else {
                                    g9 = gl2.f((String) obj) + g9;
                                }
                            }
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 27:
                    List list6 = (List) unsafe.getObject(gv4Var2, j);
                    ow9 m3 = c77Var.m(i8);
                    Class cls7 = rw9.a;
                    int size9 = list6.size();
                    if (size9 == 0) {
                        g11 = 0;
                    } else {
                        g11 = gl2.g(i12) * size9;
                        for (int i21 = 0; i21 < size9; i21++) {
                            int a4 = ((p3) list6.get(i21)).a(m3);
                            g11 += gl2.h(a4) + a4;
                        }
                    }
                    i10 += g11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls8 = rw9.a;
                    int size10 = list7.size();
                    if (size10 != 0) {
                        g9 = gl2.g(i12) * size10;
                        for (int i22 = 0; i22 < list7.size(); i22++) {
                            int size11 = ((o51) list7.get(i22)).size();
                            g9 += gl2.h(size11) + size11;
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 29:
                    List list8 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls9 = rw9.a;
                    size = list8.size();
                    if (size != 0) {
                        i4 = rw9.h(list8);
                        g10 = gl2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case ep7.S /* 30 */:
                    List list9 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls10 = rw9.a;
                    size = list9.size();
                    if (size != 0) {
                        i4 = rw9.a(list9);
                        g10 = gl2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 31:
                    c = rw9.b(i12, (List) unsafe.getObject(gv4Var2, j));
                    i10 += c;
                    break;
                case 32:
                    c = rw9.c(i12, (List) unsafe.getObject(gv4Var2, j));
                    i10 += c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls11 = rw9.a;
                    size = list10.size();
                    if (size != 0) {
                        i4 = rw9.f(list10);
                        g10 = gl2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 34:
                    List list11 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls12 = rw9.a;
                    size = list11.size();
                    if (size != 0) {
                        i4 = rw9.g(list11);
                        g10 = gl2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 35:
                    List list12 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls13 = rw9.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls14 = rw9.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    size2 = rw9.e((List) unsafe.getObject(gv4Var2, j));
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    size2 = rw9.i((List) unsafe.getObject(gv4Var2, j));
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    size2 = rw9.d((List) unsafe.getObject(gv4Var2, j));
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls15 = rw9.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls16 = rw9.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls17 = rw9.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    size2 = rw9.h((List) unsafe.getObject(gv4Var2, j));
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    size2 = rw9.a((List) unsafe.getObject(gv4Var2, j));
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls18 = rw9.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(gv4Var2, j);
                    Class cls19 = rw9.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    size2 = rw9.f((List) unsafe.getObject(gv4Var2, j));
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    size2 = rw9.g((List) unsafe.getObject(gv4Var2, j));
                    if (size2 > 0) {
                        g12 = gl2.g(i12);
                        i10 = uv6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(gv4Var2, j);
                    ow9 m4 = c77Var.m(i8);
                    Class cls20 = rw9.a;
                    int size12 = list19.size();
                    if (size12 == 0) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (int i23 = 0; i23 < size12; i23++) {
                            i5 += ((p3) list19.get(i23)).a(m4) + (gl2.g(i12) << 1);
                        }
                    }
                    i10 += i5;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(gv4Var2, j);
                    Object obj2 = c77Var.b[(i8 / 3) << 1];
                    c77Var.m.getClass();
                    ll6 ll6Var = (ll6) object3;
                    kl6 kl6Var = (kl6) obj2;
                    if (!ll6Var.isEmpty()) {
                        g9 = 0;
                        for (Map.Entry entry : ll6Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            kl6Var.getClass();
                            int g18 = gl2.g(i12);
                            int a5 = kl6.a(kl6Var.a, key, value);
                            g9 = uv6.f(a5, a5, g18, g9);
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case ep7.n0 /* 51 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        g = gl2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case ep7.o0 /* 52 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        g13 = gl2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case ep7.p0 /* 53 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        long z = z(j, gv4Var2);
                        g14 = gl2.g(i12);
                        i6 = gl2.i(z);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case ep7.q0 /* 54 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        long z2 = z(j, gv4Var2);
                        g14 = gl2.g(i12);
                        i6 = gl2.i(z2);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case ep7.r0 /* 55 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        int y = y(j, gv4Var2);
                        g15 = gl2.g(i12);
                        i7 = gl2.i(y);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        g = gl2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case ep7.t0 /* 57 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        g13 = gl2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case ep7.u0 /* 58 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        c = gl2.g(i12) + 1;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case ep7.v0 /* 59 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        Object object4 = unsafe.getObject(gv4Var2, j);
                        if (object4 instanceof o51) {
                            int g19 = gl2.g(i12);
                            int size13 = ((o51) object4).size();
                            f2 = uv6.f(size13, size13, g19, i10);
                        } else {
                            f2 = gl2.f((String) object4) + gl2.g(i12) + i10;
                        }
                        i10 = f2;
                        break;
                    } else {
                        break;
                    }
                case ep7.w0 /* 60 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        Object object5 = unsafe.getObject(gv4Var2, j);
                        ow9 m5 = c77Var.m(i8);
                        Class cls21 = rw9.a;
                        g7 = gl2.g(i12);
                        a = ((p3) object5).a(m5);
                        i10 = uv6.f(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case ep7.x0 /* 61 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        o51 o51Var2 = (o51) unsafe.getObject(gv4Var2, j);
                        int g20 = gl2.g(i12);
                        int size14 = o51Var2.size();
                        i10 = uv6.f(size14, size14, g20, i10);
                        break;
                    } else {
                        break;
                    }
                case ep7.y0 /* 62 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        int y2 = y(j, gv4Var2);
                        g15 = gl2.g(i12);
                        i7 = gl2.h(y2);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case ep7.z0 /* 63 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        int y3 = y(j, gv4Var2);
                        g15 = gl2.g(i12);
                        i7 = gl2.i(y3);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        g13 = gl2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        g = gl2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case ep7.C0 /* 66 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        int y4 = y(j, gv4Var2);
                        g15 = gl2.g(i12);
                        i7 = gl2.h((y4 << 1) ^ (y4 >> 31));
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case ep7.D0 /* 67 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        long z3 = z(j, gv4Var2);
                        g14 = gl2.g(i12);
                        i6 = gl2.i((z3 << 1) ^ (z3 >> 63));
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case ep7.E0 /* 68 */:
                    if (c77Var.q(i12, i8, gv4Var2)) {
                        p3 p3Var2 = (p3) unsafe.getObject(gv4Var2, j);
                        ow9 m6 = c77Var.m(i8);
                        g8 = gl2.g(i12) << 1;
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

    /* JADX WARN: Removed duplicated region for block: B:59:0x082c A[Catch: all -> 0x0852, TryCatch #11 {all -> 0x0852, blocks: (B:57:0x0827, B:59:0x082c, B:60:0x0831, B:124:0x04f9, B:127:0x04fe, B:128:0x0516, B:129:0x052e, B:130:0x0546, B:131:0x055e, B:132:0x0576, B:133:0x058e, B:134:0x05a6, B:135:0x05be, B:136:0x05e6, B:137:0x0606, B:138:0x0626, B:139:0x0647, B:140:0x0668, B:141:0x068b, B:142:0x06ab, B:143:0x06c4, B:144:0x06ec, B:145:0x06fd, B:146:0x071f, B:147:0x0740, B:148:0x0761, B:149:0x0781, B:150:0x07a1, B:151:0x07c1, B:152:0x07e4, B:160:0x0806), top: B:56:0x0827 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0837 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x085a A[LOOP:3: B:73:0x0858->B:74:0x085a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0864  */
    @Override // ow9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Object obj, cf0 cf0Var, e84 e84Var) {
        c77 c77Var;
        int[] iArr;
        int i;
        int i2;
        cf0 cf0Var2;
        e84 e84Var2;
        int I;
        Unsafe unsafe;
        k86 k86Var;
        c77 c77Var2 = this;
        Object obj2 = obj;
        cf0 cf0Var3 = cf0Var;
        e84 e84Var3 = e84Var;
        e84Var3.getClass();
        if (!p(obj2)) {
            kr5.q(obj2, "Mutating immutable message: ");
            return;
        }
        kcc kccVar = c77Var2.l;
        int[] iArr2 = c77Var2.g;
        int i3 = c77Var2.i;
        int i4 = c77Var2.h;
        jcc jccVar = null;
        while (true) {
            try {
                int c = cf0Var3.c();
                int A = c77Var2.A(c);
                if (A >= 0) {
                    int J = c77Var2.J(A);
                    try {
                        try {
                            I = I(J);
                            unsafe = o;
                            k86Var = c77Var2.k;
                        } catch (at5 unused) {
                            c77Var = c77Var2;
                            iArr = iArr2;
                            i2 = i3;
                        }
                        switch (I) {
                            case 0:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x = x(J);
                                cf0Var2.B(1);
                                try {
                                    try {
                                        ucc.c.f(obj, x, ((el2) cf0Var2.d).h());
                                        obj2 = obj;
                                        c77Var.G(A, obj2);
                                    } catch (at5 unused2) {
                                        obj2 = obj;
                                        try {
                                            kccVar.getClass();
                                            if (jccVar == null) {
                                            }
                                            if (!kcc.b(0, cf0Var2, jccVar)) {
                                            }
                                            cf0Var3 = cf0Var2;
                                            e84Var3 = e84Var2;
                                            iArr2 = iArr;
                                            i3 = i2;
                                            c77Var2 = c77Var;
                                        } catch (Throwable th) {
                                            th = th;
                                            i = i2;
                                            while (i4 < i) {
                                            }
                                            if (jccVar != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj2 = obj;
                                        i = i2;
                                        while (i4 < i) {
                                        }
                                        if (jccVar != null) {
                                        }
                                        throw th;
                                    }
                                } catch (at5 unused3) {
                                    obj2 = obj;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj;
                                }
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                                break;
                            case 1:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x2 = x(J);
                                cf0Var2.B(5);
                                ucc.c.g(obj2, x2, ((el2) cf0Var2.d).l());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 2:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x3 = x(J);
                                cf0Var2.B(0);
                                ucc.n(obj2, x3, ((el2) cf0Var2.d).n());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 3:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x4 = x(J);
                                cf0Var2.B(0);
                                ucc.n(obj2, x4, ((el2) cf0Var2.d).w());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 4:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x5 = x(J);
                                cf0Var2.B(0);
                                ucc.m(x5, obj2, ((el2) cf0Var2.d).m());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 5:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x6 = x(J);
                                cf0Var2.B(1);
                                ucc.n(obj2, x6, ((el2) cf0Var2.d).k());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 6:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x7 = x(J);
                                cf0Var2.B(5);
                                ucc.m(x7, obj2, ((el2) cf0Var2.d).j());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 7:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x8 = x(J);
                                cf0Var2.B(0);
                                ucc.c.d(obj2, x8, ((el2) cf0Var2.d).f());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 8:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                c77Var.D(J, cf0Var2, obj2);
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 9:
                                c77Var = c77Var2;
                                iArr = iArr2;
                                i2 = i3;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                p3 p3Var = (p3) c77Var.u(A, obj2);
                                ow9 m = c77Var.m(A);
                                cf0Var2.B(2);
                                cf0Var2.f(p3Var, m, e84Var2);
                                unsafe.putObject(obj2, c77Var.J(A) & 1048575, p3Var);
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 10:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                ucc.o(x(J), obj2, cf0Var2.h());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 11:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x9 = x(J);
                                cf0Var2.B(0);
                                ucc.m(x9, obj2, ((el2) cf0Var2.d).v());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 12:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var2.B(0);
                                int i5 = ((el2) cf0Var2.d).i();
                                c77Var.l(A);
                                ucc.m(x(J), obj2, i5);
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 13:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x10 = x(J);
                                cf0Var2.B(5);
                                ucc.m(x10, obj2, ((el2) cf0Var2.d).o());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 14:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x11 = x(J);
                                cf0Var2.B(1);
                                ucc.n(obj2, x11, ((el2) cf0Var2.d).p());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 15:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x12 = x(J);
                                cf0Var2.B(0);
                                ucc.m(x12, obj2, ((el2) cf0Var2.d).q());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 16:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x13 = x(J);
                                cf0Var2.B(0);
                                ucc.n(obj2, x13, ((el2) cf0Var2.d).r());
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 17:
                                c77Var = c77Var2;
                                iArr = iArr2;
                                i2 = i3;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                p3 p3Var2 = (p3) c77Var.u(A, obj2);
                                ow9 m2 = c77Var.m(A);
                                cf0Var2.B(3);
                                cf0Var2.e(p3Var2, m2, e84Var2);
                                unsafe.putObject(obj2, c77Var.J(A) & 1048575, p3Var2);
                                c77Var.G(A, obj2);
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 18:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x14 = x(J);
                                k86Var.getClass();
                                cf0Var2.j(k86.a(x14, obj2));
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 19:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x15 = x(J);
                                k86Var.getClass();
                                cf0Var2.o(k86.a(x15, obj2));
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 20:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x16 = x(J);
                                k86Var.getClass();
                                cf0Var2.q(k86.a(x16, obj2));
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 21:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x17 = x(J);
                                k86Var.getClass();
                                cf0Var2.x(k86.a(x17, obj2));
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 22:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x18 = x(J);
                                k86Var.getClass();
                                cf0Var2.p(k86.a(x18, obj2));
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 23:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x19 = x(J);
                                k86Var.getClass();
                                cf0Var2.n(k86.a(x19, obj2));
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 24:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x20 = x(J);
                                k86Var.getClass();
                                cf0Var2.m(k86.a(x20, obj2));
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 25:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                long x21 = x(J);
                                k86Var.getClass();
                                cf0Var2.g(k86.a(x21, obj2));
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 26:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                try {
                                    c77Var.E(J, cf0Var2, obj2);
                                } catch (at5 unused4) {
                                    kccVar.getClass();
                                    if (jccVar == null) {
                                    }
                                    if (!kcc.b(0, cf0Var2, jccVar)) {
                                    }
                                    cf0Var3 = cf0Var2;
                                    e84Var3 = e84Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    c77Var2 = c77Var;
                                }
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                                break;
                            case 27:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    c77Var2.C(obj2, J, cf0Var3, c77Var2.m(A), e84Var);
                                    cf0Var2 = cf0Var3;
                                    e84Var2 = e84Var;
                                    c77Var = c77Var2;
                                } catch (at5 unused5) {
                                    cf0Var2 = cf0Var3;
                                    e84Var2 = e84Var;
                                    c77Var = c77Var2;
                                    kccVar.getClass();
                                    if (jccVar == null) {
                                    }
                                    if (!kcc.b(0, cf0Var2, jccVar)) {
                                    }
                                    cf0Var3 = cf0Var2;
                                    e84Var3 = e84Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    c77Var2 = c77Var;
                                }
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                                break;
                            case 28:
                                iArr = iArr2;
                                i2 = i3;
                                long x22 = x(J);
                                k86Var.getClass();
                                cf0Var3.i(k86.a(x22, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 29:
                                iArr = iArr2;
                                i2 = i3;
                                long x23 = x(J);
                                k86Var.getClass();
                                cf0Var3.w(k86.a(x23, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.S /* 30 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x24 = x(J);
                                k86Var.getClass();
                                os5 a = k86.a(x24, obj2);
                                cf0Var3.k(a);
                                c77Var2.l(A);
                                rw9.j(obj2, c, a, jccVar, kccVar);
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 31:
                                iArr = iArr2;
                                i2 = i3;
                                long x25 = x(J);
                                k86Var.getClass();
                                cf0Var3.r(k86.a(x25, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 32:
                                iArr = iArr2;
                                i2 = i3;
                                long x26 = x(J);
                                k86Var.getClass();
                                cf0Var3.s(k86.a(x26, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 33:
                                iArr = iArr2;
                                i2 = i3;
                                long x27 = x(J);
                                k86Var.getClass();
                                cf0Var3.t(k86.a(x27, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 34:
                                iArr = iArr2;
                                i2 = i3;
                                long x28 = x(J);
                                k86Var.getClass();
                                cf0Var3.u(k86.a(x28, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 35:
                                iArr = iArr2;
                                i2 = i3;
                                long x29 = x(J);
                                k86Var.getClass();
                                cf0Var3.j(k86.a(x29, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 36:
                                iArr = iArr2;
                                i2 = i3;
                                long x30 = x(J);
                                k86Var.getClass();
                                cf0Var3.o(k86.a(x30, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 37:
                                iArr = iArr2;
                                i2 = i3;
                                long x31 = x(J);
                                k86Var.getClass();
                                cf0Var3.q(k86.a(x31, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 38:
                                iArr = iArr2;
                                i2 = i3;
                                long x32 = x(J);
                                k86Var.getClass();
                                cf0Var3.x(k86.a(x32, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 39:
                                iArr = iArr2;
                                i2 = i3;
                                long x33 = x(J);
                                k86Var.getClass();
                                cf0Var3.p(k86.a(x33, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 40:
                                iArr = iArr2;
                                i2 = i3;
                                long x34 = x(J);
                                k86Var.getClass();
                                cf0Var3.n(k86.a(x34, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 41:
                                iArr = iArr2;
                                i2 = i3;
                                long x35 = x(J);
                                k86Var.getClass();
                                cf0Var3.m(k86.a(x35, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 42:
                                iArr = iArr2;
                                i2 = i3;
                                long x36 = x(J);
                                k86Var.getClass();
                                cf0Var3.g(k86.a(x36, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 43:
                                iArr = iArr2;
                                i2 = i3;
                                long x37 = x(J);
                                k86Var.getClass();
                                cf0Var3.w(k86.a(x37, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 44:
                                iArr = iArr2;
                                i2 = i3;
                                long x38 = x(J);
                                k86Var.getClass();
                                os5 a2 = k86.a(x38, obj2);
                                cf0Var3.k(a2);
                                c77Var2.l(A);
                                rw9.j(obj2, c, a2, jccVar, kccVar);
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 45:
                                iArr = iArr2;
                                i2 = i3;
                                long x39 = x(J);
                                k86Var.getClass();
                                cf0Var3.r(k86.a(x39, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 46:
                                iArr = iArr2;
                                i2 = i3;
                                long x40 = x(J);
                                k86Var.getClass();
                                cf0Var3.s(k86.a(x40, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 47:
                                iArr = iArr2;
                                i2 = i3;
                                long x41 = x(J);
                                k86Var.getClass();
                                cf0Var3.t(k86.a(x41, obj2));
                                e84Var2 = e84Var;
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 48:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    long x42 = x(J);
                                    k86Var.getClass();
                                    cf0Var3.u(k86.a(x42, obj2));
                                    e84Var2 = e84Var;
                                    c77Var = c77Var2;
                                    cf0Var2 = cf0Var3;
                                } catch (at5 unused6) {
                                    e84Var2 = e84Var;
                                    c77Var = c77Var2;
                                    cf0Var2 = cf0Var3;
                                    kccVar.getClass();
                                    if (jccVar == null) {
                                    }
                                    if (!kcc.b(0, cf0Var2, jccVar)) {
                                    }
                                    cf0Var3 = cf0Var2;
                                    e84Var3 = e84Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    c77Var2 = c77Var;
                                }
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                                break;
                            case 49:
                                iArr = iArr2;
                                i2 = i3;
                                obj2 = obj;
                                try {
                                    c77Var2.B(obj2, x(J), cf0Var, c77Var2.m(A), e84Var);
                                    cf0Var3 = cf0Var;
                                    e84Var2 = e84Var;
                                    c77Var = c77Var2;
                                    cf0Var2 = cf0Var3;
                                } catch (at5 unused7) {
                                    e84Var2 = e84Var;
                                    c77Var = c77Var2;
                                    cf0Var2 = cf0Var;
                                    kccVar.getClass();
                                    if (jccVar == null) {
                                        jccVar = kcc.a(obj2);
                                    }
                                    if (!kcc.b(0, cf0Var2, jccVar)) {
                                        int i6 = i2;
                                        while (i4 < i6) {
                                            c77Var.k(iArr[i4], obj2, jccVar);
                                            i4++;
                                        }
                                        if (jccVar == null) {
                                            return;
                                        }
                                        ((gv4) obj2).unknownFields = jccVar;
                                        return;
                                    }
                                    cf0Var3 = cf0Var2;
                                    e84Var3 = e84Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    c77Var2 = c77Var;
                                }
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 50:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    c77Var2.r(obj2, A, c77Var2.b[(A / 3) << 1], e84Var3, cf0Var3);
                                    obj2 = obj;
                                    cf0Var2 = cf0Var;
                                    e84Var2 = e84Var;
                                    c77Var = c77Var2;
                                } catch (at5 unused8) {
                                    obj2 = obj;
                                    cf0Var2 = cf0Var;
                                    e84Var2 = e84Var;
                                    c77Var = c77Var2;
                                    kccVar.getClass();
                                    if (jccVar == null) {
                                    }
                                    if (!kcc.b(0, cf0Var2, jccVar)) {
                                    }
                                    cf0Var3 = cf0Var2;
                                    e84Var3 = e84Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    c77Var2 = c77Var;
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj2 = obj;
                                    c77Var = c77Var2;
                                    i = i2;
                                    while (i4 < i) {
                                    }
                                    if (jccVar != null) {
                                    }
                                    throw th;
                                }
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                                break;
                            case ep7.n0 /* 51 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x43 = x(J);
                                cf0Var3.B(1);
                                ucc.o(x43, obj2, Double.valueOf(((el2) cf0Var3.d).h()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.o0 /* 52 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x44 = x(J);
                                cf0Var3.B(5);
                                ucc.o(x44, obj2, Float.valueOf(((el2) cf0Var3.d).l()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.p0 /* 53 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x45 = x(J);
                                cf0Var3.B(0);
                                ucc.o(x45, obj2, Long.valueOf(((el2) cf0Var3.d).n()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.q0 /* 54 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x46 = x(J);
                                cf0Var3.B(0);
                                ucc.o(x46, obj2, Long.valueOf(((el2) cf0Var3.d).w()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.r0 /* 55 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x47 = x(J);
                                cf0Var3.B(0);
                                ucc.o(x47, obj2, Integer.valueOf(((el2) cf0Var3.d).m()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 56:
                                iArr = iArr2;
                                i2 = i3;
                                long x48 = x(J);
                                cf0Var3.B(1);
                                ucc.o(x48, obj2, Long.valueOf(((el2) cf0Var3.d).k()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.t0 /* 57 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x49 = x(J);
                                cf0Var3.B(5);
                                ucc.o(x49, obj2, Integer.valueOf(((el2) cf0Var3.d).j()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.u0 /* 58 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x50 = x(J);
                                cf0Var3.B(0);
                                ucc.o(x50, obj2, Boolean.valueOf(((el2) cf0Var3.d).f()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.v0 /* 59 */:
                                iArr = iArr2;
                                i2 = i3;
                                c77Var2.D(J, cf0Var3, obj2);
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.w0 /* 60 */:
                                iArr = iArr2;
                                i2 = i3;
                                p3 p3Var3 = (p3) c77Var2.v(c, A, obj2);
                                ow9 m3 = c77Var2.m(A);
                                cf0Var3.B(2);
                                cf0Var3.f(p3Var3, m3, e84Var3);
                                unsafe.putObject(obj2, c77Var2.J(A) & 1048575, p3Var3);
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.x0 /* 61 */:
                                iArr = iArr2;
                                i2 = i3;
                                ucc.o(x(J), obj2, cf0Var3.h());
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.y0 /* 62 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x51 = x(J);
                                cf0Var3.B(0);
                                ucc.o(x51, obj2, Integer.valueOf(((el2) cf0Var3.d).v()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.z0 /* 63 */:
                                iArr = iArr2;
                                i2 = i3;
                                cf0Var3.B(0);
                                int i7 = ((el2) cf0Var3.d).i();
                                c77Var2.l(A);
                                ucc.o(x(J), obj2, Integer.valueOf(i7));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 64:
                                iArr = iArr2;
                                i2 = i3;
                                long x52 = x(J);
                                cf0Var3.B(5);
                                ucc.o(x52, obj2, Integer.valueOf(((el2) cf0Var3.d).o()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case 65:
                                iArr = iArr2;
                                i2 = i3;
                                long x53 = x(J);
                                cf0Var3.B(1);
                                ucc.o(x53, obj2, Long.valueOf(((el2) cf0Var3.d).p()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.C0 /* 66 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x54 = x(J);
                                cf0Var3.B(0);
                                ucc.o(x54, obj2, Integer.valueOf(((el2) cf0Var3.d).q()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.D0 /* 67 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x55 = x(J);
                                cf0Var3.B(0);
                                ucc.o(x55, obj2, Long.valueOf(((el2) cf0Var3.d).r()));
                                c77Var2.H(c, A, obj2);
                                c77Var = c77Var2;
                                cf0Var2 = cf0Var3;
                                e84Var2 = e84Var3;
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                            case ep7.E0 /* 68 */:
                                try {
                                    p3 p3Var4 = (p3) c77Var2.v(c, A, obj2);
                                    ow9 m4 = c77Var2.m(A);
                                    cf0Var3.B(3);
                                    cf0Var3.e(p3Var4, m4, e84Var3);
                                    iArr = iArr2;
                                    i2 = i3;
                                    try {
                                        try {
                                            unsafe.putObject(obj2, c77Var2.J(A) & 1048575, p3Var4);
                                            c77Var2.H(c, A, obj2);
                                            c77Var = c77Var2;
                                            cf0Var2 = cf0Var3;
                                            e84Var2 = e84Var3;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            c77Var = c77Var2;
                                            i = i2;
                                            while (i4 < i) {
                                                c77Var.k(iArr[i4], obj2, jccVar);
                                                i4++;
                                            }
                                            if (jccVar != null) {
                                                kccVar.getClass();
                                                ((gv4) obj2).unknownFields = jccVar;
                                            }
                                            throw th;
                                        }
                                    } catch (at5 unused9) {
                                        c77Var = c77Var2;
                                        cf0Var2 = cf0Var3;
                                        e84Var2 = e84Var3;
                                        kccVar.getClass();
                                        if (jccVar == null) {
                                        }
                                        if (!kcc.b(0, cf0Var2, jccVar)) {
                                        }
                                        cf0Var3 = cf0Var2;
                                        e84Var3 = e84Var2;
                                        iArr2 = iArr;
                                        i3 = i2;
                                        c77Var2 = c77Var;
                                    }
                                } catch (at5 unused10) {
                                    iArr = iArr2;
                                    i2 = i3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    iArr = iArr2;
                                    i2 = i3;
                                }
                                cf0Var3 = cf0Var2;
                                e84Var3 = e84Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                c77Var2 = c77Var;
                                break;
                            default:
                                if (jccVar == null) {
                                    kccVar.getClass();
                                    jccVar = kcc.a(obj2);
                                }
                                kccVar.getClass();
                                if (kcc.b(0, cf0Var3, jccVar)) {
                                    c77Var = c77Var2;
                                    iArr = iArr2;
                                    i2 = i3;
                                    cf0Var2 = cf0Var3;
                                    e84Var2 = e84Var3;
                                    cf0Var3 = cf0Var2;
                                    e84Var3 = e84Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    c77Var2 = c77Var;
                                } else {
                                    while (i4 < i3) {
                                        c77Var2.k(iArr2[i4], obj2, jccVar);
                                        i4++;
                                    }
                                    if (jccVar == null) {
                                        return;
                                    }
                                }
                                break;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        c77Var = c77Var2;
                        iArr = iArr2;
                        i2 = i3;
                    }
                } else if (c == Integer.MAX_VALUE) {
                    while (i4 < i3) {
                        c77Var2.k(iArr2[i4], obj2, jccVar);
                        i4++;
                    }
                    if (jccVar == null) {
                        return;
                    } else {
                        kccVar.getClass();
                    }
                } else {
                    kccVar.getClass();
                    if (jccVar == null) {
                        jccVar = kcc.a(obj2);
                    }
                    if (!kcc.b(0, cf0Var3, jccVar)) {
                        while (i4 < i3) {
                            c77Var2.k(iArr2[i4], obj2, jccVar);
                            i4++;
                        }
                        if (jccVar == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                c77Var = c77Var2;
                iArr = iArr2;
                i = i3;
            }
        }
    }

    public final boolean j(gv4 gv4Var, gv4 gv4Var2, int i) {
        return n(i, gv4Var) == n(i, gv4Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (ucc.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        wtb.o();
    }

    public final ow9 m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        ow9 ow9Var = (ow9) objArr[i2];
        if (ow9Var != null) {
            return ow9Var;
        }
        ow9 a = uy8.c.a((Class) objArr[i2 + 1]);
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
                    return Double.doubleToRawLongBits(ucc.c.b(j2, obj)) != 0;
                case 1:
                    if (Float.floatToRawIntBits(ucc.c.c(j2, obj)) != 0) {
                    }
                    break;
                case 2:
                    if (ucc.g(j2, obj) != 0) {
                    }
                    break;
                case 3:
                    if (ucc.g(j2, obj) != 0) {
                    }
                    break;
                case 4:
                    if (ucc.f(j2, obj) != 0) {
                    }
                    break;
                case 5:
                    if (ucc.g(j2, obj) != 0) {
                    }
                    break;
                case 6:
                    if (ucc.f(j2, obj) != 0) {
                    }
                    break;
                case 7:
                    return ucc.c.a(j2, obj);
                case 8:
                    Object h = ucc.h(j2, obj);
                    if (h instanceof String) {
                        return !((String) h).isEmpty();
                    }
                    if (h instanceof o51) {
                        return !o51.c.equals(h);
                    }
                    q09.c();
                    return false;
                case 9:
                    if (ucc.h(j2, obj) != null) {
                    }
                    break;
                case 10:
                    return !o51.c.equals(ucc.h(j2, obj));
                case 11:
                    if (ucc.f(j2, obj) != 0) {
                    }
                    break;
                case 12:
                    if (ucc.f(j2, obj) != 0) {
                    }
                    break;
                case 13:
                    if (ucc.f(j2, obj) != 0) {
                    }
                    break;
                case 14:
                    if (ucc.g(j2, obj) != 0) {
                    }
                    break;
                case 15:
                    if (ucc.f(j2, obj) != 0) {
                    }
                    break;
                case 16:
                    if (ucc.g(j2, obj) != 0) {
                    }
                    break;
                case 17:
                    if (ucc.h(j2, obj) != null) {
                    }
                    break;
                default:
                    q09.c();
                    return false;
            }
        } else {
            if ((ucc.f(j, obj) & (1 << (i2 >>> 20))) != 0) {
            }
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? n(i, obj) : (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return ucc.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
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
    public final void r(Object obj, int i, Object obj2, e84 e84Var, cf0 cf0Var) {
        long J = J(i) & 1048575;
        Object h = ucc.h(J, obj);
        ml6 ml6Var = this.m;
        if (h == null) {
            ml6Var.getClass();
            h = ll6.b.c();
            ucc.o(J, obj, h);
        } else {
            ml6Var.getClass();
            if (!((ll6) h).a) {
                Object c = ll6.b.c();
                ml6.a(c, h);
                ucc.o(J, obj, c);
                h = c;
            }
        }
        ml6Var.getClass();
        ll6 ll6Var = (ll6) h;
        zm3 zm3Var = ((kl6) obj2).a;
        cf0Var.B(2);
        el2 el2Var = (el2) cf0Var.d;
        int e = el2Var.e(el2Var.v());
        lm8 lm8Var = (lm8) zm3Var.d;
        Object obj3 = "";
        Object obj4 = lm8Var;
        while (true) {
            try {
                int c2 = cf0Var.c();
                if (c2 == Integer.MAX_VALUE || el2Var.c()) {
                    break;
                }
                if (c2 == 1) {
                    obj3 = cf0Var.l((t5d) zm3Var.b, null, null);
                } else if (c2 != 2) {
                    try {
                        if (!cf0Var.D()) {
                            throw new bt5("Unable to parse map entry.");
                        }
                        continue;
                    } catch (at5 unused) {
                        if (!cf0Var.D()) {
                            throw new bt5("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj4 = cf0Var.l((v5d) zm3Var.c, lm8Var.getClass(), e84Var);
                }
            } finally {
                el2Var.d(e);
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
            ow9 m = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    gv4 a = m.a();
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
                gv4 a2 = m.a();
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
            ow9 m = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    gv4 a = m.a();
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
                gv4 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        ow9 m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        gv4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        ow9 m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        gv4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}

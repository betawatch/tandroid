// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o7g implements w7g {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final m4g c;
    public final int[] d;
    public final int e;
    public final b7g f;
    public final g8g g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public o7g(int[] iArr, Object[] objArr, m4g m4gVar, int[] iArr2, int i2, b7g b7gVar, g8g g8gVar, r5g r5gVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = b7gVar;
        this.g = g8gVar;
        this.c = m4gVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof y5g) {
            return ((y5g) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o7g j(v7g v7gVar, b7g b7gVar, g8g g8gVar, r5g r5gVar) {
        int i2;
        int charAt;
        int charAt2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char charAt3;
        int i7;
        char charAt4;
        int i8;
        char charAt5;
        int i9;
        char charAt6;
        int i10;
        int i11;
        int i12;
        char charAt7;
        int i13;
        char charAt8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int objectFieldOffset;
        String str;
        char c;
        int i19;
        int i20;
        Field p;
        int i21;
        char charAt9;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field p2;
        Object obj2;
        Field p3;
        int i27;
        char charAt10;
        int i28;
        char charAt11;
        int i29;
        char charAt12;
        int i30;
        char charAt13;
        if (!(v7gVar instanceof v7g)) {
            qac.n();
            return null;
        }
        String str2 = v7gVar.b;
        int length = str2.length();
        char c2 = 55296;
        if (str2.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i2 = i31 + 1;
                if (str2.charAt(i31) < 55296) {
                    break;
                }
                i31 = i2;
            }
        } else {
            i2 = 1;
        }
        int i32 = i2 + 1;
        int charAt14 = str2.charAt(i2);
        if (charAt14 >= 55296) {
            int i33 = charAt14 & 8191;
            int i34 = 13;
            while (true) {
                i30 = i32 + 1;
                charAt13 = str2.charAt(i32);
                if (charAt13 < 55296) {
                    break;
                }
                i33 |= (charAt13 & 8191) << i34;
                i34 += 13;
                i32 = i30;
            }
            charAt14 = i33 | (charAt13 << i34);
            i32 = i30;
        }
        if (charAt14 == 0) {
            charAt = 0;
            charAt2 = 0;
            i3 = 0;
            i5 = 0;
            iArr = h;
            i4 = 0;
        } else {
            int i35 = i32 + 1;
            int charAt15 = str2.charAt(i32);
            if (charAt15 >= 55296) {
                int i36 = charAt15 & 8191;
                int i37 = 13;
                while (true) {
                    i13 = i35 + 1;
                    charAt8 = str2.charAt(i35);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i36 |= (charAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i13;
                }
                charAt15 = i36 | (charAt8 << i37);
                i35 = i13;
            }
            int i38 = i35 + 1;
            int charAt16 = str2.charAt(i35);
            if (charAt16 >= 55296) {
                int i39 = charAt16 & 8191;
                int i40 = 13;
                while (true) {
                    i12 = i38 + 1;
                    charAt7 = str2.charAt(i38);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i39 |= (charAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i12;
                }
                charAt16 = i39 | (charAt7 << i40);
                i38 = i12;
            }
            int i41 = i38 + 1;
            if (str2.charAt(i38) >= 55296) {
                while (true) {
                    i11 = i41 + 1;
                    if (str2.charAt(i41) < 55296) {
                        break;
                    }
                    i41 = i11;
                }
                i41 = i11;
            }
            int i42 = i41 + 1;
            if (str2.charAt(i41) >= 55296) {
                while (true) {
                    i10 = i42 + 1;
                    if (str2.charAt(i42) < 55296) {
                        break;
                    }
                    i42 = i10;
                }
                i42 = i10;
            }
            int i43 = i42 + 1;
            charAt = str2.charAt(i42);
            if (charAt >= 55296) {
                int i44 = charAt & 8191;
                int i45 = 13;
                while (true) {
                    i9 = i43 + 1;
                    charAt6 = str2.charAt(i43);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i44 |= (charAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i9;
                }
                charAt = i44 | (charAt6 << i45);
                i43 = i9;
            }
            int i46 = i43 + 1;
            charAt2 = str2.charAt(i43);
            if (charAt2 >= 55296) {
                int i47 = charAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i8 = i46 + 1;
                    charAt5 = str2.charAt(i46);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i47 |= (charAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i8;
                }
                charAt2 = i47 | (charAt5 << i48);
                i46 = i8;
            }
            int i49 = i46 + 1;
            int charAt17 = str2.charAt(i46);
            if (charAt17 >= 55296) {
                int i50 = charAt17 & 8191;
                int i51 = 13;
                while (true) {
                    i7 = i49 + 1;
                    charAt4 = str2.charAt(i49);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i50 |= (charAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i7;
                }
                charAt17 = i50 | (charAt4 << i51);
                i49 = i7;
            }
            int i52 = i49 + 1;
            int charAt18 = str2.charAt(i49);
            if (charAt18 >= 55296) {
                int i53 = charAt18 & 8191;
                int i54 = 13;
                while (true) {
                    i6 = i52 + 1;
                    charAt3 = str2.charAt(i52);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i53 |= (charAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i6;
                }
                charAt18 = i53 | (charAt3 << i54);
                i52 = i6;
            }
            int i55 = charAt18 + charAt2 + charAt17;
            i3 = (charAt15 << 1) + charAt16;
            i4 = charAt15;
            i32 = i52;
            iArr = new int[i55];
            i5 = charAt18;
        }
        Object[] objArr = v7gVar.c;
        Class<?> cls = v7gVar.a.getClass();
        int i56 = charAt2 + i5;
        int i57 = charAt << 1;
        int[] iArr2 = new int[charAt * 3];
        Object[] objArr2 = new Object[i57];
        int i58 = i5;
        int i59 = 0;
        int i60 = 0;
        while (i32 < length) {
            int i61 = i32 + 1;
            int charAt19 = str2.charAt(i32);
            if (charAt19 >= c2) {
                int i62 = charAt19 & 8191;
                int i63 = i61;
                int i64 = 13;
                while (true) {
                    i29 = i63 + 1;
                    charAt12 = str2.charAt(i63);
                    if (charAt12 < c2) {
                        break;
                    }
                    i62 |= (charAt12 & 8191) << i64;
                    i64 += 13;
                    i63 = i29;
                }
                charAt19 = i62 | (charAt12 << i64);
                i14 = i29;
            } else {
                i14 = i61;
            }
            int i65 = i14 + 1;
            int charAt20 = str2.charAt(i14);
            if (charAt20 >= c2) {
                int i66 = charAt20 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i28 = i67 + 1;
                    charAt11 = str2.charAt(i67);
                    if (charAt11 < c2) {
                        break;
                    }
                    i66 |= (charAt11 & 8191) << i68;
                    i68 += 13;
                    i67 = i28;
                }
                charAt20 = i66 | (charAt11 << i68);
                i15 = i28;
            } else {
                i15 = i65;
            }
            if ((charAt20 & 1024) != 0) {
                iArr[i59] = i60;
                i59++;
            }
            int i69 = charAt20 & v28.d4;
            int i70 = length;
            int i71 = charAt20 & 2048;
            Unsafe unsafe = i;
            Object[] objArr3 = objArr2;
            if (i69 >= 51) {
                int i72 = i15 + 1;
                int charAt21 = str2.charAt(i15);
                char c3 = 55296;
                if (charAt21 >= 55296) {
                    int i73 = charAt21 & 8191;
                    int i74 = i72;
                    int i75 = 13;
                    while (true) {
                        i27 = i74 + 1;
                        charAt10 = str2.charAt(i74);
                        if (charAt10 < c3) {
                            break;
                        }
                        i73 |= (charAt10 & 8191) << i75;
                        i75 += 13;
                        i74 = i27;
                        c3 = 55296;
                    }
                    charAt21 = i73 | (charAt10 << i75);
                    i24 = i27;
                } else {
                    i24 = i72;
                }
                int i76 = i24;
                int i77 = i69 - 51;
                i16 = charAt19;
                if (i77 == 9 || i77 == 17) {
                    i25 = 1;
                    i26 = i3 + 1;
                    objArr3[((i60 / 3) << 1) + 1] = objArr[i3];
                } else {
                    if (i77 == 12) {
                        i25 = 1;
                        if (v7gVar.a() == 1 || i71 != 0) {
                            i26 = i3 + 1;
                            objArr3[((i60 / 3) << 1) + 1] = objArr[i3];
                        } else {
                            i71 = 0;
                        }
                    } else {
                        i25 = 1;
                    }
                    int i78 = charAt21 << i25;
                    obj = objArr[i78];
                    if (obj instanceof Field) {
                        p2 = p(cls, (String) obj);
                        objArr[i78] = p2;
                    } else {
                        p2 = (Field) obj;
                    }
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(p2);
                    int i79 = i78 + 1;
                    obj2 = objArr[i79];
                    if (obj2 instanceof Field) {
                        p3 = p(cls, (String) obj2);
                        objArr[i79] = p3;
                    } else {
                        p3 = (Field) obj2;
                    }
                    i19 = (int) unsafe.objectFieldOffset(p3);
                    str = str2;
                    i32 = i76;
                    objectFieldOffset = objectFieldOffset2;
                    i20 = 0;
                    c = 55296;
                    i17 = i4;
                }
                i3 = i26;
                int i782 = charAt21 << i25;
                obj = objArr[i782];
                if (obj instanceof Field) {
                }
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(p2);
                int i792 = i782 + 1;
                obj2 = objArr[i792];
                if (obj2 instanceof Field) {
                }
                i19 = (int) unsafe.objectFieldOffset(p3);
                str = str2;
                i32 = i76;
                objectFieldOffset = objectFieldOffset22;
                i20 = 0;
                c = 55296;
                i17 = i4;
            } else {
                i16 = charAt19;
                int i80 = i3 + 1;
                Field p4 = p(cls, (String) objArr[i3]);
                if (i69 == 9 || i69 == 17) {
                    i17 = i4;
                    objArr3[((i60 / 3) << 1) + 1] = p4.getType();
                } else {
                    if (i69 == 27) {
                        i17 = i4;
                        i22 = 1;
                        i23 = i3 + 2;
                    } else if (i69 == 49) {
                        i23 = i3 + 2;
                        i17 = i4;
                        i22 = 1;
                    } else if (i69 == 12 || i69 == 30 || i69 == 44) {
                        i17 = i4;
                        if (v7gVar.a() == 1 || i71 != 0) {
                            i23 = i3 + 2;
                            objArr3[((i60 / 3) << 1) + 1] = objArr[i80];
                            i18 = i23;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                            if ((charAt20 & TLObject.FLAG_12) != 0 || i69 > 17) {
                                str = str2;
                                c = 55296;
                                i32 = i15;
                                i19 = 1048575;
                                i20 = 0;
                            } else {
                                i32 = i15 + 1;
                                int charAt22 = str2.charAt(i15);
                                if (charAt22 >= 55296) {
                                    int i81 = charAt22 & 8191;
                                    int i82 = 13;
                                    while (true) {
                                        i21 = i32 + 1;
                                        charAt9 = str2.charAt(i32);
                                        if (charAt9 < 55296) {
                                            break;
                                        }
                                        i81 |= (charAt9 & 8191) << i82;
                                        i82 += 13;
                                        i32 = i21;
                                    }
                                    charAt22 = i81 | (charAt9 << i82);
                                    i32 = i21;
                                }
                                int i83 = (charAt22 / 32) + (i17 << 1);
                                Object obj3 = objArr[i83];
                                str = str2;
                                if (obj3 instanceof Field) {
                                    p = (Field) obj3;
                                } else {
                                    p = p(cls, (String) obj3);
                                    objArr[i83] = p;
                                }
                                i20 = charAt22 % 32;
                                i19 = (int) unsafe.objectFieldOffset(p);
                                c = 55296;
                            }
                            if (i69 >= 18 && i69 <= 49) {
                                iArr[i56] = objectFieldOffset;
                                i56++;
                            }
                            i3 = i18;
                        } else {
                            i18 = i80;
                            i71 = 0;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                            if ((charAt20 & TLObject.FLAG_12) != 0) {
                            }
                            str = str2;
                            c = 55296;
                            i32 = i15;
                            i19 = 1048575;
                            i20 = 0;
                            if (i69 >= 18) {
                                iArr[i56] = objectFieldOffset;
                                i56++;
                            }
                            i3 = i18;
                        }
                    } else if (i69 == 50) {
                        int i84 = i3 + 2;
                        int i85 = i58 + 1;
                        iArr[i58] = i60;
                        int i86 = (i60 / 3) << 1;
                        objArr3[i86] = objArr[i80];
                        if (i71 != 0) {
                            i23 = i3 + 3;
                            objArr3[i86 + 1] = objArr[i84];
                            i58 = i85;
                            i17 = i4;
                            i18 = i23;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                            if ((charAt20 & TLObject.FLAG_12) != 0) {
                            }
                            str = str2;
                            c = 55296;
                            i32 = i15;
                            i19 = 1048575;
                            i20 = 0;
                            if (i69 >= 18) {
                            }
                            i3 = i18;
                        } else {
                            i58 = i85;
                            i71 = 0;
                            i17 = i4;
                            i18 = i84;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                            if ((charAt20 & TLObject.FLAG_12) != 0) {
                            }
                            str = str2;
                            c = 55296;
                            i32 = i15;
                            i19 = 1048575;
                            i20 = 0;
                            if (i69 >= 18) {
                            }
                            i3 = i18;
                        }
                    } else {
                        i17 = i4;
                    }
                    objArr3[((i60 / 3) << i22) + i22] = objArr[i80];
                    i18 = i23;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                    if ((charAt20 & TLObject.FLAG_12) != 0) {
                    }
                    str = str2;
                    c = 55296;
                    i32 = i15;
                    i19 = 1048575;
                    i20 = 0;
                    if (i69 >= 18) {
                    }
                    i3 = i18;
                }
                i18 = i80;
                objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                if ((charAt20 & TLObject.FLAG_12) != 0) {
                }
                str = str2;
                c = 55296;
                i32 = i15;
                i19 = 1048575;
                i20 = 0;
                if (i69 >= 18) {
                }
                i3 = i18;
            }
            int i87 = i60 + 1;
            iArr2[i60] = i16;
            int i88 = i60 + 2;
            iArr2[i87] = ((charAt20 & 512) != 0 ? TLObject.FLAG_29 : 0) | ((charAt20 & 256) != 0 ? TLObject.FLAG_28 : 0) | (i71 != 0 ? TLObject.FLAG_31 : 0) | (i69 << 20) | objectFieldOffset;
            i60 += 3;
            iArr2[i88] = (i20 << 20) | i19;
            c2 = c;
            length = i70;
            i4 = i17;
            str2 = str;
            objArr2 = objArr3;
        }
        return new o7g(iArr2, objArr2, v7gVar.a, iArr, i5, b7gVar, g8gVar, r5gVar);
    }

    public static int k(long j, Object obj) {
        return ((Integer) j8g.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & v28.d4;
    }

    public static long n(long j, Object obj) {
        return ((Long) j8g.g(obj, j)).longValue();
    }

    public static Field p(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder m = bxb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        continue;
     */
    @Override // w7g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        if (!h(obj)) {
            return;
        }
        if (obj instanceof y5g) {
            y5g y5gVar = (y5g) obj;
            y5gVar.f();
            y5gVar.zza = 0;
            y5gVar.d();
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                this.g.getClass();
                f8g f8gVar = ((y5g) obj).zzc;
                if (f8gVar.d) {
                    f8gVar.d = false;
                    return;
                }
                return;
            }
            int m = m(i2);
            int i3 = 1048575 & m;
            int l = l(m);
            long j = i3;
            Unsafe unsafe = i;
            if (l != 9) {
                if (l != 60 && l != 68) {
                    switch (l) {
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
                            this.f.a(j, obj);
                            break;
                        case 50:
                            if (unsafe.getObject(obj, j) == null) {
                                break;
                            } else {
                                qac.n();
                                return;
                            }
                    }
                } else if (i(iArr[i2], i2, obj)) {
                    o(i2).a(unsafe.getObject(obj, j));
                }
                i2 += 3;
            }
            if (u(i2, obj)) {
                o(i2).a(unsafe.getObject(obj, j));
            }
            i2 += 3;
        }
    }

    @Override // w7g
    public final boolean b(y5g y5gVar, y5g y5gVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(y5gVar, y5gVar2, i2)) {
                            break;
                        } else {
                            duc ducVar = j8g.c;
                            if (Double.doubleToLongBits(ducVar.k(y5gVar, j)) != Double.doubleToLongBits(ducVar.k(y5gVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(y5gVar, y5gVar2, i2)) {
                            break;
                        } else {
                            duc ducVar2 = j8g.c;
                            if (Float.floatToIntBits(ducVar2.p(y5gVar, j)) != Float.floatToIntBits(ducVar2.p(y5gVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(y5gVar, y5gVar2, i2)) {
                            break;
                        } else {
                            duc ducVar3 = j8g.c;
                            if (ducVar3.x(y5gVar, j) != ducVar3.x(y5gVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(y5gVar, y5gVar2, i2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(y5gVar, y5gVar2, i2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(y5gVar, y5gVar2, i2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(y5gVar, y5gVar2, i2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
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
                        e = x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j));
                        break;
                    case 50:
                        e = x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j));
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
                        long j2 = iArr[i2 + 2] & 1048575;
                        if (j8g.e(y5gVar, j2) == j8g.e(y5gVar2, j2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    default:
                        i2 += 3;
                }
                if (e) {
                    i2 += 3;
                }
            } else {
                this.g.getClass();
                if (y5gVar.zzc.equals(y5gVar2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // w7g
    public final void c(Object obj, Object obj2) {
        Object obj3;
        if (!h(obj)) {
            to6.k("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                x7g.o(this.g, obj, obj2);
                return;
            }
            int m = m(i2);
            int i3 = m & 1048575;
            int l = l(m);
            int i4 = iArr[i2];
            long j = i3;
            switch (l) {
                case 0:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        duc ducVar = j8g.c;
                        ducVar.v(obj3, j, ducVar.k(obj2, j));
                        s(i2, obj3);
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 1:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        duc ducVar2 = j8g.c;
                        ducVar2.w(obj3, j, ducVar2.p(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 2:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 3:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 4:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.h(obj3, j, j8g.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 5:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 6:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.h(obj3, j, j8g.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 7:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        duc ducVar3 = j8g.c;
                        ducVar3.s(obj3, j, ducVar3.x(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 8:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.i(obj3, j, j8g.g(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 9:
                    obj3 = obj;
                    q(i2, obj3, obj2);
                    continue;
                    i2 += 3;
                    obj = obj3;
                case 10:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.i(obj3, j, j8g.g(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 11:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.h(obj3, j, j8g.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 12:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.h(obj3, j, j8g.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 13:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.h(obj3, j, j8g.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 14:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 15:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        j8g.h(obj3, j, j8g.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 16:
                    if (u(i2, obj2)) {
                        obj3 = obj;
                        j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                        s(i2, obj3);
                        i2 += 3;
                        obj = obj3;
                    }
                    break;
                case 17:
                    q(i2, obj, obj2);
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
                    this.f.b(j, obj, obj2);
                    break;
                case 50:
                    Class cls = x7g.a;
                    Object g = j8g.g(obj, j);
                    Object g2 = j8g.g(obj2, j);
                    if (g != null) {
                        qac.n();
                        return;
                    } else {
                        g2.getClass();
                        qac.n();
                        return;
                    }
                case v28.n0 /* 51 */:
                case v28.o0 /* 52 */:
                case v28.p0 /* 53 */:
                case v28.q0 /* 54 */:
                case v28.r0 /* 55 */:
                case 56:
                case v28.t0 /* 57 */:
                case v28.u0 /* 58 */:
                case v28.v0 /* 59 */:
                    if (i(i4, i2, obj2)) {
                        j8g.i(obj, j, j8g.g(obj2, j));
                        j8g.h(obj, iArr[i2 + 2] & 1048575, i4);
                        break;
                    }
                    break;
                case v28.w0 /* 60 */:
                    r(i2, obj, obj2);
                    break;
                case v28.x0 /* 61 */:
                case v28.y0 /* 62 */:
                case v28.z0 /* 63 */:
                case 64:
                case 65:
                case v28.C0 /* 66 */:
                case v28.D0 /* 67 */:
                    if (i(i4, i2, obj2)) {
                        j8g.i(obj, j, j8g.g(obj2, j));
                        j8g.h(obj, iArr[i2 + 2] & 1048575, i4);
                        break;
                    }
                    break;
                case v28.E0 /* 68 */:
                    r(i2, obj, obj2);
                    break;
            }
            obj3 = obj;
            i2 += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:258:0x05a3, code lost:
    
        if (r0.v(r1, r2, r3, r4, r5) != false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0655, code lost:
    
        r8 = u9e.p(r12 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x05ab, code lost:
    
        if (r0.v(r1, r2, r3, r4, r5) != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0698, code lost:
    
        r8 = u9e.p(r12 << 3, 4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x064c, code lost:
    
        if (r0.v(r1, r2, r3, r4, r5) != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0653, code lost:
    
        if (r0.v(r1, r2, r3, r4, r5) != false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0696, code lost:
    
        if (r0.v(r1, r2, r3, r4, r5) != false) goto L260;
     */
    @Override // w7g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(y5g y5gVar) {
        int i2;
        int i3;
        int i4;
        int p;
        int h2;
        int o;
        int i5;
        int a;
        int o2;
        int a2;
        int o3;
        int h3;
        int o4;
        int size;
        int n;
        int o5;
        int o6;
        int size2;
        int o7;
        int o8;
        int i6;
        int p2;
        o7g o7gVar = this;
        y5g y5gVar2 = y5gVar;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = o7gVar.a;
            if (i9 >= iArr.length) {
                o7gVar.g.getClass();
                f8g f8gVar = y5gVar2.zzc;
                int i12 = f8gVar.c;
                if (i12 == -1) {
                    f8gVar.c = 0;
                    i2 = 0;
                } else {
                    i2 = i12;
                }
                return i2 + i11;
            }
            int m = o7gVar.m(i9);
            int l = l(m);
            int i13 = iArr[i9];
            int i14 = iArr[i9 + 2];
            int i15 = i14 & i7;
            Unsafe unsafe = i;
            if (l <= 17) {
                if (i15 != i8) {
                    i10 = i15 == i7 ? 0 : unsafe.getInt(y5gVar2, i15);
                    i8 = i15;
                }
                i3 = 1 << (i14 >>> 20);
            } else {
                i3 = 0;
            }
            int i16 = m & i7;
            if (l >= u5g.b.a) {
                byte b = u5g.c.a;
            }
            long j = i16;
            switch (l) {
                case 0:
                    if (!o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = u9e.p(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 1:
                    break;
                case 2:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = k5g.p(unsafe.getLong(y5gVar2, j));
                        i11 = u9e.p(i4, p, i11);
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 3:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = k5g.p(unsafe.getLong(y5gVar2, j));
                        i11 = u9e.p(i4, p, i11);
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 4:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = k5g.m(unsafe.getInt(y5gVar2, j));
                        i11 = u9e.p(i4, p, i11);
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i11 = u9e.p(i13 << 3, 1, i11);
                    }
                    o7gVar = this;
                    y5gVar2 = y5gVar;
                    i9 += 3;
                    i7 = 1048575;
                case 8:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        Object object = unsafe.getObject(y5gVar2, j);
                        if (object instanceof a5g) {
                            Logger logger = k5g.e;
                            h2 = ((a5g) object).h();
                            o = k5g.o(h2);
                            i11 = u9e.p(i4, o + h2, i11);
                        } else {
                            p = k5g.n((String) object);
                            i11 = u9e.p(i4, p, i11);
                        }
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 9:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        Object object2 = unsafe.getObject(y5gVar2, j);
                        w7g o9 = o7gVar.o(i9);
                        Class cls = x7g.a;
                        i5 = i13 << 3;
                        Logger logger2 = k5g.e;
                        a = ((m4g) object2).a(o9);
                        o2 = k5g.o(a);
                        i11 = u9e.p(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 10:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        a5g a5gVar = (a5g) unsafe.getObject(y5gVar2, j);
                        Logger logger3 = k5g.e;
                        h2 = a5gVar.h();
                        o = k5g.o(h2);
                        i11 = u9e.p(i4, o + h2, i11);
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 11:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = k5g.o(unsafe.getInt(y5gVar2, j));
                        i11 = u9e.p(i4, p, i11);
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 12:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = k5g.m(unsafe.getInt(y5gVar2, j));
                        i11 = u9e.p(i4, p, i11);
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        int i17 = unsafe.getInt(y5gVar2, j);
                        i11 = u9e.p((i17 << 1) ^ (i17 >> 31), k5g.o(i13 << 3), i11);
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 16:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        long j2 = unsafe.getLong(y5gVar2, j);
                        i11 += k5g.p((j2 << 1) ^ (j2 >> 63)) + k5g.o(i13 << 3);
                    }
                    o7gVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 17:
                    if (o7gVar.v(y5gVar2, i9, i8, i10, i3)) {
                        m4g m4gVar = (m4g) unsafe.getObject(y5gVar2, j);
                        w7g o10 = o7gVar.o(i9);
                        Logger logger4 = k5g.e;
                        a2 = m4gVar.a(o10);
                        o3 = k5g.o(i13 << 3);
                        i11 += (o3 << 1) + a2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 18:
                    h3 = x7g.h(i13, (List) unsafe.getObject(y5gVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 19:
                    h3 = x7g.g(i13, (List) unsafe.getObject(y5gVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(y5gVar2, j);
                    Class cls2 = x7g.a;
                    if (list.size() != 0) {
                        o4 = (k5g.o(i13 << 3) * list.size()) + x7g.j(list);
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls3 = x7g.a;
                    size = list2.size();
                    if (size != 0) {
                        n = x7g.n(list2);
                        o5 = k5g.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls4 = x7g.a;
                    size = list3.size();
                    if (size != 0) {
                        n = x7g.i(list3);
                        o5 = k5g.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 23:
                    h3 = x7g.h(i13, (List) unsafe.getObject(y5gVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 24:
                    h3 = x7g.g(i13, (List) unsafe.getObject(y5gVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls5 = x7g.a;
                    int size3 = list4.size();
                    i11 += size3 == 0 ? 0 : (k5g.o(i13 << 3) + 1) * size3;
                    i9 += 3;
                    i7 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls6 = x7g.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        boolean z = list5 instanceof v6g;
                        o6 = k5g.o(i13 << 3) * size4;
                        if (z) {
                            v6g v6gVar = (v6g) list5;
                            for (int i18 = 0; i18 < size4; i18++) {
                                Object b2 = v6gVar.b(i18);
                                if (b2 instanceof a5g) {
                                    int h4 = ((a5g) b2).h();
                                    o6 = u9e.p(h4, h4, o6);
                                } else {
                                    o6 = k5g.n((String) b2) + o6;
                                }
                            }
                        } else {
                            for (int i19 = 0; i19 < size4; i19++) {
                                Object obj = list5.get(i19);
                                if (obj instanceof a5g) {
                                    int h5 = ((a5g) obj).h();
                                    o6 = u9e.p(h5, h5, o6);
                                } else {
                                    o6 = k5g.n((String) obj) + o6;
                                }
                            }
                        }
                        i11 += o6;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o6 = 0;
                    i11 += o6;
                    i9 += 3;
                    i7 = 1048575;
                case 27:
                    List list6 = (List) unsafe.getObject(y5gVar2, j);
                    w7g o11 = o7gVar.o(i9);
                    Class cls7 = x7g.a;
                    int size5 = list6.size();
                    if (size5 != 0) {
                        o6 = k5g.o(i13 << 3) * size5;
                        for (int i20 = 0; i20 < size5; i20++) {
                            int a3 = ((m4g) list6.get(i20)).a(o11);
                            o6 = u9e.p(a3, a3, o6);
                        }
                        i11 += o6;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o6 = 0;
                    i11 += o6;
                    i9 += 3;
                    i7 = 1048575;
                case 28:
                    List list7 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls8 = x7g.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        o4 = k5g.o(i13 << 3) * size6;
                        for (int i21 = 0; i21 < list7.size(); i21++) {
                            int h6 = ((a5g) list7.get(i21)).h();
                            o4 = u9e.p(h6, h6, o4);
                        }
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 29:
                    List list8 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls9 = x7g.a;
                    size = list8.size();
                    if (size != 0) {
                        n = x7g.m(list8);
                        o5 = k5g.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case v28.S /* 30 */:
                    List list9 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls10 = x7g.a;
                    size = list9.size();
                    if (size != 0) {
                        n = x7g.f(list9);
                        o5 = k5g.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 31:
                    h3 = x7g.g(i13, (List) unsafe.getObject(y5gVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 32:
                    h3 = x7g.h(i13, (List) unsafe.getObject(y5gVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 33:
                    List list10 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls11 = x7g.a;
                    size = list10.size();
                    if (size != 0) {
                        n = x7g.k(list10);
                        o5 = k5g.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 34:
                    List list11 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls12 = x7g.a;
                    size = list11.size();
                    if (size != 0) {
                        n = x7g.l(list11);
                        o5 = k5g.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 35:
                    List list12 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls13 = x7g.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls14 = x7g.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 37:
                    size2 = x7g.j((List) unsafe.getObject(y5gVar2, j));
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 38:
                    size2 = x7g.n((List) unsafe.getObject(y5gVar2, j));
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 39:
                    size2 = x7g.i((List) unsafe.getObject(y5gVar2, j));
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls15 = x7g.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls16 = x7g.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls17 = x7g.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 43:
                    size2 = x7g.m((List) unsafe.getObject(y5gVar2, j));
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 44:
                    size2 = x7g.f((List) unsafe.getObject(y5gVar2, j));
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls18 = x7g.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(y5gVar2, j);
                    Class cls19 = x7g.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 47:
                    size2 = x7g.k((List) unsafe.getObject(y5gVar2, j));
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 48:
                    size2 = x7g.l((List) unsafe.getObject(y5gVar2, j));
                    if (size2 > 0) {
                        o7 = k5g.o(size2);
                        o8 = k5g.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(y5gVar2, j);
                    w7g o12 = o7gVar.o(i9);
                    Class cls20 = x7g.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                        for (int i22 = 0; i22 < size7; i22++) {
                            m4g m4gVar2 = (m4g) list19.get(i22);
                            Logger logger5 = k5g.e;
                            i6 += (k5g.o(i13 << 3) << 1) + m4gVar2.a(o12);
                        }
                    }
                    i11 += i6;
                    i9 += 3;
                    i7 = 1048575;
                case 50:
                    Object object3 = unsafe.getObject(y5gVar2, j);
                    Object obj2 = o7gVar.b[(i9 / 3) << 1];
                    if (object3 == null) {
                        obj2.getClass();
                        qac.n();
                        break;
                    } else {
                        qac.n();
                        break;
                    }
                case v28.n0 /* 51 */:
                    if (!o7gVar.i(i13, i9, y5gVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = u9e.p(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case v28.o0 /* 52 */:
                    if (!o7gVar.i(i13, i9, y5gVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = u9e.p(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case v28.p0 /* 53 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        i5 = i13 << 3;
                        p2 = k5g.p(n(j, y5gVar2));
                        i11 = u9e.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case v28.q0 /* 54 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        i5 = i13 << 3;
                        p2 = k5g.p(n(j, y5gVar2));
                        i11 = u9e.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case v28.r0 /* 55 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        i5 = i13 << 3;
                        p2 = k5g.m(k(j, y5gVar2));
                        i11 = u9e.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 56:
                    if (!o7gVar.i(i13, i9, y5gVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = u9e.p(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case v28.t0 /* 57 */:
                    if (!o7gVar.i(i13, i9, y5gVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = u9e.p(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case v28.u0 /* 58 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        i11 = u9e.p(i13 << 3, 1, i11);
                    }
                    i9 += 3;
                    i7 = 1048575;
                case v28.v0 /* 59 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        i5 = i13 << 3;
                        Object object4 = unsafe.getObject(y5gVar2, j);
                        if (object4 instanceof a5g) {
                            Logger logger6 = k5g.e;
                            a = ((a5g) object4).h();
                            o2 = k5g.o(a);
                            i11 = u9e.p(i5, o2 + a, i11);
                            i9 += 3;
                            i7 = 1048575;
                        } else {
                            p2 = k5g.n((String) object4);
                            i11 = u9e.p(i5, p2, i11);
                            i9 += 3;
                            i7 = 1048575;
                        }
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case v28.w0 /* 60 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        Object object5 = unsafe.getObject(y5gVar2, j);
                        w7g o13 = o7gVar.o(i9);
                        Class cls21 = x7g.a;
                        i5 = i13 << 3;
                        Logger logger7 = k5g.e;
                        a = ((m4g) object5).a(o13);
                        o2 = k5g.o(a);
                        i11 = u9e.p(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case v28.x0 /* 61 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        i5 = i13 << 3;
                        a5g a5gVar2 = (a5g) unsafe.getObject(y5gVar2, j);
                        Logger logger8 = k5g.e;
                        a = a5gVar2.h();
                        o2 = k5g.o(a);
                        i11 = u9e.p(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case v28.y0 /* 62 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        i5 = i13 << 3;
                        p2 = k5g.o(k(j, y5gVar2));
                        i11 = u9e.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case v28.z0 /* 63 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        i5 = i13 << 3;
                        p2 = k5g.m(k(j, y5gVar2));
                        i11 = u9e.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 64:
                    if (!o7gVar.i(i13, i9, y5gVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = u9e.p(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 65:
                    if (!o7gVar.i(i13, i9, y5gVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = u9e.p(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case v28.C0 /* 66 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        int k = k(j, y5gVar2);
                        i11 = u9e.p((k << 1) ^ (k >> 31), k5g.o(i13 << 3), i11);
                    }
                    i9 += 3;
                    i7 = 1048575;
                case v28.D0 /* 67 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        long n2 = n(j, y5gVar2);
                        h3 = k5g.p((n2 << 1) ^ (n2 >> 63)) + k5g.o(i13 << 3);
                        i11 += h3;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case v28.E0 /* 68 */:
                    if (o7gVar.i(i13, i9, y5gVar2)) {
                        m4g m4gVar3 = (m4g) unsafe.getObject(y5gVar2, j);
                        w7g o14 = o7gVar.o(i9);
                        Logger logger9 = k5g.e;
                        a2 = m4gVar3.a(o14);
                        o3 = k5g.o(i13 << 3);
                        i11 += (o3 << 1) + a2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                default:
                    i9 += 3;
                    i7 = 1048575;
            }
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e6, code lost:
    
        if (r2 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01e9, code lost:
    
        r1 = r6 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01e8, code lost:
    
        r6 = 1231;
     */
    @Override // w7g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(y5g y5gVar) {
        int i2;
        long doubleToLongBits;
        int i3;
        int floatToIntBits;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i6 >= iArr.length) {
                this.g.getClass();
                y5gVar.zzc.getClass();
                return (i7 * 53) + 506991;
            }
            int m = m(i6);
            int i8 = 1048575 & m;
            int l = l(m);
            int i9 = iArr[i6];
            long j = i8;
            int i10 = 1237;
            int i11 = 37;
            switch (l) {
                case 0:
                    i2 = i7 * 53;
                    doubleToLongBits = Double.doubleToLongBits(j8g.c.k(y5gVar, j));
                    Charset charset = h6g.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i3 = i7 * 53;
                    floatToIntBits = Float.floatToIntBits(j8g.c.p(y5gVar, j));
                    i7 = floatToIntBits + i3;
                    break;
                case 2:
                    i2 = i7 * 53;
                    doubleToLongBits = j8g.f(y5gVar, j);
                    Charset charset2 = h6g.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i2 = i7 * 53;
                    doubleToLongBits = j8g.f(y5gVar, j);
                    Charset charset3 = h6g.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i3 = i7 * 53;
                    floatToIntBits = j8g.e(y5gVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 5:
                    i2 = i7 * 53;
                    doubleToLongBits = j8g.f(y5gVar, j);
                    Charset charset4 = h6g.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i3 = i7 * 53;
                    floatToIntBits = j8g.e(y5gVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 7:
                    i4 = i7 * 53;
                    boolean x = j8g.c.x(y5gVar, j);
                    Charset charset5 = h6g.a;
                    break;
                case 8:
                    i3 = i7 * 53;
                    floatToIntBits = ((String) j8g.g(y5gVar, j)).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 9:
                    i5 = i7 * 53;
                    Object g = j8g.g(y5gVar, j);
                    if (g != null) {
                        i11 = g.hashCode();
                    }
                    i7 = i5 + i11;
                    break;
                case 10:
                    i3 = i7 * 53;
                    floatToIntBits = j8g.g(y5gVar, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 11:
                    i3 = i7 * 53;
                    floatToIntBits = j8g.e(y5gVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 12:
                    i3 = i7 * 53;
                    floatToIntBits = j8g.e(y5gVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 13:
                    i3 = i7 * 53;
                    floatToIntBits = j8g.e(y5gVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 14:
                    i2 = i7 * 53;
                    doubleToLongBits = j8g.f(y5gVar, j);
                    Charset charset6 = h6g.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i3 = i7 * 53;
                    floatToIntBits = j8g.e(y5gVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 16:
                    i2 = i7 * 53;
                    doubleToLongBits = j8g.f(y5gVar, j);
                    Charset charset7 = h6g.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i5 = i7 * 53;
                    Object g2 = j8g.g(y5gVar, j);
                    if (g2 != null) {
                        i11 = g2.hashCode();
                    }
                    i7 = i5 + i11;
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
                    i3 = i7 * 53;
                    floatToIntBits = j8g.g(y5gVar, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 50:
                    i3 = i7 * 53;
                    floatToIntBits = j8g.g(y5gVar, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case v28.n0 /* 51 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) j8g.g(y5gVar, j)).doubleValue());
                        Charset charset8 = h6g.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v28.o0 /* 52 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) j8g.g(y5gVar, j)).floatValue());
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case v28.p0 /* 53 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, y5gVar);
                        Charset charset9 = h6g.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v28.q0 /* 54 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, y5gVar);
                        Charset charset10 = h6g.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v28.r0 /* 55 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, y5gVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 56:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, y5gVar);
                        Charset charset11 = h6g.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v28.t0 /* 57 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, y5gVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case v28.u0 /* 58 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i4 = i7 * 53;
                        boolean booleanValue = ((Boolean) j8g.g(y5gVar, j)).booleanValue();
                        Charset charset12 = h6g.a;
                        break;
                    }
                case v28.v0 /* 59 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = ((String) j8g.g(y5gVar, j)).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case v28.w0 /* 60 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = j8g.g(y5gVar, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case v28.x0 /* 61 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = j8g.g(y5gVar, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case v28.y0 /* 62 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, y5gVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case v28.z0 /* 63 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, y5gVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 64:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, y5gVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 65:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, y5gVar);
                        Charset charset13 = h6g.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v28.C0 /* 66 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, y5gVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case v28.D0 /* 67 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, y5gVar);
                        Charset charset14 = h6g.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case v28.E0 /* 68 */:
                    if (!i(i9, i6, y5gVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = j8g.g(y5gVar, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
            }
            i6 += 3;
        }
    }

    @Override // w7g
    public final boolean f(Object obj) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.e) {
            int i8 = this.d[i6];
            int[] iArr = this.a;
            int i9 = iArr[i8];
            int m = m(i8);
            int i10 = iArr[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = i.getInt(obj, i11);
                }
                i3 = i8;
                i4 = i5;
                i2 = i11;
            } else {
                int i13 = i5;
                i2 = i7;
                i3 = i8;
                i4 = i13;
            }
            if ((268435456 & m) == 0 || v(obj, i3, i2, i4, i12)) {
                int l = l(m);
                if (l == 9 || l == 17) {
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(j8g.g(obj, m & 1048575))) {
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                } else {
                    if (l != 27) {
                        if (l == 60 || l == 68) {
                            if (i(i9, i3, obj) && !o(i3).f(j8g.g(obj, m & 1048575))) {
                            }
                        } else if (l != 49) {
                            if (l == 50) {
                                j8g.g(obj, m & 1048575).getClass();
                                qac.n();
                                return false;
                            }
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) j8g.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        w7g o = o(i3);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (o.f(list.get(i14))) {
                            }
                        }
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                }
            }
            return false;
        }
        return true;
    }

    @Override // w7g
    public final void g(Object obj, mkd mkdVar) {
        int i2;
        o7g o7gVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = o7gVar.a;
            if (i4 >= iArr.length) {
                o7gVar.g.getClass();
                f8g f8gVar = ((y5g) obj).zzc;
                return;
            }
            int m = o7gVar.m(i4);
            int l = l(m);
            int i7 = iArr[i4];
            Unsafe unsafe = i;
            if (l <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j = m & i3;
            switch (l) {
                case 0:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).f(i7, Double.doubleToRawLongBits(j8g.c.k(obj, j)));
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 1:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).d(i7, Float.floatToRawIntBits(j8g.c.p(obj, j)));
                        break;
                    }
                    break;
                case 2:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).k(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).k(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        k5g k5gVar = (k5g) mkdVar.b;
                        k5gVar.j(i7 << 3);
                        if (i10 >= 0) {
                            k5gVar.j(i10);
                            break;
                        } else {
                            k5gVar.l(i10);
                            break;
                        }
                    }
                    break;
                case 5:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).f(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).d(i7, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        boolean x = j8g.c.x(obj, j);
                        k5g k5gVar2 = (k5g) mkdVar.b;
                        k5gVar2.j(i7 << 3);
                        k5gVar2.a(x ? (byte) 1 : (byte) 0);
                        break;
                    }
                    break;
                case 8:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((k5g) mkdVar.b).h(i7, (String) object);
                            break;
                        } else {
                            ((k5g) mkdVar.b).c(i7, (a5g) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        mkdVar.i(i7, unsafe.getObject(obj, j), o7gVar.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 10:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).c(i7, (a5g) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        int i11 = unsafe.getInt(obj, j);
                        k5g k5gVar3 = (k5g) mkdVar.b;
                        k5gVar3.j(i7 << 3);
                        k5gVar3.j(i11);
                        break;
                    }
                    break;
                case 12:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        k5g k5gVar4 = (k5g) mkdVar.b;
                        k5gVar4.j(i7 << 3);
                        if (i12 >= 0) {
                            k5gVar4.j(i12);
                            break;
                        } else {
                            k5gVar4.l(i12);
                            break;
                        }
                    }
                    break;
                case 13:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).d(i7, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        ((k5g) mkdVar.b).f(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        int i13 = unsafe.getInt(obj, j);
                        int i14 = (i13 << 1) ^ (i13 >> 31);
                        k5g k5gVar5 = (k5g) mkdVar.b;
                        k5gVar5.j(i7 << 3);
                        k5gVar5.j(i14);
                        break;
                    }
                    break;
                case 16:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((k5g) mkdVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (o7gVar.v(obj, i4, i6, i5, i2)) {
                        mkdVar.f(i7, unsafe.getObject(obj, j), o7gVar.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 18:
                    x7g.q(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 19:
                    x7g.u(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 20:
                    x7g.w(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 21:
                    x7g.d(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 22:
                    x7g.v(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 23:
                    x7g.t(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 24:
                    x7g.s(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 25:
                    x7g.p(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 26:
                    int i15 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = x7g.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        k5g k5gVar6 = (k5g) mkdVar.b;
                        if (list instanceof v6g) {
                            v6g v6gVar = (v6g) list;
                            for (int i16 = 0; i16 < list.size(); i16++) {
                                Object b = v6gVar.b(i16);
                                if (b instanceof String) {
                                    k5gVar6.h(i15, (String) b);
                                } else {
                                    k5gVar6.c(i15, (a5g) b);
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < list.size(); i17++) {
                                k5gVar6.h(i15, (String) list.get(i17));
                            }
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 27:
                    int i18 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    w7g o = o7gVar.o(i4);
                    Class cls2 = x7g.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i19 = 0; i19 < list2.size(); i19++) {
                            mkdVar.i(i18, list2.get(i19), o);
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 28:
                    int i20 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = x7g.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        mkdVar.getClass();
                        for (int i21 = 0; i21 < list3.size(); i21++) {
                            ((k5g) mkdVar.b).c(i20, (a5g) list3.get(i21));
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 29:
                    x7g.c(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case v28.S /* 30 */:
                    x7g.r(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 31:
                    x7g.x(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 32:
                    x7g.y(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 33:
                    x7g.a(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 34:
                    x7g.b(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 35:
                    x7g.q(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 36:
                    x7g.u(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 37:
                    x7g.w(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 38:
                    x7g.d(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 39:
                    x7g.v(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 40:
                    x7g.t(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 41:
                    x7g.s(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 42:
                    x7g.p(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 43:
                    x7g.c(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 44:
                    x7g.r(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 45:
                    x7g.x(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 46:
                    x7g.y(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 47:
                    x7g.a(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 48:
                    x7g.b(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 49:
                    int i22 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    w7g o2 = o7gVar.o(i4);
                    Class cls4 = x7g.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i23 = 0; i23 < list4.size(); i23++) {
                            mkdVar.f(i22, list4.get(i23), o2);
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        o7gVar.b[(i4 / 3) << 1].getClass();
                        qac.n();
                        return;
                    } else {
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    }
                case v28.n0 /* 51 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).f(i7, Double.doubleToRawLongBits(((Double) j8g.g(obj, j)).doubleValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.o0 /* 52 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).d(i7, Float.floatToRawIntBits(((Float) j8g.g(obj, j)).floatValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.p0 /* 53 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).k(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.q0 /* 54 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).k(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.r0 /* 55 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        int k = k(j, obj);
                        k5g k5gVar7 = (k5g) mkdVar.b;
                        k5gVar7.j(i7 << 3);
                        if (k >= 0) {
                            k5gVar7.j(k);
                        } else {
                            k5gVar7.l(k);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 56:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).f(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.t0 /* 57 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).d(i7, k(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.u0 /* 58 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        boolean booleanValue = ((Boolean) j8g.g(obj, j)).booleanValue();
                        k5g k5gVar8 = (k5g) mkdVar.b;
                        k5gVar8.j(i7 << 3);
                        k5gVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.v0 /* 59 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            ((k5g) mkdVar.b).h(i7, (String) object2);
                        } else {
                            ((k5g) mkdVar.b).c(i7, (a5g) object2);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.w0 /* 60 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        mkdVar.i(i7, unsafe.getObject(obj, j), o7gVar.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.x0 /* 61 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).c(i7, (a5g) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.y0 /* 62 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        int k2 = k(j, obj);
                        k5g k5gVar9 = (k5g) mkdVar.b;
                        k5gVar9.j(i7 << 3);
                        k5gVar9.j(k2);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.z0 /* 63 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        int k3 = k(j, obj);
                        k5g k5gVar10 = (k5g) mkdVar.b;
                        k5gVar10.j(i7 << 3);
                        if (k3 >= 0) {
                            k5gVar10.j(k3);
                        } else {
                            k5gVar10.l(k3);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 64:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).d(i7, k(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 65:
                    if (o7gVar.i(i7, i4, obj)) {
                        ((k5g) mkdVar.b).f(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.C0 /* 66 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        int k4 = k(j, obj);
                        int i24 = (k4 << 1) ^ (k4 >> 31);
                        k5g k5gVar11 = (k5g) mkdVar.b;
                        k5gVar11.j(i7 << 3);
                        k5gVar11.j(i24);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.D0 /* 67 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        long n = n(j, obj);
                        ((k5g) mkdVar.b).k(i7, (n << 1) ^ (n >> 63));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case v28.E0 /* 68 */:
                    if (o7gVar.i(i7, i4, obj)) {
                        mkdVar.f(i7, unsafe.getObject(obj, j), o7gVar.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                default:
                    i4 += 3;
                    i3 = 1048575;
            }
            o7gVar = this;
            i4 += 3;
            i3 = 1048575;
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        return j8g.e(obj, (long) (this.a[i3 + 2] & 1048575)) == i2;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final w7g o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        w7g w7gVar = (w7g) objArr[i3];
        if (w7gVar != null) {
            return w7gVar;
        }
        w7g a = t7g.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = a;
        return a;
    }

    public final void q(int i2, Object obj, Object obj2) {
        if (u(i2, obj2)) {
            long m = m(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, m);
            if (object == null) {
                pod.f(this.a[i2], obj2);
                return;
            }
            w7g o = o(i2);
            if (!u(i2, obj)) {
                if (h(object)) {
                    y5g zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                } else {
                    unsafe.putObject(obj, m, object);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                y5g zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
        }
    }

    public final void r(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (i(i3, i2, obj2)) {
            long m = m(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, m);
            if (object == null) {
                pod.f(iArr[i2], obj2);
                return;
            }
            w7g o = o(i2);
            if (!i(i3, i2, obj)) {
                if (h(object)) {
                    y5g zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                } else {
                    unsafe.putObject(obj, m, object);
                }
                j8g.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                y5g zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
        }
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        j8g.h(obj, j, j8g.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(y5g y5gVar, y5g y5gVar2, int i2) {
        return u(i2, y5gVar) == u(i2, y5gVar2);
    }

    public final boolean u(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            return (j8g.e(obj, j) & (1 << (i3 >>> 20))) != 0;
        }
        int m = m(i2);
        long j2 = 1048575 & m;
        switch (l(m)) {
            case 0:
                if (Double.doubleToRawLongBits(j8g.c.k(obj, j2)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(j8g.c.p(obj, j2)) != 0) {
                }
                break;
            case 2:
                if (j8g.f(obj, j2) != 0) {
                }
                break;
            case 3:
                if (j8g.f(obj, j2) != 0) {
                }
                break;
            case 4:
                if (j8g.e(obj, j2) != 0) {
                }
                break;
            case 5:
                if (j8g.f(obj, j2) != 0) {
                }
                break;
            case 6:
                if (j8g.e(obj, j2) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = j8g.g(obj, j2);
                if (!(g instanceof String)) {
                    if (!(g instanceof a5g)) {
                        qe8.d();
                        break;
                    } else if (!a5g.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (j8g.g(obj, j2) != null) {
                }
                break;
            case 10:
                if (!a5g.c.equals(j8g.g(obj, j2))) {
                }
                break;
            case 11:
                if (j8g.e(obj, j2) != 0) {
                }
                break;
            case 12:
                if (j8g.e(obj, j2) != 0) {
                }
                break;
            case 13:
                if (j8g.e(obj, j2) != 0) {
                }
                break;
            case 14:
                if (j8g.f(obj, j2) != 0) {
                }
                break;
            case 15:
                if (j8g.e(obj, j2) != 0) {
                }
                break;
            case 16:
                if (j8g.f(obj, j2) != 0) {
                }
                break;
            case 17:
                if (j8g.g(obj, j2) != null) {
                }
                break;
            default:
                qe8.d();
                break;
        }
        return false;
    }

    public final boolean v(Object obj, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? u(i2, obj) : (i4 & i5) != 0;
    }

    @Override // w7g
    public final y5g zzc() {
        return (y5g) ((y5g) this.c).h(4, null);
    }
}

// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class esh implements msh {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final bph c;
    public final int[] d;
    public final int e;
    public final rrh f;
    public final wsh g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public esh(int[] iArr, Object[] objArr, bph bphVar, int[] iArr2, int i2, rrh rrhVar, wsh wshVar, hqh hqhVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = rrhVar;
        this.g = wshVar;
        this.c = bphVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof oqh) {
            return ((oqh) obj).g();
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
    public static esh j(lsh lshVar, rrh rrhVar, wsh wshVar, hqh hqhVar) {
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
        if (!(lshVar instanceof lsh)) {
            zwd.f();
            return null;
        }
        String str2 = lshVar.b;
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
        Object[] objArr = lshVar.c;
        Class<?> cls = lshVar.a.getClass();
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
            int i69 = charAt20 & e38.d4;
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
                        if (lshVar.a() == 1 || i71 != 0) {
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
                        if (lshVar.a() == 1 || i71 != 0) {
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
        return new esh(iArr2, objArr2, lshVar.a, iArr, i5, rrhVar, wshVar, hqhVar);
    }

    public static int k(long j, Object obj) {
        return ((Integer) zsh.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & e38.d4;
    }

    public static long n(long j, Object obj) {
        return ((Long) zsh.g(obj, j)).longValue();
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
            StringBuilder m = ayb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        continue;
     */
    @Override // msh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        if (!h(obj)) {
            return;
        }
        if (obj instanceof oqh) {
            oqh oqhVar = (oqh) obj;
            oqhVar.f();
            oqhVar.zza = 0;
            oqhVar.d();
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                this.g.getClass();
                vsh vshVar = ((oqh) obj).zzc;
                if (vshVar.d) {
                    vshVar.d = false;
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
                            this.f.a(j, obj);
                            break;
                        case 50:
                            if (unsafe.getObject(obj, j) == null) {
                                break;
                            } else {
                                zwd.f();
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

    @Override // msh
    public final void b(Object obj, fqh fqhVar) {
        int i2;
        esh eshVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = eshVar.a;
            if (i4 >= iArr.length) {
                eshVar.g.getClass();
                vsh vshVar = ((oqh) obj).zzc;
                return;
            }
            int m = eshVar.m(i4);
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
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).f(i7, Double.doubleToRawLongBits(zsh.c.k(obj, j)));
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 1:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).d(i7, Float.floatToRawIntBits(zsh.c.p(obj, j)));
                        break;
                    }
                    break;
                case 2:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).k(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).k(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        zph zphVar = (zph) fqhVar.a;
                        zphVar.j(i7 << 3);
                        if (i10 >= 0) {
                            zphVar.j(i10);
                            break;
                        } else {
                            zphVar.l(i10);
                            break;
                        }
                    }
                    break;
                case 5:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).f(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).d(i7, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        boolean x = zsh.c.x(obj, j);
                        zph zphVar2 = (zph) fqhVar.a;
                        zphVar2.j(i7 << 3);
                        zphVar2.a(x ? (byte) 1 : (byte) 0);
                        break;
                    }
                    break;
                case 8:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((zph) fqhVar.a).h(i7, (String) object);
                            break;
                        } else {
                            ((zph) fqhVar.a).c(i7, (pph) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        fqhVar.b(i7, unsafe.getObject(obj, j), eshVar.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 10:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).c(i7, (pph) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        int i11 = unsafe.getInt(obj, j);
                        zph zphVar3 = (zph) fqhVar.a;
                        zphVar3.j(i7 << 3);
                        zphVar3.j(i11);
                        break;
                    }
                    break;
                case 12:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        zph zphVar4 = (zph) fqhVar.a;
                        zphVar4.j(i7 << 3);
                        if (i12 >= 0) {
                            zphVar4.j(i12);
                            break;
                        } else {
                            zphVar4.l(i12);
                            break;
                        }
                    }
                    break;
                case 13:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).d(i7, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        ((zph) fqhVar.a).f(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        int i13 = unsafe.getInt(obj, j);
                        int i14 = (i13 << 1) ^ (i13 >> 31);
                        zph zphVar5 = (zph) fqhVar.a;
                        zphVar5.j(i7 << 3);
                        zphVar5.j(i14);
                        break;
                    }
                    break;
                case 16:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((zph) fqhVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (eshVar.v(obj, i4, i6, i5, i2)) {
                        fqhVar.a(i7, unsafe.getObject(obj, j), eshVar.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 18:
                    nsh.q(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 19:
                    nsh.u(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 20:
                    nsh.w(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 21:
                    nsh.d(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 22:
                    nsh.v(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 23:
                    nsh.t(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 24:
                    nsh.s(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 25:
                    nsh.p(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 26:
                    int i15 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = nsh.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        zph zphVar6 = (zph) fqhVar.a;
                        if (list instanceof lrh) {
                            lrh lrhVar = (lrh) list;
                            for (int i16 = 0; i16 < list.size(); i16++) {
                                Object b = lrhVar.b(i16);
                                if (b instanceof String) {
                                    zphVar6.h(i15, (String) b);
                                } else {
                                    zphVar6.c(i15, (pph) b);
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < list.size(); i17++) {
                                zphVar6.h(i15, (String) list.get(i17));
                            }
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 27:
                    int i18 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    msh o = eshVar.o(i4);
                    Class cls2 = nsh.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i19 = 0; i19 < list2.size(); i19++) {
                            fqhVar.b(i18, list2.get(i19), o);
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 28:
                    int i20 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = nsh.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        fqhVar.getClass();
                        for (int i21 = 0; i21 < list3.size(); i21++) {
                            ((zph) fqhVar.a).c(i20, (pph) list3.get(i21));
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 29:
                    nsh.c(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case e38.S /* 30 */:
                    nsh.r(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 31:
                    nsh.x(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 32:
                    nsh.y(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 33:
                    nsh.a(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 34:
                    nsh.b(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 35:
                    nsh.q(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 36:
                    nsh.u(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 37:
                    nsh.w(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 38:
                    nsh.d(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 39:
                    nsh.v(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 40:
                    nsh.t(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 41:
                    nsh.s(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 42:
                    nsh.p(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 43:
                    nsh.c(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 44:
                    nsh.r(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 45:
                    nsh.x(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 46:
                    nsh.y(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 47:
                    nsh.a(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 48:
                    nsh.b(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                case 49:
                    int i22 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    msh o2 = eshVar.o(i4);
                    Class cls4 = nsh.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i23 = 0; i23 < list4.size(); i23++) {
                            fqhVar.a(i22, list4.get(i23), o2);
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        eshVar.b[(i4 / 3) << 1].getClass();
                        zwd.f();
                        return;
                    } else {
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    }
                case e38.n0 /* 51 */:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).f(i7, Double.doubleToRawLongBits(((Double) zsh.g(obj, j)).doubleValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.o0 /* 52 */:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).d(i7, Float.floatToRawIntBits(((Float) zsh.g(obj, j)).floatValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.p0 /* 53 */:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).k(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.q0 /* 54 */:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).k(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.r0 /* 55 */:
                    if (eshVar.i(i7, i4, obj)) {
                        int k = k(j, obj);
                        zph zphVar7 = (zph) fqhVar.a;
                        zphVar7.j(i7 << 3);
                        if (k >= 0) {
                            zphVar7.j(k);
                        } else {
                            zphVar7.l(k);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 56:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).f(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.t0 /* 57 */:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).d(i7, k(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.u0 /* 58 */:
                    if (eshVar.i(i7, i4, obj)) {
                        boolean booleanValue = ((Boolean) zsh.g(obj, j)).booleanValue();
                        zph zphVar8 = (zph) fqhVar.a;
                        zphVar8.j(i7 << 3);
                        zphVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.v0 /* 59 */:
                    if (eshVar.i(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            ((zph) fqhVar.a).h(i7, (String) object2);
                        } else {
                            ((zph) fqhVar.a).c(i7, (pph) object2);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.w0 /* 60 */:
                    if (eshVar.i(i7, i4, obj)) {
                        fqhVar.b(i7, unsafe.getObject(obj, j), eshVar.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.x0 /* 61 */:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).c(i7, (pph) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.y0 /* 62 */:
                    if (eshVar.i(i7, i4, obj)) {
                        int k2 = k(j, obj);
                        zph zphVar9 = (zph) fqhVar.a;
                        zphVar9.j(i7 << 3);
                        zphVar9.j(k2);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.z0 /* 63 */:
                    if (eshVar.i(i7, i4, obj)) {
                        int k3 = k(j, obj);
                        zph zphVar10 = (zph) fqhVar.a;
                        zphVar10.j(i7 << 3);
                        if (k3 >= 0) {
                            zphVar10.j(k3);
                        } else {
                            zphVar10.l(k3);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 64:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).d(i7, k(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 65:
                    if (eshVar.i(i7, i4, obj)) {
                        ((zph) fqhVar.a).f(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.C0 /* 66 */:
                    if (eshVar.i(i7, i4, obj)) {
                        int k4 = k(j, obj);
                        int i24 = (k4 << 1) ^ (k4 >> 31);
                        zph zphVar11 = (zph) fqhVar.a;
                        zphVar11.j(i7 << 3);
                        zphVar11.j(i24);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.D0 /* 67 */:
                    if (eshVar.i(i7, i4, obj)) {
                        long n = n(j, obj);
                        ((zph) fqhVar.a).k(i7, (n << 1) ^ (n >> 63));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case e38.E0 /* 68 */:
                    if (eshVar.i(i7, i4, obj)) {
                        fqhVar.a(i7, unsafe.getObject(obj, j), eshVar.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                default:
                    i4 += 3;
                    i3 = 1048575;
            }
            eshVar = this;
            i4 += 3;
            i3 = 1048575;
        }
    }

    @Override // msh
    public final boolean c(oqh oqhVar, oqh oqhVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(oqhVar, oqhVar2, i2)) {
                            break;
                        } else {
                            qee qeeVar = zsh.c;
                            if (Double.doubleToLongBits(qeeVar.k(oqhVar, j)) != Double.doubleToLongBits(qeeVar.k(oqhVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(oqhVar, oqhVar2, i2)) {
                            break;
                        } else {
                            qee qeeVar2 = zsh.c;
                            if (Float.floatToIntBits(qeeVar2.p(oqhVar, j)) != Float.floatToIntBits(qeeVar2.p(oqhVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(oqhVar, oqhVar2, i2)) {
                            break;
                        } else {
                            qee qeeVar3 = zsh.c;
                            if (qeeVar3.x(oqhVar, j) != qeeVar3.x(oqhVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(oqhVar, oqhVar2, i2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(oqhVar, oqhVar2, i2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(oqhVar, oqhVar2, i2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(oqhVar, oqhVar2, i2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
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
                        e = nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j));
                        break;
                    case 50:
                        e = nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j));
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
                        long j2 = iArr[i2 + 2] & 1048575;
                        if (zsh.e(oqhVar, j2) == zsh.e(oqhVar2, j2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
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
                if (oqhVar.zzc.equals(oqhVar2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // msh
    public final void d(Object obj, Object obj2) {
        Object obj3;
        if (!h(obj)) {
            po6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                nsh.o(this.g, obj, obj2);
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
                        qee qeeVar = zsh.c;
                        qeeVar.v(obj3, j, qeeVar.k(obj2, j));
                        s(i2, obj3);
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 1:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        qee qeeVar2 = zsh.c;
                        qeeVar2.w(obj3, j, qeeVar2.p(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 2:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 3:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 4:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.h(obj3, j, zsh.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 5:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 6:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.h(obj3, j, zsh.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 7:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        qee qeeVar3 = zsh.c;
                        qeeVar3.s(obj3, j, qeeVar3.x(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 8:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.i(obj3, j, zsh.g(obj2, j));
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
                        zsh.i(obj3, j, zsh.g(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 11:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.h(obj3, j, zsh.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 12:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.h(obj3, j, zsh.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 13:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.h(obj3, j, zsh.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 14:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 15:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        zsh.h(obj3, j, zsh.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 16:
                    if (u(i2, obj2)) {
                        obj3 = obj;
                        zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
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
                    this.f.b(j, obj, obj2);
                    break;
                case 50:
                    Class cls = nsh.a;
                    Object g = zsh.g(obj, j);
                    Object g2 = zsh.g(obj2, j);
                    if (g != null) {
                        zwd.f();
                        return;
                    } else {
                        g2.getClass();
                        zwd.f();
                        return;
                    }
                case e38.n0 /* 51 */:
                case e38.o0 /* 52 */:
                case e38.p0 /* 53 */:
                case e38.q0 /* 54 */:
                case e38.r0 /* 55 */:
                case 56:
                case e38.t0 /* 57 */:
                case e38.u0 /* 58 */:
                case e38.v0 /* 59 */:
                    if (i(i4, i2, obj2)) {
                        zsh.i(obj, j, zsh.g(obj2, j));
                        zsh.h(obj, iArr[i2 + 2] & 1048575, i4);
                        break;
                    }
                    break;
                case e38.w0 /* 60 */:
                    r(i2, obj, obj2);
                    break;
                case e38.x0 /* 61 */:
                case e38.y0 /* 62 */:
                case e38.z0 /* 63 */:
                case 64:
                case 65:
                case e38.C0 /* 66 */:
                case e38.D0 /* 67 */:
                    if (i(i4, i2, obj2)) {
                        zsh.i(obj, j, zsh.g(obj2, j));
                        zsh.h(obj, iArr[i2 + 2] & 1048575, i4);
                        break;
                    }
                    break;
                case e38.E0 /* 68 */:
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
    
        r8 = kuf.p(r12 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x05ab, code lost:
    
        if (r0.v(r1, r2, r3, r4, r5) != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0698, code lost:
    
        r8 = kuf.p(r12 << 3, 4, r8);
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
    @Override // msh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(oqh oqhVar) {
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
        esh eshVar = this;
        oqh oqhVar2 = oqhVar;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = eshVar.a;
            if (i9 >= iArr.length) {
                eshVar.g.getClass();
                vsh vshVar = oqhVar2.zzc;
                int i12 = vshVar.c;
                if (i12 == -1) {
                    vshVar.c = 0;
                    i2 = 0;
                } else {
                    i2 = i12;
                }
                return i2 + i11;
            }
            int m = eshVar.m(i9);
            int l = l(m);
            int i13 = iArr[i9];
            int i14 = iArr[i9 + 2];
            int i15 = i14 & i7;
            Unsafe unsafe = i;
            if (l <= 17) {
                if (i15 != i8) {
                    i10 = i15 == i7 ? 0 : unsafe.getInt(oqhVar2, i15);
                    i8 = i15;
                }
                i3 = 1 << (i14 >>> 20);
            } else {
                i3 = 0;
            }
            int i16 = m & i7;
            if (l >= kqh.b.a) {
                byte b = kqh.c.a;
            }
            long j = i16;
            switch (l) {
                case 0:
                    if (!eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = kuf.p(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 1:
                    break;
                case 2:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = zph.p(unsafe.getLong(oqhVar2, j));
                        i11 = kuf.p(i4, p, i11);
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 3:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = zph.p(unsafe.getLong(oqhVar2, j));
                        i11 = kuf.p(i4, p, i11);
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 4:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = zph.m(unsafe.getInt(oqhVar2, j));
                        i11 = kuf.p(i4, p, i11);
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i11 = kuf.p(i13 << 3, 1, i11);
                    }
                    eshVar = this;
                    oqhVar2 = oqhVar;
                    i9 += 3;
                    i7 = 1048575;
                case 8:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        Object object = unsafe.getObject(oqhVar2, j);
                        if (object instanceof pph) {
                            Logger logger = zph.e;
                            h2 = ((pph) object).h();
                            o = zph.o(h2);
                            i11 = kuf.p(i4, o + h2, i11);
                        } else {
                            p = zph.n((String) object);
                            i11 = kuf.p(i4, p, i11);
                        }
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 9:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        Object object2 = unsafe.getObject(oqhVar2, j);
                        msh o9 = eshVar.o(i9);
                        Class cls = nsh.a;
                        i5 = i13 << 3;
                        Logger logger2 = zph.e;
                        a = ((bph) object2).a(o9);
                        o2 = zph.o(a);
                        i11 = kuf.p(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 10:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        pph pphVar = (pph) unsafe.getObject(oqhVar2, j);
                        Logger logger3 = zph.e;
                        h2 = pphVar.h();
                        o = zph.o(h2);
                        i11 = kuf.p(i4, o + h2, i11);
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 11:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = zph.o(unsafe.getInt(oqhVar2, j));
                        i11 = kuf.p(i4, p, i11);
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 12:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = zph.m(unsafe.getInt(oqhVar2, j));
                        i11 = kuf.p(i4, p, i11);
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        int i17 = unsafe.getInt(oqhVar2, j);
                        i11 = kuf.p((i17 << 1) ^ (i17 >> 31), zph.o(i13 << 3), i11);
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 16:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        long j2 = unsafe.getLong(oqhVar2, j);
                        i11 += zph.p((j2 << 1) ^ (j2 >> 63)) + zph.o(i13 << 3);
                    }
                    eshVar = this;
                    i9 += 3;
                    i7 = 1048575;
                case 17:
                    if (eshVar.v(oqhVar2, i9, i8, i10, i3)) {
                        bph bphVar = (bph) unsafe.getObject(oqhVar2, j);
                        msh o10 = eshVar.o(i9);
                        Logger logger4 = zph.e;
                        a2 = bphVar.a(o10);
                        o3 = zph.o(i13 << 3);
                        i11 += (o3 << 1) + a2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 18:
                    h3 = nsh.h(i13, (List) unsafe.getObject(oqhVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 19:
                    h3 = nsh.g(i13, (List) unsafe.getObject(oqhVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(oqhVar2, j);
                    Class cls2 = nsh.a;
                    if (list.size() != 0) {
                        o4 = (zph.o(i13 << 3) * list.size()) + nsh.j(list);
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls3 = nsh.a;
                    size = list2.size();
                    if (size != 0) {
                        n = nsh.n(list2);
                        o5 = zph.o(i13 << 3);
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
                    List list3 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls4 = nsh.a;
                    size = list3.size();
                    if (size != 0) {
                        n = nsh.i(list3);
                        o5 = zph.o(i13 << 3);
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
                    h3 = nsh.h(i13, (List) unsafe.getObject(oqhVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 24:
                    h3 = nsh.g(i13, (List) unsafe.getObject(oqhVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls5 = nsh.a;
                    int size3 = list4.size();
                    i11 += size3 == 0 ? 0 : (zph.o(i13 << 3) + 1) * size3;
                    i9 += 3;
                    i7 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls6 = nsh.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        boolean z = list5 instanceof lrh;
                        o6 = zph.o(i13 << 3) * size4;
                        if (z) {
                            lrh lrhVar = (lrh) list5;
                            for (int i18 = 0; i18 < size4; i18++) {
                                Object b2 = lrhVar.b(i18);
                                if (b2 instanceof pph) {
                                    int h4 = ((pph) b2).h();
                                    o6 = kuf.p(h4, h4, o6);
                                } else {
                                    o6 = zph.n((String) b2) + o6;
                                }
                            }
                        } else {
                            for (int i19 = 0; i19 < size4; i19++) {
                                Object obj = list5.get(i19);
                                if (obj instanceof pph) {
                                    int h5 = ((pph) obj).h();
                                    o6 = kuf.p(h5, h5, o6);
                                } else {
                                    o6 = zph.n((String) obj) + o6;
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
                    List list6 = (List) unsafe.getObject(oqhVar2, j);
                    msh o11 = eshVar.o(i9);
                    Class cls7 = nsh.a;
                    int size5 = list6.size();
                    if (size5 != 0) {
                        o6 = zph.o(i13 << 3) * size5;
                        for (int i20 = 0; i20 < size5; i20++) {
                            int a3 = ((bph) list6.get(i20)).a(o11);
                            o6 = kuf.p(a3, a3, o6);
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
                    List list7 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls8 = nsh.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        o4 = zph.o(i13 << 3) * size6;
                        for (int i21 = 0; i21 < list7.size(); i21++) {
                            int h6 = ((pph) list7.get(i21)).h();
                            o4 = kuf.p(h6, h6, o4);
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
                    List list8 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls9 = nsh.a;
                    size = list8.size();
                    if (size != 0) {
                        n = nsh.m(list8);
                        o5 = zph.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case e38.S /* 30 */:
                    List list9 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls10 = nsh.a;
                    size = list9.size();
                    if (size != 0) {
                        n = nsh.f(list9);
                        o5 = zph.o(i13 << 3);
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
                    h3 = nsh.g(i13, (List) unsafe.getObject(oqhVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 32:
                    h3 = nsh.h(i13, (List) unsafe.getObject(oqhVar2, j));
                    i11 += h3;
                    i9 += 3;
                    i7 = 1048575;
                case 33:
                    List list10 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls11 = nsh.a;
                    size = list10.size();
                    if (size != 0) {
                        n = nsh.k(list10);
                        o5 = zph.o(i13 << 3);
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
                    List list11 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls12 = nsh.a;
                    size = list11.size();
                    if (size != 0) {
                        n = nsh.l(list11);
                        o5 = zph.o(i13 << 3);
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
                    List list12 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls13 = nsh.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls14 = nsh.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 37:
                    size2 = nsh.j((List) unsafe.getObject(oqhVar2, j));
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 38:
                    size2 = nsh.n((List) unsafe.getObject(oqhVar2, j));
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 39:
                    size2 = nsh.i((List) unsafe.getObject(oqhVar2, j));
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls15 = nsh.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls16 = nsh.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls17 = nsh.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 43:
                    size2 = nsh.m((List) unsafe.getObject(oqhVar2, j));
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 44:
                    size2 = nsh.f((List) unsafe.getObject(oqhVar2, j));
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls18 = nsh.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(oqhVar2, j);
                    Class cls19 = nsh.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 47:
                    size2 = nsh.k((List) unsafe.getObject(oqhVar2, j));
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 48:
                    size2 = nsh.l((List) unsafe.getObject(oqhVar2, j));
                    if (size2 > 0) {
                        o7 = zph.o(size2);
                        o8 = zph.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(oqhVar2, j);
                    msh o12 = eshVar.o(i9);
                    Class cls20 = nsh.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                        for (int i22 = 0; i22 < size7; i22++) {
                            bph bphVar2 = (bph) list19.get(i22);
                            Logger logger5 = zph.e;
                            i6 += (zph.o(i13 << 3) << 1) + bphVar2.a(o12);
                        }
                    }
                    i11 += i6;
                    i9 += 3;
                    i7 = 1048575;
                case 50:
                    Object object3 = unsafe.getObject(oqhVar2, j);
                    Object obj2 = eshVar.b[(i9 / 3) << 1];
                    if (object3 == null) {
                        obj2.getClass();
                        zwd.f();
                        break;
                    } else {
                        zwd.f();
                        break;
                    }
                case e38.n0 /* 51 */:
                    if (!eshVar.i(i13, i9, oqhVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = kuf.p(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case e38.o0 /* 52 */:
                    if (!eshVar.i(i13, i9, oqhVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = kuf.p(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case e38.p0 /* 53 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        i5 = i13 << 3;
                        p2 = zph.p(n(j, oqhVar2));
                        i11 = kuf.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case e38.q0 /* 54 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        i5 = i13 << 3;
                        p2 = zph.p(n(j, oqhVar2));
                        i11 = kuf.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case e38.r0 /* 55 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        i5 = i13 << 3;
                        p2 = zph.m(k(j, oqhVar2));
                        i11 = kuf.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 56:
                    if (!eshVar.i(i13, i9, oqhVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = kuf.p(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case e38.t0 /* 57 */:
                    if (!eshVar.i(i13, i9, oqhVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = kuf.p(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case e38.u0 /* 58 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        i11 = kuf.p(i13 << 3, 1, i11);
                    }
                    i9 += 3;
                    i7 = 1048575;
                case e38.v0 /* 59 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        i5 = i13 << 3;
                        Object object4 = unsafe.getObject(oqhVar2, j);
                        if (object4 instanceof pph) {
                            Logger logger6 = zph.e;
                            a = ((pph) object4).h();
                            o2 = zph.o(a);
                            i11 = kuf.p(i5, o2 + a, i11);
                            i9 += 3;
                            i7 = 1048575;
                        } else {
                            p2 = zph.n((String) object4);
                            i11 = kuf.p(i5, p2, i11);
                            i9 += 3;
                            i7 = 1048575;
                        }
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case e38.w0 /* 60 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        Object object5 = unsafe.getObject(oqhVar2, j);
                        msh o13 = eshVar.o(i9);
                        Class cls21 = nsh.a;
                        i5 = i13 << 3;
                        Logger logger7 = zph.e;
                        a = ((bph) object5).a(o13);
                        o2 = zph.o(a);
                        i11 = kuf.p(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case e38.x0 /* 61 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        i5 = i13 << 3;
                        pph pphVar2 = (pph) unsafe.getObject(oqhVar2, j);
                        Logger logger8 = zph.e;
                        a = pphVar2.h();
                        o2 = zph.o(a);
                        i11 = kuf.p(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case e38.y0 /* 62 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        i5 = i13 << 3;
                        p2 = zph.o(k(j, oqhVar2));
                        i11 = kuf.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case e38.z0 /* 63 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        i5 = i13 << 3;
                        p2 = zph.m(k(j, oqhVar2));
                        i11 = kuf.p(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 64:
                    if (!eshVar.i(i13, i9, oqhVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = kuf.p(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 65:
                    if (!eshVar.i(i13, i9, oqhVar2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = kuf.p(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case e38.C0 /* 66 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        int k = k(j, oqhVar2);
                        i11 = kuf.p((k << 1) ^ (k >> 31), zph.o(i13 << 3), i11);
                    }
                    i9 += 3;
                    i7 = 1048575;
                case e38.D0 /* 67 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        long n2 = n(j, oqhVar2);
                        h3 = zph.p((n2 << 1) ^ (n2 >> 63)) + zph.o(i13 << 3);
                        i11 += h3;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case e38.E0 /* 68 */:
                    if (eshVar.i(i13, i9, oqhVar2)) {
                        bph bphVar3 = (bph) unsafe.getObject(oqhVar2, j);
                        msh o14 = eshVar.o(i9);
                        Logger logger9 = zph.e;
                        a2 = bphVar3.a(o14);
                        o3 = zph.o(i13 << 3);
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
    @Override // msh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(oqh oqhVar) {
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
                oqhVar.zzc.getClass();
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
                    doubleToLongBits = Double.doubleToLongBits(zsh.c.k(oqhVar, j));
                    Charset charset = xqh.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i3 = i7 * 53;
                    floatToIntBits = Float.floatToIntBits(zsh.c.p(oqhVar, j));
                    i7 = floatToIntBits + i3;
                    break;
                case 2:
                    i2 = i7 * 53;
                    doubleToLongBits = zsh.f(oqhVar, j);
                    Charset charset2 = xqh.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i2 = i7 * 53;
                    doubleToLongBits = zsh.f(oqhVar, j);
                    Charset charset3 = xqh.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i3 = i7 * 53;
                    floatToIntBits = zsh.e(oqhVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 5:
                    i2 = i7 * 53;
                    doubleToLongBits = zsh.f(oqhVar, j);
                    Charset charset4 = xqh.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i3 = i7 * 53;
                    floatToIntBits = zsh.e(oqhVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 7:
                    i4 = i7 * 53;
                    boolean x = zsh.c.x(oqhVar, j);
                    Charset charset5 = xqh.a;
                    break;
                case 8:
                    i3 = i7 * 53;
                    floatToIntBits = ((String) zsh.g(oqhVar, j)).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 9:
                    i5 = i7 * 53;
                    Object g = zsh.g(oqhVar, j);
                    if (g != null) {
                        i11 = g.hashCode();
                    }
                    i7 = i5 + i11;
                    break;
                case 10:
                    i3 = i7 * 53;
                    floatToIntBits = zsh.g(oqhVar, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 11:
                    i3 = i7 * 53;
                    floatToIntBits = zsh.e(oqhVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 12:
                    i3 = i7 * 53;
                    floatToIntBits = zsh.e(oqhVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 13:
                    i3 = i7 * 53;
                    floatToIntBits = zsh.e(oqhVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 14:
                    i2 = i7 * 53;
                    doubleToLongBits = zsh.f(oqhVar, j);
                    Charset charset6 = xqh.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i3 = i7 * 53;
                    floatToIntBits = zsh.e(oqhVar, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 16:
                    i2 = i7 * 53;
                    doubleToLongBits = zsh.f(oqhVar, j);
                    Charset charset7 = xqh.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i5 = i7 * 53;
                    Object g2 = zsh.g(oqhVar, j);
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
                    i3 = i7 * 53;
                    floatToIntBits = zsh.g(oqhVar, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 50:
                    i3 = i7 * 53;
                    floatToIntBits = zsh.g(oqhVar, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case e38.n0 /* 51 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) zsh.g(oqhVar, j)).doubleValue());
                        Charset charset8 = xqh.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case e38.o0 /* 52 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) zsh.g(oqhVar, j)).floatValue());
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case e38.p0 /* 53 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, oqhVar);
                        Charset charset9 = xqh.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case e38.q0 /* 54 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, oqhVar);
                        Charset charset10 = xqh.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case e38.r0 /* 55 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, oqhVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 56:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, oqhVar);
                        Charset charset11 = xqh.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case e38.t0 /* 57 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, oqhVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case e38.u0 /* 58 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i4 = i7 * 53;
                        boolean booleanValue = ((Boolean) zsh.g(oqhVar, j)).booleanValue();
                        Charset charset12 = xqh.a;
                        break;
                    }
                case e38.v0 /* 59 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = ((String) zsh.g(oqhVar, j)).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case e38.w0 /* 60 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = zsh.g(oqhVar, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case e38.x0 /* 61 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = zsh.g(oqhVar, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case e38.y0 /* 62 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, oqhVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case e38.z0 /* 63 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, oqhVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 64:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, oqhVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 65:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, oqhVar);
                        Charset charset13 = xqh.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case e38.C0 /* 66 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, oqhVar);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case e38.D0 /* 67 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, oqhVar);
                        Charset charset14 = xqh.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case e38.E0 /* 68 */:
                    if (!i(i9, i6, oqhVar)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = zsh.g(oqhVar, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
            }
            i6 += 3;
        }
    }

    @Override // msh
    public final boolean g(Object obj) {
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(zsh.g(obj, m & 1048575))) {
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                } else {
                    if (l != 27) {
                        if (l == 60 || l == 68) {
                            if (i(i9, i3, obj) && !o(i3).g(zsh.g(obj, m & 1048575))) {
                            }
                        } else if (l != 49) {
                            if (l == 50) {
                                zsh.g(obj, m & 1048575).getClass();
                                zwd.f();
                                return false;
                            }
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) zsh.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        msh o = o(i3);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (o.g(list.get(i14))) {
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

    public final boolean i(int i2, int i3, Object obj) {
        return zsh.e(obj, (long) (this.a[i3 + 2] & 1048575)) == i2;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final msh o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        msh mshVar = (msh) objArr[i3];
        if (mshVar != null) {
            return mshVar;
        }
        msh a = jsh.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = a;
        return a;
    }

    public final void q(int i2, Object obj, Object obj2) {
        if (u(i2, obj2)) {
            long m = m(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, m);
            if (object == null) {
                yaf.e(this.a[i2], obj2);
                return;
            }
            msh o = o(i2);
            if (!u(i2, obj)) {
                if (h(object)) {
                    oqh zzc = o.zzc();
                    o.d(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                } else {
                    unsafe.putObject(obj, m, object);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                oqh zzc2 = o.zzc();
                o.d(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.d(object2, object);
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
                yaf.e(iArr[i2], obj2);
                return;
            }
            msh o = o(i2);
            if (!i(i3, i2, obj)) {
                if (h(object)) {
                    oqh zzc = o.zzc();
                    o.d(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                } else {
                    unsafe.putObject(obj, m, object);
                }
                zsh.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                oqh zzc2 = o.zzc();
                o.d(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.d(object2, object);
        }
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        zsh.h(obj, j, zsh.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(oqh oqhVar, oqh oqhVar2, int i2) {
        return u(i2, oqhVar) == u(i2, oqhVar2);
    }

    public final boolean u(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            return (zsh.e(obj, j) & (1 << (i3 >>> 20))) != 0;
        }
        int m = m(i2);
        long j2 = 1048575 & m;
        switch (l(m)) {
            case 0:
                if (Double.doubleToRawLongBits(zsh.c.k(obj, j2)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(zsh.c.p(obj, j2)) != 0) {
                }
                break;
            case 2:
                if (zsh.f(obj, j2) != 0) {
                }
                break;
            case 3:
                if (zsh.f(obj, j2) != 0) {
                }
                break;
            case 4:
                if (zsh.e(obj, j2) != 0) {
                }
                break;
            case 5:
                if (zsh.f(obj, j2) != 0) {
                }
                break;
            case 6:
                if (zsh.e(obj, j2) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = zsh.g(obj, j2);
                if (!(g instanceof String)) {
                    if (!(g instanceof pph)) {
                        lf8.d();
                        break;
                    } else if (!pph.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (zsh.g(obj, j2) != null) {
                }
                break;
            case 10:
                if (!pph.c.equals(zsh.g(obj, j2))) {
                }
                break;
            case 11:
                if (zsh.e(obj, j2) != 0) {
                }
                break;
            case 12:
                if (zsh.e(obj, j2) != 0) {
                }
                break;
            case 13:
                if (zsh.e(obj, j2) != 0) {
                }
                break;
            case 14:
                if (zsh.f(obj, j2) != 0) {
                }
                break;
            case 15:
                if (zsh.e(obj, j2) != 0) {
                }
                break;
            case 16:
                if (zsh.f(obj, j2) != 0) {
                }
                break;
            case 17:
                if (zsh.g(obj, j2) != null) {
                }
                break;
            default:
                lf8.d();
                break;
        }
        return false;
    }

    public final boolean v(Object obj, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? u(i2, obj) : (i4 & i5) != 0;
    }

    @Override // msh
    public final oqh zzc() {
        return (oqh) ((oqh) this.c).h(4, null);
    }
}

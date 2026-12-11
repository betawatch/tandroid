// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Level;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e8f implements kaf {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final dre e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final g9f j;
    public final m4f k;
    public final adf l;
    public final v6f m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public e8f(int[] iArr, Object[] objArr, int i, int i2, dre dreVar, boolean z, int[] iArr2, int i3, int i4, g9f g9fVar, m4f m4fVar, adf adfVar, jye jyeVar, v6f v6fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = g9fVar;
        this.k = m4fVar;
        this.l = adfVar;
        this.e = dreVar;
        this.m = v6fVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) xdf.l(obj, j)).longValue();
    }

    public static edf B(Object obj) {
        a1f a1fVar = (a1f) obj;
        edf edfVar = a1fVar.zzb;
        if (edfVar != edf.f) {
            return edfVar;
        }
        edf b = edf.b();
        a1fVar.zzb = b;
        return b;
    }

    public static Field k(Class cls, String str) {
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
            StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + name.length() + String.valueOf(str).length() + 40);
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            ul4.i(j10.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x027d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e8f l(faf fafVar, g9f g9fVar, m4f m4fVar, adf adfVar, jye jyeVar, v6f v6fVar) {
        int i;
        int charAt;
        int charAt2;
        int charAt3;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char charAt4;
        int i7;
        char charAt5;
        int i8;
        char charAt6;
        int i9;
        char charAt7;
        int i10;
        char charAt8;
        int i11;
        char charAt9;
        int i12;
        char charAt10;
        int i13;
        char charAt11;
        Object[] objArr;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Field k;
        char charAt12;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field k2;
        Object obj2;
        Field k3;
        int i27;
        char charAt13;
        int i28;
        int i29;
        char charAt14;
        int i30;
        int i31;
        char charAt15;
        int i32;
        char charAt16;
        if (!(fafVar instanceof faf)) {
            odc.d();
            return null;
        }
        boolean z = (fafVar.d & 1) != 1;
        String str = fafVar.b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int charAt17 = str.charAt(i);
        if (charAt17 >= 55296) {
            int i35 = charAt17 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                charAt16 = str.charAt(i34);
                if (charAt16 < 55296) {
                    break;
                }
                i35 |= (charAt16 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            charAt17 = i35 | (charAt16 << i36);
            i34 = i32;
        }
        if (charAt17 == 0) {
            i5 = 0;
            charAt = 0;
            charAt2 = 0;
            i2 = 0;
            charAt3 = 0;
            iArr = n;
            i3 = 0;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int charAt18 = str.charAt(i34);
            if (charAt18 >= 55296) {
                int i38 = charAt18 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    charAt11 = str.charAt(i37);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i38 |= (charAt11 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                charAt18 = i38 | (charAt11 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int charAt19 = str.charAt(i37);
            if (charAt19 >= 55296) {
                int i41 = charAt19 & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    charAt10 = str.charAt(i40);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i41 |= (charAt10 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                charAt19 = i41 | (charAt10 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int charAt20 = str.charAt(i40);
            if (charAt20 >= 55296) {
                int i44 = charAt20 & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    charAt9 = str.charAt(i43);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i44 |= (charAt9 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                charAt20 = i44 | (charAt9 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            int charAt21 = str.charAt(i43);
            if (charAt21 >= 55296) {
                int i47 = charAt21 & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    charAt8 = str.charAt(i46);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i47 |= (charAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                charAt21 = i47 | (charAt8 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            charAt = str.charAt(i46);
            if (charAt >= 55296) {
                int i50 = charAt & 8191;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    charAt7 = str.charAt(i49);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i50 |= (charAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                charAt = i50 | (charAt7 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            charAt2 = str.charAt(i49);
            if (charAt2 >= 55296) {
                int i53 = charAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i8 = i52 + 1;
                    charAt6 = str.charAt(i52);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i53 |= (charAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i8;
                }
                charAt2 = i53 | (charAt6 << i54);
                i52 = i8;
            }
            int i55 = i52 + 1;
            int charAt22 = str.charAt(i52);
            if (charAt22 >= 55296) {
                int i56 = charAt22 & 8191;
                int i57 = 13;
                while (true) {
                    i7 = i55 + 1;
                    charAt5 = str.charAt(i55);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i56 |= (charAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i7;
                }
                charAt22 = i56 | (charAt5 << i57);
                i55 = i7;
            }
            int i58 = i55 + 1;
            charAt3 = str.charAt(i55);
            if (charAt3 >= 55296) {
                int i59 = charAt3 & 8191;
                int i60 = i58;
                int i61 = 13;
                while (true) {
                    i6 = i60 + 1;
                    charAt4 = str.charAt(i60);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i59 |= (charAt4 & 8191) << i61;
                    i61 += 13;
                    i60 = i6;
                }
                charAt3 = i59 | (charAt4 << i61);
                i58 = i6;
            }
            int[] iArr2 = new int[charAt3 + charAt2 + charAt22];
            i2 = (charAt18 << 1) + charAt19;
            i3 = charAt20;
            i4 = charAt21;
            iArr = iArr2;
            i5 = charAt18;
            i34 = i58;
        }
        Object[] objArr2 = fafVar.c;
        Class<?> cls = fafVar.a.getClass();
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr3 = new Object[charAt << 1];
        int i62 = charAt2 + charAt3;
        int i63 = i62;
        int i64 = charAt3;
        int i65 = 0;
        int i66 = 0;
        while (i34 < length) {
            int i67 = i34 + 1;
            int charAt23 = str.charAt(i34);
            int i68 = i5;
            if (charAt23 >= 55296) {
                int i69 = charAt23 & 8191;
                int i70 = i67;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    charAt15 = str.charAt(i70);
                    objArr = objArr2;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i69 |= (charAt15 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                    objArr2 = objArr;
                }
                charAt23 = i69 | (charAt15 << i71);
                i14 = i31;
            } else {
                objArr = objArr2;
                i14 = i67;
            }
            int i72 = i14 + 1;
            int charAt24 = str.charAt(i14);
            if (charAt24 >= 55296) {
                int i73 = charAt24 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i29 = i74 + 1;
                    charAt14 = str.charAt(i74);
                    i30 = i73;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i73 = i30 | ((charAt14 & 8191) << i75);
                    i75 += 13;
                    i74 = i29;
                }
                charAt24 = i30 | (charAt14 << i75);
                i15 = i29;
            } else {
                i15 = i72;
            }
            int i76 = length;
            int i77 = charAt24 & ru7.d4;
            int i78 = charAt23;
            if ((charAt24 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int[] iArr4 = iArr3;
            Unsafe unsafe = o;
            if (i77 >= 51) {
                int i79 = i15 + 1;
                int charAt25 = str.charAt(i15);
                if (charAt25 >= 55296) {
                    int i80 = charAt25 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i27 = i81 + 1;
                        charAt13 = str.charAt(i81);
                        i28 = i80;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i80 = i28 | ((charAt13 & 8191) << i82);
                        i82 += 13;
                        i81 = i27;
                    }
                    charAt25 = i28 | (charAt13 << i82);
                    i25 = i27;
                } else {
                    i25 = i79;
                }
                int i83 = charAt25;
                int i84 = i77 - 51;
                int i85 = i25;
                if (i84 == 9 || i84 == 17) {
                    i26 = i2 + 1;
                    objArr3[((i66 / 3) << 1) + 1] = objArr[i2];
                } else {
                    if (i84 == 12 && !z) {
                        i26 = i2 + 1;
                        objArr3[((i66 / 3) << 1) + 1] = objArr[i2];
                    }
                    int i86 = i83 << 1;
                    obj = objArr[i86];
                    if (obj instanceof Field) {
                        k2 = k(cls, (String) obj);
                        objArr[i86] = k2;
                    } else {
                        k2 = (Field) obj;
                    }
                    i16 = i3;
                    i17 = i4;
                    i23 = (int) unsafe.objectFieldOffset(k2);
                    int i87 = i86 + 1;
                    obj2 = objArr[i87];
                    if (obj2 instanceof Field) {
                        k3 = k(cls, (String) obj2);
                        objArr[i87] = k3;
                    } else {
                        k3 = (Field) obj2;
                    }
                    i21 = (int) unsafe.objectFieldOffset(k3);
                    i19 = i85;
                    i22 = 0;
                }
                i2 = i26;
                int i862 = i83 << 1;
                obj = objArr[i862];
                if (obj instanceof Field) {
                }
                i16 = i3;
                i17 = i4;
                i23 = (int) unsafe.objectFieldOffset(k2);
                int i872 = i862 + 1;
                obj2 = objArr[i872];
                if (obj2 instanceof Field) {
                }
                i21 = (int) unsafe.objectFieldOffset(k3);
                i19 = i85;
                i22 = 0;
            } else {
                i16 = i3;
                i17 = i4;
                int i88 = i2 + 1;
                Field k4 = k(cls, (String) objArr[i2]);
                if (i77 == 9 || i77 == 17) {
                    objArr3[((i66 / 3) << 1) + 1] = k4.getType();
                } else {
                    if (i77 == 27 || i77 == 49) {
                        i24 = i2 + 2;
                        objArr3[((i66 / 3) << 1) + 1] = objArr[i88];
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        if (!z) {
                            i24 = i2 + 2;
                            objArr3[((i66 / 3) << 1) + 1] = objArr[i88];
                        }
                    } else if (i77 == 50) {
                        int i89 = i64 + 1;
                        iArr[i64] = i66;
                        int i90 = (i66 / 3) << 1;
                        int i91 = i2 + 2;
                        objArr3[i90] = objArr[i88];
                        if ((charAt24 & 2048) != 0) {
                            i88 = i2 + 3;
                            objArr3[i90 + 1] = objArr[i91];
                            i64 = i89;
                        } else {
                            i64 = i89;
                            i88 = i91;
                        }
                    }
                    i88 = i24;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(k4);
                if ((charAt24 & TLObject.FLAG_12) != 4096 || i77 > 17) {
                    i2 = i88;
                    i18 = 1048575;
                    i19 = i15;
                    i20 = 0;
                } else {
                    int i92 = i15 + 1;
                    int charAt26 = str.charAt(i15);
                    if (charAt26 >= 55296) {
                        int i93 = charAt26 & 8191;
                        int i94 = 13;
                        while (true) {
                            i19 = i92 + 1;
                            charAt12 = str.charAt(i92);
                            if (charAt12 < 55296) {
                                break;
                            }
                            i93 |= (charAt12 & 8191) << i94;
                            i94 += 13;
                            i92 = i19;
                        }
                        charAt26 = i93 | (charAt12 << i94);
                    } else {
                        i19 = i92;
                    }
                    int i95 = (charAt26 / 32) + (i68 << 1);
                    Object obj3 = objArr[i95];
                    if (obj3 instanceof Field) {
                        k = (Field) obj3;
                    } else {
                        k = k(cls, (String) obj3);
                        objArr[i95] = k;
                    }
                    i2 = i88;
                    i18 = (int) unsafe.objectFieldOffset(k);
                    i20 = charAt26 % 32;
                }
                if (i77 >= 18 && i77 <= 49) {
                    iArr[i63] = objectFieldOffset;
                    i63++;
                }
                i21 = i18;
                i22 = i20;
                i23 = objectFieldOffset;
            }
            int i96 = i66 + 1;
            iArr4[i66] = i78;
            int i97 = i66 + 2;
            String str2 = str;
            iArr4[i96] = ((charAt24 & 512) != 0 ? TLObject.FLAG_29 : 0) | ((charAt24 & 256) != 0 ? TLObject.FLAG_28 : 0) | (i77 << 20) | i23;
            i66 += 3;
            iArr4[i97] = (i22 << 20) | i21;
            str = str2;
            length = i76;
            i5 = i68;
            objArr2 = objArr;
            i34 = i19;
            iArr3 = iArr4;
            i3 = i16;
            i4 = i17;
        }
        return new e8f(iArr3, objArr3, i3, i4, fafVar.a, z, iArr, charAt3, i62, g9fVar, m4fVar, adfVar, jyeVar, v6fVar);
    }

    public static void n(int i, Object obj, uj9 uj9Var) {
        if (!(obj instanceof String)) {
            uj9Var.t(i, (fwe) obj);
            return;
        }
        String str = (String) obj;
        ywe yweVar = (ywe) uj9Var.b;
        yweVar.c(i, 2);
        byte[] bArr = yweVar.b;
        int i2 = yweVar.d;
        try {
            int t = ywe.t(str.length() * 3);
            int t2 = ywe.t(str.length());
            if (t2 != t) {
                yweVar.g(fef.a(str));
                yweVar.d = fef.a.b(str, bArr, yweVar.d, yweVar.e());
                return;
            }
            int i3 = i2 + t2;
            yweVar.d = i3;
            int b = fef.a.b(str, bArr, i3, yweVar.e());
            yweVar.d = i2;
            yweVar.g((b - i2) - t2);
            yweVar.d = b;
        } catch (IndexOutOfBoundsException e) {
            throw new zwe(e);
        } catch (nef e2) {
            yweVar.d = i2;
            ywe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
            byte[] bytes = str.getBytes(t1f.a);
            try {
                yweVar.g(bytes.length);
                yweVar.k(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e3) {
                throw new zwe(e3);
            } catch (zwe e4) {
                throw e4;
            }
        }
    }

    public static int z(long j, Object obj) {
        return ((Integer) xdf.l(obj, j)).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e1, code lost:
    
        return false;
     */
    @Override // kaf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Object obj) {
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            boolean z = true;
            if (i2 >= this.h) {
                return true;
            }
            int i4 = this.g[i2];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int y = y(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i) {
                if (i7 != 1048575) {
                    i3 = o.getInt(obj, i7);
                }
                i = i7;
            }
            if ((268435456 & y) != 0) {
                if (!(i == 1048575 ? r(i4, obj) : (i3 & i8) != 0)) {
                    break;
                }
            }
            int i9 = (267386880 & y) >>> 20;
            if (i9 == 9 || i9 == 17) {
                if (i == 1048575) {
                    z = r(i4, obj);
                } else if ((i8 & i3) == 0) {
                    z = false;
                }
                if (z && !m(i4).a(xdf.l(obj, y & 1048575))) {
                    break;
                }
                i2++;
            } else {
                if (i9 != 27) {
                    if (i9 == 60 || i9 == 68) {
                        if (q(i5, i4, obj) && !m(i4).a(xdf.l(obj, y & 1048575))) {
                            break;
                        }
                    } else if (i9 != 49) {
                        if (i9 == 50) {
                            Object l = xdf.l(obj, y & 1048575);
                            this.m.getClass();
                            if (!((n6f) l).isEmpty()) {
                                if (t(i4) == null) {
                                    throw new NoSuchMethodError();
                                }
                                odc.d();
                                return false;
                            }
                        } else {
                            continue;
                        }
                    }
                    i2++;
                }
                List list = (List) xdf.l(obj, y & 1048575);
                if (!list.isEmpty()) {
                    kaf m = m(i4);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!m.a(list.get(i10))) {
                            break loop0;
                        }
                    }
                } else {
                    continue;
                }
                i2++;
            }
        }
    }

    @Override // kaf
    public final void b(Object obj) {
        int[] iArr;
        int i;
        int i2 = this.h;
        while (true) {
            iArr = this.g;
            i = this.i;
            if (i2 >= i) {
                break;
            }
            long y = y(iArr[i2]) & 1048575;
            Object l = xdf.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((n6f) l).a = false;
                xdf.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((a1f) obj).zzb.e = false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:81:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kaf
    public final void c(Object obj, byte[] bArr, int i, int i2, kod kodVar) {
        int i3;
        int i4;
        int i5;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        Object obj3;
        int i10;
        int i11;
        Object obj4;
        int i12;
        int i13;
        int i14;
        e8f e8fVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i15 = i2;
        kod kodVar2 = kodVar;
        if (!e8fVar.f) {
            j(obj5, bArr, i, i15, 0, kodVar);
            return;
        }
        int i16 = i;
        int i17 = -1;
        int i18 = 0;
        int i19 = 1048575;
        int i20 = 0;
        while (true) {
            Unsafe unsafe = o;
            if (i16 >= i15) {
                int i21 = i15;
                int i22 = i19;
                int i23 = i20;
                Object obj6 = obj5;
                if (i22 != 1048575) {
                    unsafe.putInt(obj6, i22, i23);
                }
                if (i16 != i21) {
                    throw new s2f("Failed to parse the message.");
                }
                return;
            }
            int i24 = i16 + 1;
            int i25 = bArr2[i16];
            if (i25 < 0) {
                i24 = fgf.d(i25, bArr2, i24, kodVar2);
                i25 = kodVar2.a;
            }
            int i26 = i24;
            int i27 = i25 >>> 3;
            int i28 = i25 & 7;
            int i29 = e8fVar.d;
            int i30 = e8fVar.c;
            if (i27 > i17) {
                i4 = (i27 < i30 || i27 > i29) ? -1 : e8fVar.s(i27, i18 / 3);
                i3 = 0;
            } else if (i27 < i30 || i27 > i29) {
                i3 = 0;
                i4 = -1;
            } else {
                i3 = 0;
                i4 = e8fVar.s(i27, 0);
            }
            int i31 = i4;
            if (i31 == -1) {
                i5 = i25;
                obj2 = obj5;
                i6 = i20;
                i7 = i26;
                i8 = i3;
            } else {
                int[] iArr = e8fVar.a;
                int i32 = iArr[i31 + 1];
                int i33 = (i32 & 267386880) >>> 20;
                int i34 = i25;
                long j = i32 & 1048575;
                if (i33 <= 17) {
                    int i35 = iArr[i31 + 2];
                    int i36 = 1 << (i35 >>> 20);
                    int i37 = i35 & 1048575;
                    if (i37 != i19) {
                        int i38 = 1048575;
                        i9 = 1;
                        if (i19 != 1048575) {
                            unsafe.putInt(obj5, i19, i20);
                            i38 = 1048575;
                        }
                        if (i37 != i38) {
                            i20 = unsafe.getInt(obj5, i37);
                        }
                        i19 = i37;
                    } else {
                        i9 = 1;
                    }
                    switch (i33) {
                        case 0:
                            i10 = i27;
                            if (i28 != i9) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                xdf.c.m(obj5, j, Double.longBitsToDouble(fgf.j(i26, bArr2)));
                                i20 |= i36;
                                obj5 = obj5;
                                i16 = i26 + 8;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 1:
                            i10 = i27;
                            if (i28 != 5) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                xdf.c.n(obj5, j, Float.intBitsToFloat(fgf.a(i26, bArr2)));
                                i16 = i26 + 4;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 2:
                        case 3:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i11 = fgf.i(bArr2, i26, kodVar2);
                                unsafe.putLong(obj5, j, kodVar2.b);
                                i20 |= i36;
                                i16 = i11;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 4:
                        case 11:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                int h = fgf.h(bArr2, i26, kodVar2);
                                unsafe.putInt(obj5, j, kodVar2.a);
                                i20 |= i36;
                                i16 = h;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 5:
                        case 14:
                            i10 = i27;
                            if (i28 != i9) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                unsafe.putLong(obj5, j, fgf.j(i26, bArr2));
                                i16 = i26 + 8;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 6:
                        case 13:
                            i10 = i27;
                            if (i28 != 5) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                unsafe.putInt(obj5, j, fgf.a(i26, bArr2));
                                i16 = i26 + 4;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 7:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = fgf.i(bArr2, i26, kodVar2);
                                xdf.c.o(obj5, j, kodVar2.b != 0 ? i9 : 0);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 8:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = (i32 & TLObject.FLAG_29) == 0 ? fgf.k(bArr2, i26, kodVar2) : fgf.l(bArr2, i26, kodVar2);
                                unsafe.putObject(obj5, j, kodVar2.c);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 9:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = fgf.g(e8fVar.m(i31), bArr2, i26, i15, kodVar2);
                                Object object = unsafe.getObject(obj5, j);
                                Object obj7 = kodVar2.c;
                                if (object == null) {
                                    unsafe.putObject(obj5, j, obj7);
                                } else {
                                    unsafe.putObject(obj5, j, t1f.b(object, obj7));
                                }
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 10:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = fgf.m(bArr2, i26, kodVar2);
                                unsafe.putObject(obj5, j, kodVar2.c);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 12:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = fgf.h(bArr2, i26, kodVar2);
                                unsafe.putInt(obj5, j, kodVar2.a);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 15:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = fgf.h(bArr2, i26, kodVar2);
                                unsafe.putInt(obj5, j, wgf.a(kodVar2.a));
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 16:
                            if (i28 != 0) {
                                i10 = i27;
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i11 = fgf.i(bArr2, i26, kodVar2);
                                long j2 = kodVar2.b;
                                i10 = i27;
                                unsafe.putLong(obj5, j, (j2 >>> i9) ^ (-(j2 & 1)));
                                i20 |= i36;
                                i16 = i11;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        default:
                            obj3 = obj5;
                            i10 = i27;
                            obj2 = obj3;
                            i6 = i20;
                            i7 = i26;
                            i8 = i31;
                            i27 = i10;
                            i5 = i34;
                            break;
                    }
                } else {
                    Object obj8 = obj5;
                    i10 = i27;
                    if (i33 != 27) {
                        i5 = i34;
                        if (i33 <= 49) {
                            i6 = i20;
                            i13 = i19;
                            i27 = i10;
                            i14 = e8fVar.i(obj, bArr, i26, i2, i5, i27, i28, i31, i32, i33, j, kodVar);
                            obj5 = obj;
                            i8 = i31;
                            if (i14 == i26) {
                                obj2 = obj5;
                                i7 = i14;
                            } else {
                                i15 = i2;
                                kodVar2 = kodVar;
                                i17 = i27;
                                i16 = i14;
                                i18 = i8;
                                i19 = i13;
                                i20 = i6;
                                bArr2 = bArr;
                            }
                        } else {
                            obj4 = obj;
                            i6 = i20;
                            i8 = i31;
                            i13 = i19;
                            i12 = i26;
                            i27 = i10;
                            if (i33 != 50) {
                                i14 = e8fVar.h(obj4, bArr, i12, i2, i5, i27, i28, i32, i33, j, i8, kodVar);
                                obj2 = obj4;
                                if (i14 == i12) {
                                    i7 = i14;
                                } else {
                                    e8fVar = this;
                                    kodVar2 = kodVar;
                                    i17 = i27;
                                    i16 = i14;
                                    obj5 = obj2;
                                    i18 = i8;
                                    i19 = i13;
                                    i20 = i6;
                                    bArr2 = bArr;
                                    i15 = i2;
                                }
                            } else if (i28 == 2) {
                                e8fVar.o(j, obj4, i8);
                                throw null;
                            }
                        }
                        i19 = i13;
                    } else if (i28 == 2) {
                        x2f x2fVar = (x2f) unsafe.getObject(obj8, j);
                        if (!x2fVar.zza()) {
                            int size = x2fVar.size();
                            x2fVar = x2fVar.zza(size == 0 ? 10 : size << 1);
                            unsafe.putObject(obj8, j, x2fVar);
                        }
                        i16 = fgf.e(e8fVar.m(i31), i34, bArr2, i26, i15, x2fVar, kodVar2);
                        obj5 = obj;
                        bArr2 = bArr;
                        i15 = i2;
                        kodVar2 = kodVar;
                        i18 = i31;
                        i17 = i10;
                    } else {
                        obj4 = obj;
                        i6 = i20;
                        i12 = i26;
                        i8 = i31;
                        i27 = i10;
                        i5 = i34;
                        i13 = i19;
                    }
                    obj2 = obj4;
                    i7 = i12;
                    i19 = i13;
                }
            }
            bArr2 = bArr;
            kodVar2 = kodVar;
            i16 = fgf.c(i5, bArr, i7, i2, B(obj2), kodVar);
            obj5 = obj2;
            i18 = i8;
            i20 = i6;
            e8fVar = this;
            i15 = i2;
            i17 = i27;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kaf
    public final void d(Object obj, uj9 uj9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        uj9Var.getClass();
        ywe yweVar = (ywe) uj9Var.b;
        boolean z = this.f;
        adf adfVar = this.l;
        v6f v6fVar = this.m;
        int[] iArr = this.a;
        int i5 = 1;
        int i6 = 1048575;
        if (z) {
            int length = iArr.length;
            for (int i7 = 0; i7 < length; i7 += 3) {
                int y = y(i7);
                int i8 = iArr[i7];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        if (r(i7, obj)) {
                            long doubleToRawLongBits = Double.doubleToRawLongBits(xdf.c.t(y & 1048575, obj));
                            yweVar.c(i8, 1);
                            yweVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(xdf.c.r(y & 1048575, obj));
                            yweVar.c(i8, 5);
                            yweVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = xdf.g(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = xdf.g(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = xdf.b(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = xdf.g(y & 1048575, obj);
                            yweVar.c(i8, 1);
                            yweVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = xdf.b(y & 1048575, obj);
                            yweVar.c(i8, 5);
                            yweVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = xdf.c.q(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, xdf.l(obj, y & 1048575), uj9Var);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            uj9Var.r(i8, xdf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            uj9Var.t(i8, (fwe) xdf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = xdf.b(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = xdf.b(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = xdf.b(y & 1048575, obj);
                            yweVar.c(i8, 5);
                            yweVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = xdf.g(y & 1048575, obj);
                            yweVar.c(i8, 1);
                            yweVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = xdf.b(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = xdf.g(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            uj9Var.u(i8, xdf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        taf.g(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 19:
                        taf.n(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 20:
                        taf.q(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 21:
                        taf.s(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 22:
                        taf.B(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 23:
                        taf.w(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 24:
                        taf.G(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 25:
                        taf.J(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 26:
                        taf.e(i8, (List) xdf.l(obj, y & 1048575), uj9Var);
                        break;
                    case 27:
                        taf.f(i8, (List) xdf.l(obj, y & 1048575), uj9Var, m(i7));
                        break;
                    case 28:
                        taf.l(i8, (List) xdf.l(obj, y & 1048575), uj9Var);
                        break;
                    case 29:
                        taf.E(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case ru7.S /* 30 */:
                        taf.I(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 31:
                        taf.H(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 32:
                        taf.y(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 33:
                        taf.F(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 34:
                        taf.u(i8, (List) xdf.l(obj, y & 1048575), uj9Var, false);
                        break;
                    case 35:
                        taf.g(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 36:
                        taf.n(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 37:
                        taf.q(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 38:
                        taf.s(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 39:
                        taf.B(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 40:
                        taf.w(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 41:
                        taf.G(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 42:
                        taf.J(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 43:
                        taf.E(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 44:
                        taf.I(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 45:
                        taf.H(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 46:
                        taf.y(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 47:
                        taf.F(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 48:
                        taf.u(i8, (List) xdf.l(obj, y & 1048575), uj9Var, true);
                        break;
                    case 49:
                        taf.m(i8, (List) xdf.l(obj, y & 1048575), uj9Var, m(i7));
                        break;
                    case 50:
                        if (xdf.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            v6fVar.getClass();
                            if (t == null) {
                                throw new NoSuchMethodError();
                            }
                            odc.d();
                            return;
                        }
                        break;
                    case ru7.n0 /* 51 */:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) xdf.l(obj, y & 1048575)).doubleValue());
                            yweVar.c(i8, 1);
                            yweVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case ru7.o0 /* 52 */:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) xdf.l(obj, y & 1048575)).floatValue());
                            yweVar.c(i8, 5);
                            yweVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case ru7.p0 /* 53 */:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case ru7.q0 /* 54 */:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case ru7.r0 /* 55 */:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            yweVar.c(i8, 1);
                            yweVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case ru7.t0 /* 57 */:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            yweVar.c(i8, 5);
                            yweVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case ru7.u0 /* 58 */:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) xdf.l(obj, y & 1048575)).booleanValue();
                            yweVar.c(i8, 0);
                            yweVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case ru7.v0 /* 59 */:
                        if (q(i8, i7, obj)) {
                            n(i8, xdf.l(obj, y & 1048575), uj9Var);
                            break;
                        } else {
                            break;
                        }
                    case ru7.w0 /* 60 */:
                        if (q(i8, i7, obj)) {
                            uj9Var.r(i8, xdf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case ru7.x0 /* 61 */:
                        if (q(i8, i7, obj)) {
                            uj9Var.t(i8, (fwe) xdf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case ru7.y0 /* 62 */:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case ru7.z0 /* 63 */:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            yweVar.c(i8, 5);
                            yweVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            yweVar.c(i8, 1);
                            yweVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case ru7.C0 /* 66 */:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case ru7.D0 /* 67 */:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            yweVar.c(i8, 0);
                            yweVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case ru7.E0 /* 68 */:
                        if (q(i8, i7, obj)) {
                            uj9Var.u(i8, xdf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            adfVar.getClass();
            ((a1f) obj).zzb.c(uj9Var);
            return;
        }
        int length2 = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i9 < length2) {
            int y2 = y(i9);
            int i12 = iArr[i9];
            int i13 = i6;
            int i14 = (y2 & 267386880) >>> 20;
            int i15 = i5;
            Unsafe unsafe = o;
            if (i14 <= 17) {
                int i16 = iArr[i9 + 2];
                i = length2;
                int i17 = i16 & i13;
                if (i17 != i11) {
                    i10 = unsafe.getInt(obj, i17);
                    i11 = i17;
                }
                i2 = i15 << (i16 >>> 20);
            } else {
                i = length2;
                i2 = 0;
            }
            int i18 = i2;
            adf adfVar2 = adfVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(xdf.c.t(j, obj));
                        i3 = 1;
                        yweVar.c(i12, 1);
                        yweVar.j(doubleToRawLongBits3);
                        i9 += 3;
                        adfVar = adfVar2;
                        i5 = i3;
                        i6 = i13;
                        length2 = i;
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(xdf.c.r(j, obj));
                        yweVar.c(i12, 5);
                        yweVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        yweVar.c(i12, 0);
                        yweVar.d(j2);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        yweVar.c(i12, 0);
                        yweVar.d(j3);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        yweVar.c(i12, 0);
                        yweVar.b(i19);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        yweVar.c(i12, 1);
                        yweVar.j(j4);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        yweVar.c(i12, 5);
                        yweVar.l(i20);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = xdf.c.q(j, obj);
                        yweVar.c(i12, 0);
                        yweVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), uj9Var);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 9:
                    if ((i10 & i18) != 0) {
                        uj9Var.r(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 10:
                    if ((i10 & i18) != 0) {
                        uj9Var.t(i12, (fwe) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        yweVar.c(i12, 0);
                        yweVar.g(i21);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        yweVar.c(i12, 0);
                        yweVar.b(i22);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        yweVar.c(i12, 5);
                        yweVar.l(i23);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        yweVar.c(i12, 1);
                        yweVar.j(j5);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        yweVar.c(i12, 0);
                        yweVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        yweVar.c(i12, 0);
                        yweVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 17:
                    if ((i10 & i18) != 0) {
                        uj9Var.u(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 18:
                    taf.g(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 19:
                    taf.n(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 20:
                    taf.q(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 21:
                    taf.s(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 22:
                    taf.B(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 23:
                    taf.w(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 24:
                    taf.G(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 25:
                    taf.J(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 26:
                    taf.e(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 27:
                    taf.f(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, m(i9));
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 28:
                    taf.l(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 29:
                    taf.E(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.S /* 30 */:
                    taf.I(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 31:
                    taf.H(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 32:
                    taf.y(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 33:
                    taf.F(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 34:
                    taf.u(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, false);
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 35:
                    boolean z8 = i15;
                    taf.g(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z8);
                    i4 = z8;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 36:
                    boolean z9 = i15;
                    taf.n(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z9);
                    i4 = z9;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 37:
                    boolean z10 = i15;
                    taf.q(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z10);
                    i4 = z10;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 38:
                    boolean z11 = i15;
                    taf.s(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z11);
                    i4 = z11;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 39:
                    boolean z12 = i15;
                    taf.B(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z12);
                    i4 = z12;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 40:
                    boolean z13 = i15;
                    taf.w(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z13);
                    i4 = z13;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 41:
                    boolean z14 = i15;
                    taf.G(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z14);
                    i4 = z14;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 42:
                    boolean z15 = i15;
                    taf.J(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z15);
                    i4 = z15;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 43:
                    boolean z16 = i15;
                    taf.E(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z16);
                    i4 = z16;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 44:
                    boolean z17 = i15;
                    taf.I(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z17);
                    i4 = z17;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 45:
                    boolean z18 = i15;
                    taf.H(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z18);
                    i4 = z18;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 46:
                    boolean z19 = i15;
                    taf.y(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z19);
                    i4 = z19;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 47:
                    boolean z20 = i15;
                    taf.F(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, z20);
                    i4 = z20;
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 48:
                    i4 = 1;
                    taf.u(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, true);
                    i3 = i4;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 49:
                    taf.m(iArr[i9], (List) unsafe.getObject(obj, j), uj9Var, m(i9));
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        v6fVar.getClass();
                        if (t2 == null) {
                            throw new NoSuchMethodError();
                        }
                        odc.d();
                        return;
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.n0 /* 51 */:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) xdf.l(obj, j)).doubleValue());
                        yweVar.c(i12, 1);
                        yweVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.o0 /* 52 */:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) xdf.l(obj, j)).floatValue());
                        yweVar.c(i12, 5);
                        yweVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.p0 /* 53 */:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        yweVar.c(i12, 0);
                        yweVar.d(A6);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.q0 /* 54 */:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        yweVar.c(i12, 0);
                        yweVar.d(A7);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.r0 /* 55 */:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        yweVar.c(i12, 0);
                        yweVar.b(z21);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        yweVar.c(i12, 1);
                        yweVar.j(A8);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.t0 /* 57 */:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        yweVar.c(i12, 5);
                        yweVar.l(z22);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.u0 /* 58 */:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) xdf.l(obj, j)).booleanValue();
                        yweVar.c(i12, 0);
                        yweVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.v0 /* 59 */:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), uj9Var);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.w0 /* 60 */:
                    if (q(i12, i9, obj)) {
                        uj9Var.r(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.x0 /* 61 */:
                    if (q(i12, i9, obj)) {
                        uj9Var.t(i12, (fwe) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.y0 /* 62 */:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        yweVar.c(i12, 0);
                        yweVar.g(z23);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.z0 /* 63 */:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        yweVar.c(i12, 0);
                        yweVar.b(z24);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        yweVar.c(i12, 5);
                        yweVar.l(z25);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        yweVar.c(i12, i15);
                        yweVar.j(A9);
                    }
                    i3 = 1;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.C0 /* 66 */:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        yweVar.c(i12, 0);
                        yweVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.D0 /* 67 */:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        yweVar.c(i12, 0);
                        yweVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case ru7.E0 /* 68 */:
                    if (q(i12, i9, obj)) {
                        uj9Var.u(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                default:
                    i3 = i15;
                    i9 += 3;
                    adfVar = adfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
            }
        }
        adfVar.getClass();
        ((a1f) obj).zzb.c(uj9Var);
    }

    @Override // kaf
    public final void e(a1f a1fVar, a1f a1fVar2) {
        a1f a1fVar3;
        a1fVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                taf.h(this.l, a1fVar, a1fVar2);
                return;
            }
            int y = y(i);
            long j = y & 1048575;
            int i2 = iArr[i];
            switch ((y & 267386880) >>> 20) {
                case 0:
                    a1fVar3 = a1fVar;
                    if (!r(i, a1fVar2)) {
                        break;
                    } else {
                        iic iicVar = xdf.c;
                        iicVar.m(a1fVar3, j, iicVar.t(j, a1fVar2));
                        u(a1fVar3, i);
                        continue;
                    }
                case 1:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        iic iicVar2 = xdf.c;
                        iicVar2.n(a1fVar3, j, iicVar2.r(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c.a.putLong(a1fVar3, j, xdf.g(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c.a.putLong(a1fVar3, j, xdf.g(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c(j, a1fVar3, xdf.b(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c.a.putLong(a1fVar3, j, xdf.g(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c(j, a1fVar3, xdf.b(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        iic iicVar3 = xdf.c;
                        iicVar3.o(a1fVar3, j, iicVar3.q(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.d(j, a1fVar3, xdf.l(a1fVar2, j));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    a1fVar3 = a1fVar;
                    p(a1fVar3, a1fVar2, i);
                    continue;
                case 10:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.d(j, a1fVar3, xdf.l(a1fVar2, j));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c(j, a1fVar3, xdf.b(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c(j, a1fVar3, xdf.b(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c(j, a1fVar3, xdf.b(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c.a.putLong(a1fVar3, j, xdf.g(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    a1fVar3 = a1fVar;
                    if (r(i, a1fVar2)) {
                        xdf.c(j, a1fVar3, xdf.b(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (r(i, a1fVar2)) {
                        a1fVar3 = a1fVar;
                        xdf.c.a.putLong(a1fVar3, j, xdf.g(j, a1fVar2));
                        u(a1fVar3, i);
                        break;
                    }
                    break;
                case 17:
                    p(a1fVar, a1fVar2, i);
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
                case ru7.S /* 30 */:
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
                    this.k.a(a1fVar, a1fVar2, j);
                    break;
                case 50:
                    Class cls = taf.a;
                    Object l = xdf.l(a1fVar, j);
                    Object l2 = xdf.l(a1fVar2, j);
                    this.m.getClass();
                    xdf.d(j, a1fVar, v6f.a(l, l2));
                    break;
                case ru7.n0 /* 51 */:
                case ru7.o0 /* 52 */:
                case ru7.p0 /* 53 */:
                case ru7.q0 /* 54 */:
                case ru7.r0 /* 55 */:
                case 56:
                case ru7.t0 /* 57 */:
                case ru7.u0 /* 58 */:
                case ru7.v0 /* 59 */:
                    if (q(i2, i, a1fVar2)) {
                        xdf.d(j, a1fVar, xdf.l(a1fVar2, j));
                        xdf.c(iArr[i + 2] & 1048575, a1fVar, i2);
                        break;
                    }
                    break;
                case ru7.w0 /* 60 */:
                    v(a1fVar, a1fVar2, i);
                    break;
                case ru7.x0 /* 61 */:
                case ru7.y0 /* 62 */:
                case ru7.z0 /* 63 */:
                case 64:
                case 65:
                case ru7.C0 /* 66 */:
                case ru7.D0 /* 67 */:
                    if (q(i2, i, a1fVar2)) {
                        xdf.d(j, a1fVar, xdf.l(a1fVar2, j));
                        xdf.c(iArr[i + 2] & 1048575, a1fVar, i2);
                        break;
                    }
                    break;
                case ru7.E0 /* 68 */:
                    v(a1fVar, a1fVar2, i);
                    break;
            }
            a1fVar3 = a1fVar;
            i += 3;
            a1fVar = a1fVar3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (taf.i(xdf.l(r12, r7), xdf.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (xdf.g(r7, r12) == xdf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (xdf.b(r7, r12) == xdf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (xdf.g(r7, r12) == xdf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (xdf.b(r7, r12) == xdf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (xdf.b(r7, r12) == xdf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        if (xdf.b(r7, r12) == xdf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
    
        if (taf.i(xdf.l(r12, r7), xdf.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        if (taf.i(xdf.l(r12, r7), xdf.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        if (taf.i(xdf.l(r12, r7), xdf.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0130, code lost:
    
        if (r5.q(r7, r12) != r5.q(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0142, code lost:
    
        if (xdf.b(r7, r12) == xdf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0156, code lost:
    
        if (xdf.g(r7, r12) == xdf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0168, code lost:
    
        if (xdf.b(r7, r12) == xdf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017b, code lost:
    
        if (xdf.g(r7, r12) == xdf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018e, code lost:
    
        if (xdf.g(r7, r12) == xdf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a9, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.r(r7, r12)) != java.lang.Float.floatToIntBits(r5.r(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c6, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.t(r7, r12)) != java.lang.Double.doubleToLongBits(r5.t(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (taf.i(xdf.l(r12, r7), xdf.l(r13, r7)) != false) goto L105;
     */
    @Override // kaf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(a1f a1fVar, a1f a1fVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int y = y(i);
                long j = y & 1048575;
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        if (x(a1fVar, a1fVar2, i)) {
                            iic iicVar = xdf.c;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (x(a1fVar, a1fVar2, i)) {
                            iic iicVar2 = xdf.c;
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (x(a1fVar, a1fVar2, i)) {
                            iic iicVar3 = xdf.c;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (x(a1fVar, a1fVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (x(a1fVar, a1fVar2, i)) {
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
                    case ru7.S /* 30 */:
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
                        z = taf.i(xdf.l(a1fVar, j), xdf.l(a1fVar2, j));
                        break;
                    case 50:
                        z = taf.i(xdf.l(a1fVar, j), xdf.l(a1fVar2, j));
                        break;
                    case ru7.n0 /* 51 */:
                    case ru7.o0 /* 52 */:
                    case ru7.p0 /* 53 */:
                    case ru7.q0 /* 54 */:
                    case ru7.r0 /* 55 */:
                    case 56:
                    case ru7.t0 /* 57 */:
                    case ru7.u0 /* 58 */:
                    case ru7.v0 /* 59 */:
                    case ru7.w0 /* 60 */:
                    case ru7.x0 /* 61 */:
                    case ru7.y0 /* 62 */:
                    case ru7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case ru7.C0 /* 66 */:
                    case ru7.D0 /* 67 */:
                    case ru7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (xdf.b(j2, a1fVar) == xdf.b(j2, a1fVar2)) {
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
                if (a1fVar.zzb.equals(a1fVar2.zzb)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ee, code lost:
    
        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d6, code lost:
    
        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f1, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01f0, code lost:
    
        r8 = 1231;
     */
    @Override // kaf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(a1f a1fVar) {
        int i;
        int a;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int y = y(i4);
            int i5 = iArr[i4];
            long j = 1048575 & y;
            int i6 = 1237;
            int i7 = 37;
            switch ((y & 267386880) >>> 20) {
                case 0:
                    i = i3 * 53;
                    a = t1f.a(Double.doubleToLongBits(xdf.c.t(j, a1fVar)));
                    i3 = a + i;
                    break;
                case 1:
                    i = i3 * 53;
                    a = Float.floatToIntBits(xdf.c.r(j, a1fVar));
                    i3 = a + i;
                    break;
                case 2:
                    i = i3 * 53;
                    a = t1f.a(xdf.g(j, a1fVar));
                    i3 = a + i;
                    break;
                case 3:
                    i = i3 * 53;
                    a = t1f.a(xdf.g(j, a1fVar));
                    i3 = a + i;
                    break;
                case 4:
                    i = i3 * 53;
                    a = xdf.b(j, a1fVar);
                    i3 = a + i;
                    break;
                case 5:
                    i = i3 * 53;
                    a = t1f.a(xdf.g(j, a1fVar));
                    i3 = a + i;
                    break;
                case 6:
                    i = i3 * 53;
                    a = xdf.b(j, a1fVar);
                    i3 = a + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean q = xdf.c.q(j, a1fVar);
                    Charset charset = t1f.a;
                    break;
                case 8:
                    i = i3 * 53;
                    a = ((String) xdf.l(a1fVar, j)).hashCode();
                    i3 = a + i;
                    break;
                case 9:
                    Object l = xdf.l(a1fVar, j);
                    if (l != null) {
                        i7 = l.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    a = xdf.l(a1fVar, j).hashCode();
                    i3 = a + i;
                    break;
                case 11:
                    i = i3 * 53;
                    a = xdf.b(j, a1fVar);
                    i3 = a + i;
                    break;
                case 12:
                    i = i3 * 53;
                    a = xdf.b(j, a1fVar);
                    i3 = a + i;
                    break;
                case 13:
                    i = i3 * 53;
                    a = xdf.b(j, a1fVar);
                    i3 = a + i;
                    break;
                case 14:
                    i = i3 * 53;
                    a = t1f.a(xdf.g(j, a1fVar));
                    i3 = a + i;
                    break;
                case 15:
                    i = i3 * 53;
                    a = xdf.b(j, a1fVar);
                    i3 = a + i;
                    break;
                case 16:
                    i = i3 * 53;
                    a = t1f.a(xdf.g(j, a1fVar));
                    i3 = a + i;
                    break;
                case 17:
                    Object l2 = xdf.l(a1fVar, j);
                    if (l2 != null) {
                        i7 = l2.hashCode();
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
                case ru7.S /* 30 */:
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
                    a = xdf.l(a1fVar, j).hashCode();
                    i3 = a + i;
                    break;
                case 50:
                    i = i3 * 53;
                    a = xdf.l(a1fVar, j).hashCode();
                    i3 = a + i;
                    break;
                case ru7.n0 /* 51 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = t1f.a(Double.doubleToLongBits(((Double) xdf.l(a1fVar, j)).doubleValue()));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.o0 /* 52 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = Float.floatToIntBits(((Float) xdf.l(a1fVar, j)).floatValue());
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.p0 /* 53 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = t1f.a(A(j, a1fVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.q0 /* 54 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = t1f.a(A(j, a1fVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.r0 /* 55 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = z(j, a1fVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = t1f.a(A(j, a1fVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.t0 /* 57 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = z(j, a1fVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.u0 /* 58 */:
                    if (q(i5, i4, a1fVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) xdf.l(a1fVar, j)).booleanValue();
                        Charset charset2 = t1f.a;
                        break;
                    } else {
                        break;
                    }
                case ru7.v0 /* 59 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = ((String) xdf.l(a1fVar, j)).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.w0 /* 60 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = xdf.l(a1fVar, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.x0 /* 61 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = xdf.l(a1fVar, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.y0 /* 62 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = z(j, a1fVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.z0 /* 63 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = z(j, a1fVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = z(j, a1fVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = t1f.a(A(j, a1fVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.C0 /* 66 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = z(j, a1fVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.D0 /* 67 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = t1f.a(A(j, a1fVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case ru7.E0 /* 68 */:
                    if (q(i5, i4, a1fVar)) {
                        i = i3 * 53;
                        a = xdf.l(a1fVar, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return a1fVar.zzb.hashCode() + (i3 * 53);
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, kod kodVar) {
        int i9;
        int i10;
        int i11;
        Object object;
        long j2 = this.a[i8 + 2] & 1048575;
        Unsafe unsafe = o;
        switch (i7) {
            case ru7.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(fgf.j(i9, bArr))));
                i11 = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(fgf.a(i10, bArr))));
                i11 = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.p0 /* 53 */:
            case ru7.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = fgf.i(bArr, i, kodVar);
                unsafe.putObject(obj, j, Long.valueOf(kodVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.r0 /* 55 */:
            case ru7.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = fgf.h(bArr, i, kodVar);
                unsafe.putObject(obj, j, Integer.valueOf(kodVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j, Long.valueOf(fgf.j(i9, bArr)));
                i11 = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j, Integer.valueOf(fgf.a(i10, bArr)));
                i11 = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = fgf.i(bArr, i, kodVar);
                unsafe.putObject(obj, j, Boolean.valueOf(kodVar.b != 0));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                int h = fgf.h(bArr, i, kodVar);
                int i12 = kodVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & TLObject.FLAG_29) != 0) {
                        if (!fef.a.c(h, h + i12, bArr)) {
                            throw s2f.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, t1f.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case ru7.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                int g = fgf.g(m(i8), bArr, i, i2, kodVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                Object obj2 = kodVar.c;
                if (object == null) {
                    unsafe.putObject(obj, j, obj2);
                } else {
                    unsafe.putObject(obj, j, t1f.b(object, obj2));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case ru7.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                i11 = fgf.m(bArr, i, kodVar);
                unsafe.putObject(obj, j, kodVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int h2 = fgf.h(bArr, i, kodVar);
                int i13 = kodVar.a;
                qge w = w(i8);
                if (w != null && !w.a(i13)) {
                    B(obj).a(i3, Long.valueOf(i13));
                    return h2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i13));
                i11 = h2;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = fgf.h(bArr, i, kodVar);
                unsafe.putObject(obj, j, Integer.valueOf(wgf.a(kodVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = fgf.i(bArr, i, kodVar);
                long j3 = kodVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case ru7.E0 /* 68 */:
                if (i5 == 3) {
                    i11 = fgf.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, kodVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj3 = kodVar.c;
                    if (object == null) {
                        unsafe.putObject(obj, j, obj3);
                    } else {
                        unsafe.putObject(obj, j, t1f.b(object, obj3));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
            default:
                return i;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, kod kodVar) {
        int b;
        Unsafe unsafe = o;
        x2f x2fVar = (x2f) unsafe.getObject(obj, j2);
        if (!x2fVar.zza()) {
            int size = x2fVar.size();
            x2fVar = x2fVar.zza(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, x2fVar);
        }
        x2f x2fVar2 = x2fVar;
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                    if (i5 == 1) {
                        fgf.j(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h = fgf.h(bArr, i, kodVar);
                int i8 = kodVar.a + h;
                if (h < i8) {
                    fgf.j(h, bArr);
                    throw null;
                }
                if (h == i8) {
                    return h;
                }
                throw s2f.a();
            case 19:
            case 36:
                if (i5 != 2) {
                    if (i5 == 5) {
                        fgf.a(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h2 = fgf.h(bArr, i, kodVar);
                int i9 = kodVar.a + h2;
                if (h2 < i9) {
                    fgf.a(h2, bArr);
                    throw null;
                }
                if (h2 == i9) {
                    return h2;
                }
                throw s2f.a();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                    if (i5 == 0) {
                        fgf.i(bArr, i, kodVar);
                        throw null;
                    }
                    return i;
                }
                int h3 = fgf.h(bArr, i, kodVar);
                int i10 = kodVar.a + h3;
                if (h3 < i10) {
                    fgf.i(bArr, h3, kodVar);
                    throw null;
                }
                if (h3 == i10) {
                    return h3;
                }
                throw s2f.a();
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                    if (i5 == 0) {
                        return fgf.b(i3, bArr, i, i2, x2fVar2, kodVar);
                    }
                    return i;
                }
                j1f j1fVar = (j1f) x2fVar2;
                int h4 = fgf.h(bArr, i, kodVar);
                int i11 = kodVar.a + h4;
                while (h4 < i11) {
                    h4 = fgf.h(bArr, h4, kodVar);
                    j1fVar.i(kodVar.a);
                }
                if (h4 == i11) {
                    return h4;
                }
                throw s2f.a();
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                    if (i5 == 1) {
                        fgf.j(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h5 = fgf.h(bArr, i, kodVar);
                int i12 = kodVar.a + h5;
                if (h5 < i12) {
                    fgf.j(h5, bArr);
                    throw null;
                }
                if (h5 == i12) {
                    return h5;
                }
                throw s2f.a();
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    j1f j1fVar2 = (j1f) x2fVar2;
                    int h6 = fgf.h(bArr, i, kodVar);
                    int i13 = kodVar.a + h6;
                    while (h6 < i13) {
                        j1fVar2.i(fgf.a(h6, bArr));
                        h6 += 4;
                    }
                    if (h6 == i13) {
                        return h6;
                    }
                    throw s2f.a();
                }
                if (i5 == 5) {
                    j1f j1fVar3 = (j1f) x2fVar2;
                    j1fVar3.i(fgf.a(i, bArr));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int h7 = fgf.h(bArr, i14, kodVar);
                        if (i3 != kodVar.a) {
                            return i14;
                        }
                        j1fVar3.i(fgf.a(h7, bArr));
                        i14 = h7 + 4;
                    }
                    return i14;
                }
                return i;
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 == 0) {
                        fgf.i(bArr, i, kodVar);
                        throw null;
                    }
                    return i;
                }
                int h8 = fgf.h(bArr, i, kodVar);
                int i15 = kodVar.a + h8;
                if (h8 < i15) {
                    fgf.i(bArr, h8, kodVar);
                    throw null;
                }
                if (h8 == i15) {
                    return h8;
                }
                throw s2f.a();
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int h9 = fgf.h(bArr, i, kodVar);
                        int i16 = kodVar.a;
                        if (i16 < 0) {
                            throw s2f.b();
                        }
                        if (i16 == 0) {
                            x2fVar2.add("");
                        } else {
                            x2fVar2.add(new String(bArr, h9, i16, t1f.a));
                            h9 += i16;
                        }
                        while (h9 < i2) {
                            int h10 = fgf.h(bArr, h9, kodVar);
                            if (i3 != kodVar.a) {
                                return h9;
                            }
                            h9 = fgf.h(bArr, h10, kodVar);
                            int i17 = kodVar.a;
                            if (i17 < 0) {
                                throw s2f.b();
                            }
                            if (i17 == 0) {
                                x2fVar2.add("");
                            } else {
                                x2fVar2.add(new String(bArr, h9, i17, t1f.a));
                                h9 += i17;
                            }
                        }
                        return h9;
                    }
                    int h11 = fgf.h(bArr, i, kodVar);
                    int i18 = kodVar.a;
                    if (i18 < 0) {
                        throw s2f.b();
                    }
                    if (i18 == 0) {
                        x2fVar2.add("");
                    } else {
                        int i19 = h11 + i18;
                        if (!fef.a.c(h11, i19, bArr)) {
                            throw s2f.c();
                        }
                        x2fVar2.add(new String(bArr, h11, i18, t1f.a));
                        h11 = i19;
                    }
                    while (h11 < i2) {
                        int h12 = fgf.h(bArr, h11, kodVar);
                        if (i3 != kodVar.a) {
                            return h11;
                        }
                        h11 = fgf.h(bArr, h12, kodVar);
                        int i20 = kodVar.a;
                        if (i20 < 0) {
                            throw s2f.b();
                        }
                        if (i20 == 0) {
                            x2fVar2.add("");
                        } else {
                            int i21 = h11 + i20;
                            if (!fef.a.c(h11, i21, bArr)) {
                                throw s2f.c();
                            }
                            x2fVar2.add(new String(bArr, h11, i20, t1f.a));
                            h11 = i21;
                        }
                    }
                    return h11;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return fgf.e(m(i6), i3, bArr, i, i2, x2fVar2, kodVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int h13 = fgf.h(bArr, i, kodVar);
                    int i22 = kodVar.a;
                    if (i22 < 0) {
                        throw s2f.b();
                    }
                    if (i22 > bArr.length - h13) {
                        throw s2f.a();
                    }
                    if (i22 == 0) {
                        x2fVar2.add(fwe.c);
                    } else {
                        x2fVar2.add(fwe.j(h13, i22, bArr));
                        h13 += i22;
                    }
                    while (h13 < i2) {
                        int h14 = fgf.h(bArr, h13, kodVar);
                        if (i3 != kodVar.a) {
                            return h13;
                        }
                        h13 = fgf.h(bArr, h14, kodVar);
                        int i23 = kodVar.a;
                        if (i23 < 0) {
                            throw s2f.b();
                        }
                        if (i23 > bArr.length - h13) {
                            throw s2f.a();
                        }
                        if (i23 == 0) {
                            x2fVar2.add(fwe.c);
                        } else {
                            x2fVar2.add(fwe.j(h13, i23, bArr));
                            h13 += i23;
                        }
                    }
                    return h13;
                }
                return i;
            case ru7.S /* 30 */:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        b = fgf.b(i3, bArr, i, i2, x2fVar2, kodVar);
                    }
                    return i;
                }
                j1f j1fVar4 = (j1f) x2fVar2;
                b = fgf.h(bArr, i, kodVar);
                int i24 = kodVar.a + b;
                while (b < i24) {
                    b = fgf.h(bArr, b, kodVar);
                    j1fVar4.i(kodVar.a);
                }
                if (b != i24) {
                    throw s2f.a();
                }
                a1f a1fVar = (a1f) obj;
                edf edfVar = a1fVar.zzb;
                edf edfVar2 = edfVar != edf.f ? edfVar : null;
                qge w = w(i6);
                Class cls = taf.a;
                if (w != null) {
                    boolean z = x2fVar2 instanceof RandomAccess;
                    adf adfVar = this.l;
                    if (z) {
                        int size2 = x2fVar2.size();
                        int i25 = 0;
                        for (int i26 = 0; i26 < size2; i26++) {
                            Integer num = (Integer) x2fVar2.get(i26);
                            int intValue = num.intValue();
                            if (w.a(intValue)) {
                                if (i26 != i25) {
                                    x2fVar2.set(i25, num);
                                }
                                i25++;
                            } else {
                                if (edfVar2 == null) {
                                    adfVar.getClass();
                                    edfVar2 = edf.b();
                                }
                                adfVar.getClass();
                                edfVar2.a(i4 << 3, Long.valueOf(intValue));
                            }
                        }
                        if (i25 != size2) {
                            x2fVar2.subList(i25, size2).clear();
                        }
                    } else {
                        Iterator it = x2fVar2.iterator();
                        while (it.hasNext()) {
                            int intValue2 = ((Integer) it.next()).intValue();
                            if (!w.a(intValue2)) {
                                if (edfVar2 == null) {
                                    adfVar.getClass();
                                    edfVar2 = edf.b();
                                }
                                adfVar.getClass();
                                edfVar2.a(i4 << 3, Long.valueOf(intValue2));
                                it.remove();
                            }
                        }
                    }
                }
                if (edfVar2 != null) {
                    a1fVar.zzb = edfVar2;
                }
                return b;
            case 33:
            case 47:
                if (i5 == 2) {
                    j1f j1fVar5 = (j1f) x2fVar2;
                    int h15 = fgf.h(bArr, i, kodVar);
                    int i27 = kodVar.a + h15;
                    while (h15 < i27) {
                        h15 = fgf.h(bArr, h15, kodVar);
                        j1fVar5.i(wgf.a(kodVar.a));
                    }
                    if (h15 == i27) {
                        return h15;
                    }
                    throw s2f.a();
                }
                if (i5 == 0) {
                    j1f j1fVar6 = (j1f) x2fVar2;
                    int h16 = fgf.h(bArr, i, kodVar);
                    j1fVar6.i(wgf.a(kodVar.a));
                    while (h16 < i2) {
                        int h17 = fgf.h(bArr, h16, kodVar);
                        if (i3 != kodVar.a) {
                            return h16;
                        }
                        h16 = fgf.h(bArr, h17, kodVar);
                        j1fVar6.i(wgf.a(kodVar.a));
                    }
                    return h16;
                }
                return i;
            case 34:
            case 48:
                if (i5 != 2) {
                    if (i5 == 0) {
                        fgf.i(bArr, i, kodVar);
                        throw null;
                    }
                    return i;
                }
                int h18 = fgf.h(bArr, i, kodVar);
                int i28 = kodVar.a + h18;
                if (h18 < i28) {
                    fgf.i(bArr, h18, kodVar);
                    throw null;
                }
                if (h18 == i28) {
                    return h18;
                }
                throw s2f.a();
            case 49:
                if (i5 == 3) {
                    kaf m = m(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int f = fgf.f(m, bArr, i, i2, i29, kodVar);
                    int i30 = i2;
                    int i31 = i29;
                    kod kodVar2 = kodVar;
                    x2fVar2.add(kodVar2.c);
                    while (f < i30) {
                        int h19 = fgf.h(bArr, f, kodVar2);
                        if (i3 != kodVar2.a) {
                            return f;
                        }
                        int i32 = i31;
                        int i33 = i30;
                        kod kodVar3 = kodVar2;
                        f = fgf.f(m, bArr, h19, i33, i32, kodVar3);
                        x2fVar2.add(kodVar3.c);
                        i31 = i32;
                        i30 = i33;
                        kodVar2 = kodVar3;
                    }
                    return f;
                }
                return i;
            default:
                return i;
        }
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, kod kodVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        e8f e8fVar;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr2;
        int i12;
        int i13;
        Unsafe unsafe2;
        byte[] bArr2;
        kod kodVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        e8f e8fVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        kod kodVar3 = kodVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = e8fVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = fgf.d(i28, bArr4, i27, kodVar3);
                    i28 = kodVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = e8fVar2.d;
                int i34 = e8fVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : e8fVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = e8fVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    e8fVar = e8fVar2;
                    obj2 = obj4;
                    i10 = i29;
                    i11 = i5;
                } else {
                    int i35 = iArr3[i7 + 1];
                    int i36 = (i35 & 267386880) >>> 20;
                    long j = i35 & 1048575;
                    if (i36 <= 17) {
                        int i37 = iArr3[i7 + 2];
                        int i38 = 1 << (i37 >>> 20);
                        int i39 = i37 & 1048575;
                        if (i39 != i25) {
                            iArr2 = iArr3;
                            if (i25 != 1048575) {
                                unsafe3.putInt(obj4, i25, i26);
                            }
                            i13 = i39;
                            i12 = unsafe3.getInt(obj4, i39);
                        } else {
                            iArr2 = iArr3;
                            i12 = i26;
                            i13 = i25;
                        }
                        switch (i36) {
                            case 0:
                                bArr2 = bArr;
                                i8 = i30;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 1) {
                                    int i40 = i14;
                                    obj2 = obj4;
                                    i10 = i40;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    xdf.c.m(obj4, j, Double.longBitsToDouble(fgf.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i41 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i41;
                                    i20 = i2;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 1:
                                bArr2 = bArr;
                                i8 = i30;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 5) {
                                    int i402 = i14;
                                    obj2 = obj4;
                                    i10 = i402;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    xdf.c.n(obj4, j, Float.intBitsToFloat(fgf.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i412 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i412;
                                    i20 = i2;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 2:
                            case 3:
                                i8 = i30;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 0) {
                                    int i4022 = i14;
                                    obj2 = obj4;
                                    i10 = i4022;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int i42 = fgf.i(bArr, i14, kodVar2);
                                    unsafe2.putLong(obj4, j, kodVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 4:
                            case 11:
                                i8 = i30;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 0) {
                                    int i40222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int h2 = fgf.h(bArr, i14, kodVar2);
                                    unsafe2.putInt(obj4, j, kodVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i8 = i30;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 1) {
                                    int i402222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    unsafe2.putLong(obj4, j, fgf.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4122 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4122;
                                    i20 = i2;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i8 = i30;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 5) {
                                    int i4022222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    unsafe2.putInt(obj4, j, fgf.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i41222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i41222;
                                    i20 = i2;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 7:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i40222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = fgf.i(bArr2, i15, kodVar2);
                                    xdf.c.o(obj4, j, kodVar2.b != 0);
                                    int i412222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i412222;
                                    i20 = i2;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 8:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i402222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = (i35 & TLObject.FLAG_29) == 0 ? fgf.k(bArr2, i15, kodVar2) : fgf.l(bArr2, i15, kodVar2);
                                    unsafe2.putObject(obj4, j, kodVar2.c);
                                    int i4122222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4122222;
                                    i20 = i2;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 9:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i4022222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = fgf.g(e8fVar2.m(i11), bArr3, i15, i16, kodVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, kodVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, t1f.b(unsafe2.getObject(obj4, j), kodVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 10:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i40222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = fgf.m(bArr3, i15, kodVar2);
                                    unsafe2.putObject(obj4, j, kodVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 12:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i402222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = fgf.h(bArr3, i15, kodVar2);
                                    int i46 = kodVar2.a;
                                    qge w = e8fVar2.w(i11);
                                    if (w == null || w.a(i46)) {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        kodVar3 = kodVar2;
                                        i23 = i11;
                                        i24 = i8;
                                        i22 = i31;
                                    } else {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        kodVar3 = kodVar2;
                                    }
                                }
                                break;
                            case 15:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                kodVar2 = kodVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i4022222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222222222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = fgf.h(bArr3, i15, kodVar2);
                                    unsafe2.putInt(obj4, j, wgf.a(kodVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 16:
                                i8 = i30;
                                i15 = i29;
                                if (i32 != 0) {
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i15;
                                    int i40222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222222222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int i47 = fgf.i(bArr, i15, kodVar);
                                    int i48 = i7;
                                    long j2 = kodVar.b;
                                    kodVar2 = kodVar;
                                    obj4 = obj;
                                    i11 = i48;
                                    i16 = i2;
                                    unsafe3.putLong(obj4, j, (j2 >>> 1) ^ (-(j2 & 1)));
                                    int i49 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i49;
                                    i21 = i47;
                                    i20 = i16;
                                    kodVar3 = kodVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 17:
                                if (i32 != 3) {
                                    i8 = i30;
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i29;
                                    int i402222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222222222;
                                    e8fVar = e8fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = fgf.f(e8fVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, kodVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, kodVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, t1f.b(unsafe3.getObject(obj4, j), kodVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    kodVar3 = kodVar;
                                    bArr4 = bArr;
                                    i25 = i13;
                                    i24 = i30;
                                    i22 = i31;
                                    i26 = i50;
                                    i20 = i2;
                                }
                            default:
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i8 = i30;
                                i14 = i29;
                                int i4022222222222222 = i14;
                                obj2 = obj4;
                                i10 = i4022222222222222;
                                e8fVar = e8fVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        kod kodVar4 = kodVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                x2f x2fVar = (x2f) unsafe3.getObject(obj4, j);
                                if (!x2fVar.zza()) {
                                    int size = x2fVar.size();
                                    x2fVar = x2fVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, x2fVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                kodVar3 = kodVar;
                                i21 = fgf.e(e8fVar2.m(i11), i8, bArr, i29, i2, x2fVar, kodVar4);
                                i23 = i11;
                                i24 = i8;
                                i22 = i31;
                                bArr4 = bArr;
                            } else {
                                obj3 = obj;
                                unsafe = unsafe3;
                                i17 = i29;
                                i18 = i26;
                                iArr = iArr3;
                                i19 = i31;
                                i4 = i25;
                                i5 = 0;
                                e8fVar = e8fVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            }
                        } else if (i36 <= 49) {
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i5 = 0;
                            h = e8fVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, kodVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                e8fVar = e8fVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                kodVar3 = kodVar;
                                i21 = h;
                                i23 = i11;
                                i24 = i8;
                                i25 = i4;
                                i26 = i18;
                            }
                        } else {
                            obj3 = obj;
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i17 = i29;
                            i19 = i31;
                            i5 = 0;
                            if (i36 == 50) {
                                if (i32 == 2) {
                                    e8fVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                e8fVar = e8fVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = e8fVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, kodVar);
                                e8fVar = e8fVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    kodVar3 = kodVar;
                                    i22 = i9;
                                    i21 = h;
                                    e8fVar2 = e8fVar;
                                    obj4 = obj2;
                                    i23 = i11;
                                    i24 = i8;
                                    i25 = i4;
                                    i26 = i18;
                                }
                            }
                        }
                        i26 = i18;
                    }
                }
                if (i8 != i3 || i3 == 0) {
                    bArr4 = bArr;
                    kodVar3 = kodVar;
                    i20 = i2;
                    i22 = i9;
                    e8fVar2 = e8fVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = fgf.c(i8, bArr4, i10, i2, B(obj2), kodVar);
                    obj4 = obj2;
                } else {
                    i20 = i2;
                    i21 = i10;
                    i24 = i8;
                }
            } else {
                i4 = i25;
                unsafe = unsafe3;
                iArr = iArr3;
                i5 = 0;
                e8fVar = e8fVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = e8fVar.h; i52 < e8fVar.i; i52++) {
            int i53 = e8fVar.g[i52];
            int i54 = iArr[i53];
            Object l = xdf.l(obj2, e8fVar.y(i53) & 1048575);
            if (l != null && e8fVar.w(i53) != null) {
                e8fVar.m.getClass();
                if (e8fVar.t(i53) == null) {
                    throw new NoSuchMethodError();
                }
                odc.d();
                return i5;
            }
        }
        if (i3 == 0) {
            if (i21 != i20) {
                throw new s2f("Failed to parse the message.");
            }
        } else if (i21 > i20 || i24 != i3) {
            throw new s2f("Failed to parse the message.");
        }
        return i21;
    }

    public final kaf m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        kaf kafVar = (kaf) objArr[i2];
        if (kafVar != null) {
            return kafVar;
        }
        kaf a = s9f.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        n6f n6fVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((n6f) object).a) {
            n6f n6fVar2 = n6f.b;
            if (n6fVar2.isEmpty()) {
                n6fVar = new n6f();
            } else {
                n6f n6fVar3 = new n6f(n6fVar2);
                n6fVar3.a = true;
                n6fVar = n6fVar3;
            }
            v6f.a(n6fVar, object);
            unsafe.putObject(obj, j, n6fVar);
        }
        if (t != null) {
            throw new ClassCastException();
        }
        throw new NoSuchMethodError();
    }

    public final void p(a1f a1fVar, a1f a1fVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, a1fVar2)) {
            Object l = xdf.l(a1fVar, y);
            Object l2 = xdf.l(a1fVar2, y);
            if (l != null && l2 != null) {
                xdf.d(y, a1fVar, t1f.b(l, l2));
                u(a1fVar, i);
            } else if (l2 != null) {
                xdf.d(y, a1fVar, l2);
                u(a1fVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return xdf.b((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final boolean r(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return (xdf.b(j, obj) & (1 << (i2 >>> 20))) != 0;
        }
        int y = y(i);
        long j2 = 1048575 & y;
        switch ((y & 267386880) >>> 20) {
            case 0:
                if (xdf.c.t(j2, obj) != 0.0d) {
                }
                break;
            case 1:
                if (xdf.c.r(j2, obj) != 0.0f) {
                }
                break;
            case 2:
                if (xdf.g(j2, obj) != 0) {
                }
                break;
            case 3:
                if (xdf.g(j2, obj) != 0) {
                }
                break;
            case 4:
                if (xdf.b(j2, obj) != 0) {
                }
                break;
            case 5:
                if (xdf.g(j2, obj) != 0) {
                }
                break;
            case 6:
                if (xdf.b(j2, obj) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object l = xdf.l(obj, j2);
                if (!(l instanceof String)) {
                    if (!(l instanceof fwe)) {
                        dc8.i();
                        break;
                    } else if (!fwe.c.equals(l)) {
                    }
                } else if (!((String) l).isEmpty()) {
                }
                break;
            case 9:
                if (xdf.l(obj, j2) != null) {
                }
                break;
            case 10:
                if (!fwe.c.equals(xdf.l(obj, j2))) {
                }
                break;
            case 11:
                if (xdf.b(j2, obj) != 0) {
                }
                break;
            case 12:
                if (xdf.b(j2, obj) != 0) {
                }
                break;
            case 13:
                if (xdf.b(j2, obj) != 0) {
                }
                break;
            case 14:
                if (xdf.g(j2, obj) != 0) {
                }
                break;
            case 15:
                if (xdf.b(j2, obj) != 0) {
                }
                break;
            case 16:
                if (xdf.g(j2, obj) != 0) {
                }
                break;
            case 17:
                if (xdf.l(obj, j2) != null) {
                }
                break;
            default:
                dc8.i();
                break;
        }
        return false;
    }

    public final int s(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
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

    public final Object t(int i) {
        return this.b[(i / 3) << 1];
    }

    public final void u(a1f a1fVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        xdf.c(j, a1fVar, xdf.b(j, a1fVar) | (1 << (i2 >>> 20)));
    }

    public final void v(a1f a1fVar, a1f a1fVar2, int i) {
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, a1fVar2)) {
            Object l = q(i2, i, a1fVar) ? xdf.l(a1fVar, j) : null;
            Object l2 = xdf.l(a1fVar2, j);
            if (l != null && l2 != null) {
                xdf.d(j, a1fVar, t1f.b(l, l2));
                xdf.c(r1[i + 2] & 1048575, a1fVar, i2);
            } else if (l2 != null) {
                xdf.d(j, a1fVar, l2);
                xdf.c(r1[i + 2] & 1048575, a1fVar, i2);
            }
        }
    }

    public final qge w(int i) {
        return (qge) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(a1f a1fVar, a1f a1fVar2, int i) {
        return r(i, a1fVar) == r(i, a1fVar2);
    }

    public final int y(int i) {
        return this.a[i + 1];
    }

    @Override // kaf
    public final Object zza() {
        this.j.getClass();
        return ((a1f) this.e).d(4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kaf
    public final int zzb(Object obj) {
        adf adfVar;
        int i;
        int i2;
        int o2;
        int t;
        int f;
        int i3;
        int i4;
        int t2;
        int f2;
        int i5;
        int t3;
        int o3;
        int n2;
        int i6;
        adf adfVar2 = this.l;
        v6f v6fVar = this.m;
        int i7 = 267386880;
        int i8 = 1048575;
        int[] iArr = this.a;
        int i9 = 1;
        boolean z = this.f;
        Unsafe unsafe = o;
        if (z) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < iArr.length) {
                int y = y(i10);
                int i12 = (y & i7) >>> 20;
                int i13 = i7;
                int i14 = iArr[i10];
                int i15 = i8;
                int[] iArr2 = iArr;
                long j = y & i8;
                if (i12 >= lze.b.a && i12 <= lze.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = gwb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = gwb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = xdf.g(j, obj);
                            t3 = ywe.t(i14 << 3);
                            o3 = ywe.o(g);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = ywe.n(i14, xdf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = xdf.b(j, obj);
                            t3 = ywe.t(i14 << 3);
                            o3 = ywe.p(b);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = ywe.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = ywe.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = gwb.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = xdf.l(obj, j);
                            if (l instanceof fwe) {
                                n2 = ywe.i(i14, (fwe) l);
                                i11 += n2;
                                break;
                            } else {
                                t3 = ywe.t(i14 << 3);
                                o3 = ywe.f((String) l);
                                i11 += o3 + t3;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = taf.a(i14, xdf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = ywe.i(i14, (fwe) xdf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = ywe.s(i14, xdf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = xdf.b(j, obj);
                            t3 = ywe.t(i14 << 3);
                            o3 = ywe.p(b2);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = gwb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = gwb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = ywe.u(i14, xdf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = ywe.q(i14, xdf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = ywe.h(i14, (dre) xdf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = taf.C(i14, (List) xdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = taf.z(i14, (List) xdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) xdf.l(obj, j);
                        Class cls = taf.a;
                        if (list.size() != 0) {
                            n2 = z7f.a(i14, list.size(), taf.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) xdf.l(obj, j);
                        Class cls2 = taf.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = z7f.a(i14, size, taf.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) xdf.l(obj, j);
                        Class cls3 = taf.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = z7f.a(i14, size2, taf.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = taf.C(i14, (List) xdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = taf.z(i14, (List) xdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        List list4 = (List) xdf.l(obj, j);
                        Class cls4 = taf.a;
                        int size3 = list4.size();
                        if (size3 != 0) {
                            n2 = (ywe.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = taf.j(i14, (List) xdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = taf.b(i14, (List) xdf.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = taf.o(i14, (List) xdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list5 = (List) xdf.l(obj, j);
                        Class cls5 = taf.a;
                        int size4 = list5.size();
                        if (size4 != 0) {
                            n2 = z7f.a(i14, size4, taf.v(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case ru7.S /* 30 */:
                        List list6 = (List) xdf.l(obj, j);
                        Class cls6 = taf.a;
                        int size5 = list6.size();
                        if (size5 != 0) {
                            n2 = z7f.a(i14, size5, taf.r(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = taf.z(i14, (List) xdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = taf.C(i14, (List) xdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list7 = (List) xdf.l(obj, j);
                        Class cls7 = taf.a;
                        int size6 = list7.size();
                        if (size6 != 0) {
                            n2 = z7f.a(i14, size6, taf.x(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list8 = (List) xdf.l(obj, j);
                        Class cls8 = taf.a;
                        int size7 = list8.size();
                        if (size7 != 0) {
                            n2 = z7f.a(i14, size7, taf.p(list8));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = taf.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = z7f.b(D, ywe.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = taf.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = z7f.b(A, ywe.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = taf.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = z7f.b(c, ywe.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = taf.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = z7f.b(k, ywe.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t4 = taf.t((List) unsafe.getObject(obj, j));
                        if (t4 > 0) {
                            i11 = z7f.b(t4, ywe.m(i14), t4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = taf.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = z7f.b(D2, ywe.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = taf.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = z7f.b(A2, ywe.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list9 = (List) unsafe.getObject(obj, j);
                        Class cls9 = taf.a;
                        int size8 = list9.size();
                        if (size8 > 0) {
                            i11 = z7f.b(size8, ywe.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = taf.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = z7f.b(v, ywe.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = taf.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = z7f.b(r, ywe.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = taf.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = z7f.b(A3, ywe.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = taf.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = z7f.b(D3, ywe.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = taf.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = z7f.b(x, ywe.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = taf.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = z7f.b(p, ywe.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list10 = (List) xdf.l(obj, j);
                        kaf m = m(i10);
                        Class cls10 = taf.a;
                        int size9 = list10.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = ywe.h(i14, (dre) list10.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = xdf.l(obj, j);
                        Object t5 = t(i10);
                        v6fVar.getClass();
                        v6f.b(l2, t5);
                        break;
                    case ru7.n0 /* 51 */:
                        if (q(i14, i10, obj)) {
                            i11 = gwb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case ru7.o0 /* 52 */:
                        if (q(i14, i10, obj)) {
                            i11 = gwb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case ru7.p0 /* 53 */:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t3 = ywe.t(i14 << 3);
                            o3 = ywe.o(A4);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case ru7.q0 /* 54 */:
                        if (q(i14, i10, obj)) {
                            n2 = ywe.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case ru7.r0 /* 55 */:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t3 = ywe.t(i14 << 3);
                            o3 = ywe.p(z2);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = ywe.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case ru7.t0 /* 57 */:
                        if (q(i14, i10, obj)) {
                            n2 = ywe.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case ru7.u0 /* 58 */:
                        if (q(i14, i10, obj)) {
                            i11 = gwb.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case ru7.v0 /* 59 */:
                        if (q(i14, i10, obj)) {
                            Object l3 = xdf.l(obj, j);
                            if (l3 instanceof fwe) {
                                n2 = ywe.i(i14, (fwe) l3);
                                i11 += n2;
                                break;
                            } else {
                                t3 = ywe.t(i14 << 3);
                                o3 = ywe.f((String) l3);
                                i11 += o3 + t3;
                                break;
                            }
                        } else {
                            break;
                        }
                    case ru7.w0 /* 60 */:
                        if (q(i14, i10, obj)) {
                            n2 = taf.a(i14, xdf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case ru7.x0 /* 61 */:
                        if (q(i14, i10, obj)) {
                            n2 = ywe.i(i14, (fwe) xdf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case ru7.y0 /* 62 */:
                        if (q(i14, i10, obj)) {
                            n2 = ywe.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case ru7.z0 /* 63 */:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t3 = ywe.t(i14 << 3);
                            o3 = ywe.p(z3);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = gwb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = gwb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case ru7.C0 /* 66 */:
                        if (q(i14, i10, obj)) {
                            n2 = ywe.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case ru7.D0 /* 67 */:
                        if (q(i14, i10, obj)) {
                            n2 = ywe.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case ru7.E0 /* 68 */:
                        if (q(i14, i10, obj)) {
                            n2 = ywe.h(i14, (dre) xdf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                }
                i10 += 3;
                i7 = i13;
                i8 = i15;
                iArr = iArr2;
            }
            adfVar2.getClass();
            return ((a1f) obj).zzb.d() + i11;
        }
        int i18 = 1048575;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i19 < iArr.length) {
            int y2 = y(i19);
            int i22 = iArr[i19];
            int i23 = (y2 & 267386880) >>> 20;
            int i24 = i9;
            if (i23 <= 17) {
                int i25 = iArr[i19 + 2];
                int i26 = i25 & 1048575;
                i = i24 << (i25 >>> 20);
                adfVar = adfVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                adfVar = adfVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = gwb.A(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = gwb.A(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ywe.o(unsafe.getLong(obj, j2)) + ywe.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ywe.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ywe.p(unsafe.getInt(obj, j2)) + ywe.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ywe.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ywe.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = gwb.A(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof fwe) {
                            i3 = ywe.i(i22, (fwe) object);
                            i20 += i3;
                        } else {
                            t = ywe.t(i22 << 3);
                            f = ywe.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = taf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = ywe.i(i22, (fwe) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = ywe.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = ywe.t(i22 << 3);
                        f = ywe.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = gwb.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = gwb.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = ywe.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = ywe.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = ywe.h(i22, (dre) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = taf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = taf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = taf.a;
                    if (list11.size() != 0) {
                        i3 = z7f.a(i22, list11.size(), taf.c(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = taf.a;
                    int size10 = list12.size();
                    if (size10 != 0) {
                        i3 = z7f.a(i22, size10, taf.k(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = taf.a;
                    int size11 = list13.size();
                    if (size11 != 0) {
                        i3 = z7f.a(i22, size11, taf.t(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = taf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = taf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls14 = taf.a;
                    int size12 = list14.size();
                    i20 += size12 == 0 ? 0 : (ywe.t(i22 << 3) + 1) * size12;
                    i2 = 1;
                    break;
                case 26:
                    i3 = taf.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = taf.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = taf.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = taf.a;
                    int size13 = list15.size();
                    if (size13 != 0) {
                        i3 = z7f.a(i22, size13, taf.v(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case ru7.S /* 30 */:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = taf.a;
                    int size14 = list16.size();
                    if (size14 != 0) {
                        i3 = z7f.a(i22, size14, taf.r(list16));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = taf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = taf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list17 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = taf.a;
                    int size15 = list17.size();
                    if (size15 != 0) {
                        i3 = z7f.a(i22, size15, taf.x(list17));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list18 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = taf.a;
                    int size16 = list18.size();
                    if (size16 != 0) {
                        i3 = z7f.a(i22, size16, taf.p(list18));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = taf.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = z7f.b(D4, ywe.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = taf.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = z7f.b(A5, ywe.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = taf.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = z7f.b(c2, ywe.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = taf.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = z7f.b(k2, ywe.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t6 = taf.t((List) unsafe.getObject(obj, j2));
                    if (t6 > 0) {
                        i20 = z7f.b(t6, ywe.m(i22), t6, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = taf.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = z7f.b(D5, ywe.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = taf.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = z7f.b(A6, ywe.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    List list19 = (List) unsafe.getObject(obj, j2);
                    Class cls19 = taf.a;
                    int size17 = list19.size();
                    if (size17 > 0) {
                        i20 = z7f.b(size17, ywe.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = taf.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = z7f.b(v2, ywe.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = taf.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = z7f.b(r2, ywe.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = taf.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = z7f.b(A7, ywe.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = taf.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = z7f.b(D6, ywe.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = taf.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = z7f.b(x2, ywe.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = taf.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = z7f.b(p2, ywe.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list20 = (List) unsafe.getObject(obj, j2);
                    kaf m2 = m(i19);
                    Class cls20 = taf.a;
                    int size18 = list20.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += ywe.h(i22, (dre) list20.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t7 = t(i19);
                    v6fVar.getClass();
                    v6f.b(object2, t7);
                    i2 = 1;
                    break;
                case ru7.n0 /* 51 */:
                    if (q(i22, i19, obj)) {
                        i20 = gwb.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case ru7.o0 /* 52 */:
                    if (q(i22, i19, obj)) {
                        i20 = gwb.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case ru7.p0 /* 53 */:
                    if (q(i22, i19, obj)) {
                        i3 = ywe.o(A(j2, obj)) + ywe.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case ru7.q0 /* 54 */:
                    if (q(i22, i19, obj)) {
                        i3 = ywe.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case ru7.r0 /* 55 */:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = ywe.t(i22 << 3);
                        f = ywe.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = ywe.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case ru7.t0 /* 57 */:
                    if (q(i22, i19, obj)) {
                        i3 = ywe.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case ru7.u0 /* 58 */:
                    if (q(i22, i19, obj)) {
                        i20 = gwb.A(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case ru7.v0 /* 59 */:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof fwe) {
                            i5 = ywe.i(i22, (fwe) object3);
                            i20 += i5;
                        } else {
                            t2 = ywe.t(i22 << 3);
                            f2 = ywe.f((String) object3);
                            i5 = f2 + t2;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case ru7.w0 /* 60 */:
                    if (q(i22, i19, obj)) {
                        i5 = taf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case ru7.x0 /* 61 */:
                    if (q(i22, i19, obj)) {
                        i5 = ywe.i(i22, (fwe) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case ru7.y0 /* 62 */:
                    if (q(i22, i19, obj)) {
                        i5 = ywe.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case ru7.z0 /* 63 */:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t2 = ywe.t(i22 << 3);
                        f2 = ywe.p(z5);
                        i5 = f2 + t2;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = gwb.A(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = gwb.A(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case ru7.C0 /* 66 */:
                    if (q(i22, i19, obj)) {
                        i5 = ywe.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case ru7.D0 /* 67 */:
                    if (q(i22, i19, obj)) {
                        i5 = ywe.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case ru7.E0 /* 68 */:
                    if (q(i22, i19, obj)) {
                        i5 = ywe.h(i22, (dre) unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                default:
                    i2 = i24;
                    break;
            }
            i19 += 3;
            i9 = i2;
            adfVar2 = adfVar;
        }
        adfVar2.getClass();
        return ((a1f) obj).zzb.d() + i20;
    }
}

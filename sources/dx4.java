// default package

import android.os.Build;
import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dx4 {
    public static final dx4 l = b(new dw4[0], new dw4[0], Collections.EMPTY_MAP, null, new cx4("", "", "", "", null), null);
    public final dw4[] a;
    public final dw4[] b;
    public final Map c;
    public final cx4 d;
    public final aw4 e;
    public final aw4 f;
    public final aw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final dw4[] k;

    public dx4(dw4[] dw4VarArr, dw4[] dw4VarArr2, Map map, cx4 cx4Var, aw4 aw4Var, aw4 aw4Var2, aw4 aw4Var3, List list, List list2) {
        this.a = dw4VarArr;
        this.b = dw4VarArr2;
        this.c = map;
        this.d = cx4Var;
        this.e = aw4Var;
        this.f = aw4Var2;
        this.g = aw4Var3;
        this.h = list;
        this.i = list2;
        int length = dw4VarArr.length + dw4VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < dw4VarArr.length ? dw4VarArr[i] : dw4VarArr2[i - dw4VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        dw4[] dw4VarArr3 = new dw4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            dw4VarArr3[i2] = i3 < dw4VarArr.length ? dw4VarArr[i3] : dw4VarArr2[i3 - dw4VarArr.length];
        }
        this.j = jArr2;
        this.k = dw4VarArr3;
    }

    public static String a(String str, dw4 dw4Var, cx4 cx4Var) {
        String str2 = dw4Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            oi2 oi2Var = cx4Var.e;
            if (oi2Var != null) {
                synchronized (oi2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) oi2Var.c) == null || elapsedRealtime - oi2Var.b > 10000) {
                            oi2Var.c = ol.d1();
                            oi2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i >= ((ArrayList) oi2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) oi2Var.c).get(i);
                            if (!substring.equals(file.getAbsolutePath())) {
                                i++;
                            } else if (i == 0) {
                                str3 = of6.M0(2131748934, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? ii0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = of6.M0(2131745555, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = of6.M0(2131748934, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = cx4Var.d;
            }
            if (str3 != null) {
                return str3;
            }
        }
        if (str != null && !str.isEmpty()) {
            return str;
        }
        if (substring != null) {
            String substring2 = substring.substring(substring.lastIndexOf(47) + 1);
            if (!substring2.isEmpty()) {
                return substring2;
            }
        }
        return cx4Var.d;
    }

    public static dx4 b(dw4[] dw4VarArr, dw4[] dw4VarArr2, Map map, String str, cx4 cx4Var, dx4 dx4Var) {
        int i;
        bx4 bx4Var;
        dw4 dw4Var;
        String str2;
        int i2;
        int i3;
        bx4 bx4Var2;
        dw4 dw4Var2;
        dw4[] dw4VarArr3 = dw4VarArr;
        String str3 = cx4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = dw4VarArr3.length;
        aw4 aw4Var = null;
        bx4 bx4Var3 = null;
        bx4 bx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            dw4 dw4Var3 = dw4VarArr3[i4];
            if (bx4Var3 == null) {
                bx4Var3 = new bx4(1, 0, cx4Var.b, dw4Var3, dw4VarArr3.length);
                arrayList2.add(0, bx4Var3);
            }
            if (bx4Var4 == null) {
                bx4Var2 = bx4Var3;
                i2 = length;
                i3 = i4;
                dw4Var2 = dw4Var3;
                bx4 bx4Var5 = new bx4(0, 0, str3, dw4Var2, dw4VarArr3.length + dw4VarArr2.length);
                arrayList.add(0, bx4Var5);
                bx4Var4 = bx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                bx4Var2 = bx4Var3;
                dw4Var2 = dw4Var3;
            }
            bx4Var2.a(dw4Var2);
            String str4 = dw4Var2.e;
            int i5 = dw4Var2.b;
            bx4Var4.a(dw4Var2);
            bx4 bx4Var6 = (bx4) hashMap.get(Integer.valueOf(i5));
            if (bx4Var6 == null) {
                int i6 = dw4Var2.b;
                bx4Var6 = new bx4(3, i6, a((String) map.get(Integer.valueOf(i6)), dw4Var2, cx4Var), dw4Var2, 16);
                hashMap.put(Integer.valueOf(i5), bx4Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(bx4Var6);
                } else {
                    arrayList.add(0, bx4Var6);
                    num = Integer.valueOf(i5);
                }
            }
            bx4Var6.a(dw4Var2);
            bx4 bx4Var7 = (bx4) hashMap2.get(Integer.valueOf(i5));
            if (bx4Var7 == null) {
                int i7 = dw4Var2.b;
                bx4Var7 = new bx4(4, i7, a((String) map.get(Integer.valueOf(i7)), dw4Var2, cx4Var), dw4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), bx4Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(bx4Var7);
                } else {
                    arrayList2.add(0, bx4Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            bx4Var7.a(dw4Var2);
            i4 = i3 + 1;
            dw4VarArr3 = dw4VarArr;
            bx4Var3 = bx4Var2;
            length = i2;
        }
        int length2 = dw4VarArr2.length;
        bx4 bx4Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            dw4 dw4Var4 = dw4VarArr2[i8];
            if (bx4Var8 == null) {
                bx4Var8 = new bx4(2, 0, cx4Var.c, dw4Var4, dw4VarArr2.length);
                int i9 = bx4Var4 == null ? 0 : 1;
                if (bx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), bx4Var8);
            }
            bx4 bx4Var9 = bx4Var8;
            if (bx4Var4 == null) {
                i = length2;
                bx4Var = bx4Var3;
                dw4Var = dw4Var4;
                bx4 bx4Var10 = new bx4(0, 0, str3, dw4Var, dw4VarArr2.length);
                arrayList.add(0, bx4Var10);
                bx4Var4 = bx4Var10;
            } else {
                i = length2;
                bx4Var = bx4Var3;
                dw4Var = dw4Var4;
            }
            bx4Var9.a(dw4Var);
            int i10 = dw4Var.b;
            bx4Var4.a(dw4Var);
            bx4 bx4Var11 = (bx4) hashMap.get(Integer.valueOf(i10));
            if (bx4Var11 == null) {
                int i11 = dw4Var.b;
                bx4Var11 = new bx4(3, i11, a((String) map.get(Integer.valueOf(i11)), dw4Var, cx4Var), dw4Var, 16);
                hashMap.put(Integer.valueOf(i10), bx4Var11);
                if (num != null || str == null || (str2 = dw4Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(bx4Var11);
                } else {
                    arrayList.add(0, bx4Var11);
                    num = Integer.valueOf(i10);
                }
            }
            bx4Var11.a(dw4Var);
            i8++;
            bx4Var3 = bx4Var;
            bx4Var8 = bx4Var9;
            length2 = i;
        }
        bx4 bx4Var12 = bx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        aw4 aw4Var2 = null;
        aw4 aw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            bx4 bx4Var13 = (bx4) arrayList.get(i12);
            byte b = bx4Var13.a;
            aw4 f = f(dx4Var, bx4Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (bx4Var13 == bx4Var4) {
                aw4Var3 = f;
            } else if (bx4Var13 == bx4Var8) {
                aw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            bx4 bx4Var14 = (bx4) arrayList2.get(i13);
            aw4 f2 = f(dx4Var, bx4Var14.b(false));
            arrayList4.add(f2);
            if (bx4Var14 == bx4Var12) {
                aw4Var = f2;
            }
        }
        return new dx4(dw4VarArr, dw4VarArr2, map, cx4Var, aw4Var3, aw4Var, aw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static dw4[] e(dw4[] dw4VarArr, int i, dw4[] dw4VarArr2, int i2, int i3) {
        dw4 dw4Var;
        int i4;
        dw4[] dw4VarArr3 = new dw4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (dw4.a(dw4VarArr[i5], dw4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                dw4Var = dw4VarArr[i5];
            } else {
                int i8 = i5;
                dw4Var = dw4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            dw4VarArr3[i6] = dw4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            dw4VarArr3[i6] = dw4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            dw4VarArr3[i6] = dw4VarArr2[i2];
            i6++;
            i2++;
        }
        return dw4VarArr3;
    }

    public static aw4 f(dx4 dx4Var, aw4 aw4Var) {
        aw4 d = dx4Var != null ? dx4Var.d(aw4Var) : null;
        if (d != null) {
            dw4[] dw4VarArr = d.e;
            dw4 dw4Var = d.d;
            dw4 dw4Var2 = aw4Var.d;
            dw4[] dw4VarArr2 = aw4Var.e;
            if (dw4Var == dw4Var2 && dw4VarArr.length == dw4VarArr2.length) {
                String str = d.c;
                String str2 = aw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < dw4VarArr.length; i++) {
                        if (dw4VarArr[i] == dw4VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return aw4Var;
    }

    public final dw4 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final aw4 d(aw4 aw4Var) {
        if (aw4Var == null) {
            return null;
        }
        byte b = aw4Var.a;
        if (b == 0) {
            return this.e;
        }
        if (b == 1) {
            return this.f;
        }
        if (b == 2) {
            return this.g;
        }
        List list = b == 4 ? this.i : this.h;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            aw4 aw4Var2 = (aw4) list.get(i);
            if (aw4Var2.a == b && aw4Var2.b == aw4Var.b) {
                return aw4Var2;
            }
        }
        return null;
    }
}

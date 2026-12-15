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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class my4 {
    public static final my4 l = b(new lx4[0], new lx4[0], Collections.EMPTY_MAP, null, new ly4("", "", "", "", null), null);
    public final lx4[] a;
    public final lx4[] b;
    public final Map c;
    public final ly4 d;
    public final ix4 e;
    public final ix4 f;
    public final ix4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final lx4[] k;

    public my4(lx4[] lx4VarArr, lx4[] lx4VarArr2, Map map, ly4 ly4Var, ix4 ix4Var, ix4 ix4Var2, ix4 ix4Var3, List list, List list2) {
        this.a = lx4VarArr;
        this.b = lx4VarArr2;
        this.c = map;
        this.d = ly4Var;
        this.e = ix4Var;
        this.f = ix4Var2;
        this.g = ix4Var3;
        this.h = list;
        this.i = list2;
        int length = lx4VarArr.length + lx4VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < lx4VarArr.length ? lx4VarArr[i] : lx4VarArr2[i - lx4VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        lx4[] lx4VarArr3 = new lx4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            lx4VarArr3[i2] = i3 < lx4VarArr.length ? lx4VarArr[i3] : lx4VarArr2[i3 - lx4VarArr.length];
        }
        this.j = jArr2;
        this.k = lx4VarArr3;
    }

    public static String a(String str, lx4 lx4Var, ly4 ly4Var) {
        String str2 = lx4Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            jj2 jj2Var = ly4Var.e;
            if (jj2Var != null) {
                synchronized (jj2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) jj2Var.c) == null || elapsedRealtime - jj2Var.b > 10000) {
                            jj2Var.c = bm.f1();
                            jj2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i >= ((ArrayList) jj2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) jj2Var.c).get(i);
                            if (!substring.equals(file.getAbsolutePath())) {
                                i++;
                            } else if (i == 0) {
                                str3 = ii6.M0(2131748909, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? ui0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = ii6.M0(2131745480, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = ii6.M0(2131748909, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = ly4Var.d;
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
        return ly4Var.d;
    }

    public static my4 b(lx4[] lx4VarArr, lx4[] lx4VarArr2, Map map, String str, ly4 ly4Var, my4 my4Var) {
        int i;
        ky4 ky4Var;
        lx4 lx4Var;
        String str2;
        int i2;
        int i3;
        ky4 ky4Var2;
        lx4 lx4Var2;
        lx4[] lx4VarArr3 = lx4VarArr;
        String str3 = ly4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = lx4VarArr3.length;
        ix4 ix4Var = null;
        ky4 ky4Var3 = null;
        ky4 ky4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            lx4 lx4Var3 = lx4VarArr3[i4];
            if (ky4Var3 == null) {
                ky4Var3 = new ky4(1, 0, ly4Var.b, lx4Var3, lx4VarArr3.length);
                arrayList2.add(0, ky4Var3);
            }
            if (ky4Var4 == null) {
                ky4Var2 = ky4Var3;
                i2 = length;
                i3 = i4;
                lx4Var2 = lx4Var3;
                ky4 ky4Var5 = new ky4(0, 0, str3, lx4Var2, lx4VarArr3.length + lx4VarArr2.length);
                arrayList.add(0, ky4Var5);
                ky4Var4 = ky4Var5;
            } else {
                i2 = length;
                i3 = i4;
                ky4Var2 = ky4Var3;
                lx4Var2 = lx4Var3;
            }
            ky4Var2.a(lx4Var2);
            String str4 = lx4Var2.e;
            int i5 = lx4Var2.b;
            ky4Var4.a(lx4Var2);
            ky4 ky4Var6 = (ky4) hashMap.get(Integer.valueOf(i5));
            if (ky4Var6 == null) {
                int i6 = lx4Var2.b;
                ky4Var6 = new ky4(3, i6, a((String) map.get(Integer.valueOf(i6)), lx4Var2, ly4Var), lx4Var2, 16);
                hashMap.put(Integer.valueOf(i5), ky4Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(ky4Var6);
                } else {
                    arrayList.add(0, ky4Var6);
                    num = Integer.valueOf(i5);
                }
            }
            ky4Var6.a(lx4Var2);
            ky4 ky4Var7 = (ky4) hashMap2.get(Integer.valueOf(i5));
            if (ky4Var7 == null) {
                int i7 = lx4Var2.b;
                ky4Var7 = new ky4(4, i7, a((String) map.get(Integer.valueOf(i7)), lx4Var2, ly4Var), lx4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), ky4Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(ky4Var7);
                } else {
                    arrayList2.add(0, ky4Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            ky4Var7.a(lx4Var2);
            i4 = i3 + 1;
            lx4VarArr3 = lx4VarArr;
            ky4Var3 = ky4Var2;
            length = i2;
        }
        int length2 = lx4VarArr2.length;
        ky4 ky4Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            lx4 lx4Var4 = lx4VarArr2[i8];
            if (ky4Var8 == null) {
                ky4Var8 = new ky4(2, 0, ly4Var.c, lx4Var4, lx4VarArr2.length);
                int i9 = ky4Var4 == null ? 0 : 1;
                if (ky4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), ky4Var8);
            }
            ky4 ky4Var9 = ky4Var8;
            if (ky4Var4 == null) {
                i = length2;
                ky4Var = ky4Var3;
                lx4Var = lx4Var4;
                ky4 ky4Var10 = new ky4(0, 0, str3, lx4Var, lx4VarArr2.length);
                arrayList.add(0, ky4Var10);
                ky4Var4 = ky4Var10;
            } else {
                i = length2;
                ky4Var = ky4Var3;
                lx4Var = lx4Var4;
            }
            ky4Var9.a(lx4Var);
            int i10 = lx4Var.b;
            ky4Var4.a(lx4Var);
            ky4 ky4Var11 = (ky4) hashMap.get(Integer.valueOf(i10));
            if (ky4Var11 == null) {
                int i11 = lx4Var.b;
                ky4Var11 = new ky4(3, i11, a((String) map.get(Integer.valueOf(i11)), lx4Var, ly4Var), lx4Var, 16);
                hashMap.put(Integer.valueOf(i10), ky4Var11);
                if (num != null || str == null || (str2 = lx4Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(ky4Var11);
                } else {
                    arrayList.add(0, ky4Var11);
                    num = Integer.valueOf(i10);
                }
            }
            ky4Var11.a(lx4Var);
            i8++;
            ky4Var3 = ky4Var;
            ky4Var8 = ky4Var9;
            length2 = i;
        }
        ky4 ky4Var12 = ky4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        ix4 ix4Var2 = null;
        ix4 ix4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ky4 ky4Var13 = (ky4) arrayList.get(i12);
            byte b = ky4Var13.a;
            ix4 f = f(my4Var, ky4Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (ky4Var13 == ky4Var4) {
                ix4Var3 = f;
            } else if (ky4Var13 == ky4Var8) {
                ix4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            ky4 ky4Var14 = (ky4) arrayList2.get(i13);
            ix4 f2 = f(my4Var, ky4Var14.b(false));
            arrayList4.add(f2);
            if (ky4Var14 == ky4Var12) {
                ix4Var = f2;
            }
        }
        return new my4(lx4VarArr, lx4VarArr2, map, ly4Var, ix4Var3, ix4Var, ix4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static lx4[] e(lx4[] lx4VarArr, int i, lx4[] lx4VarArr2, int i2, int i3) {
        lx4 lx4Var;
        int i4;
        lx4[] lx4VarArr3 = new lx4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (lx4.a(lx4VarArr[i5], lx4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                lx4Var = lx4VarArr[i5];
            } else {
                int i8 = i5;
                lx4Var = lx4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            lx4VarArr3[i6] = lx4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            lx4VarArr3[i6] = lx4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            lx4VarArr3[i6] = lx4VarArr2[i2];
            i6++;
            i2++;
        }
        return lx4VarArr3;
    }

    public static ix4 f(my4 my4Var, ix4 ix4Var) {
        ix4 d = my4Var != null ? my4Var.d(ix4Var) : null;
        if (d != null) {
            lx4[] lx4VarArr = d.e;
            lx4 lx4Var = d.d;
            lx4 lx4Var2 = ix4Var.d;
            lx4[] lx4VarArr2 = ix4Var.e;
            if (lx4Var == lx4Var2 && lx4VarArr.length == lx4VarArr2.length) {
                String str = d.c;
                String str2 = ix4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < lx4VarArr.length; i++) {
                        if (lx4VarArr[i] == lx4VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return ix4Var;
    }

    public final lx4 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final ix4 d(ix4 ix4Var) {
        if (ix4Var == null) {
            return null;
        }
        byte b = ix4Var.a;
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
            ix4 ix4Var2 = (ix4) list.get(i);
            if (ix4Var2.a == b && ix4Var2.b == ix4Var.b) {
                return ix4Var2;
            }
        }
        return null;
    }
}

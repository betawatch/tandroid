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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ex4 {
    public static final ex4 l = b(new ew4[0], new ew4[0], Collections.EMPTY_MAP, null, new dx4("", "", "", "", null), null);
    public final ew4[] a;
    public final ew4[] b;
    public final Map c;
    public final dx4 d;
    public final bw4 e;
    public final bw4 f;
    public final bw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final ew4[] k;

    public ex4(ew4[] ew4VarArr, ew4[] ew4VarArr2, Map map, dx4 dx4Var, bw4 bw4Var, bw4 bw4Var2, bw4 bw4Var3, List list, List list2) {
        this.a = ew4VarArr;
        this.b = ew4VarArr2;
        this.c = map;
        this.d = dx4Var;
        this.e = bw4Var;
        this.f = bw4Var2;
        this.g = bw4Var3;
        this.h = list;
        this.i = list2;
        int length = ew4VarArr.length + ew4VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < ew4VarArr.length ? ew4VarArr[i] : ew4VarArr2[i - ew4VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        ew4[] ew4VarArr3 = new ew4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            ew4VarArr3[i2] = i3 < ew4VarArr.length ? ew4VarArr[i3] : ew4VarArr2[i3 - ew4VarArr.length];
        }
        this.j = jArr2;
        this.k = ew4VarArr3;
    }

    public static String a(String str, ew4 ew4Var, dx4 dx4Var) {
        String str2 = ew4Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            oi2 oi2Var = dx4Var.e;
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
                                str3 = pf6.M0(2131748934, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? ii0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = pf6.M0(2131745555, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = pf6.M0(2131748934, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = dx4Var.d;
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
        return dx4Var.d;
    }

    public static ex4 b(ew4[] ew4VarArr, ew4[] ew4VarArr2, Map map, String str, dx4 dx4Var, ex4 ex4Var) {
        int i;
        cx4 cx4Var;
        ew4 ew4Var;
        String str2;
        int i2;
        int i3;
        cx4 cx4Var2;
        ew4 ew4Var2;
        ew4[] ew4VarArr3 = ew4VarArr;
        String str3 = dx4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = ew4VarArr3.length;
        bw4 bw4Var = null;
        cx4 cx4Var3 = null;
        cx4 cx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            ew4 ew4Var3 = ew4VarArr3[i4];
            if (cx4Var3 == null) {
                cx4Var3 = new cx4(1, 0, dx4Var.b, ew4Var3, ew4VarArr3.length);
                arrayList2.add(0, cx4Var3);
            }
            if (cx4Var4 == null) {
                cx4Var2 = cx4Var3;
                i2 = length;
                i3 = i4;
                ew4Var2 = ew4Var3;
                cx4 cx4Var5 = new cx4(0, 0, str3, ew4Var2, ew4VarArr3.length + ew4VarArr2.length);
                arrayList.add(0, cx4Var5);
                cx4Var4 = cx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                cx4Var2 = cx4Var3;
                ew4Var2 = ew4Var3;
            }
            cx4Var2.a(ew4Var2);
            String str4 = ew4Var2.e;
            int i5 = ew4Var2.b;
            cx4Var4.a(ew4Var2);
            cx4 cx4Var6 = (cx4) hashMap.get(Integer.valueOf(i5));
            if (cx4Var6 == null) {
                int i6 = ew4Var2.b;
                cx4Var6 = new cx4(3, i6, a((String) map.get(Integer.valueOf(i6)), ew4Var2, dx4Var), ew4Var2, 16);
                hashMap.put(Integer.valueOf(i5), cx4Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(cx4Var6);
                } else {
                    arrayList.add(0, cx4Var6);
                    num = Integer.valueOf(i5);
                }
            }
            cx4Var6.a(ew4Var2);
            cx4 cx4Var7 = (cx4) hashMap2.get(Integer.valueOf(i5));
            if (cx4Var7 == null) {
                int i7 = ew4Var2.b;
                cx4Var7 = new cx4(4, i7, a((String) map.get(Integer.valueOf(i7)), ew4Var2, dx4Var), ew4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), cx4Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(cx4Var7);
                } else {
                    arrayList2.add(0, cx4Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            cx4Var7.a(ew4Var2);
            i4 = i3 + 1;
            ew4VarArr3 = ew4VarArr;
            cx4Var3 = cx4Var2;
            length = i2;
        }
        int length2 = ew4VarArr2.length;
        cx4 cx4Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            ew4 ew4Var4 = ew4VarArr2[i8];
            if (cx4Var8 == null) {
                cx4Var8 = new cx4(2, 0, dx4Var.c, ew4Var4, ew4VarArr2.length);
                int i9 = cx4Var4 == null ? 0 : 1;
                if (cx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), cx4Var8);
            }
            cx4 cx4Var9 = cx4Var8;
            if (cx4Var4 == null) {
                i = length2;
                cx4Var = cx4Var3;
                ew4Var = ew4Var4;
                cx4 cx4Var10 = new cx4(0, 0, str3, ew4Var, ew4VarArr2.length);
                arrayList.add(0, cx4Var10);
                cx4Var4 = cx4Var10;
            } else {
                i = length2;
                cx4Var = cx4Var3;
                ew4Var = ew4Var4;
            }
            cx4Var9.a(ew4Var);
            int i10 = ew4Var.b;
            cx4Var4.a(ew4Var);
            cx4 cx4Var11 = (cx4) hashMap.get(Integer.valueOf(i10));
            if (cx4Var11 == null) {
                int i11 = ew4Var.b;
                cx4Var11 = new cx4(3, i11, a((String) map.get(Integer.valueOf(i11)), ew4Var, dx4Var), ew4Var, 16);
                hashMap.put(Integer.valueOf(i10), cx4Var11);
                if (num != null || str == null || (str2 = ew4Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(cx4Var11);
                } else {
                    arrayList.add(0, cx4Var11);
                    num = Integer.valueOf(i10);
                }
            }
            cx4Var11.a(ew4Var);
            i8++;
            cx4Var3 = cx4Var;
            cx4Var8 = cx4Var9;
            length2 = i;
        }
        cx4 cx4Var12 = cx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        bw4 bw4Var2 = null;
        bw4 bw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            cx4 cx4Var13 = (cx4) arrayList.get(i12);
            byte b = cx4Var13.a;
            bw4 f = f(ex4Var, cx4Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (cx4Var13 == cx4Var4) {
                bw4Var3 = f;
            } else if (cx4Var13 == cx4Var8) {
                bw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            cx4 cx4Var14 = (cx4) arrayList2.get(i13);
            bw4 f2 = f(ex4Var, cx4Var14.b(false));
            arrayList4.add(f2);
            if (cx4Var14 == cx4Var12) {
                bw4Var = f2;
            }
        }
        return new ex4(ew4VarArr, ew4VarArr2, map, dx4Var, bw4Var3, bw4Var, bw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static ew4[] e(ew4[] ew4VarArr, int i, ew4[] ew4VarArr2, int i2, int i3) {
        ew4 ew4Var;
        int i4;
        ew4[] ew4VarArr3 = new ew4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (ew4.a(ew4VarArr[i5], ew4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                ew4Var = ew4VarArr[i5];
            } else {
                int i8 = i5;
                ew4Var = ew4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            ew4VarArr3[i6] = ew4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            ew4VarArr3[i6] = ew4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            ew4VarArr3[i6] = ew4VarArr2[i2];
            i6++;
            i2++;
        }
        return ew4VarArr3;
    }

    public static bw4 f(ex4 ex4Var, bw4 bw4Var) {
        bw4 d = ex4Var != null ? ex4Var.d(bw4Var) : null;
        if (d != null) {
            ew4[] ew4VarArr = d.e;
            ew4 ew4Var = d.d;
            ew4 ew4Var2 = bw4Var.d;
            ew4[] ew4VarArr2 = bw4Var.e;
            if (ew4Var == ew4Var2 && ew4VarArr.length == ew4VarArr2.length) {
                String str = d.c;
                String str2 = bw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < ew4VarArr.length; i++) {
                        if (ew4VarArr[i] == ew4VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return bw4Var;
    }

    public final ew4 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final bw4 d(bw4 bw4Var) {
        if (bw4Var == null) {
            return null;
        }
        byte b = bw4Var.a;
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
            bw4 bw4Var2 = (bw4) list.get(i);
            if (bw4Var2.a == b && bw4Var2.b == bw4Var.b) {
                return bw4Var2;
            }
        }
        return null;
    }
}

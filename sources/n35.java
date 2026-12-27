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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n35 {
    public static final n35 l = b(new n25[0], new n25[0], Collections.EMPTY_MAP, null, new m35("", "", "", "", null), null);
    public final n25[] a;
    public final n25[] b;
    public final Map c;
    public final m35 d;
    public final k25 e;
    public final k25 f;
    public final k25 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final n25[] k;

    public n35(n25[] n25VarArr, n25[] n25VarArr2, Map map, m35 m35Var, k25 k25Var, k25 k25Var2, k25 k25Var3, List list, List list2) {
        this.a = n25VarArr;
        this.b = n25VarArr2;
        this.c = map;
        this.d = m35Var;
        this.e = k25Var;
        this.f = k25Var2;
        this.g = k25Var3;
        this.h = list;
        this.i = list2;
        int length = n25VarArr.length + n25VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < n25VarArr.length ? n25VarArr[i] : n25VarArr2[i - n25VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        n25[] n25VarArr3 = new n25[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            n25VarArr3[i2] = i3 < n25VarArr.length ? n25VarArr[i3] : n25VarArr2[i3 - n25VarArr.length];
        }
        this.j = jArr2;
        this.k = n25VarArr3;
    }

    public static String a(String str, n25 n25Var, m35 m35Var) {
        String str2 = n25Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            fl2 fl2Var = m35Var.e;
            if (fl2Var != null) {
                synchronized (fl2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) fl2Var.c) == null || elapsedRealtime - fl2Var.b > 10000) {
                            fl2Var.c = an.g1();
                            fl2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i >= ((ArrayList) fl2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) fl2Var.c).get(i);
                            if (!substring.equals(file.getAbsolutePath())) {
                                i++;
                            } else if (i == 0) {
                                str3 = oo6.M0(2131748830, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? dk0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = oo6.M0(2131745402, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = oo6.M0(2131748830, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = m35Var.d;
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
        return m35Var.d;
    }

    public static n35 b(n25[] n25VarArr, n25[] n25VarArr2, Map map, String str, m35 m35Var, n35 n35Var) {
        int i;
        l35 l35Var;
        n25 n25Var;
        String str2;
        int i2;
        int i3;
        l35 l35Var2;
        n25 n25Var2;
        n25[] n25VarArr3 = n25VarArr;
        String str3 = m35Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = n25VarArr3.length;
        k25 k25Var = null;
        l35 l35Var3 = null;
        l35 l35Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            n25 n25Var3 = n25VarArr3[i4];
            if (l35Var3 == null) {
                l35Var3 = new l35(1, 0, m35Var.b, n25Var3, n25VarArr3.length);
                arrayList2.add(0, l35Var3);
            }
            if (l35Var4 == null) {
                l35Var2 = l35Var3;
                i2 = length;
                i3 = i4;
                n25Var2 = n25Var3;
                l35 l35Var5 = new l35(0, 0, str3, n25Var2, n25VarArr3.length + n25VarArr2.length);
                arrayList.add(0, l35Var5);
                l35Var4 = l35Var5;
            } else {
                i2 = length;
                i3 = i4;
                l35Var2 = l35Var3;
                n25Var2 = n25Var3;
            }
            l35Var2.a(n25Var2);
            String str4 = n25Var2.e;
            int i5 = n25Var2.b;
            l35Var4.a(n25Var2);
            l35 l35Var6 = (l35) hashMap.get(Integer.valueOf(i5));
            if (l35Var6 == null) {
                int i6 = n25Var2.b;
                l35Var6 = new l35(3, i6, a((String) map.get(Integer.valueOf(i6)), n25Var2, m35Var), n25Var2, 16);
                hashMap.put(Integer.valueOf(i5), l35Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(l35Var6);
                } else {
                    arrayList.add(0, l35Var6);
                    num = Integer.valueOf(i5);
                }
            }
            l35Var6.a(n25Var2);
            l35 l35Var7 = (l35) hashMap2.get(Integer.valueOf(i5));
            if (l35Var7 == null) {
                int i7 = n25Var2.b;
                l35Var7 = new l35(4, i7, a((String) map.get(Integer.valueOf(i7)), n25Var2, m35Var), n25Var2, 16);
                hashMap2.put(Integer.valueOf(i5), l35Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(l35Var7);
                } else {
                    arrayList2.add(0, l35Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            l35Var7.a(n25Var2);
            i4 = i3 + 1;
            n25VarArr3 = n25VarArr;
            l35Var3 = l35Var2;
            length = i2;
        }
        int length2 = n25VarArr2.length;
        l35 l35Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            n25 n25Var4 = n25VarArr2[i8];
            if (l35Var8 == null) {
                l35Var8 = new l35(2, 0, m35Var.c, n25Var4, n25VarArr2.length);
                int i9 = l35Var4 == null ? 0 : 1;
                if (l35Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), l35Var8);
            }
            l35 l35Var9 = l35Var8;
            if (l35Var4 == null) {
                i = length2;
                l35Var = l35Var3;
                n25Var = n25Var4;
                l35 l35Var10 = new l35(0, 0, str3, n25Var, n25VarArr2.length);
                arrayList.add(0, l35Var10);
                l35Var4 = l35Var10;
            } else {
                i = length2;
                l35Var = l35Var3;
                n25Var = n25Var4;
            }
            l35Var9.a(n25Var);
            int i10 = n25Var.b;
            l35Var4.a(n25Var);
            l35 l35Var11 = (l35) hashMap.get(Integer.valueOf(i10));
            if (l35Var11 == null) {
                int i11 = n25Var.b;
                l35Var11 = new l35(3, i11, a((String) map.get(Integer.valueOf(i11)), n25Var, m35Var), n25Var, 16);
                hashMap.put(Integer.valueOf(i10), l35Var11);
                if (num != null || str == null || (str2 = n25Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(l35Var11);
                } else {
                    arrayList.add(0, l35Var11);
                    num = Integer.valueOf(i10);
                }
            }
            l35Var11.a(n25Var);
            i8++;
            l35Var3 = l35Var;
            l35Var8 = l35Var9;
            length2 = i;
        }
        l35 l35Var12 = l35Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        k25 k25Var2 = null;
        k25 k25Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            l35 l35Var13 = (l35) arrayList.get(i12);
            byte b = l35Var13.a;
            k25 f = f(n35Var, l35Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (l35Var13 == l35Var4) {
                k25Var3 = f;
            } else if (l35Var13 == l35Var8) {
                k25Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            l35 l35Var14 = (l35) arrayList2.get(i13);
            k25 f2 = f(n35Var, l35Var14.b(false));
            arrayList4.add(f2);
            if (l35Var14 == l35Var12) {
                k25Var = f2;
            }
        }
        return new n35(n25VarArr, n25VarArr2, map, m35Var, k25Var3, k25Var, k25Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static n25[] e(n25[] n25VarArr, int i, n25[] n25VarArr2, int i2, int i3) {
        n25 n25Var;
        int i4;
        n25[] n25VarArr3 = new n25[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (n25.a(n25VarArr[i5], n25VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                n25Var = n25VarArr[i5];
            } else {
                int i8 = i5;
                n25Var = n25VarArr2[i2];
                i2++;
                i4 = i8;
            }
            n25VarArr3[i6] = n25Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            n25VarArr3[i6] = n25VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            n25VarArr3[i6] = n25VarArr2[i2];
            i6++;
            i2++;
        }
        return n25VarArr3;
    }

    public static k25 f(n35 n35Var, k25 k25Var) {
        k25 d = n35Var != null ? n35Var.d(k25Var) : null;
        if (d != null) {
            n25[] n25VarArr = d.e;
            n25 n25Var = d.d;
            n25 n25Var2 = k25Var.d;
            n25[] n25VarArr2 = k25Var.e;
            if (n25Var == n25Var2 && n25VarArr.length == n25VarArr2.length) {
                String str = d.c;
                String str2 = k25Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < n25VarArr.length; i++) {
                        if (n25VarArr[i] == n25VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return k25Var;
    }

    public final n25 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final k25 d(k25 k25Var) {
        if (k25Var == null) {
            return null;
        }
        byte b = k25Var.a;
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
            k25 k25Var2 = (k25) list.get(i);
            if (k25Var2.a == b && k25Var2.b == k25Var.b) {
                return k25Var2;
            }
        }
        return null;
    }
}

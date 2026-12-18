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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class p25 {
    public static final p25 l = b(new q15[0], new q15[0], Collections.EMPTY_MAP, null, new o25("", "", "", "", null), null);
    public final q15[] a;
    public final q15[] b;
    public final Map c;
    public final o25 d;
    public final n15 e;
    public final n15 f;
    public final n15 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final q15[] k;

    public p25(q15[] q15VarArr, q15[] q15VarArr2, Map map, o25 o25Var, n15 n15Var, n15 n15Var2, n15 n15Var3, List list, List list2) {
        this.a = q15VarArr;
        this.b = q15VarArr2;
        this.c = map;
        this.d = o25Var;
        this.e = n15Var;
        this.f = n15Var2;
        this.g = n15Var3;
        this.h = list;
        this.i = list2;
        int length = q15VarArr.length + q15VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < q15VarArr.length ? q15VarArr[i] : q15VarArr2[i - q15VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        q15[] q15VarArr3 = new q15[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            q15VarArr3[i2] = i3 < q15VarArr.length ? q15VarArr[i3] : q15VarArr2[i3 - q15VarArr.length];
        }
        this.j = jArr2;
        this.k = q15VarArr3;
    }

    public static String a(String str, q15 q15Var, o25 o25Var) {
        String str2 = q15Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            mk2 mk2Var = o25Var.e;
            if (mk2Var != null) {
                synchronized (mk2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) mk2Var.c) == null || elapsedRealtime - mk2Var.b > 10000) {
                            mk2Var.c = cm.f1();
                            mk2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i >= ((ArrayList) mk2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) mk2Var.c).get(i);
                            if (!substring.equals(file.getAbsolutePath())) {
                                i++;
                            } else if (i == 0) {
                                str3 = on6.M0(2131748873, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? gj0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = on6.M0(2131745444, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = on6.M0(2131748873, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = o25Var.d;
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
        return o25Var.d;
    }

    public static p25 b(q15[] q15VarArr, q15[] q15VarArr2, Map map, String str, o25 o25Var, p25 p25Var) {
        int i;
        n25 n25Var;
        q15 q15Var;
        String str2;
        int i2;
        int i3;
        n25 n25Var2;
        q15 q15Var2;
        q15[] q15VarArr3 = q15VarArr;
        String str3 = o25Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = q15VarArr3.length;
        n15 n15Var = null;
        n25 n25Var3 = null;
        n25 n25Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            q15 q15Var3 = q15VarArr3[i4];
            if (n25Var3 == null) {
                n25Var3 = new n25(1, 0, o25Var.b, q15Var3, q15VarArr3.length);
                arrayList2.add(0, n25Var3);
            }
            if (n25Var4 == null) {
                n25Var2 = n25Var3;
                i2 = length;
                i3 = i4;
                q15Var2 = q15Var3;
                n25 n25Var5 = new n25(0, 0, str3, q15Var2, q15VarArr3.length + q15VarArr2.length);
                arrayList.add(0, n25Var5);
                n25Var4 = n25Var5;
            } else {
                i2 = length;
                i3 = i4;
                n25Var2 = n25Var3;
                q15Var2 = q15Var3;
            }
            n25Var2.a(q15Var2);
            String str4 = q15Var2.e;
            int i5 = q15Var2.b;
            n25Var4.a(q15Var2);
            n25 n25Var6 = (n25) hashMap.get(Integer.valueOf(i5));
            if (n25Var6 == null) {
                int i6 = q15Var2.b;
                n25Var6 = new n25(3, i6, a((String) map.get(Integer.valueOf(i6)), q15Var2, o25Var), q15Var2, 16);
                hashMap.put(Integer.valueOf(i5), n25Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(n25Var6);
                } else {
                    arrayList.add(0, n25Var6);
                    num = Integer.valueOf(i5);
                }
            }
            n25Var6.a(q15Var2);
            n25 n25Var7 = (n25) hashMap2.get(Integer.valueOf(i5));
            if (n25Var7 == null) {
                int i7 = q15Var2.b;
                n25Var7 = new n25(4, i7, a((String) map.get(Integer.valueOf(i7)), q15Var2, o25Var), q15Var2, 16);
                hashMap2.put(Integer.valueOf(i5), n25Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(n25Var7);
                } else {
                    arrayList2.add(0, n25Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            n25Var7.a(q15Var2);
            i4 = i3 + 1;
            q15VarArr3 = q15VarArr;
            n25Var3 = n25Var2;
            length = i2;
        }
        int length2 = q15VarArr2.length;
        n25 n25Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            q15 q15Var4 = q15VarArr2[i8];
            if (n25Var8 == null) {
                n25Var8 = new n25(2, 0, o25Var.c, q15Var4, q15VarArr2.length);
                int i9 = n25Var4 == null ? 0 : 1;
                if (n25Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), n25Var8);
            }
            n25 n25Var9 = n25Var8;
            if (n25Var4 == null) {
                i = length2;
                n25Var = n25Var3;
                q15Var = q15Var4;
                n25 n25Var10 = new n25(0, 0, str3, q15Var, q15VarArr2.length);
                arrayList.add(0, n25Var10);
                n25Var4 = n25Var10;
            } else {
                i = length2;
                n25Var = n25Var3;
                q15Var = q15Var4;
            }
            n25Var9.a(q15Var);
            int i10 = q15Var.b;
            n25Var4.a(q15Var);
            n25 n25Var11 = (n25) hashMap.get(Integer.valueOf(i10));
            if (n25Var11 == null) {
                int i11 = q15Var.b;
                n25Var11 = new n25(3, i11, a((String) map.get(Integer.valueOf(i11)), q15Var, o25Var), q15Var, 16);
                hashMap.put(Integer.valueOf(i10), n25Var11);
                if (num != null || str == null || (str2 = q15Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(n25Var11);
                } else {
                    arrayList.add(0, n25Var11);
                    num = Integer.valueOf(i10);
                }
            }
            n25Var11.a(q15Var);
            i8++;
            n25Var3 = n25Var;
            n25Var8 = n25Var9;
            length2 = i;
        }
        n25 n25Var12 = n25Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        n15 n15Var2 = null;
        n15 n15Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            n25 n25Var13 = (n25) arrayList.get(i12);
            byte b = n25Var13.a;
            n15 f = f(p25Var, n25Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (n25Var13 == n25Var4) {
                n15Var3 = f;
            } else if (n25Var13 == n25Var8) {
                n15Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            n25 n25Var14 = (n25) arrayList2.get(i13);
            n15 f2 = f(p25Var, n25Var14.b(false));
            arrayList4.add(f2);
            if (n25Var14 == n25Var12) {
                n15Var = f2;
            }
        }
        return new p25(q15VarArr, q15VarArr2, map, o25Var, n15Var3, n15Var, n15Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static q15[] e(q15[] q15VarArr, int i, q15[] q15VarArr2, int i2, int i3) {
        q15 q15Var;
        int i4;
        q15[] q15VarArr3 = new q15[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (q15.a(q15VarArr[i5], q15VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                q15Var = q15VarArr[i5];
            } else {
                int i8 = i5;
                q15Var = q15VarArr2[i2];
                i2++;
                i4 = i8;
            }
            q15VarArr3[i6] = q15Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            q15VarArr3[i6] = q15VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            q15VarArr3[i6] = q15VarArr2[i2];
            i6++;
            i2++;
        }
        return q15VarArr3;
    }

    public static n15 f(p25 p25Var, n15 n15Var) {
        n15 d = p25Var != null ? p25Var.d(n15Var) : null;
        if (d != null) {
            q15[] q15VarArr = d.e;
            q15 q15Var = d.d;
            q15 q15Var2 = n15Var.d;
            q15[] q15VarArr2 = n15Var.e;
            if (q15Var == q15Var2 && q15VarArr.length == q15VarArr2.length) {
                String str = d.c;
                String str2 = n15Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < q15VarArr.length; i++) {
                        if (q15VarArr[i] == q15VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return n15Var;
    }

    public final q15 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final n15 d(n15 n15Var) {
        if (n15Var == null) {
            return null;
        }
        byte b = n15Var.a;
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
            n15 n15Var2 = (n15) list.get(i);
            if (n15Var2.a == b && n15Var2.b == n15Var.b) {
                return n15Var2;
            }
        }
        return null;
    }
}

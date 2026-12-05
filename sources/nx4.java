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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nx4 {
    public static final nx4 l = b(new nw4[0], new nw4[0], Collections.EMPTY_MAP, null, new mx4("", "", "", "", null), null);
    public final nw4[] a;
    public final nw4[] b;
    public final Map c;
    public final mx4 d;
    public final kw4 e;
    public final kw4 f;
    public final kw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final nw4[] k;

    public nx4(nw4[] nw4VarArr, nw4[] nw4VarArr2, Map map, mx4 mx4Var, kw4 kw4Var, kw4 kw4Var2, kw4 kw4Var3, List list, List list2) {
        this.a = nw4VarArr;
        this.b = nw4VarArr2;
        this.c = map;
        this.d = mx4Var;
        this.e = kw4Var;
        this.f = kw4Var2;
        this.g = kw4Var3;
        this.h = list;
        this.i = list2;
        int length = nw4VarArr.length + nw4VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < nw4VarArr.length ? nw4VarArr[i] : nw4VarArr2[i - nw4VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        nw4[] nw4VarArr3 = new nw4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            nw4VarArr3[i2] = i3 < nw4VarArr.length ? nw4VarArr[i3] : nw4VarArr2[i3 - nw4VarArr.length];
        }
        this.j = jArr2;
        this.k = nw4VarArr3;
    }

    public static String a(String str, nw4 nw4Var, mx4 mx4Var) {
        String str2 = nw4Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            oi2 oi2Var = mx4Var.e;
            if (oi2Var != null) {
                synchronized (oi2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) oi2Var.c) == null || elapsedRealtime - oi2Var.b > 10000) {
                            oi2Var.c = pl.e1();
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
                                str3 = ag6.M0(2131748934, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? ji0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = ag6.M0(2131745512, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = ag6.M0(2131748934, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = mx4Var.d;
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
        return mx4Var.d;
    }

    public static nx4 b(nw4[] nw4VarArr, nw4[] nw4VarArr2, Map map, String str, mx4 mx4Var, nx4 nx4Var) {
        int i;
        lx4 lx4Var;
        nw4 nw4Var;
        String str2;
        int i2;
        int i3;
        lx4 lx4Var2;
        nw4 nw4Var2;
        nw4[] nw4VarArr3 = nw4VarArr;
        String str3 = mx4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = nw4VarArr3.length;
        kw4 kw4Var = null;
        lx4 lx4Var3 = null;
        lx4 lx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            nw4 nw4Var3 = nw4VarArr3[i4];
            if (lx4Var3 == null) {
                lx4Var3 = new lx4(1, 0, mx4Var.b, nw4Var3, nw4VarArr3.length);
                arrayList2.add(0, lx4Var3);
            }
            if (lx4Var4 == null) {
                lx4Var2 = lx4Var3;
                i2 = length;
                i3 = i4;
                nw4Var2 = nw4Var3;
                lx4 lx4Var5 = new lx4(0, 0, str3, nw4Var2, nw4VarArr3.length + nw4VarArr2.length);
                arrayList.add(0, lx4Var5);
                lx4Var4 = lx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                lx4Var2 = lx4Var3;
                nw4Var2 = nw4Var3;
            }
            lx4Var2.a(nw4Var2);
            String str4 = nw4Var2.e;
            int i5 = nw4Var2.b;
            lx4Var4.a(nw4Var2);
            lx4 lx4Var6 = (lx4) hashMap.get(Integer.valueOf(i5));
            if (lx4Var6 == null) {
                int i6 = nw4Var2.b;
                lx4Var6 = new lx4(3, i6, a((String) map.get(Integer.valueOf(i6)), nw4Var2, mx4Var), nw4Var2, 16);
                hashMap.put(Integer.valueOf(i5), lx4Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(lx4Var6);
                } else {
                    arrayList.add(0, lx4Var6);
                    num = Integer.valueOf(i5);
                }
            }
            lx4Var6.a(nw4Var2);
            lx4 lx4Var7 = (lx4) hashMap2.get(Integer.valueOf(i5));
            if (lx4Var7 == null) {
                int i7 = nw4Var2.b;
                lx4Var7 = new lx4(4, i7, a((String) map.get(Integer.valueOf(i7)), nw4Var2, mx4Var), nw4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), lx4Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(lx4Var7);
                } else {
                    arrayList2.add(0, lx4Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            lx4Var7.a(nw4Var2);
            i4 = i3 + 1;
            nw4VarArr3 = nw4VarArr;
            lx4Var3 = lx4Var2;
            length = i2;
        }
        int length2 = nw4VarArr2.length;
        lx4 lx4Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            nw4 nw4Var4 = nw4VarArr2[i8];
            if (lx4Var8 == null) {
                lx4Var8 = new lx4(2, 0, mx4Var.c, nw4Var4, nw4VarArr2.length);
                int i9 = lx4Var4 == null ? 0 : 1;
                if (lx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), lx4Var8);
            }
            lx4 lx4Var9 = lx4Var8;
            if (lx4Var4 == null) {
                i = length2;
                lx4Var = lx4Var3;
                nw4Var = nw4Var4;
                lx4 lx4Var10 = new lx4(0, 0, str3, nw4Var, nw4VarArr2.length);
                arrayList.add(0, lx4Var10);
                lx4Var4 = lx4Var10;
            } else {
                i = length2;
                lx4Var = lx4Var3;
                nw4Var = nw4Var4;
            }
            lx4Var9.a(nw4Var);
            int i10 = nw4Var.b;
            lx4Var4.a(nw4Var);
            lx4 lx4Var11 = (lx4) hashMap.get(Integer.valueOf(i10));
            if (lx4Var11 == null) {
                int i11 = nw4Var.b;
                lx4Var11 = new lx4(3, i11, a((String) map.get(Integer.valueOf(i11)), nw4Var, mx4Var), nw4Var, 16);
                hashMap.put(Integer.valueOf(i10), lx4Var11);
                if (num != null || str == null || (str2 = nw4Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(lx4Var11);
                } else {
                    arrayList.add(0, lx4Var11);
                    num = Integer.valueOf(i10);
                }
            }
            lx4Var11.a(nw4Var);
            i8++;
            lx4Var3 = lx4Var;
            lx4Var8 = lx4Var9;
            length2 = i;
        }
        lx4 lx4Var12 = lx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        kw4 kw4Var2 = null;
        kw4 kw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            lx4 lx4Var13 = (lx4) arrayList.get(i12);
            byte b = lx4Var13.a;
            kw4 f = f(nx4Var, lx4Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (lx4Var13 == lx4Var4) {
                kw4Var3 = f;
            } else if (lx4Var13 == lx4Var8) {
                kw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            lx4 lx4Var14 = (lx4) arrayList2.get(i13);
            kw4 f2 = f(nx4Var, lx4Var14.b(false));
            arrayList4.add(f2);
            if (lx4Var14 == lx4Var12) {
                kw4Var = f2;
            }
        }
        return new nx4(nw4VarArr, nw4VarArr2, map, mx4Var, kw4Var3, kw4Var, kw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static nw4[] e(nw4[] nw4VarArr, int i, nw4[] nw4VarArr2, int i2, int i3) {
        nw4 nw4Var;
        int i4;
        nw4[] nw4VarArr3 = new nw4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (nw4.a(nw4VarArr[i5], nw4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                nw4Var = nw4VarArr[i5];
            } else {
                int i8 = i5;
                nw4Var = nw4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            nw4VarArr3[i6] = nw4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            nw4VarArr3[i6] = nw4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            nw4VarArr3[i6] = nw4VarArr2[i2];
            i6++;
            i2++;
        }
        return nw4VarArr3;
    }

    public static kw4 f(nx4 nx4Var, kw4 kw4Var) {
        kw4 d = nx4Var != null ? nx4Var.d(kw4Var) : null;
        if (d != null) {
            nw4[] nw4VarArr = d.e;
            nw4 nw4Var = d.d;
            nw4 nw4Var2 = kw4Var.d;
            nw4[] nw4VarArr2 = kw4Var.e;
            if (nw4Var == nw4Var2 && nw4VarArr.length == nw4VarArr2.length) {
                String str = d.c;
                String str2 = kw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < nw4VarArr.length; i++) {
                        if (nw4VarArr[i] == nw4VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return kw4Var;
    }

    public final nw4 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final kw4 d(kw4 kw4Var) {
        if (kw4Var == null) {
            return null;
        }
        byte b = kw4Var.a;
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
            kw4 kw4Var2 = (kw4) list.get(i);
            if (kw4Var2.a == b && kw4Var2.b == kw4Var.b) {
                return kw4Var2;
            }
        }
        return null;
    }
}

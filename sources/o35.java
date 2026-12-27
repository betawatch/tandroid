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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o35 {
    public static final o35 l = b(new o25[0], new o25[0], Collections.EMPTY_MAP, null, new n35("", "", "", "", null), null);
    public final o25[] a;
    public final o25[] b;
    public final Map c;
    public final n35 d;
    public final l25 e;
    public final l25 f;
    public final l25 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final o25[] k;

    public o35(o25[] o25VarArr, o25[] o25VarArr2, Map map, n35 n35Var, l25 l25Var, l25 l25Var2, l25 l25Var3, List list, List list2) {
        this.a = o25VarArr;
        this.b = o25VarArr2;
        this.c = map;
        this.d = n35Var;
        this.e = l25Var;
        this.f = l25Var2;
        this.g = l25Var3;
        this.h = list;
        this.i = list2;
        int length = o25VarArr.length + o25VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < o25VarArr.length ? o25VarArr[i] : o25VarArr2[i - o25VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        o25[] o25VarArr3 = new o25[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            o25VarArr3[i2] = i3 < o25VarArr.length ? o25VarArr[i3] : o25VarArr2[i3 - o25VarArr.length];
        }
        this.j = jArr2;
        this.k = o25VarArr3;
    }

    public static String a(String str, o25 o25Var, n35 n35Var) {
        String str2 = o25Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            gl2 gl2Var = n35Var.e;
            if (gl2Var != null) {
                synchronized (gl2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) gl2Var.c) == null || elapsedRealtime - gl2Var.b > 10000) {
                            gl2Var.c = an.g1();
                            gl2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i >= ((ArrayList) gl2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) gl2Var.c).get(i);
                            if (!substring.equals(file.getAbsolutePath())) {
                                i++;
                            } else if (i == 0) {
                                str3 = qo6.M0(2131748830, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? dk0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = qo6.M0(2131745402, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = qo6.M0(2131748830, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = n35Var.d;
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
        return n35Var.d;
    }

    public static o35 b(o25[] o25VarArr, o25[] o25VarArr2, Map map, String str, n35 n35Var, o35 o35Var) {
        int i;
        m35 m35Var;
        o25 o25Var;
        String str2;
        int i2;
        int i3;
        m35 m35Var2;
        o25 o25Var2;
        o25[] o25VarArr3 = o25VarArr;
        String str3 = n35Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = o25VarArr3.length;
        l25 l25Var = null;
        m35 m35Var3 = null;
        m35 m35Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            o25 o25Var3 = o25VarArr3[i4];
            if (m35Var3 == null) {
                m35Var3 = new m35(1, 0, n35Var.b, o25Var3, o25VarArr3.length);
                arrayList2.add(0, m35Var3);
            }
            if (m35Var4 == null) {
                m35Var2 = m35Var3;
                i2 = length;
                i3 = i4;
                o25Var2 = o25Var3;
                m35 m35Var5 = new m35(0, 0, str3, o25Var2, o25VarArr3.length + o25VarArr2.length);
                arrayList.add(0, m35Var5);
                m35Var4 = m35Var5;
            } else {
                i2 = length;
                i3 = i4;
                m35Var2 = m35Var3;
                o25Var2 = o25Var3;
            }
            m35Var2.a(o25Var2);
            String str4 = o25Var2.e;
            int i5 = o25Var2.b;
            m35Var4.a(o25Var2);
            m35 m35Var6 = (m35) hashMap.get(Integer.valueOf(i5));
            if (m35Var6 == null) {
                int i6 = o25Var2.b;
                m35Var6 = new m35(3, i6, a((String) map.get(Integer.valueOf(i6)), o25Var2, n35Var), o25Var2, 16);
                hashMap.put(Integer.valueOf(i5), m35Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(m35Var6);
                } else {
                    arrayList.add(0, m35Var6);
                    num = Integer.valueOf(i5);
                }
            }
            m35Var6.a(o25Var2);
            m35 m35Var7 = (m35) hashMap2.get(Integer.valueOf(i5));
            if (m35Var7 == null) {
                int i7 = o25Var2.b;
                m35Var7 = new m35(4, i7, a((String) map.get(Integer.valueOf(i7)), o25Var2, n35Var), o25Var2, 16);
                hashMap2.put(Integer.valueOf(i5), m35Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(m35Var7);
                } else {
                    arrayList2.add(0, m35Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            m35Var7.a(o25Var2);
            i4 = i3 + 1;
            o25VarArr3 = o25VarArr;
            m35Var3 = m35Var2;
            length = i2;
        }
        int length2 = o25VarArr2.length;
        m35 m35Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            o25 o25Var4 = o25VarArr2[i8];
            if (m35Var8 == null) {
                m35Var8 = new m35(2, 0, n35Var.c, o25Var4, o25VarArr2.length);
                int i9 = m35Var4 == null ? 0 : 1;
                if (m35Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), m35Var8);
            }
            m35 m35Var9 = m35Var8;
            if (m35Var4 == null) {
                i = length2;
                m35Var = m35Var3;
                o25Var = o25Var4;
                m35 m35Var10 = new m35(0, 0, str3, o25Var, o25VarArr2.length);
                arrayList.add(0, m35Var10);
                m35Var4 = m35Var10;
            } else {
                i = length2;
                m35Var = m35Var3;
                o25Var = o25Var4;
            }
            m35Var9.a(o25Var);
            int i10 = o25Var.b;
            m35Var4.a(o25Var);
            m35 m35Var11 = (m35) hashMap.get(Integer.valueOf(i10));
            if (m35Var11 == null) {
                int i11 = o25Var.b;
                m35Var11 = new m35(3, i11, a((String) map.get(Integer.valueOf(i11)), o25Var, n35Var), o25Var, 16);
                hashMap.put(Integer.valueOf(i10), m35Var11);
                if (num != null || str == null || (str2 = o25Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(m35Var11);
                } else {
                    arrayList.add(0, m35Var11);
                    num = Integer.valueOf(i10);
                }
            }
            m35Var11.a(o25Var);
            i8++;
            m35Var3 = m35Var;
            m35Var8 = m35Var9;
            length2 = i;
        }
        m35 m35Var12 = m35Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        l25 l25Var2 = null;
        l25 l25Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            m35 m35Var13 = (m35) arrayList.get(i12);
            byte b = m35Var13.a;
            l25 f = f(o35Var, m35Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (m35Var13 == m35Var4) {
                l25Var3 = f;
            } else if (m35Var13 == m35Var8) {
                l25Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            m35 m35Var14 = (m35) arrayList2.get(i13);
            l25 f2 = f(o35Var, m35Var14.b(false));
            arrayList4.add(f2);
            if (m35Var14 == m35Var12) {
                l25Var = f2;
            }
        }
        return new o35(o25VarArr, o25VarArr2, map, n35Var, l25Var3, l25Var, l25Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static o25[] e(o25[] o25VarArr, int i, o25[] o25VarArr2, int i2, int i3) {
        o25 o25Var;
        int i4;
        o25[] o25VarArr3 = new o25[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (o25.a(o25VarArr[i5], o25VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                o25Var = o25VarArr[i5];
            } else {
                int i8 = i5;
                o25Var = o25VarArr2[i2];
                i2++;
                i4 = i8;
            }
            o25VarArr3[i6] = o25Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            o25VarArr3[i6] = o25VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            o25VarArr3[i6] = o25VarArr2[i2];
            i6++;
            i2++;
        }
        return o25VarArr3;
    }

    public static l25 f(o35 o35Var, l25 l25Var) {
        l25 d = o35Var != null ? o35Var.d(l25Var) : null;
        if (d != null) {
            o25[] o25VarArr = d.e;
            o25 o25Var = d.d;
            o25 o25Var2 = l25Var.d;
            o25[] o25VarArr2 = l25Var.e;
            if (o25Var == o25Var2 && o25VarArr.length == o25VarArr2.length) {
                String str = d.c;
                String str2 = l25Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < o25VarArr.length; i++) {
                        if (o25VarArr[i] == o25VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return l25Var;
    }

    public final o25 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final l25 d(l25 l25Var) {
        if (l25Var == null) {
            return null;
        }
        byte b = l25Var.a;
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
            l25 l25Var2 = (l25) list.get(i);
            if (l25Var2.a == b && l25Var2.b == l25Var.b) {
                return l25Var2;
            }
        }
        return null;
    }
}

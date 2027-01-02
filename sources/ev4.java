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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ev4 {
    public static final ev4 l = b(new fu4[0], new fu4[0], Collections.EMPTY_MAP, null, new dv4("", "", "", "", null), null);
    public final fu4[] a;
    public final fu4[] b;
    public final Map c;
    public final dv4 d;
    public final cu4 e;
    public final cu4 f;
    public final cu4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final fu4[] k;

    public ev4(fu4[] fu4VarArr, fu4[] fu4VarArr2, Map map, dv4 dv4Var, cu4 cu4Var, cu4 cu4Var2, cu4 cu4Var3, List list, List list2) {
        this.a = fu4VarArr;
        this.b = fu4VarArr2;
        this.c = map;
        this.d = dv4Var;
        this.e = cu4Var;
        this.f = cu4Var2;
        this.g = cu4Var3;
        this.h = list;
        this.i = list2;
        int length = fu4VarArr.length + fu4VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < fu4VarArr.length ? fu4VarArr[i] : fu4VarArr2[i - fu4VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        fu4[] fu4VarArr3 = new fu4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            fu4VarArr3[i2] = i3 < fu4VarArr.length ? fu4VarArr[i3] : fu4VarArr2[i3 - fu4VarArr.length];
        }
        this.j = jArr2;
        this.k = fu4VarArr3;
    }

    public static String a(String str, fu4 fu4Var, dv4 dv4Var) {
        String str2 = fu4Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            mg2 mg2Var = dv4Var.e;
            if (mg2Var != null) {
                synchronized (mg2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) mg2Var.c) == null || elapsedRealtime - mg2Var.b > 10000) {
                            mg2Var.c = pm.g1();
                            mg2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i >= ((ArrayList) mg2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) mg2Var.c).get(i);
                            if (!substring.equals(file.getAbsolutePath())) {
                                i++;
                            } else if (i == 0) {
                                str3 = md6.M0(2131748830, null);
                            } else {
                                String h = Build.VERSION.SDK_INT >= 24 ? dj0.h(file) : null;
                                if (h == null || h.isEmpty()) {
                                    h = md6.M0(2131745369, null);
                                }
                                str3 = h;
                            }
                        }
                    } else {
                        str3 = md6.M0(2131748830, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = dv4Var.d;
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
        return dv4Var.d;
    }

    public static ev4 b(fu4[] fu4VarArr, fu4[] fu4VarArr2, Map map, String str, dv4 dv4Var, ev4 ev4Var) {
        int i;
        cv4 cv4Var;
        fu4 fu4Var;
        String str2;
        int i2;
        int i3;
        cv4 cv4Var2;
        fu4 fu4Var2;
        fu4[] fu4VarArr3 = fu4VarArr;
        String str3 = dv4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = fu4VarArr3.length;
        cu4 cu4Var = null;
        cv4 cv4Var3 = null;
        cv4 cv4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            fu4 fu4Var3 = fu4VarArr3[i4];
            if (cv4Var3 == null) {
                cv4Var3 = new cv4(1, 0, dv4Var.b, fu4Var3, fu4VarArr3.length);
                arrayList2.add(0, cv4Var3);
            }
            if (cv4Var4 == null) {
                cv4Var2 = cv4Var3;
                i2 = length;
                i3 = i4;
                fu4Var2 = fu4Var3;
                cv4 cv4Var5 = new cv4(0, 0, str3, fu4Var2, fu4VarArr3.length + fu4VarArr2.length);
                arrayList.add(0, cv4Var5);
                cv4Var4 = cv4Var5;
            } else {
                i2 = length;
                i3 = i4;
                cv4Var2 = cv4Var3;
                fu4Var2 = fu4Var3;
            }
            cv4Var2.a(fu4Var2);
            String str4 = fu4Var2.e;
            int i5 = fu4Var2.b;
            cv4Var4.a(fu4Var2);
            cv4 cv4Var6 = (cv4) hashMap.get(Integer.valueOf(i5));
            if (cv4Var6 == null) {
                int i6 = fu4Var2.b;
                cv4Var6 = new cv4(3, i6, a((String) map.get(Integer.valueOf(i6)), fu4Var2, dv4Var), fu4Var2, 16);
                hashMap.put(Integer.valueOf(i5), cv4Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(cv4Var6);
                } else {
                    arrayList.add(0, cv4Var6);
                    num = Integer.valueOf(i5);
                }
            }
            cv4Var6.a(fu4Var2);
            cv4 cv4Var7 = (cv4) hashMap2.get(Integer.valueOf(i5));
            if (cv4Var7 == null) {
                int i7 = fu4Var2.b;
                cv4Var7 = new cv4(4, i7, a((String) map.get(Integer.valueOf(i7)), fu4Var2, dv4Var), fu4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), cv4Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(cv4Var7);
                } else {
                    arrayList2.add(0, cv4Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            cv4Var7.a(fu4Var2);
            i4 = i3 + 1;
            fu4VarArr3 = fu4VarArr;
            cv4Var3 = cv4Var2;
            length = i2;
        }
        int length2 = fu4VarArr2.length;
        cv4 cv4Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            fu4 fu4Var4 = fu4VarArr2[i8];
            if (cv4Var8 == null) {
                cv4Var8 = new cv4(2, 0, dv4Var.c, fu4Var4, fu4VarArr2.length);
                int i9 = cv4Var4 == null ? 0 : 1;
                if (cv4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), cv4Var8);
            }
            cv4 cv4Var9 = cv4Var8;
            if (cv4Var4 == null) {
                i = length2;
                cv4Var = cv4Var3;
                fu4Var = fu4Var4;
                cv4 cv4Var10 = new cv4(0, 0, str3, fu4Var, fu4VarArr2.length);
                arrayList.add(0, cv4Var10);
                cv4Var4 = cv4Var10;
            } else {
                i = length2;
                cv4Var = cv4Var3;
                fu4Var = fu4Var4;
            }
            cv4Var9.a(fu4Var);
            int i10 = fu4Var.b;
            cv4Var4.a(fu4Var);
            cv4 cv4Var11 = (cv4) hashMap.get(Integer.valueOf(i10));
            if (cv4Var11 == null) {
                int i11 = fu4Var.b;
                cv4Var11 = new cv4(3, i11, a((String) map.get(Integer.valueOf(i11)), fu4Var, dv4Var), fu4Var, 16);
                hashMap.put(Integer.valueOf(i10), cv4Var11);
                if (num != null || str == null || (str2 = fu4Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(cv4Var11);
                } else {
                    arrayList.add(0, cv4Var11);
                    num = Integer.valueOf(i10);
                }
            }
            cv4Var11.a(fu4Var);
            i8++;
            cv4Var3 = cv4Var;
            cv4Var8 = cv4Var9;
            length2 = i;
        }
        cv4 cv4Var12 = cv4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        cu4 cu4Var2 = null;
        cu4 cu4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            cv4 cv4Var13 = (cv4) arrayList.get(i12);
            byte b = cv4Var13.a;
            cu4 f = f(ev4Var, cv4Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (cv4Var13 == cv4Var4) {
                cu4Var3 = f;
            } else if (cv4Var13 == cv4Var8) {
                cu4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            cv4 cv4Var14 = (cv4) arrayList2.get(i13);
            cu4 f2 = f(ev4Var, cv4Var14.b(false));
            arrayList4.add(f2);
            if (cv4Var14 == cv4Var12) {
                cu4Var = f2;
            }
        }
        return new ev4(fu4VarArr, fu4VarArr2, map, dv4Var, cu4Var3, cu4Var, cu4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static fu4[] e(fu4[] fu4VarArr, int i, fu4[] fu4VarArr2, int i2, int i3) {
        fu4 fu4Var;
        int i4;
        fu4[] fu4VarArr3 = new fu4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (fu4.a(fu4VarArr[i5], fu4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                fu4Var = fu4VarArr[i5];
            } else {
                int i8 = i5;
                fu4Var = fu4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            fu4VarArr3[i6] = fu4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            fu4VarArr3[i6] = fu4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            fu4VarArr3[i6] = fu4VarArr2[i2];
            i6++;
            i2++;
        }
        return fu4VarArr3;
    }

    public static cu4 f(ev4 ev4Var, cu4 cu4Var) {
        cu4 d = ev4Var != null ? ev4Var.d(cu4Var) : null;
        if (d != null) {
            fu4[] fu4VarArr = d.e;
            fu4 fu4Var = d.d;
            fu4 fu4Var2 = cu4Var.d;
            fu4[] fu4VarArr2 = cu4Var.e;
            if (fu4Var == fu4Var2 && fu4VarArr.length == fu4VarArr2.length) {
                String str = d.c;
                String str2 = cu4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < fu4VarArr.length; i++) {
                        if (fu4VarArr[i] == fu4VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return cu4Var;
    }

    public final fu4 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final cu4 d(cu4 cu4Var) {
        if (cu4Var == null) {
            return null;
        }
        byte b = cu4Var.a;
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
            cu4 cu4Var2 = (cu4) list.get(i);
            if (cu4Var2.a == b && cu4Var2.b == cu4Var.b) {
                return cu4Var2;
            }
        }
        return null;
    }
}

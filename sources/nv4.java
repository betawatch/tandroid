// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nv4 {
    public static final nv4 l = a(new ou4[0], new ou4[0], Collections.EMPTY_MAP, null, new mv4("", "", ""), null);
    public final ou4[] a;
    public final ou4[] b;
    public final Map c;
    public final mv4 d;
    public final lu4 e;
    public final lu4 f;
    public final lu4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final ou4[] k;

    public nv4(ou4[] ou4VarArr, ou4[] ou4VarArr2, Map map, mv4 mv4Var, lu4 lu4Var, lu4 lu4Var2, lu4 lu4Var3, List list, List list2) {
        this.a = ou4VarArr;
        this.b = ou4VarArr2;
        this.c = map;
        this.d = mv4Var;
        this.e = lu4Var;
        this.f = lu4Var2;
        this.g = lu4Var3;
        this.h = list;
        this.i = list2;
        int length = ou4VarArr.length + ou4VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < ou4VarArr.length ? ou4VarArr[i] : ou4VarArr2[i - ou4VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        ou4[] ou4VarArr3 = new ou4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            ou4VarArr3[i2] = i3 < ou4VarArr.length ? ou4VarArr[i3] : ou4VarArr2[i3 - ou4VarArr.length];
        }
        this.j = jArr2;
        this.k = ou4VarArr3;
    }

    public static nv4 a(ou4[] ou4VarArr, ou4[] ou4VarArr2, Map map, String str, mv4 mv4Var, nv4 nv4Var) {
        int i;
        lv4 lv4Var;
        ou4 ou4Var;
        String str2;
        int i2;
        int i3;
        lv4 lv4Var2;
        ou4 ou4Var2;
        ou4[] ou4VarArr3 = ou4VarArr;
        String str3 = mv4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = ou4VarArr3.length;
        lu4 lu4Var = null;
        lv4 lv4Var3 = null;
        lv4 lv4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            ou4 ou4Var3 = ou4VarArr3[i4];
            if (lv4Var3 == null) {
                lv4Var3 = new lv4(1, 0, mv4Var.b, ou4Var3, ou4VarArr3.length);
                arrayList2.add(0, lv4Var3);
            }
            if (lv4Var4 == null) {
                lv4Var2 = lv4Var3;
                i2 = length;
                i3 = i4;
                ou4Var2 = ou4Var3;
                lv4 lv4Var5 = new lv4(0, 0, str3, ou4Var2, ou4VarArr3.length + ou4VarArr2.length);
                arrayList.add(0, lv4Var5);
                lv4Var4 = lv4Var5;
            } else {
                i2 = length;
                i3 = i4;
                lv4Var2 = lv4Var3;
                ou4Var2 = ou4Var3;
            }
            lv4Var2.a(ou4Var2);
            String str4 = ou4Var2.e;
            int i5 = ou4Var2.b;
            lv4Var4.a(ou4Var2);
            lv4 lv4Var6 = (lv4) hashMap.get(Integer.valueOf(i5));
            if (lv4Var6 == null) {
                int i6 = ou4Var2.b;
                lv4Var6 = new lv4(3, i6, (String) map.get(Integer.valueOf(i6)), ou4Var2, 16);
                hashMap.put(Integer.valueOf(i5), lv4Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(lv4Var6);
                } else {
                    arrayList.add(0, lv4Var6);
                    num = Integer.valueOf(i5);
                }
            }
            lv4Var6.a(ou4Var2);
            lv4 lv4Var7 = (lv4) hashMap2.get(Integer.valueOf(i5));
            if (lv4Var7 == null) {
                int i7 = ou4Var2.b;
                lv4Var7 = new lv4(4, i7, (String) map.get(Integer.valueOf(i7)), ou4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), lv4Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(lv4Var7);
                } else {
                    arrayList2.add(0, lv4Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            lv4Var7.a(ou4Var2);
            i4 = i3 + 1;
            ou4VarArr3 = ou4VarArr;
            lv4Var3 = lv4Var2;
            length = i2;
        }
        int length2 = ou4VarArr2.length;
        lv4 lv4Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            ou4 ou4Var4 = ou4VarArr2[i8];
            if (lv4Var8 == null) {
                lv4Var8 = new lv4(2, 0, mv4Var.c, ou4Var4, ou4VarArr2.length);
                int i9 = lv4Var4 == null ? 0 : 1;
                if (lv4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), lv4Var8);
            }
            lv4 lv4Var9 = lv4Var8;
            if (lv4Var4 == null) {
                i = length2;
                lv4Var = lv4Var3;
                ou4Var = ou4Var4;
                lv4 lv4Var10 = new lv4(0, 0, str3, ou4Var, ou4VarArr2.length);
                arrayList.add(0, lv4Var10);
                lv4Var4 = lv4Var10;
            } else {
                i = length2;
                lv4Var = lv4Var3;
                ou4Var = ou4Var4;
            }
            lv4Var9.a(ou4Var);
            int i10 = ou4Var.b;
            lv4Var4.a(ou4Var);
            lv4 lv4Var11 = (lv4) hashMap.get(Integer.valueOf(i10));
            if (lv4Var11 == null) {
                int i11 = ou4Var.b;
                lv4Var11 = new lv4(3, i11, (String) map.get(Integer.valueOf(i11)), ou4Var, 16);
                hashMap.put(Integer.valueOf(i10), lv4Var11);
                if (num != null || str == null || (str2 = ou4Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(lv4Var11);
                } else {
                    arrayList.add(0, lv4Var11);
                    num = Integer.valueOf(i10);
                }
            }
            lv4Var11.a(ou4Var);
            i8++;
            lv4Var3 = lv4Var;
            lv4Var8 = lv4Var9;
            length2 = i;
        }
        lv4 lv4Var12 = lv4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        lu4 lu4Var2 = null;
        lu4 lu4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            lv4 lv4Var13 = (lv4) arrayList.get(i12);
            byte b = lv4Var13.a;
            lu4 e = e(nv4Var, lv4Var13.b(b == 0 || b == 3));
            arrayList3.add(e);
            if (lv4Var13 == lv4Var4) {
                lu4Var3 = e;
            } else if (lv4Var13 == lv4Var8) {
                lu4Var2 = e;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            lv4 lv4Var14 = (lv4) arrayList2.get(i13);
            lu4 e2 = e(nv4Var, lv4Var14.b(false));
            arrayList4.add(e2);
            if (lv4Var14 == lv4Var12) {
                lu4Var = e2;
            }
        }
        return new nv4(ou4VarArr, ou4VarArr2, map, mv4Var, lu4Var3, lu4Var, lu4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static ou4[] d(ou4[] ou4VarArr, int i, ou4[] ou4VarArr2, int i2, int i3) {
        ou4 ou4Var;
        int i4;
        ou4[] ou4VarArr3 = new ou4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (ou4.a(ou4VarArr[i5], ou4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                ou4Var = ou4VarArr[i5];
            } else {
                int i8 = i5;
                ou4Var = ou4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            ou4VarArr3[i6] = ou4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            ou4VarArr3[i6] = ou4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            ou4VarArr3[i6] = ou4VarArr2[i2];
            i6++;
            i2++;
        }
        return ou4VarArr3;
    }

    public static lu4 e(nv4 nv4Var, lu4 lu4Var) {
        lu4 c = nv4Var != null ? nv4Var.c(lu4Var) : null;
        if (c != null) {
            ou4[] ou4VarArr = c.e;
            ou4 ou4Var = c.d;
            ou4 ou4Var2 = lu4Var.d;
            ou4[] ou4VarArr2 = lu4Var.e;
            if (ou4Var == ou4Var2 && ou4VarArr.length == ou4VarArr2.length) {
                String str = c.c;
                String str2 = lu4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < ou4VarArr.length; i++) {
                        if (ou4VarArr[i] == ou4VarArr2[i]) {
                        }
                    }
                    return c;
                }
            }
        }
        return lu4Var;
    }

    public final ou4 b(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final lu4 c(lu4 lu4Var) {
        if (lu4Var == null) {
            return null;
        }
        byte b = lu4Var.a;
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
            lu4 lu4Var2 = (lu4) list.get(i);
            if (lu4Var2.a == b && lu4Var2.b == lu4Var.b) {
                return lu4Var2;
            }
        }
        return null;
    }
}

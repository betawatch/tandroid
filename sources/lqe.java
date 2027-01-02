// default package

import j$.util.Comparator$-CC;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class lqe {
    public final kkc a;
    public int b;
    public int c;
    public dlc[][] d;
    public int[][] e;
    public int[][] f;
    public final ArrayList g = new ArrayList();

    public lqe(kkc kkcVar) {
        this.a = kkcVar;
        i();
    }

    public static void c(dlc dlcVar, String str) {
        psc pscVar = new psc();
        pscVar.text_plain = str;
        dlcVar.text = pscVar;
        int i = dlcVar.colspan;
        int i2 = dlcVar.flags;
        int i3 = i > 1 ? i2 | 2 : i2 & (-3);
        dlcVar.flags = i3;
        dlcVar.flags = dlcVar.rowspan > 1 ? i3 | 4 : i3 & (-5);
    }

    public static void d(dlc dlcVar, CharSequence charSequence) {
        dlcVar.text = gqg.f(charSequence);
        int i = dlcVar.colspan;
        int i2 = dlcVar.flags;
        int i3 = i > 1 ? i2 | 2 : i2 & (-3);
        dlcVar.flags = i3;
        dlcVar.flags = dlcVar.rowspan > 1 ? i3 | 4 : i3 & (-5);
    }

    public static int[][] e(int[][] iArr, int i) {
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr.length, i);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int[] iArr3 = iArr[i2];
            int length = iArr3.length;
            System.arraycopy(iArr3, 0, iArr2[i2], 0, length);
            while (length < i) {
                iArr2[i2][length] = -1;
                length++;
            }
        }
        return iArr2;
    }

    public static dlc f() {
        dlc dlcVar = new dlc();
        c(dlcVar, "");
        return dlcVar;
    }

    public static String g(dlc dlcVar) {
        qrc qrcVar;
        return (dlcVar == null || (qrcVar = dlcVar.text) == null) ? "" : gqg.l(qrcVar);
    }

    public static CharSequence h(dlc dlcVar) {
        qrc qrcVar;
        return (dlcVar == null || (qrcVar = dlcVar.text) == null) ? "" : gqg.r(qrcVar, null, true);
    }

    public static void k(dlc dlcVar, int i) {
        if (dlcVar == null) {
            return;
        }
        dlcVar.align_center = i == 1;
        dlcVar.align_right = i == 2;
    }

    public static void l(dlc dlcVar, int i) {
        if (dlcVar == null) {
            return;
        }
        dlcVar.valign_middle = i == 1;
        dlcVar.valign_bottom = i == 2;
    }

    public static int m(dlc dlcVar) {
        int i = dlcVar.colspan;
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public static int n(dlc dlcVar) {
        int i = dlcVar.rowspan;
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public final int a(dlc dlcVar) {
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.d[i][i2] == dlcVar) {
                    return this.f[i][i2];
                }
            }
        }
        return -1;
    }

    public final int b(dlc dlcVar) {
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.d[i][i2] == dlcVar) {
                    return this.e[i][i2];
                }
            }
        }
        return -1;
    }

    public final void i() {
        int i;
        int i2;
        dlc dlcVar;
        int i3;
        int i4;
        kkc kkcVar = this.a;
        ArrayList<elc> arrayList = kkcVar.rows;
        int i5 = 0;
        this.b = arrayList == null ? 0 : arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = this.b;
            if (i6 >= i) {
                break;
            }
            elc elcVar = kkcVar.rows.get(i6);
            int i8 = 0;
            for (int i9 = 0; i9 < elcVar.cells.size(); i9++) {
                i8 += m(elcVar.cells.get(i9));
            }
            if (i8 > i7) {
                i7 = i8;
            }
            i6++;
        }
        int i10 = 1;
        dlc[][] dlcVarArr = (dlc[][]) Array.newInstance((Class<?>) dlc.class, Math.max(i, 1), Math.max(i7, 1));
        int[] iArr = {Math.max(this.b, 1), Math.max(i7, 1)};
        Class cls = Integer.TYPE;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, iArr);
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, Math.max(this.b, 1), Math.max(i7, 1));
        for (int i11 = 0; i11 < iArr2.length; i11++) {
            for (int i12 = 0; i12 < iArr2[0].length; i12++) {
                iArr2[i11][i12] = -1;
                iArr3[i11][i12] = -1;
            }
        }
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i2 = this.b;
            if (i13 >= i2) {
                break;
            }
            elc elcVar2 = kkcVar.rows.get(i13);
            int i15 = i10;
            int i16 = i5;
            int i17 = i16;
            while (i16 < elcVar2.cells.size()) {
                dlc dlcVar2 = elcVar2.cells.get(i16);
                int m = m(dlcVar2);
                int i18 = i5;
                int i19 = dlcVar2.rowspan;
                if (i19 == 0) {
                    i19 = i15;
                }
                while (i17 < i7 && dlcVarArr[i13][i17] != null) {
                    i17++;
                }
                int i20 = i17 + m;
                if (i20 > i7) {
                    i7 = Math.max(i20, i7 << 1);
                    dlcVar = dlcVar2;
                    int length = dlcVarArr.length;
                    i3 = i19;
                    int[] iArr4 = new int[2];
                    iArr4[i15] = i7;
                    iArr4[i18] = length;
                    dlc[][] dlcVarArr2 = (dlc[][]) Array.newInstance((Class<?>) dlc.class, iArr4);
                    int i21 = i18;
                    while (i21 < dlcVarArr.length) {
                        dlc[] dlcVarArr3 = dlcVarArr[i21];
                        int i22 = i21;
                        int i23 = i13;
                        int i24 = i18;
                        System.arraycopy(dlcVarArr3, i24, dlcVarArr2[i22], i24, dlcVarArr3.length);
                        i21 = i22 + 1;
                        dlcVarArr = dlcVarArr;
                        i13 = i23;
                        i18 = 0;
                    }
                    i4 = i13;
                    iArr2 = e(iArr2, i7);
                    iArr3 = e(iArr3, i7);
                    dlcVarArr = dlcVarArr2;
                } else {
                    dlcVar = dlcVar2;
                    i3 = i19;
                    i4 = i13;
                }
                for (int i25 = i4; i25 < i4 + i3 && i25 < this.b; i25++) {
                    for (int i26 = i17; i26 < i20; i26++) {
                        dlcVarArr[i25][i26] = dlcVar;
                        iArr2[i25][i26] = i4;
                        iArr3[i25][i26] = i17;
                    }
                }
                if (i20 > i14) {
                    i14 = i20;
                }
                i16++;
                i17 = i20;
                i13 = i4;
                i5 = 0;
            }
            i13++;
            i10 = i15;
            i5 = 0;
        }
        this.c = i14;
        int max = Math.max(i2, i10);
        int[] iArr5 = new int[2];
        iArr5[i10] = Math.max(this.c, i10);
        iArr5[0] = max;
        this.d = (dlc[][]) Array.newInstance((Class<?>) dlc.class, iArr5);
        int max2 = Math.max(this.b, i10);
        int[] iArr6 = new int[2];
        iArr6[i10] = Math.max(this.c, i10);
        iArr6[0] = max2;
        this.e = (int[][]) Array.newInstance((Class<?>) cls, iArr6);
        int max3 = Math.max(this.b, i10);
        int[] iArr7 = new int[2];
        iArr7[i10] = Math.max(this.c, i10);
        iArr7[0] = max3;
        this.f = (int[][]) Array.newInstance((Class<?>) cls, iArr7);
        for (int i27 = 0; i27 < this.b; i27++) {
            for (int i28 = 0; i28 < this.c; i28++) {
                dlc[][] dlcVarArr4 = this.d;
                dlcVarArr4[i27][i28] = dlcVarArr[i27][i28];
                this.e[i27][i28] = iArr2[i27][i28];
                this.f[i27][i28] = iArr3[i27][i28];
                if (dlcVarArr4[i27][i28] == null) {
                    dlc f = f();
                    this.d[i27][i28] = f;
                    this.e[i27][i28] = i27;
                    this.f[i27][i28] = i28;
                    kkcVar.rows.get(i27).cells.add(f);
                }
            }
        }
        ArrayList arrayList2 = this.g;
        arrayList2.clear();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i29 = 0; i29 < this.b; i29++) {
            int i30 = 0;
            while (true) {
                int i31 = this.c;
                if (i30 < i31) {
                    if (i29 >= 0 && i30 >= 0 && i29 < this.b && i30 < i31 && this.e[i29][i30] == i29 && this.f[i29][i30] == i30 && linkedHashSet.add(this.d[i29][i30])) {
                        arrayList2.add(this.d[i29][i30]);
                    }
                    i30++;
                }
            }
        }
    }

    public final void j(IdentityHashMap identityHashMap, int i) {
        kkc kkcVar = this.a;
        kkcVar.rows.clear();
        for (int i2 = 0; i2 < i; i2++) {
            elc elcVar = new elc();
            elcVar.cells = new ArrayList<>();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : identityHashMap.entrySet()) {
                if (((int[]) entry.getValue())[0] == i2) {
                    arrayList.add((dlc) entry.getKey());
                }
            }
            Collections.sort(arrayList, Comparator$-CC.comparingInt(new do1(identityHashMap, (byte) 3)));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                dlc dlcVar = (dlc) obj;
                int[] iArr = (int[]) identityHashMap.get(dlcVar);
                int i4 = iArr[2];
                if (i4 <= 1) {
                    i4 = 0;
                }
                dlcVar.rowspan = i4;
                int i5 = iArr[3];
                if (i5 <= 1) {
                    i5 = 0;
                }
                dlcVar.colspan = i5;
                int i6 = dlcVar.flags;
                int i7 = i4 != 0 ? i6 | 4 : i6 & (-5);
                dlcVar.flags = i7;
                dlcVar.flags = i5 != 0 ? i7 | 2 : i7 & (-3);
                elcVar.cells.add(dlcVar);
            }
            kkcVar.rows.add(elcVar);
        }
    }

    public final boolean o(dlc dlcVar) {
        int b = b(dlcVar);
        int a = a(dlcVar);
        if (b >= 0 && a >= 0) {
            int i = dlcVar.rowspan;
            if (i == 0) {
                i = 1;
            }
            int i2 = dlcVar.colspan;
            if (i2 == 0) {
                i2 = 1;
            }
            if (i > 1 || i2 > 1) {
                dlcVar.rowspan = 0;
                dlcVar.colspan = 0;
                dlcVar.flags &= -7;
                for (int i3 = b; i3 < b + i && i3 < this.b; i3++) {
                    elc elcVar = this.a.rows.get(i3);
                    ArrayList arrayList = new ArrayList();
                    ArrayList<dlc> arrayList2 = elcVar.cells;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        dlc dlcVar2 = arrayList2.get(i4);
                        i4++;
                        dlc dlcVar3 = dlcVar2;
                        arrayList.add(new Object[]{dlcVar3, Integer.valueOf(a(dlcVar3))});
                    }
                    for (int i5 = a; i5 < a + i2; i5++) {
                        if (i3 != b || i5 != a) {
                            dlc dlcVar4 = new dlc();
                            dlcVar4.header = dlcVar.header;
                            dlcVar4.align_center = dlcVar.align_center;
                            dlcVar4.align_right = dlcVar.align_right;
                            dlcVar4.valign_middle = dlcVar.valign_middle;
                            dlcVar4.valign_bottom = dlcVar.valign_bottom;
                            c(dlcVar4, "");
                            arrayList.add(new Object[]{dlcVar4, Integer.valueOf(i5)});
                        }
                    }
                    Collections.sort(arrayList, Comparator$-CC.comparingInt(new vn((byte) 22)));
                    elcVar.cells.clear();
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        elcVar.cells.add((dlc) ((Object[]) obj)[0]);
                    }
                }
                i();
                return true;
            }
        }
        return false;
    }
}

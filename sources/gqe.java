// default package

import j$.util.Comparator$-CC;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class gqe {
    public final slc a;
    public int b;
    public int c;
    public kmc[][] d;
    public int[][] e;
    public int[][] f;
    public final ArrayList g = new ArrayList();

    public gqe(slc slcVar) {
        this.a = slcVar;
        i();
    }

    public static void c(kmc kmcVar, String str) {
        ssc sscVar = new ssc();
        sscVar.text_plain = str;
        kmcVar.text = sscVar;
        int i = kmcVar.flags;
        int i2 = i | 128;
        kmcVar.flags = i2;
        int i3 = kmcVar.colspan > 1 ? i | ws7.N1 : i2 & (-3);
        kmcVar.flags = i3;
        kmcVar.flags = kmcVar.rowspan > 1 ? i3 | 4 : i3 & (-5);
    }

    public static void d(kmc kmcVar, CharSequence charSequence) {
        kmcVar.text = eq9.f(charSequence);
        int i = kmcVar.flags;
        int i2 = i | 128;
        kmcVar.flags = i2;
        int i3 = kmcVar.colspan > 1 ? i | ws7.N1 : i2 & (-3);
        kmcVar.flags = i3;
        kmcVar.flags = kmcVar.rowspan > 1 ? i3 | 4 : i3 & (-5);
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

    public static kmc f() {
        kmc kmcVar = new kmc();
        c(kmcVar, "");
        return kmcVar;
    }

    public static String g(kmc kmcVar) {
        urc urcVar;
        return (kmcVar == null || (urcVar = kmcVar.text) == null) ? "" : eq9.l(urcVar);
    }

    public static CharSequence h(kmc kmcVar) {
        urc urcVar;
        return (kmcVar == null || (urcVar = kmcVar.text) == null) ? "" : eq9.r(urcVar, null, true);
    }

    public static void k(kmc kmcVar, int i) {
        if (kmcVar == null) {
            return;
        }
        boolean z = i == 1;
        kmcVar.align_center = z;
        boolean z2 = i == 2;
        kmcVar.align_right = z2;
        int i2 = kmcVar.flags;
        int i3 = z ? i2 | 8 : i2 & (-9);
        kmcVar.flags = i3;
        kmcVar.flags = z2 ? i3 | 16 : i3 & (-17);
    }

    public static void l(kmc kmcVar, boolean z) {
        if (kmcVar == null) {
            return;
        }
        kmcVar.header = z;
        int i = kmcVar.flags;
        kmcVar.flags = z ? i | 1 : i & (-2);
    }

    public static void m(kmc kmcVar, int i) {
        if (kmcVar == null) {
            return;
        }
        boolean z = i == 1;
        kmcVar.valign_middle = z;
        boolean z2 = i == 2;
        kmcVar.valign_bottom = z2;
        int i2 = kmcVar.flags;
        int i3 = z ? i2 | 32 : i2 & (-33);
        kmcVar.flags = i3;
        kmcVar.flags = z2 ? i3 | 64 : i3 & (-65);
    }

    public static int n(kmc kmcVar) {
        int i = kmcVar.colspan;
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public static int o(kmc kmcVar) {
        int i = kmcVar.rowspan;
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public final int a(kmc kmcVar) {
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.d[i][i2] == kmcVar) {
                    return this.f[i][i2];
                }
            }
        }
        return -1;
    }

    public final int b(kmc kmcVar) {
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.d[i][i2] == kmcVar) {
                    return this.e[i][i2];
                }
            }
        }
        return -1;
    }

    public final void i() {
        int i;
        int i2;
        kmc kmcVar;
        int i3;
        int i4;
        slc slcVar = this.a;
        ArrayList<lmc> arrayList = slcVar.rows;
        int i5 = 0;
        this.b = arrayList == null ? 0 : arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = this.b;
            if (i6 >= i) {
                break;
            }
            lmc lmcVar = slcVar.rows.get(i6);
            int i8 = 0;
            for (int i9 = 0; i9 < lmcVar.cells.size(); i9++) {
                i8 += n(lmcVar.cells.get(i9));
            }
            if (i8 > i7) {
                i7 = i8;
            }
            i6++;
        }
        int i10 = 1;
        kmc[][] kmcVarArr = (kmc[][]) Array.newInstance((Class<?>) kmc.class, Math.max(i, 1), Math.max(i7, 1));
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
            lmc lmcVar2 = slcVar.rows.get(i13);
            int i15 = i10;
            int i16 = i5;
            int i17 = i16;
            while (i16 < lmcVar2.cells.size()) {
                kmc kmcVar2 = lmcVar2.cells.get(i16);
                int n = n(kmcVar2);
                int i18 = i5;
                int i19 = kmcVar2.rowspan;
                if (i19 == 0) {
                    i19 = i15;
                }
                while (i17 < i7 && kmcVarArr[i13][i17] != null) {
                    i17++;
                }
                int i20 = i17 + n;
                if (i20 > i7) {
                    i7 = Math.max(i20, i7 << 1);
                    kmcVar = kmcVar2;
                    int length = kmcVarArr.length;
                    i3 = i19;
                    int[] iArr4 = new int[2];
                    iArr4[i15] = i7;
                    iArr4[i18] = length;
                    kmc[][] kmcVarArr2 = (kmc[][]) Array.newInstance((Class<?>) kmc.class, iArr4);
                    int i21 = i18;
                    while (i21 < kmcVarArr.length) {
                        kmc[] kmcVarArr3 = kmcVarArr[i21];
                        int i22 = i21;
                        int i23 = i13;
                        int i24 = i18;
                        System.arraycopy(kmcVarArr3, i24, kmcVarArr2[i22], i24, kmcVarArr3.length);
                        i21 = i22 + 1;
                        kmcVarArr = kmcVarArr;
                        i13 = i23;
                        i18 = 0;
                    }
                    i4 = i13;
                    iArr2 = e(iArr2, i7);
                    iArr3 = e(iArr3, i7);
                    kmcVarArr = kmcVarArr2;
                } else {
                    kmcVar = kmcVar2;
                    i3 = i19;
                    i4 = i13;
                }
                for (int i25 = i4; i25 < i4 + i3 && i25 < this.b; i25++) {
                    for (int i26 = i17; i26 < i20; i26++) {
                        kmcVarArr[i25][i26] = kmcVar;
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
        this.d = (kmc[][]) Array.newInstance((Class<?>) kmc.class, iArr5);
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
                kmc[][] kmcVarArr4 = this.d;
                kmcVarArr4[i27][i28] = kmcVarArr[i27][i28];
                this.e[i27][i28] = iArr2[i27][i28];
                this.f[i27][i28] = iArr3[i27][i28];
                if (kmcVarArr4[i27][i28] == null) {
                    kmc f = f();
                    this.d[i27][i28] = f;
                    this.e[i27][i28] = i27;
                    this.f[i27][i28] = i28;
                    slcVar.rows.get(i27).cells.add(f);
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
        slc slcVar = this.a;
        slcVar.rows.clear();
        for (int i2 = 0; i2 < i; i2++) {
            lmc lmcVar = new lmc();
            lmcVar.cells = new ArrayList<>();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : identityHashMap.entrySet()) {
                if (((int[]) entry.getValue())[0] == i2) {
                    arrayList.add((kmc) entry.getKey());
                }
            }
            Collections.sort(arrayList, Comparator$-CC.comparingInt(new ko1(identityHashMap, (byte) 3)));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                kmc kmcVar = (kmc) obj;
                int[] iArr = (int[]) identityHashMap.get(kmcVar);
                int i4 = iArr[2];
                if (i4 <= 1) {
                    i4 = 0;
                }
                kmcVar.rowspan = i4;
                int i5 = iArr[3];
                if (i5 <= 1) {
                    i5 = 0;
                }
                kmcVar.colspan = i5;
                int i6 = kmcVar.flags;
                int i7 = i4 != 0 ? i6 | 4 : i6 & (-5);
                kmcVar.flags = i7;
                kmcVar.flags = i5 != 0 ? i7 | 2 : i7 & (-3);
                lmcVar.cells.add(kmcVar);
            }
            slcVar.rows.add(lmcVar);
        }
    }

    public final boolean p(kmc kmcVar) {
        int b = b(kmcVar);
        int a = a(kmcVar);
        if (b >= 0 && a >= 0) {
            int i = kmcVar.rowspan;
            if (i == 0) {
                i = 1;
            }
            int i2 = kmcVar.colspan;
            if (i2 == 0) {
                i2 = 1;
            }
            if (i > 1 || i2 > 1) {
                kmcVar.rowspan = 0;
                kmcVar.colspan = 0;
                kmcVar.flags &= -7;
                for (int i3 = b; i3 < b + i && i3 < this.b; i3++) {
                    lmc lmcVar = this.a.rows.get(i3);
                    ArrayList arrayList = new ArrayList();
                    ArrayList<kmc> arrayList2 = lmcVar.cells;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        kmc kmcVar2 = arrayList2.get(i4);
                        i4++;
                        kmc kmcVar3 = kmcVar2;
                        arrayList.add(new Object[]{kmcVar3, Integer.valueOf(a(kmcVar3))});
                    }
                    for (int i5 = a; i5 < a + i2; i5++) {
                        if (i3 != b || i5 != a) {
                            kmc kmcVar4 = new kmc();
                            kmcVar4.header = kmcVar.header;
                            kmcVar4.align_center = kmcVar.align_center;
                            kmcVar4.align_right = kmcVar.align_right;
                            kmcVar4.valign_middle = kmcVar.valign_middle;
                            kmcVar4.valign_bottom = kmcVar.valign_bottom;
                            c(kmcVar4, "");
                            arrayList.add(new Object[]{kmcVar4, Integer.valueOf(i5)});
                        }
                    }
                    Collections.sort(arrayList, Comparator$-CC.comparingInt(new vn((byte) 22)));
                    lmcVar.cells.clear();
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        lmcVar.cells.add((kmc) ((Object[]) obj)[0]);
                    }
                }
                i();
                return true;
            }
        }
        return false;
    }
}

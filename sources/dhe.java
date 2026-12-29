// default package

import j$.util.Comparator$-CC;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class dhe {
    public final TL_iv.pageBlockTable a;
    public int b;
    public int c;
    public ikc[][] d;
    public int[][] e;
    public int[][] f;
    public final ArrayList g = new ArrayList();

    public dhe(TL_iv.pageBlockTable pageblocktable) {
        this.a = pageblocktable;
        i();
    }

    public static void c(ikc ikcVar, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        ikcVar.text = textplain;
        int i = ikcVar.flags;
        int i2 = i | 128;
        ikcVar.flags = i2;
        int i3 = ikcVar.colspan > 1 ? i | ex7.N1 : i2 & (-3);
        ikcVar.flags = i3;
        ikcVar.flags = ikcVar.rowspan > 1 ? i3 | 4 : i3 & (-5);
    }

    public static void d(ikc ikcVar, CharSequence charSequence) {
        ikcVar.text = dw9.f(charSequence);
        int i = ikcVar.flags;
        int i2 = i | 128;
        ikcVar.flags = i2;
        int i3 = ikcVar.colspan > 1 ? i | ex7.N1 : i2 & (-3);
        ikcVar.flags = i3;
        ikcVar.flags = ikcVar.rowspan > 1 ? i3 | 4 : i3 & (-5);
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

    public static ikc f() {
        ikc ikcVar = new ikc();
        c(ikcVar, "");
        return ikcVar;
    }

    public static String g(ikc ikcVar) {
        TL_iv.RichText richText;
        return (ikcVar == null || (richText = ikcVar.text) == null) ? "" : dw9.l(richText);
    }

    public static CharSequence h(ikc ikcVar) {
        TL_iv.RichText richText;
        return (ikcVar == null || (richText = ikcVar.text) == null) ? "" : dw9.r(richText, null, true);
    }

    public static void k(ikc ikcVar, int i) {
        if (ikcVar == null) {
            return;
        }
        boolean z = i == 1;
        ikcVar.align_center = z;
        boolean z2 = i == 2;
        ikcVar.align_right = z2;
        int i2 = ikcVar.flags;
        int i3 = z ? i2 | 8 : i2 & (-9);
        ikcVar.flags = i3;
        ikcVar.flags = z2 ? i3 | 16 : i3 & (-17);
    }

    public static void l(ikc ikcVar, boolean z) {
        if (ikcVar == null) {
            return;
        }
        ikcVar.header = z;
        int i = ikcVar.flags;
        ikcVar.flags = z ? i | 1 : i & (-2);
    }

    public static void m(ikc ikcVar, int i) {
        if (ikcVar == null) {
            return;
        }
        boolean z = i == 1;
        ikcVar.valign_middle = z;
        boolean z2 = i == 2;
        ikcVar.valign_bottom = z2;
        int i2 = ikcVar.flags;
        int i3 = z ? i2 | 32 : i2 & (-33);
        ikcVar.flags = i3;
        ikcVar.flags = z2 ? i3 | 64 : i3 & (-65);
    }

    public static int n(ikc ikcVar) {
        int i = ikcVar.colspan;
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public static int o(ikc ikcVar) {
        int i = ikcVar.rowspan;
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public final int a(ikc ikcVar) {
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.d[i][i2] == ikcVar) {
                    return this.f[i][i2];
                }
            }
        }
        return -1;
    }

    public final int b(ikc ikcVar) {
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.d[i][i2] == ikcVar) {
                    return this.e[i][i2];
                }
            }
        }
        return -1;
    }

    public final void i() {
        int i;
        int i2;
        ikc ikcVar;
        int i3;
        int i4;
        TL_iv.pageBlockTable pageblocktable = this.a;
        ArrayList<jkc> arrayList = pageblocktable.rows;
        int i5 = 0;
        this.b = arrayList == null ? 0 : arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = this.b;
            if (i6 >= i) {
                break;
            }
            jkc jkcVar = pageblocktable.rows.get(i6);
            int i8 = 0;
            for (int i9 = 0; i9 < jkcVar.cells.size(); i9++) {
                i8 += n(jkcVar.cells.get(i9));
            }
            if (i8 > i7) {
                i7 = i8;
            }
            i6++;
        }
        int i10 = 1;
        ikc[][] ikcVarArr = (ikc[][]) Array.newInstance((Class<?>) ikc.class, Math.max(i, 1), Math.max(i7, 1));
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
            jkc jkcVar2 = pageblocktable.rows.get(i13);
            int i15 = i10;
            int i16 = i5;
            int i17 = i16;
            while (i16 < jkcVar2.cells.size()) {
                ikc ikcVar2 = jkcVar2.cells.get(i16);
                int n = n(ikcVar2);
                int i18 = i5;
                int i19 = ikcVar2.rowspan;
                if (i19 == 0) {
                    i19 = i15;
                }
                while (i17 < i7 && ikcVarArr[i13][i17] != null) {
                    i17++;
                }
                int i20 = i17 + n;
                if (i20 > i7) {
                    i7 = Math.max(i20, i7 << 1);
                    ikcVar = ikcVar2;
                    int length = ikcVarArr.length;
                    i3 = i19;
                    int[] iArr4 = new int[2];
                    iArr4[i15] = i7;
                    iArr4[i18] = length;
                    ikc[][] ikcVarArr2 = (ikc[][]) Array.newInstance((Class<?>) ikc.class, iArr4);
                    int i21 = i18;
                    while (i21 < ikcVarArr.length) {
                        ikc[] ikcVarArr3 = ikcVarArr[i21];
                        int i22 = i21;
                        int i23 = i13;
                        int i24 = i18;
                        System.arraycopy(ikcVarArr3, i24, ikcVarArr2[i22], i24, ikcVarArr3.length);
                        i21 = i22 + 1;
                        ikcVarArr = ikcVarArr;
                        i13 = i23;
                        i18 = 0;
                    }
                    i4 = i13;
                    iArr2 = e(iArr2, i7);
                    iArr3 = e(iArr3, i7);
                    ikcVarArr = ikcVarArr2;
                } else {
                    ikcVar = ikcVar2;
                    i3 = i19;
                    i4 = i13;
                }
                for (int i25 = i4; i25 < i4 + i3 && i25 < this.b; i25++) {
                    for (int i26 = i17; i26 < i20; i26++) {
                        ikcVarArr[i25][i26] = ikcVar;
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
        this.d = (ikc[][]) Array.newInstance((Class<?>) ikc.class, iArr5);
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
                ikc[][] ikcVarArr4 = this.d;
                ikcVarArr4[i27][i28] = ikcVarArr[i27][i28];
                this.e[i27][i28] = iArr2[i27][i28];
                this.f[i27][i28] = iArr3[i27][i28];
                if (ikcVarArr4[i27][i28] == null) {
                    ikc f = f();
                    this.d[i27][i28] = f;
                    this.e[i27][i28] = i27;
                    this.f[i27][i28] = i28;
                    pageblocktable.rows.get(i27).cells.add(f);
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
        TL_iv.pageBlockTable pageblocktable = this.a;
        pageblocktable.rows.clear();
        for (int i2 = 0; i2 < i; i2++) {
            jkc jkcVar = new jkc();
            jkcVar.cells = new ArrayList<>();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : identityHashMap.entrySet()) {
                if (((int[]) entry.getValue())[0] == i2) {
                    arrayList.add((ikc) entry.getKey());
                }
            }
            Collections.sort(arrayList, Comparator$-CC.comparingInt(new bp1(identityHashMap, (byte) 3)));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ikc ikcVar = (ikc) obj;
                int[] iArr = (int[]) identityHashMap.get(ikcVar);
                int i4 = iArr[2];
                if (i4 <= 1) {
                    i4 = 0;
                }
                ikcVar.rowspan = i4;
                int i5 = iArr[3];
                if (i5 <= 1) {
                    i5 = 0;
                }
                ikcVar.colspan = i5;
                int i6 = ikcVar.flags;
                int i7 = i4 != 0 ? i6 | 4 : i6 & (-5);
                ikcVar.flags = i7;
                ikcVar.flags = i5 != 0 ? i7 | 2 : i7 & (-3);
                jkcVar.cells.add(ikcVar);
            }
            pageblocktable.rows.add(jkcVar);
        }
    }

    public final boolean p(ikc ikcVar) {
        int b = b(ikcVar);
        int a = a(ikcVar);
        if (b >= 0 && a >= 0) {
            int i = ikcVar.rowspan;
            if (i == 0) {
                i = 1;
            }
            int i2 = ikcVar.colspan;
            if (i2 == 0) {
                i2 = 1;
            }
            if (i > 1 || i2 > 1) {
                ikcVar.rowspan = 0;
                ikcVar.colspan = 0;
                ikcVar.flags &= -7;
                for (int i3 = b; i3 < b + i && i3 < this.b; i3++) {
                    jkc jkcVar = this.a.rows.get(i3);
                    ArrayList arrayList = new ArrayList();
                    ArrayList<ikc> arrayList2 = jkcVar.cells;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        ikc ikcVar2 = arrayList2.get(i4);
                        i4++;
                        ikc ikcVar3 = ikcVar2;
                        arrayList.add(new Object[]{ikcVar3, Integer.valueOf(a(ikcVar3))});
                    }
                    for (int i5 = a; i5 < a + i2; i5++) {
                        if (i3 != b || i5 != a) {
                            ikc ikcVar4 = new ikc();
                            ikcVar4.header = ikcVar.header;
                            ikcVar4.align_center = ikcVar.align_center;
                            ikcVar4.align_right = ikcVar.align_right;
                            ikcVar4.valign_middle = ikcVar.valign_middle;
                            ikcVar4.valign_bottom = ikcVar.valign_bottom;
                            c(ikcVar4, "");
                            arrayList.add(new Object[]{ikcVar4, Integer.valueOf(i5)});
                        }
                    }
                    Collections.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 22)));
                    jkcVar.cells.clear();
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        jkcVar.cells.add((ikc) ((Object[]) obj)[0]);
                    }
                }
                i();
                return true;
            }
        }
        return false;
    }
}

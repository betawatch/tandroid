// default package

import j$.util.Comparator$-CC;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class hee {
    public final TL_iv.pageBlockTable a;
    public int b;
    public int c;
    public qhc[][] d;
    public int[][] e;
    public int[][] f;
    public final ArrayList g = new ArrayList();

    public hee(TL_iv.pageBlockTable pageblocktable) {
        this.a = pageblocktable;
        i();
    }

    public static void c(qhc qhcVar, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        qhcVar.text = textplain;
        int i = qhcVar.flags;
        int i2 = i | 128;
        qhcVar.flags = i2;
        int i3 = qhcVar.colspan > 1 ? i | yv7.N1 : i2 & (-3);
        qhcVar.flags = i3;
        qhcVar.flags = qhcVar.rowspan > 1 ? i3 | 4 : i3 & (-5);
    }

    public static void d(qhc qhcVar, CharSequence charSequence) {
        qhcVar.text = ju9.f(charSequence);
        int i = qhcVar.flags;
        int i2 = i | 128;
        qhcVar.flags = i2;
        int i3 = qhcVar.colspan > 1 ? i | yv7.N1 : i2 & (-3);
        qhcVar.flags = i3;
        qhcVar.flags = qhcVar.rowspan > 1 ? i3 | 4 : i3 & (-5);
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

    public static qhc f() {
        qhc qhcVar = new qhc();
        c(qhcVar, "");
        return qhcVar;
    }

    public static String g(qhc qhcVar) {
        TL_iv.RichText richText;
        return (qhcVar == null || (richText = qhcVar.text) == null) ? "" : ju9.l(richText);
    }

    public static CharSequence h(qhc qhcVar) {
        TL_iv.RichText richText;
        return (qhcVar == null || (richText = qhcVar.text) == null) ? "" : ju9.r(richText, null, true);
    }

    public static void k(qhc qhcVar, int i) {
        if (qhcVar == null) {
            return;
        }
        boolean z = i == 1;
        qhcVar.align_center = z;
        boolean z2 = i == 2;
        qhcVar.align_right = z2;
        int i2 = qhcVar.flags;
        int i3 = z ? i2 | 8 : i2 & (-9);
        qhcVar.flags = i3;
        qhcVar.flags = z2 ? i3 | 16 : i3 & (-17);
    }

    public static void l(qhc qhcVar, boolean z) {
        if (qhcVar == null) {
            return;
        }
        qhcVar.header = z;
        int i = qhcVar.flags;
        qhcVar.flags = z ? i | 1 : i & (-2);
    }

    public static void m(qhc qhcVar, int i) {
        if (qhcVar == null) {
            return;
        }
        boolean z = i == 1;
        qhcVar.valign_middle = z;
        boolean z2 = i == 2;
        qhcVar.valign_bottom = z2;
        int i2 = qhcVar.flags;
        int i3 = z ? i2 | 32 : i2 & (-33);
        qhcVar.flags = i3;
        qhcVar.flags = z2 ? i3 | 64 : i3 & (-65);
    }

    public static int n(qhc qhcVar) {
        int i = qhcVar.colspan;
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public static int o(qhc qhcVar) {
        int i = qhcVar.rowspan;
        if (i != 0) {
            return i;
        }
        return 1;
    }

    public final int a(qhc qhcVar) {
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.d[i][i2] == qhcVar) {
                    return this.f[i][i2];
                }
            }
        }
        return -1;
    }

    public final int b(qhc qhcVar) {
        for (int i = 0; i < this.b; i++) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.d[i][i2] == qhcVar) {
                    return this.e[i][i2];
                }
            }
        }
        return -1;
    }

    public final void i() {
        int i;
        int i2;
        qhc qhcVar;
        int i3;
        int i4;
        TL_iv.pageBlockTable pageblocktable = this.a;
        ArrayList<rhc> arrayList = pageblocktable.rows;
        int i5 = 0;
        this.b = arrayList == null ? 0 : arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = this.b;
            if (i6 >= i) {
                break;
            }
            rhc rhcVar = pageblocktable.rows.get(i6);
            int i8 = 0;
            for (int i9 = 0; i9 < rhcVar.cells.size(); i9++) {
                i8 += n(rhcVar.cells.get(i9));
            }
            if (i8 > i7) {
                i7 = i8;
            }
            i6++;
        }
        int i10 = 1;
        qhc[][] qhcVarArr = (qhc[][]) Array.newInstance((Class<?>) qhc.class, Math.max(i, 1), Math.max(i7, 1));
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
            rhc rhcVar2 = pageblocktable.rows.get(i13);
            int i15 = i10;
            int i16 = i5;
            int i17 = i16;
            while (i16 < rhcVar2.cells.size()) {
                qhc qhcVar2 = rhcVar2.cells.get(i16);
                int n = n(qhcVar2);
                int i18 = i5;
                int i19 = qhcVar2.rowspan;
                if (i19 == 0) {
                    i19 = i15;
                }
                while (i17 < i7 && qhcVarArr[i13][i17] != null) {
                    i17++;
                }
                int i20 = i17 + n;
                if (i20 > i7) {
                    i7 = Math.max(i20, i7 << 1);
                    qhcVar = qhcVar2;
                    int length = qhcVarArr.length;
                    i3 = i19;
                    int[] iArr4 = new int[2];
                    iArr4[i15] = i7;
                    iArr4[i18] = length;
                    qhc[][] qhcVarArr2 = (qhc[][]) Array.newInstance((Class<?>) qhc.class, iArr4);
                    int i21 = i18;
                    while (i21 < qhcVarArr.length) {
                        qhc[] qhcVarArr3 = qhcVarArr[i21];
                        int i22 = i21;
                        int i23 = i13;
                        int i24 = i18;
                        System.arraycopy(qhcVarArr3, i24, qhcVarArr2[i22], i24, qhcVarArr3.length);
                        i21 = i22 + 1;
                        qhcVarArr = qhcVarArr;
                        i13 = i23;
                        i18 = 0;
                    }
                    i4 = i13;
                    iArr2 = e(iArr2, i7);
                    iArr3 = e(iArr3, i7);
                    qhcVarArr = qhcVarArr2;
                } else {
                    qhcVar = qhcVar2;
                    i3 = i19;
                    i4 = i13;
                }
                for (int i25 = i4; i25 < i4 + i3 && i25 < this.b; i25++) {
                    for (int i26 = i17; i26 < i20; i26++) {
                        qhcVarArr[i25][i26] = qhcVar;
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
        this.d = (qhc[][]) Array.newInstance((Class<?>) qhc.class, iArr5);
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
                qhc[][] qhcVarArr4 = this.d;
                qhcVarArr4[i27][i28] = qhcVarArr[i27][i28];
                this.e[i27][i28] = iArr2[i27][i28];
                this.f[i27][i28] = iArr3[i27][i28];
                if (qhcVarArr4[i27][i28] == null) {
                    qhc f = f();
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
            rhc rhcVar = new rhc();
            rhcVar.cells = new ArrayList<>();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : identityHashMap.entrySet()) {
                if (((int[]) entry.getValue())[0] == i2) {
                    arrayList.add((qhc) entry.getKey());
                }
            }
            Collections.sort(arrayList, Comparator$-CC.comparingInt(new zo1(identityHashMap, (byte) 3)));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                qhc qhcVar = (qhc) obj;
                int[] iArr = (int[]) identityHashMap.get(qhcVar);
                int i4 = iArr[2];
                if (i4 <= 1) {
                    i4 = 0;
                }
                qhcVar.rowspan = i4;
                int i5 = iArr[3];
                if (i5 <= 1) {
                    i5 = 0;
                }
                qhcVar.colspan = i5;
                int i6 = qhcVar.flags;
                int i7 = i4 != 0 ? i6 | 4 : i6 & (-5);
                qhcVar.flags = i7;
                qhcVar.flags = i5 != 0 ? i7 | 2 : i7 & (-3);
                rhcVar.cells.add(qhcVar);
            }
            pageblocktable.rows.add(rhcVar);
        }
    }

    public final boolean p(qhc qhcVar) {
        int b = b(qhcVar);
        int a = a(qhcVar);
        if (b >= 0 && a >= 0) {
            int i = qhcVar.rowspan;
            if (i == 0) {
                i = 1;
            }
            int i2 = qhcVar.colspan;
            if (i2 == 0) {
                i2 = 1;
            }
            if (i > 1 || i2 > 1) {
                qhcVar.rowspan = 0;
                qhcVar.colspan = 0;
                qhcVar.flags &= -7;
                for (int i3 = b; i3 < b + i && i3 < this.b; i3++) {
                    rhc rhcVar = this.a.rows.get(i3);
                    ArrayList arrayList = new ArrayList();
                    ArrayList<qhc> arrayList2 = rhcVar.cells;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        qhc qhcVar2 = arrayList2.get(i4);
                        i4++;
                        qhc qhcVar3 = qhcVar2;
                        arrayList.add(new Object[]{qhcVar3, Integer.valueOf(a(qhcVar3))});
                    }
                    for (int i5 = a; i5 < a + i2; i5++) {
                        if (i3 != b || i5 != a) {
                            qhc qhcVar4 = new qhc();
                            qhcVar4.header = qhcVar.header;
                            qhcVar4.align_center = qhcVar.align_center;
                            qhcVar4.align_right = qhcVar.align_right;
                            qhcVar4.valign_middle = qhcVar.valign_middle;
                            qhcVar4.valign_bottom = qhcVar.valign_bottom;
                            c(qhcVar4, "");
                            arrayList.add(new Object[]{qhcVar4, Integer.valueOf(i5)});
                        }
                    }
                    Collections.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 22)));
                    rhcVar.cells.clear();
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        rhcVar.cells.add((qhc) ((Object[]) obj)[0]);
                    }
                }
                i();
                return true;
            }
        }
        return false;
    }
}

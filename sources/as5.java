// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class as5 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final int m;
    public final String n;
    public final jqa o;

    public as5(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, jqa jqaVar) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f;
        this.m = i11;
        this.n = str;
        this.o = jqaVar;
    }

    public static as5 a(td8 td8Var, boolean z, jqa jqaVar) {
        boolean z2;
        x50 h;
        int i;
        int i2 = 4;
        try {
            if (z) {
                td8Var.O(4);
            } else {
                td8Var.O(21);
            }
            int A = td8Var.A() & 3;
            int A2 = td8Var.A();
            int i3 = td8Var.b;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                z2 = true;
                if (i5 >= A2) {
                    break;
                }
                td8Var.O(1);
                int H = td8Var.H();
                for (int i7 = 0; i7 < H; i7++) {
                    int H2 = td8Var.H();
                    i6 += H2 + 4;
                    td8Var.O(H2);
                }
                i5++;
            }
            td8Var.N(i3);
            byte[] bArr = new byte[i6];
            jqa jqaVar2 = jqaVar;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f = 1.0f;
            String str = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < A2) {
                int A3 = td8Var.A() & 63;
                int H3 = td8Var.H();
                int i20 = i4;
                jqa jqaVar3 = jqaVar2;
                while (i20 < H3) {
                    boolean z3 = z2;
                    int H4 = td8Var.H();
                    int i21 = A;
                    System.arraycopy(dmf.a, i4, bArr, i19, i2);
                    int i22 = i19 + 4;
                    System.arraycopy(td8Var.a, td8Var.b, bArr, i22, H4);
                    if (A3 == 32 && i20 == 0) {
                        jqaVar3 = dmf.j(i22, i22 + H4, bArr);
                    } else {
                        if (A3 == 33 && i20 == 0) {
                            px7 i23 = dmf.i(bArr, i22, i22 + H4, jqaVar3);
                            i8 = i23.a + 1;
                            i9 = i23.h;
                            int i24 = i23.i;
                            i11 = i23.d + 8;
                            i12 = i23.e + 8;
                            int i25 = i23.l;
                            i10 = i24;
                            int i26 = i23.m;
                            int i27 = i23.n;
                            float f2 = i23.j;
                            int i28 = i23.k;
                            mx7 mx7Var = i23.b;
                            if (mx7Var != null) {
                                i = i28;
                                str = zo2.a(mx7Var.a, mx7Var.c, mx7Var.d, mx7Var.f, mx7Var.b, mx7Var.e);
                            } else {
                                i = i28;
                            }
                            i17 = i;
                            f = f2;
                            i15 = i27;
                            i14 = i26;
                            i13 = i25;
                        } else if (A3 == 39 && i20 == 0 && (h = dmf.h(i22, i22 + H4, bArr)) != null && jqaVar3 != null) {
                            i4 = 0;
                            i16 = h.a == ((lx7) ((r06) jqaVar3.b).get(0)).b ? 4 : 5;
                        }
                        i4 = 0;
                    }
                    i19 = i22 + H4;
                    td8Var.O(H4);
                    i20++;
                    z2 = z3;
                    A = i21;
                    i2 = 4;
                }
                i18++;
                jqaVar2 = jqaVar3;
                i2 = 4;
            }
            return new as5(i6 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), A + 1, i8, i9, i10, i11, i12, i13, i14, i15, i16, f, i17, str, jqaVar2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw wd8.a("Error parsing".concat(z ? "L-HEVC config" : "HEVC config"), e);
        }
    }
}

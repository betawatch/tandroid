// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ph5 {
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
    public final f8a o;

    public ph5(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, f8a f8aVar) {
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
        this.o = f8aVar;
    }

    public static ph5 a(r18 r18Var, boolean z, f8a f8aVar) {
        boolean z2;
        c50 h;
        int i;
        int i2 = 4;
        try {
            if (z) {
                r18Var.O(4);
            } else {
                r18Var.O(21);
            }
            int A = r18Var.A() & 3;
            int A2 = r18Var.A();
            int i3 = r18Var.b;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                z2 = true;
                if (i5 >= A2) {
                    break;
                }
                r18Var.O(1);
                int H = r18Var.H();
                for (int i7 = 0; i7 < H; i7++) {
                    int H2 = r18Var.H();
                    i6 += H2 + 4;
                    r18Var.O(H2);
                }
                i5++;
            }
            r18Var.N(i3);
            byte[] bArr = new byte[i6];
            f8a f8aVar2 = f8aVar;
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
                int A3 = r18Var.A() & 63;
                int H3 = r18Var.H();
                int i20 = i4;
                f8a f8aVar3 = f8aVar2;
                while (i20 < H3) {
                    boolean z3 = z2;
                    int H4 = r18Var.H();
                    int i21 = A;
                    System.arraycopy(dpg.a, i4, bArr, i19, i2);
                    int i22 = i19 + 4;
                    System.arraycopy(r18Var.a, r18Var.b, bArr, i22, H4);
                    if (A3 == 32 && i20 == 0) {
                        f8aVar3 = dpg.j(i22, i22 + H4, bArr);
                    } else {
                        if (A3 == 33 && i20 == 0) {
                            kl7 i23 = dpg.i(bArr, i22, i22 + H4, f8aVar3);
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
                            hl7 hl7Var = i23.b;
                            if (hl7Var != null) {
                                i = i28;
                                str = dk2.a(hl7Var.a, hl7Var.c, hl7Var.d, hl7Var.f, hl7Var.b, hl7Var.e);
                            } else {
                                i = i28;
                            }
                            i17 = i;
                            f = f2;
                            i15 = i27;
                            i14 = i26;
                            i13 = i25;
                        } else if (A3 == 39 && i20 == 0 && (h = dpg.h(i22, i22 + H4, bArr)) != null && f8aVar3 != null) {
                            i4 = 0;
                            i16 = h.a == ((gl7) ((xp5) f8aVar3.a).get(0)).b ? 4 : 5;
                        }
                        i4 = 0;
                    }
                    i19 = i22 + H4;
                    r18Var.O(H4);
                    i20++;
                    z2 = z3;
                    A = i21;
                    i2 = 4;
                }
                i18++;
                f8aVar2 = f8aVar3;
                i2 = 4;
            }
            return new ph5(i6 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), A + 1, i8, i9, i10, i11, i12, i13, i14, i15, i16, f, i17, str, f8aVar2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw u18.a("Error parsing".concat(z ? "L-HEVC config" : "HEVC config"), e);
        }
    }
}

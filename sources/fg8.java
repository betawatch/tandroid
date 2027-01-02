// default package

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fg8 implements rg7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public fg8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static fg8 d(r18 r18Var) {
        int m = r18Var.m();
        String n = ch7.n(r18Var.y(r18Var.m(), StandardCharsets.US_ASCII));
        String y = r18Var.y(r18Var.m(), StandardCharsets.UTF_8);
        int m2 = r18Var.m();
        int m3 = r18Var.m();
        int m4 = r18Var.m();
        int m5 = r18Var.m();
        int m6 = r18Var.m();
        byte[] bArr = new byte[m6];
        r18Var.k(0, m6, bArr);
        return new fg8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
        vu6Var.a(this.a, this.h);
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fg8.class != obj.getClass()) {
            return false;
        }
        fg8 fg8Var = (fg8) obj;
        return this.a == fg8Var.a && this.b.equals(fg8Var.b) && this.c.equals(fg8Var.c) && this.d == fg8Var.d && this.e == fg8Var.e && this.f == fg8Var.f && this.g == fg8Var.g && Arrays.equals(this.h, fg8Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((sr2.k(sr2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}

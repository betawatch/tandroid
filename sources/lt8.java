// default package

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lt8 implements ws7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public lt8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static lt8 d(td8 td8Var) {
        int m = td8Var.m();
        String n = ht7.n(td8Var.y(td8Var.m(), StandardCharsets.US_ASCII));
        String y = td8Var.y(td8Var.m(), StandardCharsets.UTF_8);
        int m2 = td8Var.m();
        int m3 = td8Var.m();
        int m4 = td8Var.m();
        int m5 = td8Var.m();
        int m6 = td8Var.m();
        byte[] bArr = new byte[m6];
        td8Var.k(0, m6, bArr);
        return new lt8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final void b(d67 d67Var) {
        d67Var.a(this.a, this.h);
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lt8.class != obj.getClass()) {
            return false;
        }
        lt8 lt8Var = (lt8) obj;
        return this.a == lt8Var.a && this.b.equals(lt8Var.b) && this.c.equals(lt8Var.c) && this.d == lt8Var.d && this.e == lt8Var.e && this.f == lt8Var.f && this.g == lt8Var.g && Arrays.equals(this.h, lt8Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((rw2.k(rw2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}

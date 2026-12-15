// default package

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nm8 implements lm7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public nm8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static nm8 d(v68 v68Var) {
        int m = v68Var.m();
        String n = wm7.n(v68Var.y(v68Var.m(), StandardCharsets.US_ASCII));
        String y = v68Var.y(v68Var.m(), StandardCharsets.UTF_8);
        int m2 = v68Var.m();
        int m3 = v68Var.m();
        int m4 = v68Var.m();
        int m5 = v68Var.m();
        int m6 = v68Var.m();
        byte[] bArr = new byte[m6];
        v68Var.k(0, m6, bArr);
        return new nm8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
        tz6Var.a(this.a, this.h);
    }

    @Override // lm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nm8.class != obj.getClass()) {
            return false;
        }
        nm8 nm8Var = (nm8) obj;
        return this.a == nm8Var.a && this.b.equals(nm8Var.b) && this.c.equals(nm8Var.c) && this.d == nm8Var.d && this.e == nm8Var.e && this.f == nm8Var.f && this.g == nm8Var.g && Arrays.equals(this.h, nm8Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((zu2.h(zu2.h((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}

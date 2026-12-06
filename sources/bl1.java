// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bl1 extends gq5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final gq5[] f;

    public bl1(String str, boolean z, boolean z2, String[] strArr, gq5[] gq5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = gq5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl1.class != obj.getClass()) {
            return false;
        }
        bl1 bl1Var = (bl1) obj;
        return this.c == bl1Var.c && this.d == bl1Var.d && this.b.equals(bl1Var.b) && Arrays.equals(this.e, bl1Var.e) && Arrays.equals(this.f, bl1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}

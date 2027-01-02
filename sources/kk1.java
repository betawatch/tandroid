// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kk1 extends hn5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final hn5[] f;

    public kk1(String str, boolean z, boolean z2, String[] strArr, hn5[] hn5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = hn5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kk1.class != obj.getClass()) {
            return false;
        }
        kk1 kk1Var = (kk1) obj;
        return this.c == kk1Var.c && this.d == kk1Var.d && this.b.equals(kk1Var.b) && Arrays.equals(this.e, kk1Var.e) && Arrays.equals(this.f, kk1Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}

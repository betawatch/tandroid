// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lo5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public lo5(float f, int i, String str, String str2) {
        int i2 = kle.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lo5)) {
            return false;
        }
        lo5 lo5Var = (lo5) obj;
        return nze.a(this.a, lo5Var.a) && Float.compare(this.b, lo5Var.b) == 0 && this.c == lo5Var.c && nze.a(this.d, lo5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        jwd jwdVar = new jwd(lo5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        er9 er9Var = new er9(b, z);
        ((er9) jwdVar.d).d = er9Var;
        jwdVar.d = er9Var;
        er9Var.c = this.a;
        er9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        mkd mkdVar = new mkd(b, z);
        ((er9) jwdVar.d).d = mkdVar;
        jwdVar.d = mkdVar;
        mkdVar.c = valueOf;
        mkdVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        mkd mkdVar2 = new mkd(b, z);
        ((er9) jwdVar.d).d = mkdVar2;
        mkdVar2.c = valueOf2;
        mkdVar2.b = "index";
        er9 er9Var2 = new er9(b, z);
        mkdVar2.d = er9Var2;
        jwdVar.d = er9Var2;
        er9Var2.c = this.d;
        er9Var2.b = "mid";
        return jwdVar.toString();
    }
}

// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h93 {
    public final String a;
    public final wo4 b;
    public final wo4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public h93(String str, wo4 wo4Var, wo4 wo4Var2, int i, int i2) {
        d7i.f(i == 0 || i2 == 0);
        d7i.f(!TextUtils.isEmpty(str));
        this.a = str;
        wo4Var.getClass();
        this.b = wo4Var;
        wo4Var2.getClass();
        this.c = wo4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h93.class != obj.getClass()) {
            return false;
        }
        h93 h93Var = (h93) obj;
        return this.d == h93Var.d && this.e == h93Var.e && this.a.equals(h93Var.a) && this.b.equals(h93Var.b) && this.c.equals(h93Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + sr2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

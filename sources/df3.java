// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class df3 {
    public final String a;
    public final gx4 b;
    public final gx4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public df3(String str, gx4 gx4Var, gx4 gx4Var2, int i, int i2) {
        tjf.f(i == 0 || i2 == 0);
        tjf.f(!TextUtils.isEmpty(str));
        this.a = str;
        gx4Var.getClass();
        this.b = gx4Var;
        gx4Var2.getClass();
        this.c = gx4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || df3.class != obj.getClass()) {
            return false;
        }
        df3 df3Var = (df3) obj;
        return this.d == df3Var.d && this.e == df3Var.e && this.a.equals(df3Var.a) && this.b.equals(df3Var.b) && this.c.equals(df3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + yw2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

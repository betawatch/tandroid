// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ma3 {
    public final String a;
    public final qq4 b;
    public final qq4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public ma3(String str, qq4 qq4Var, qq4 qq4Var2, int i, int i2) {
        a7i.f(i == 0 || i2 == 0);
        a7i.f(!TextUtils.isEmpty(str));
        this.a = str;
        qq4Var.getClass();
        this.b = qq4Var;
        qq4Var2.getClass();
        this.c = qq4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ma3.class != obj.getClass()) {
            return false;
        }
        ma3 ma3Var = (ma3) obj;
        return this.d == ma3Var.d && this.e == ma3Var.e && this.a.equals(ma3Var.a) && this.b.equals(ma3Var.b) && this.c.equals(ma3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + os2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

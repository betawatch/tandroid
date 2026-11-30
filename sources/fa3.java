// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fa3 {
    public final String a;
    public final ip4 b;
    public final ip4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public fa3(String str, ip4 ip4Var, ip4 ip4Var2, int i, int i2) {
        yye.f(i == 0 || i2 == 0);
        yye.f(!TextUtils.isEmpty(str));
        this.a = str;
        ip4Var.getClass();
        this.b = ip4Var;
        ip4Var2.getClass();
        this.c = ip4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fa3.class != obj.getClass()) {
            return false;
        }
        fa3 fa3Var = (fa3) obj;
        return this.d == fa3Var.d && this.e == fa3Var.e && this.a.equals(fa3Var.a) && this.b.equals(fa3Var.b) && this.c.equals(fa3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ks2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

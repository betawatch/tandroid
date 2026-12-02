// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cb3 {
    public final String a;
    public final jq4 b;
    public final jq4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public cb3(String str, jq4 jq4Var, jq4 jq4Var2, int i, int i2) {
        y1f.f(i == 0 || i2 == 0);
        y1f.f(!TextUtils.isEmpty(str));
        this.a = str;
        jq4Var.getClass();
        this.b = jq4Var;
        jq4Var2.getClass();
        this.c = jq4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cb3.class != obj.getClass()) {
            return false;
        }
        cb3 cb3Var = (cb3) obj;
        return this.d == cb3Var.d && this.e == cb3Var.e && this.a.equals(cb3Var.a) && this.b.equals(cb3Var.b) && this.c.equals(cb3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + et2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

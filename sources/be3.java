// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class be3 {
    public final String a;
    public final ew4 b;
    public final ew4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public be3(String str, ew4 ew4Var, ew4 ew4Var2, int i, int i2) {
        nif.f(i == 0 || i2 == 0);
        nif.f(!TextUtils.isEmpty(str));
        this.a = str;
        ew4Var.getClass();
        this.b = ew4Var;
        ew4Var2.getClass();
        this.c = ew4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || be3.class != obj.getClass()) {
            return false;
        }
        be3 be3Var = (be3) obj;
        return this.d == be3Var.d && this.e == be3Var.e && this.a.equals(be3Var.a) && this.b.equals(be3Var.b) && this.c.equals(be3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + xv2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

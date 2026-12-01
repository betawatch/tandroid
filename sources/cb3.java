// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cb3 {
    public final String a;
    public final kq4 b;
    public final kq4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public cb3(String str, kq4 kq4Var, kq4 kq4Var2, int i, int i2) {
        x1f.f(i == 0 || i2 == 0);
        x1f.f(!TextUtils.isEmpty(str));
        this.a = str;
        kq4Var.getClass();
        this.b = kq4Var;
        kq4Var2.getClass();
        this.c = kq4Var2;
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

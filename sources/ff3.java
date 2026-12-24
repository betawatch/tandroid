// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ff3 {
    public final String a;
    public final ix4 b;
    public final ix4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public ff3(String str, ix4 ix4Var, ix4 ix4Var2, int i, int i2) {
        alf.f(i == 0 || i2 == 0);
        alf.f(!TextUtils.isEmpty(str));
        this.a = str;
        ix4Var.getClass();
        this.b = ix4Var;
        ix4Var2.getClass();
        this.c = ix4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ff3.class != obj.getClass()) {
            return false;
        }
        ff3 ff3Var = (ff3) obj;
        return this.d == ff3Var.d && this.e == ff3Var.e && this.a.equals(ff3Var.a) && this.b.equals(ff3Var.b) && this.c.equals(ff3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ax2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

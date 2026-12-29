// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bc3 {
    public final String a;
    public final et4 b;
    public final et4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public bc3(String str, et4 et4Var, et4 et4Var2, int i, int i2) {
        wyh.f(i == 0 || i2 == 0);
        wyh.f(!TextUtils.isEmpty(str));
        this.a = str;
        et4Var.getClass();
        this.b = et4Var;
        et4Var2.getClass();
        this.c = et4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bc3.class != obj.getClass()) {
            return false;
        }
        bc3 bc3Var = (bc3) obj;
        return this.d == bc3Var.d && this.e == bc3Var.e && this.a.equals(bc3Var.a) && this.b.equals(bc3Var.b) && this.c.equals(bc3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + eu2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rc3 {
    public final String a;
    public final is4 b;
    public final is4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public rc3(String str, is4 is4Var, is4 is4Var2, int i, int i2) {
        o7f.f(i == 0 || i2 == 0);
        o7f.f(!TextUtils.isEmpty(str));
        this.a = str;
        is4Var.getClass();
        this.b = is4Var;
        is4Var2.getClass();
        this.c = is4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rc3.class != obj.getClass()) {
            return false;
        }
        rc3 rc3Var = (rc3) obj;
        return this.d == rc3Var.d && this.e == rc3Var.e && this.a.equals(rc3Var.a) && this.b.equals(rc3Var.b) && this.c.equals(rc3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + zu2.h((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

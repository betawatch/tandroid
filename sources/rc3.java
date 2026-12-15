// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rc3 {
    public final String a;
    public final fs4 b;
    public final fs4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public rc3(String str, fs4 fs4Var, fs4 fs4Var2, int i, int i2) {
        a7f.f(i == 0 || i2 == 0);
        a7f.f(!TextUtils.isEmpty(str));
        this.a = str;
        fs4Var.getClass();
        this.b = fs4Var;
        fs4Var2.getClass();
        this.c = fs4Var2;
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

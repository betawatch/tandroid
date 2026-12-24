// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mc3 {
    public final String a;
    public final is4 b;
    public final is4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public mc3(String str, is4 is4Var, is4 is4Var2, int i, int i2) {
        uaf.f(i == 0 || i2 == 0);
        uaf.f(!TextUtils.isEmpty(str));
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
        if (obj == null || mc3.class != obj.getClass()) {
            return false;
        }
        mc3 mc3Var = (mc3) obj;
        return this.d == mc3Var.d && this.e == mc3Var.e && this.a.equals(mc3Var.a) && this.b.equals(mc3Var.b) && this.c.equals(mc3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + xu2.h((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

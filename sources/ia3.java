// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ia3 {
    public final String a;
    public final np4 b;
    public final np4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public ia3(String str, np4 np4Var, np4 np4Var2, int i, int i2) {
        u0f.f(i == 0 || i2 == 0);
        u0f.f(!TextUtils.isEmpty(str));
        this.a = str;
        np4Var.getClass();
        this.b = np4Var;
        np4Var2.getClass();
        this.c = np4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ia3.class != obj.getClass()) {
            return false;
        }
        ia3 ia3Var = (ia3) obj;
        return this.d == ia3Var.d && this.e == ia3Var.e && this.a.equals(ia3Var.a) && this.b.equals(ia3Var.b) && this.c.equals(ia3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ls2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}

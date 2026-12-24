// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mo5 {
    public final is4 a;
    public final String b;
    public final String c;

    public mo5(is4 is4Var, String str, String str2) {
        hs4 a = is4Var.a();
        a.a = null;
        a.l = null;
        this.a = new is4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mo5)) {
            return false;
        }
        mo5 mo5Var = (mo5) obj;
        return this.a.equals(mo5Var.a) && Objects.equals(this.b, mo5Var.b) && Objects.equals(this.c, mo5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jj5 {
    public final np4 a;
    public final String b;
    public final String c;

    public jj5(np4 np4Var, String str, String str2) {
        mp4 a = np4Var.a();
        a.a = null;
        a.l = null;
        this.a = new np4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj5)) {
            return false;
        }
        jj5 jj5Var = (jj5) obj;
        return this.a.equals(jj5Var.a) && Objects.equals(this.b, jj5Var.b) && Objects.equals(this.c, jj5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

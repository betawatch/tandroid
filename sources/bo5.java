// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bo5 {
    public final is4 a;
    public final String b;
    public final String c;

    public bo5(is4 is4Var, String str, String str2) {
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
        if (!(obj instanceof bo5)) {
            return false;
        }
        bo5 bo5Var = (bo5) obj;
        return this.a.equals(bo5Var.a) && Objects.equals(this.b, bo5Var.b) && Objects.equals(this.c, bo5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

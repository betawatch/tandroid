// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pk5 {
    public final jq4 a;
    public final String b;
    public final String c;

    public pk5(jq4 jq4Var, String str, String str2) {
        iq4 a = jq4Var.a();
        a.a = null;
        a.l = null;
        this.a = new jq4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk5)) {
            return false;
        }
        pk5 pk5Var = (pk5) obj;
        return this.a.equals(pk5Var.a) && Objects.equals(this.b, pk5Var.b) && Objects.equals(this.c, pk5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

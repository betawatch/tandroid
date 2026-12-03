// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gw6 {
    public final boolean a;
    public final String b;
    public final String c;

    public gw6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gw6.class != obj.getClass()) {
            return false;
        }
        gw6 gw6Var = (gw6) obj;
        return this.a == gw6Var.a && Objects.equals(this.b, gw6Var.b) && Objects.equals(this.c, gw6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}

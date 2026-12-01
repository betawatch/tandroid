// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class g7b {
    public final String a;
    public final String b;
    public final h7b c;

    public g7b(String str, String str2, h7b h7bVar) {
        this.a = str;
        this.b = str2;
        this.c = h7bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g7b)) {
            return false;
        }
        g7b g7bVar = (g7b) obj;
        return this.a.equals(g7bVar.a) && this.b.equals(g7bVar.b) && this.c.equals(g7bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

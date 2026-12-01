// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class h7b {
    public final String a;
    public final String b;
    public final i7b c;

    public h7b(String str, String str2, i7b i7bVar) {
        this.a = str;
        this.b = str2;
        this.c = i7bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h7b)) {
            return false;
        }
        h7b h7bVar = (h7b) obj;
        return this.a.equals(h7bVar.a) && this.b.equals(h7bVar.b) && this.c.equals(h7bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

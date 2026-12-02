// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

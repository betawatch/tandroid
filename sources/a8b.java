// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class a8b {
    public final String a;
    public final String b;
    public final b8b c;

    public a8b(String str, String str2, b8b b8bVar) {
        this.a = str;
        this.b = str2;
        this.c = b8bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a8b)) {
            return false;
        }
        a8b a8bVar = (a8b) obj;
        return this.a.equals(a8bVar.a) && this.b.equals(a8bVar.b) && this.c.equals(a8bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

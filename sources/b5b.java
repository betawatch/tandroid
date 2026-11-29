// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b5b {
    public final String a;
    public final String b;
    public final c5b c;

    public b5b(String str, String str2, c5b c5bVar) {
        this.a = str;
        this.b = str2;
        this.c = c5bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5b)) {
            return false;
        }
        b5b b5bVar = (b5b) obj;
        return this.a.equals(b5bVar.a) && this.b.equals(b5bVar.b) && this.c.equals(b5bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

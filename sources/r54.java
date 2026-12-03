// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class r54 {
    public final String a;

    public r54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            h7d.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r54)) {
            return false;
        }
        return this.a.equals(((r54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a10.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}

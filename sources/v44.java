// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class v44 {
    public final String a;

    public v44(String str) {
        if (str != null) {
            this.a = str;
        } else {
            u5d.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v44)) {
            return false;
        }
        return this.a.equals(((v44) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return m00.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}

// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k94 {
    public final String a;

    public k94(String str) {
        if (str != null) {
            this.a = str;
        } else {
            ild.c("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k94)) {
            return false;
        }
        return this.a.equals(((k94) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return y40.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}

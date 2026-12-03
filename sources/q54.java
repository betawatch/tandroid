// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q54 {
    public final String a;

    public q54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            g7d.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q54)) {
            return false;
        }
        return this.a.equals(((q54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return z00.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}

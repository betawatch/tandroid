// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ka4 {
    public final String a;

    public ka4(String str) {
        if (str != null) {
            this.a = str;
        } else {
            j9f.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka4)) {
            return false;
        }
        return this.a.equals(((ka4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return w50.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}

// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

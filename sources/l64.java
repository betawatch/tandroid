// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l64 {
    public final String a;

    public l64(String str) {
        if (str != null) {
            this.a = str;
        } else {
            oad.f("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l64)) {
            return false;
        }
        return this.a.equals(((l64) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return o40.l(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}

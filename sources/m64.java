// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class m64 {
    public final String a;

    public m64(String str) {
        if (str != null) {
            this.a = str;
        } else {
            hed.e("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m64)) {
            return false;
        }
        return this.a.equals(((m64) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return o40.l(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}

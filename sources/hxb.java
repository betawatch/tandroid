// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hxb implements xj7 {
    public final long a;

    public hxb(long j) {
        this.a = j;
    }

    @Override // xj7
    public final cr4 a() {
        return null;
    }

    @Override // xj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hxb.class == obj.getClass() && this.a == ((hxb) obj).a;
    }

    public final int hashCode() {
        return qze.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // xj7
    public final void b(hx6 hx6Var) {
    }
}

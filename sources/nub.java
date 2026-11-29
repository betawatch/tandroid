// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nub implements wh7 {
    public final long a;

    public nub(long j) {
        this.a = j;
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && nub.class == obj.getClass() && this.a == ((nub) obj).a;
    }

    public final int hashCode() {
        return dwe.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
    }
}

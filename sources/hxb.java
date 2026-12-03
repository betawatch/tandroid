// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hxb implements yj7 {
    public final long a;

    public hxb(long j) {
        this.a = j;
    }

    @Override // yj7
    public final er4 a() {
        return null;
    }

    @Override // yj7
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

    @Override // yj7
    public final void b(jx6 jx6Var) {
    }
}

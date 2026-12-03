// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

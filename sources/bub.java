// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bub implements ah7 {
    public final long a;

    public bub(long j) {
        this.a = j;
    }

    @Override // ah7
    public final ip4 a() {
        return null;
    }

    @Override // ah7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && bub.class == obj.getClass() && this.a == ((bub) obj).a;
    }

    public final int hashCode() {
        return qve.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // ah7
    public final void b(pu6 pu6Var) {
    }
}

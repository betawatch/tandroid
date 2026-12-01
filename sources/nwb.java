// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nwb implements ej7 {
    public final long a;

    public nwb(long j) {
        this.a = j;
    }

    @Override // ej7
    public final kq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && nwb.class == obj.getClass() && this.a == ((nwb) obj).a;
    }

    public final int hashCode() {
        return sye.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // ej7
    public final void b(pw6 pw6Var) {
    }
}

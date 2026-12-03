// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ixb implements yj7 {
    public final long a;

    public ixb(long j) {
        this.a = j;
    }

    @Override // yj7
    public final dr4 a() {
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
        return obj != null && ixb.class == obj.getClass() && this.a == ((ixb) obj).a;
    }

    public final int hashCode() {
        return rze.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // yj7
    public final void b(ix6 ix6Var) {
    }
}

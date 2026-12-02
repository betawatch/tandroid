// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

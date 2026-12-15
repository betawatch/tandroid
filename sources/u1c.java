// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class u1c implements jm7 {
    public final long a;

    public u1c(long j) {
        this.a = j;
    }

    @Override // jm7
    public final is4 a() {
        return null;
    }

    @Override // jm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && u1c.class == obj.getClass() && this.a == ((u1c) obj).a;
    }

    public final int hashCode() {
        return f4f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // jm7
    public final void b(rz6 rz6Var) {
    }
}

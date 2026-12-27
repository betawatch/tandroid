// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hvd implements kt7 {
    public final long a;

    public hvd(long j) {
        this.a = j;
    }

    @Override // kt7
    public final cx4 a() {
        return null;
    }

    @Override // kt7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hvd.class == obj.getClass() && this.a == ((hvd) obj).a;
    }

    public final int hashCode() {
        return q0h.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // kt7
    public final void b(r67 r67Var) {
    }
}

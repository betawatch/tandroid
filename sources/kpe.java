// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kpe implements mn7 {
    public final long a;

    public kpe(long j) {
        this.a = j;
    }

    @Override // mn7
    public final et4 a() {
        return null;
    }

    @Override // mn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kpe.class == obj.getClass() && this.a == ((kpe) obj).a;
    }

    public final int hashCode() {
        return yuh.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // mn7
    public final void b(a17 a17Var) {
    }
}

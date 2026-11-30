// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ivb implements di7 {
    public final long a;

    public ivb(long j) {
        this.a = j;
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ivb.class == obj.getClass() && this.a == ((ivb) obj).a;
    }

    public final int hashCode() {
        return pxe.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
    }
}

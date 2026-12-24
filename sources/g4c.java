// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class g4c implements nn7 {
    public final long a;

    public g4c(long j) {
        this.a = j;
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && g4c.class == obj.getClass() && this.a == ((g4c) obj).a;
    }

    public final int hashCode() {
        return l7f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}

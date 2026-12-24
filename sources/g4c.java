// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        return m7f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}

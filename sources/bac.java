// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bac implements cs7 {
    public final long a;

    public bac(long j) {
        this.a = j;
    }

    @Override // cs7
    public final ew4 a() {
        return null;
    }

    @Override // cs7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && bac.class == obj.getClass() && this.a == ((bac) obj).a;
    }

    public final int hashCode() {
        return tef.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // cs7
    public final void b(m57 m57Var) {
    }
}

// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pwb implements ej7 {
    public final long a;

    public pwb(long j) {
        this.a = j;
    }

    @Override // ej7
    public final jq4 a() {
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
        return obj != null && pwb.class == obj.getClass() && this.a == ((pwb) obj).a;
    }

    public final int hashCode() {
        return tye.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // ej7
    public final void b(ow6 ow6Var) {
    }
}

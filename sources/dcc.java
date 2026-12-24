// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dcc implements ot7 {
    public final long a;

    public dcc(long j) {
        this.a = j;
    }

    @Override // ot7
    public final ix4 a() {
        return null;
    }

    @Override // ot7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && dcc.class == obj.getClass() && this.a == ((dcc) obj).a;
    }

    public final int hashCode() {
        return ghf.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // ot7
    public final void b(y67 y67Var) {
    }
}

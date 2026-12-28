// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mme implements hm7 {
    public final long a;

    public mme(long j) {
        this.a = j;
    }

    @Override // hm7
    public final dt4 a() {
        return null;
    }

    @Override // hm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && mme.class == obj.getClass() && this.a == ((mme) obj).a;
    }

    public final int hashCode() {
        return frh.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // hm7
    public final void b(tz6 tz6Var) {
    }
}

// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fzb implements pk7 {
    public final long a;

    public fzb(long j) {
        this.a = j;
    }

    @Override // pk7
    public final or4 a() {
        return null;
    }

    @Override // pk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && fzb.class == obj.getClass() && this.a == ((fzb) obj).a;
    }

    public final int hashCode() {
        return l1f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}

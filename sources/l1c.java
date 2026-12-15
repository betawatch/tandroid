// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l1c implements fm7 {
    public final long a;

    public l1c(long j) {
        this.a = j;
    }

    @Override // fm7
    public final fs4 a() {
        return null;
    }

    @Override // fm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && l1c.class == obj.getClass() && this.a == ((l1c) obj).a;
    }

    public final int hashCode() {
        return t3f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // fm7
    public final void b(nz6 nz6Var) {
    }
}

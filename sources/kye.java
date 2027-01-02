// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kye implements rg7 {
    public final long a;

    public kye(long j) {
        this.a = j;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kye.class == obj.getClass() && this.a == ((kye) obj).a;
    }

    public final int hashCode() {
        return vd4.h(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}

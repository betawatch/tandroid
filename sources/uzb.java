// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uzb implements il7 {
    public final long a;

    public uzb(long j) {
        this.a = j;
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && uzb.class == obj.getClass() && this.a == ((uzb) obj).a;
    }

    public final int hashCode() {
        return z1f.b(this.a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
    }
}

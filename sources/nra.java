// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nra implements di7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public nra(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nra.class != obj.getClass()) {
            return false;
        }
        nra nraVar = (nra) obj;
        return this.a == nraVar.a && this.b == nraVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
    }
}

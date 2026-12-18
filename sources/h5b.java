// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h5b implements cs7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public h5b(float f, int i) {
        this.a = f;
        this.b = i;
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
        if (obj == null || h5b.class != obj.getClass()) {
            return false;
        }
        h5b h5bVar = (h5b) obj;
        return this.a == h5bVar.a && this.b == h5bVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // cs7
    public final void b(m57 m57Var) {
    }
}

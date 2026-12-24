// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d7b implements ot7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public d7b(float f, int i) {
        this.a = f;
        this.b = i;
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
        if (obj == null || d7b.class != obj.getClass()) {
            return false;
        }
        d7b d7bVar = (d7b) obj;
        return this.a == d7bVar.a && this.b == d7bVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // ot7
    public final void b(y67 y67Var) {
    }
}

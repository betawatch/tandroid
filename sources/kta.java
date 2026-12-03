// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kta implements xj7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public kta(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // xj7
    public final cr4 a() {
        return null;
    }

    @Override // xj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kta.class != obj.getClass()) {
            return false;
        }
        kta ktaVar = (kta) obj;
        return this.a == ktaVar.a && this.b == ktaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // xj7
    public final void b(hx6 hx6Var) {
    }
}

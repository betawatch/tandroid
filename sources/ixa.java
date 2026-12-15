// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ixa implements im7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public ixa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // im7
    public final hs4 a() {
        return null;
    }

    @Override // im7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ixa.class != obj.getClass()) {
            return false;
        }
        ixa ixaVar = (ixa) obj;
        return this.a == ixaVar.a && this.b == ixaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // im7
    public final void b(qz6 qz6Var) {
    }
}

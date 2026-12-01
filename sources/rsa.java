// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rsa implements ej7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public rsa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // ej7
    public final kq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rsa.class != obj.getClass()) {
            return false;
        }
        rsa rsaVar = (rsa) obj;
        return this.a == rsaVar.a && this.b == rsaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // ej7
    public final void b(pw6 pw6Var) {
    }
}

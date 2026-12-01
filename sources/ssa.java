// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ssa implements ej7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public ssa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // ej7
    public final jq4 a() {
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
        if (obj == null || ssa.class != obj.getClass()) {
            return false;
        }
        ssa ssaVar = (ssa) obj;
        return this.a == ssaVar.a && this.b == ssaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // ej7
    public final void b(ow6 ow6Var) {
    }
}

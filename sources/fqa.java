// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fqa implements ah7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public fqa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // ah7
    public final ip4 a() {
        return null;
    }

    @Override // ah7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fqa.class != obj.getClass()) {
            return false;
        }
        fqa fqaVar = (fqa) obj;
        return this.a == fqaVar.a && this.b == fqaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // ah7
    public final void b(pu6 pu6Var) {
    }
}

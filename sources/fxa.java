// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fxa implements fm7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public fxa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // fm7
    public final fs4 a() {
        return null;
    }

    @Override // fm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fxa.class != obj.getClass()) {
            return false;
        }
        fxa fxaVar = (fxa) obj;
        return this.a == fxaVar.a && this.b == fxaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // fm7
    public final void b(nz6 nz6Var) {
    }
}

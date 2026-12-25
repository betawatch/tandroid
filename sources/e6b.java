// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e6b implements at7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public e6b(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e6b.class != obj.getClass()) {
            return false;
        }
        e6b e6bVar = (e6b) obj;
        return this.a == e6bVar.a && this.b == e6bVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // at7
    public final void b(j67 j67Var) {
    }
}

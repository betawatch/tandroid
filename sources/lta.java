// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lta implements yj7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public lta(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // yj7
    public final dr4 a() {
        return null;
    }

    @Override // yj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lta.class != obj.getClass()) {
            return false;
        }
        lta ltaVar = (lta) obj;
        return this.a == ltaVar.a && this.b == ltaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // yj7
    public final void b(ix6 ix6Var) {
    }
}

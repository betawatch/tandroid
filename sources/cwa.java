// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cwa implements vl7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public cwa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // vl7
    public final ur4 a() {
        return null;
    }

    @Override // vl7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cwa.class != obj.getClass()) {
            return false;
        }
        cwa cwaVar = (cwa) obj;
        return this.a == cwaVar.a && this.b == cwaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // vl7
    public final void b(ez6 ez6Var) {
    }
}

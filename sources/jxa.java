// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jxa implements jm7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public jxa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // jm7
    public final is4 a() {
        return null;
    }

    @Override // jm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jxa.class != obj.getClass()) {
            return false;
        }
        jxa jxaVar = (jxa) obj;
        return this.a == jxaVar.a && this.b == jxaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // jm7
    public final void b(rz6 rz6Var) {
    }
}

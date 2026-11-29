// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oqa implements wh7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public oqa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oqa.class != obj.getClass()) {
            return false;
        }
        oqa oqaVar = (oqa) obj;
        return this.a == oqaVar.a && this.b == oqaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
    }
}

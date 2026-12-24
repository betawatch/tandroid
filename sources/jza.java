// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jza implements nn7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public jza(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jza.class != obj.getClass()) {
            return false;
        }
        jza jzaVar = (jza) obj;
        return this.a == jzaVar.a && this.b == jzaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}

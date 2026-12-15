// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lxa implements lm7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public lxa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lxa.class != obj.getClass()) {
            return false;
        }
        lxa lxaVar = (lxa) obj;
        return this.a == lxaVar.a && this.b == lxaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
    }
}

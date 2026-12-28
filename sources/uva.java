// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uva implements hm7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public uva(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // hm7
    public final dt4 a() {
        return null;
    }

    @Override // hm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uva.class != obj.getClass()) {
            return false;
        }
        uva uvaVar = (uva) obj;
        return this.a == uvaVar.a && this.b == uvaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // hm7
    public final void b(tz6 tz6Var) {
    }
}

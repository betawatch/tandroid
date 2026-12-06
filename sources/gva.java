// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gva implements pk7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public gva(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // pk7
    public final or4 a() {
        return null;
    }

    @Override // pk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gva.class != obj.getClass()) {
            return false;
        }
        gva gvaVar = (gva) obj;
        return this.a == gvaVar.a && this.b == gvaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}

// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bma implements rg7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public bma(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bma.class != obj.getClass()) {
            return false;
        }
        bma bmaVar = (bma) obj;
        return this.a == bmaVar.a && this.b == bmaVar.b;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.a) + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}

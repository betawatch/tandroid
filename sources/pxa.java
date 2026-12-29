// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pxa implements mn7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public pxa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // mn7
    public final et4 a() {
        return null;
    }

    @Override // mn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pxa.class != obj.getClass()) {
            return false;
        }
        pxa pxaVar = (pxa) obj;
        return this.a == pxaVar.a && this.b == pxaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // mn7
    public final void b(a17 a17Var) {
    }
}
